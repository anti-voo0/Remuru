package com.hivemq.client.internal.mqtt.handler;

import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectEvent;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttConnectionAwareHandler extends ChannelInboundHandlerAdapter {

    @Nullable
    protected ChannelHandlerContext ctx;

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler
    public void handlerAdded(@NotNull ChannelHandlerContext channelHandlerContext) {
        this.ctx = channelHandlerContext;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter
    public boolean isSharable() {
        return false;
    }

    protected abstract void onDisconnectEvent(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttDisconnectEvent mqttDisconnectEvent);

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void userEventTriggered(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj) {
        if ((obj instanceof MqttDisconnectEvent) && this.ctx != null) {
            this.ctx = null;
            onDisconnectEvent(channelHandlerContext, (MqttDisconnectEvent) obj);
        }
        channelHandlerContext.fireUserEventTriggered(obj);
    }
}