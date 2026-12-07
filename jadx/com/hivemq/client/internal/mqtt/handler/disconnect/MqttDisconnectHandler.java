package com.hivemq.client.internal.mqtt.handler.disconnect;

import com.hivemq.client.internal.logging.InternalLogger;
import com.hivemq.client.internal.logging.InternalLoggerFactory;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientConnectionConfig;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.exceptions.MqttClientStateExceptions;
import com.hivemq.client.internal.mqtt.handler.MqttConnectionAwareHandler;
import com.hivemq.client.internal.mqtt.handler.MqttSession;
import com.hivemq.client.internal.mqtt.handler.connect.MqttConnAckSingle;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectEvent;
import com.hivemq.client.internal.mqtt.ioc.ConnectionScope;
import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuth;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictions;
import com.hivemq.client.internal.mqtt.message.connect.connack.MqttConnAck;
import com.hivemq.client.internal.mqtt.message.disconnect.MqttDisconnect;
import com.hivemq.client.internal.rx.CompletableFlow;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.ScheduledFuture;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.MqttVersion;
import com.hivemq.client.mqtt.exceptions.ConnectionClosedException;
import com.hivemq.client.mqtt.lifecycle.MqttDisconnectSource;
import com.hivemq.client.mqtt.mqtt5.auth.Mqtt5EnhancedAuthMechanism;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5ConnAckException;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5DisconnectException;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@ConnectionScope
public class MqttDisconnectHandler extends MqttConnectionAwareHandler {
    private static final int DISCONNECT_TIMEOUT = 10;

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttSession session;

    @Nullable
    private Object state = null;

    @NotNull
    public static final String NAME = "disconnect";

    @NotNull
    private static final InternalLogger LOGGER = InternalLoggerFactory.getLogger(MqttDisconnectHandler.class);

    @NotNull
    private static final Object STATE_CLOSED = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    static class DisconnectingState implements Runnable {

        @NotNull
        private final Channel channel;
        private final MqttDisconnectEvent.ByUser disconnectEvent;

        @NotNull
        private final ScheduledFuture<?> timeoutFuture;

        DisconnectingState(@NotNull Channel channel, MqttDisconnectEvent.ByUser byUser) {
            this.channel = channel;
            this.disconnectEvent = byUser;
            this.timeoutFuture = channel.eventLoop().schedule((Runnable) this, 10L, TimeUnit.SECONDS);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.channel.close();
        }
    }

    @Inject
    MqttDisconnectHandler(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttSession mqttSession) {
        this.clientConfig = mqttClientConfig;
        this.session = mqttSession;
    }

    public static /* synthetic */ void a(MqttDisconnectHandler mqttDisconnectHandler, Channel channel, MqttDisconnectEvent.ByUser byUser, MqttDisconnectEvent mqttDisconnectEvent, Future future) {
        mqttDisconnectHandler.getClass();
        if (future.isSuccess()) {
            mqttDisconnectHandler.state = new DisconnectingState(channel, byUser);
        } else {
            mqttDisconnectHandler.disconnected(channel, mqttDisconnectEvent);
            byUser.getFlow().onError(new ConnectionClosedException(future.cause()));
        }
    }

    public static /* synthetic */ void c(final MqttDisconnectHandler mqttDisconnectHandler, final Channel channel, final MqttDisconnectEvent mqttDisconnectEvent, Future future) {
        mqttDisconnectHandler.getClass();
        channel.close().addListener(new GenericFutureListener() { // from class: com.hivemq.client.internal.mqtt.handler.disconnect.c
            @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
            public final void operationComplete(Future future2) {
                this.f91309a.disconnected(channel, mqttDisconnectEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnected(@NotNull Channel channel, @NotNull MqttDisconnectEvent mqttDisconnectEvent) {
        MqttClientConnectionConfig rawConnectionConfig = this.clientConfig.getRawConnectionConfig();
        if (rawConnectionConfig != null) {
            this.session.expire(mqttDisconnectEvent.getCause(), rawConnectionConfig, channel.eventLoop());
            reconnect(mqttDisconnectEvent, rawConnectionConfig, channel.eventLoop());
            this.clientConfig.setConnectionConfig(null);
        }
    }

    public static /* synthetic */ void e(final MqttDisconnectHandler mqttDisconnectHandler, final Channel channel, final MqttDisconnectEvent.ByUser byUser, final MqttDisconnectEvent mqttDisconnectEvent, Future future) {
        mqttDisconnectHandler.getClass();
        if (future.isSuccess()) {
            ((DuplexChannel) channel).shutdownOutput().addListener(new GenericFutureListener() { // from class: com.hivemq.client.internal.mqtt.handler.disconnect.b
                @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
                public final void operationComplete(Future future2) {
                    MqttDisconnectHandler.a(this.f91305a, channel, byUser, mqttDisconnectEvent, future2);
                }
            });
        } else {
            mqttDisconnectHandler.disconnected(channel, mqttDisconnectEvent);
            byUser.getFlow().onError(new ConnectionClosedException(future.cause()));
        }
    }

    private void readConnAck(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttConnAck mqttConnAck) {
        if (this.state == null) {
            this.state = STATE_CLOSED;
            MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, new Mqtt5ConnAckException(mqttConnAck, "Must not receive second CONNACK."));
        }
    }

    private void readDisconnect(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttDisconnect mqttDisconnect) {
        if (this.state == null) {
            this.state = STATE_CLOSED;
            MqttDisconnectUtil.fireDisconnectEvent(channelHandlerContext.channel(), new Mqtt5DisconnectException(mqttDisconnect, "Server sent DISCONNECT."), MqttDisconnectSource.SERVER);
        }
    }

    private void reconnect(@NotNull MqttDisconnectEvent mqttDisconnectEvent, @NotNull MqttClientConnectionConfig mqttClientConnectionConfig, @NotNull EventLoop eventLoop) {
        MqttClientConfig.ConnectDefaults connectDefaults = this.clientConfig.getConnectDefaults();
        Mqtt5EnhancedAuthMechanism rawEnhancedAuthMechanism = mqttClientConnectionConfig.getRawEnhancedAuthMechanism();
        int keepAlive = mqttClientConnectionConfig.getKeepAlive();
        boolean z10 = mqttClientConnectionConfig.getSessionExpiryInterval() == 0;
        long sessionExpiryInterval = mqttClientConnectionConfig.getSessionExpiryInterval();
        MqttConnectRestrictions mqttConnectRestrictions = new MqttConnectRestrictions(mqttClientConnectionConfig.getReceiveMaximum(), mqttClientConnectionConfig.getSendMaximum(), mqttClientConnectionConfig.getMaximumPacketSize(), mqttClientConnectionConfig.getSendMaximumPacketSize(), mqttClientConnectionConfig.getTopicAliasMaximum(), mqttClientConnectionConfig.getSendTopicAliasMaximum(), mqttClientConnectionConfig.isProblemInformationRequested(), mqttClientConnectionConfig.isResponseInformationRequested());
        MqttSimpleAuth simpleAuth = connectDefaults.getSimpleAuth();
        if (rawEnhancedAuthMechanism == null) {
            rawEnhancedAuthMechanism = connectDefaults.getEnhancedAuthMechanism();
        }
        MqttConnAckSingle.reconnect(this.clientConfig, mqttDisconnectEvent.getSource(), mqttDisconnectEvent.getCause(), new MqttConnect(keepAlive, z10, sessionExpiryInterval, mqttConnectRestrictions, simpleAuth, rawEnhancedAuthMechanism, connectDefaults.getWillPublish(), MqttUserPropertiesImpl.NO_USER_PROPERTIES), eventLoop);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeDisconnect(@NotNull MqttDisconnect mqttDisconnect, @NotNull CompletableFlow completableFlow) {
        ChannelHandlerContext channelHandlerContext = this.ctx;
        if (channelHandlerContext == null || this.state != null) {
            completableFlow.onError(MqttClientStateExceptions.notConnected());
        } else {
            this.state = STATE_CLOSED;
            MqttDisconnectUtil.fireDisconnectEvent(channelHandlerContext.channel(), new MqttDisconnectEvent.ByUser(mqttDisconnect, completableFlow));
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelInactive(@NotNull ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.fireChannelInactive();
        Object obj = this.state;
        if (obj == null) {
            this.state = STATE_CLOSED;
            MqttDisconnectUtil.fireDisconnectEvent(channelHandlerContext.channel(), new ConnectionClosedException("Server closed connection without DISCONNECT."), MqttDisconnectSource.SERVER);
        } else if (obj instanceof DisconnectingState) {
            DisconnectingState disconnectingState = (DisconnectingState) obj;
            this.state = STATE_CLOSED;
            disconnectingState.timeoutFuture.cancel(false);
            disconnected(disconnectingState.channel, disconnectingState.disconnectEvent);
            disconnectingState.disconnectEvent.getFlow().onComplete();
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelRead(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj) {
        if (obj instanceof MqttDisconnect) {
            readDisconnect(channelHandlerContext, (MqttDisconnect) obj);
        } else if (obj instanceof MqttConnAck) {
            readConnAck(channelHandlerContext, (MqttConnAck) obj);
        } else {
            channelHandlerContext.fireChannelRead(obj);
        }
    }

    public void disconnect(@NotNull final MqttDisconnect mqttDisconnect, @NotNull final CompletableFlow completableFlow) {
        if (this.clientConfig.executeInEventLoop(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.disconnect.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f91302a.writeDisconnect(mqttDisconnect, completableFlow);
            }
        })) {
            return;
        }
        completableFlow.onError(MqttClientStateExceptions.notConnected());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Throwable th) {
        if (this.state == null) {
            this.state = STATE_CLOSED;
            MqttDisconnectUtil.fireDisconnectEvent(channelHandlerContext.channel(), new ConnectionClosedException(th), MqttDisconnectSource.CLIENT);
        } else {
            if (th instanceof IOException) {
                return;
            }
            LOGGER.warn("Exception while disconnecting: {}", th);
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.MqttConnectionAwareHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter
    public boolean isSharable() {
        return false;
    }

    @Override // com.hivemq.client.internal.mqtt.handler.MqttConnectionAwareHandler
    protected void onDisconnectEvent(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull final MqttDisconnectEvent mqttDisconnectEvent) {
        MqttClientConnectionConfig rawConnectionConfig;
        this.state = STATE_CLOSED;
        final Channel channel = channelHandlerContext.channel();
        if (mqttDisconnectEvent.getSource() == MqttDisconnectSource.SERVER) {
            disconnected(channel, mqttDisconnectEvent);
            channel.close();
            return;
        }
        MqttDisconnect disconnect = mqttDisconnectEvent.getDisconnect();
        if (disconnect == null) {
            channel.close().addListener(new GenericFutureListener() { // from class: com.hivemq.client.internal.mqtt.handler.disconnect.g
                @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
                public final void operationComplete(Future future) {
                    this.f91322a.disconnected(channel, mqttDisconnectEvent);
                }
            });
            return;
        }
        long rawSessionExpiryInterval = disconnect.getRawSessionExpiryInterval();
        if (rawSessionExpiryInterval != -1 && (rawConnectionConfig = this.clientConfig.getRawConnectionConfig()) != null) {
            if (rawSessionExpiryInterval <= 0 || !rawConnectionConfig.isCleanStop()) {
                rawConnectionConfig.setSessionExpiryInterval(rawSessionExpiryInterval);
            } else {
                LOGGER.warn("Session expiry interval must not be set in DISCONNECT if it was set to 0 in CONNECT");
                disconnect = disconnect.extend().sessionExpiryInterval(0L).build();
            }
        }
        if (mqttDisconnectEvent instanceof MqttDisconnectEvent.ByUser) {
            final MqttDisconnectEvent.ByUser byUser = (MqttDisconnectEvent.ByUser) mqttDisconnectEvent;
            channelHandlerContext.writeAndFlush(disconnect).addListener(new GenericFutureListener() { // from class: com.hivemq.client.internal.mqtt.handler.disconnect.d
                @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
                public final void operationComplete(Future future) {
                    MqttDisconnectHandler.e(this.f91312a, channel, byUser, mqttDisconnectEvent, future);
                }
            });
        } else if (this.clientConfig.getMqttVersion() == MqttVersion.MQTT_5_0) {
            channelHandlerContext.writeAndFlush(disconnect).addListener(new GenericFutureListener() { // from class: com.hivemq.client.internal.mqtt.handler.disconnect.e
                @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
                public final void operationComplete(Future future) {
                    MqttDisconnectHandler.c(this.f91316a, channel, mqttDisconnectEvent, future);
                }
            });
        } else {
            channel.close().addListener(new GenericFutureListener() { // from class: com.hivemq.client.internal.mqtt.handler.disconnect.f
                @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
                public final void operationComplete(Future future) {
                    this.f91319a.disconnected(channel, mqttDisconnectEvent);
                }
            });
        }
    }
}