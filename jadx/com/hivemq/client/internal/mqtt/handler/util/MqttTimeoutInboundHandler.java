package com.hivemq.client.internal.mqtt.handler.util;

import com.hivemq.client.internal.annotations.CallByThread;
import com.hivemq.client.internal.mqtt.handler.MqttConnectionAwareHandler;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectEvent;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectUtil;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFutureListener;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.ScheduledFuture;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttTimeoutInboundHandler extends MqttConnectionAwareHandler implements Runnable, ChannelFutureListener {

    @Nullable
    private ScheduledFuture<?> timeoutFuture;

    @CallByThread("Netty EventLoop")
    protected void cancelTimeout() {
        ScheduledFuture<?> scheduledFuture = this.timeoutFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.timeoutFuture = null;
        }
    }

    protected abstract long getTimeoutMs();

    @NotNull
    protected abstract Mqtt5DisconnectReasonCode getTimeoutReasonCode();

    @NotNull
    protected abstract String getTimeoutReasonString();

    @Override // com.hivemq.client.internal.mqtt.handler.MqttConnectionAwareHandler
    protected void onDisconnectEvent(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttDisconnectEvent mqttDisconnectEvent) {
        cancelTimeout();
    }

    protected void operationSuccessful(@NotNull ChannelHandlerContext channelHandlerContext) {
        scheduleTimeout(channelHandlerContext.channel());
    }

    @Override // java.lang.Runnable
    @CallByThread("Netty EventLoop")
    public void run() {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext == null) {
            return;
        }
        Channel channel = channelHandlerContext.channel();
        if (channel.isActive()) {
            MqttDisconnectUtil.disconnect(channel, getTimeoutReasonCode(), getTimeoutReasonString());
        } else {
            MqttDisconnectUtil.close(channel, getTimeoutReasonString());
        }
    }

    @CallByThread("Netty EventLoop")
    protected void scheduleTimeout(@NotNull Channel channel) {
        long timeoutMs = getTimeoutMs();
        if (timeoutMs > 0) {
            this.timeoutFuture = channel.eventLoop().schedule((Runnable) this, timeoutMs, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(@NotNull ChannelFuture channelFuture) throws Exception {
        if (this.ctx == null) {
            return;
        }
        Throwable thCause = channelFuture.cause();
        if (thCause == null) {
            operationSuccessful(this.ctx);
        } else {
            if (thCause instanceof IOException) {
                return;
            }
            exceptionCaught(this.ctx, thCause);
        }
    }
}