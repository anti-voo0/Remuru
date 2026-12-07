package com.hivemq.client.internal.mqtt.handler;

import com.hivemq.client.internal.annotations.CallByThread;
import com.hivemq.client.internal.mqtt.MqttClientConnectionConfig;
import com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingQosHandler;
import com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttOutgoingQosHandler;
import com.hivemq.client.internal.mqtt.handler.subscribe.MqttSubscriptionHandler;
import com.hivemq.client.internal.mqtt.ioc.ClientScope;
import com.hivemq.client.internal.mqtt.message.connect.connack.MqttConnAck;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPipeline;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.ScheduledFuture;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.exceptions.MqttSessionExpiredException;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5ConnAckException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@ClientScope
public class MqttSession {

    @Nullable
    private ScheduledFuture<?> expireFuture;
    private boolean hasSession;

    @NotNull
    private final MqttIncomingQosHandler incomingQosHandler;

    @NotNull
    private final MqttOutgoingQosHandler outgoingQosHandler;

    @NotNull
    private final MqttSubscriptionHandler subscriptionHandler;

    @Inject
    MqttSession(@NotNull MqttSubscriptionHandler mqttSubscriptionHandler, @NotNull MqttIncomingQosHandler mqttIncomingQosHandler, @NotNull MqttOutgoingQosHandler mqttOutgoingQosHandler) {
        this.subscriptionHandler = mqttSubscriptionHandler;
        this.incomingQosHandler = mqttIncomingQosHandler;
        this.outgoingQosHandler = mqttOutgoingQosHandler;
    }

    public static /* synthetic */ void a(MqttSession mqttSession, Throwable th) {
        mqttSession.getClass();
        mqttSession.end(new MqttSessionExpiredException("Session expired as connection was closed.", th));
    }

    public static /* synthetic */ void b(MqttSession mqttSession, Throwable th) {
        if (mqttSession.expireFuture != null) {
            mqttSession.expireFuture = null;
            mqttSession.end(new MqttSessionExpiredException("Session expired after expiry interval", th));
        }
    }

    @CallByThread("Netty EventLoop")
    private void end(@NotNull Throwable th) {
        if (this.hasSession) {
            this.hasSession = false;
            this.outgoingQosHandler.onSessionEnd(th);
            this.incomingQosHandler.onSessionEnd(th);
            this.subscriptionHandler.onSessionEnd(th);
        }
    }

    @CallByThread("Netty EventLoop")
    public void expire(@NotNull final Throwable th, @NotNull MqttClientConnectionConfig mqttClientConnectionConfig, @NotNull EventLoop eventLoop) {
        long sessionExpiryInterval = mqttClientConnectionConfig.getSessionExpiryInterval();
        if (sessionExpiryInterval == 0) {
            eventLoop.execute(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.e
                @Override // java.lang.Runnable
                public final void run() {
                    MqttSession.a(this.f91325a, th);
                }
            });
        } else if (sessionExpiryInterval != 4294967295L) {
            this.expireFuture = eventLoop.schedule(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.f
                @Override // java.lang.Runnable
                public final void run() {
                    MqttSession.b(this.f91327a, th);
                }
            }, (long) (TimeUnit.SECONDS.toMillis(sessionExpiryInterval) * 1.1d), TimeUnit.MILLISECONDS);
        }
    }

    @CallByThread("Netty EventLoop")
    public void startOrResume(@NotNull MqttConnAck mqttConnAck, @NotNull MqttClientConnectionConfig mqttClientConnectionConfig, @NotNull ChannelPipeline channelPipeline, @NotNull EventLoop eventLoop) {
        if (this.hasSession && !mqttConnAck.isSessionPresent()) {
            end(new MqttSessionExpiredException("Session expired as CONNACK did not contain the session present flag.", new Mqtt5ConnAckException(mqttConnAck, "Session expired as CONNACK did not contain the session present flag.")));
        }
        this.hasSession = true;
        ScheduledFuture<?> scheduledFuture = this.expireFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.expireFuture = null;
        }
        channelPipeline.addAfter("decoder", "subscription", this.subscriptionHandler);
        channelPipeline.addAfter("decoder", "qos.incoming", this.incomingQosHandler);
        channelPipeline.addAfter("decoder", "qos.outgoing", this.outgoingQosHandler);
        this.subscriptionHandler.onSessionStartOrResume(mqttClientConnectionConfig, eventLoop);
        this.incomingQosHandler.onSessionStartOrResume(mqttClientConnectionConfig, eventLoop);
        this.outgoingQosHandler.onSessionStartOrResume(mqttClientConnectionConfig, eventLoop);
    }
}