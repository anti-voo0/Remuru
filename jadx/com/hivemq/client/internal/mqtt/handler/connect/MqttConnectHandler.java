package com.hivemq.client.internal.mqtt.handler.connect;

import com.hivemq.client.internal.logging.InternalLogger;
import com.hivemq.client.internal.logging.InternalLoggerFactory;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientConnectionConfig;
import com.hivemq.client.internal.mqtt.MqttClientTransportConfigImpl;
import com.hivemq.client.internal.mqtt.codec.decoder.MqttDecoder;
import com.hivemq.client.internal.mqtt.codec.encoder.MqttEncoder;
import com.hivemq.client.internal.mqtt.datatypes.MqttClientIdentifierImpl;
import com.hivemq.client.internal.mqtt.handler.MqttSession;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectEvent;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectUtil;
import com.hivemq.client.internal.mqtt.handler.ping.MqttPingHandler;
import com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler;
import com.hivemq.client.internal.mqtt.ioc.ConnectionScope;
import com.hivemq.client.internal.mqtt.lifecycle.MqttClientConnectedContextImpl;
import com.hivemq.client.internal.mqtt.message.MqttMessage;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictions;
import com.hivemq.client.internal.mqtt.message.connect.connack.MqttConnAck;
import com.hivemq.client.internal.mqtt.message.connect.connack.MqttConnAckRestrictions;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.MqttClientState;
import com.hivemq.client.mqtt.MqttVersion;
import com.hivemq.client.mqtt.lifecycle.MqttClientConnectedContext;
import com.hivemq.client.mqtt.lifecycle.MqttClientConnectedListener;
import com.hivemq.client.mqtt.lifecycle.MqttDisconnectSource;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5ConnAckException;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;

/* JADX INFO: loaded from: classes5.dex */
@ConnectionScope
public class MqttConnectHandler extends MqttTimeoutInboundHandler {

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttConnAckFlow connAckFlow;

    @NotNull
    private final MqttConnect connect;
    private long connectFlushTime;
    private boolean connectWritten = false;

    @NotNull
    private final MqttDecoder decoder;

    @NotNull
    private final MqttSession session;

    @NotNull
    public static final String NAME = "connect";

    @NotNull
    private static final InternalLogger LOGGER = InternalLoggerFactory.getLogger(MqttConnectHandler.class);

    @Inject
    MqttConnectHandler(@NotNull MqttConnect mqttConnect, @NotNull MqttConnAckFlow mqttConnAckFlow, @NotNull MqttClientConfig mqttClientConfig, @NotNull MqttSession mqttSession, @NotNull MqttDecoder mqttDecoder) {
        this.connect = mqttConnect;
        this.connAckFlow = mqttConnAckFlow;
        this.clientConfig = mqttClientConfig;
        this.session = mqttSession;
        this.decoder = mqttDecoder;
    }

    @NotNull
    private MqttClientConnectionConfig addConnectionConfig(@NotNull MqttConnAck mqttConnAck, @NotNull Channel channel) {
        MqttConnAckRestrictions mqttConnAckRestrictions;
        MqttClientTransportConfigImpl mqttClientTransportConfigImpl;
        boolean z10;
        boolean z11;
        MqttConnAckRestrictions mqttConnAckRestrictions2;
        boolean z12;
        int rawServerKeepAlive = mqttConnAck.getRawServerKeepAlive();
        if (rawServerKeepAlive == -1) {
            rawServerKeepAlive = this.connect.getKeepAlive();
        }
        int i10 = rawServerKeepAlive;
        long rawSessionExpiryInterval = mqttConnAck.getRawSessionExpiryInterval();
        if (rawSessionExpiryInterval == -1) {
            rawSessionExpiryInterval = this.connect.getSessionExpiryInterval();
        }
        long j10 = rawSessionExpiryInterval;
        MqttConnectRestrictions restrictions = this.connect.getRestrictions();
        MqttConnAckRestrictions restrictions2 = mqttConnAck.getRestrictions();
        MqttClientTransportConfigImpl currentTransportConfig = this.clientConfig.getCurrentTransportConfig();
        boolean zIsCleanStart = this.connect.isCleanStart();
        if (this.connect.getSessionExpiryInterval() == 0) {
            mqttConnAckRestrictions = restrictions2;
            mqttClientTransportConfigImpl = currentTransportConfig;
            z10 = zIsCleanStart;
            z11 = true;
        } else {
            mqttConnAckRestrictions = restrictions2;
            mqttClientTransportConfigImpl = currentTransportConfig;
            z10 = zIsCleanStart;
            z11 = false;
        }
        if (this.connect.getRawSimpleAuth() != null) {
            mqttConnAckRestrictions2 = mqttConnAckRestrictions;
            z12 = true;
        } else {
            mqttConnAckRestrictions2 = mqttConnAckRestrictions;
            z12 = false;
        }
        MqttConnAckRestrictions mqttConnAckRestrictions3 = mqttConnAckRestrictions2;
        MqttClientConnectionConfig mqttClientConnectionConfig = new MqttClientConnectionConfig(mqttClientTransportConfigImpl, i10, z10, z11, j10, z12, this.connect.getRawWillPublish() != null, this.connect.getRawEnhancedAuthMechanism(), restrictions.getReceiveMaximum(), restrictions.getMaximumPacketSize(), restrictions.getTopicAliasMaximum(), restrictions.isRequestProblemInformation(), restrictions.isRequestResponseInformation(), Math.min(restrictions.getSendMaximum(), mqttConnAckRestrictions3.getReceiveMaximum()), Math.min(restrictions.getSendMaximumPacketSize(), mqttConnAckRestrictions3.getMaximumPacketSize()), Math.min(restrictions.getSendTopicAliasMaximum(), mqttConnAckRestrictions3.getTopicAliasMaximum()), mqttConnAckRestrictions3.getMaximumQos(), mqttConnAckRestrictions3.isRetainAvailable(), mqttConnAckRestrictions3.isWildcardSubscriptionAvailable(), mqttConnAckRestrictions3.isSharedSubscriptionAvailable(), mqttConnAckRestrictions3.areSubscriptionIdentifiersAvailable(), channel);
        this.clientConfig.setConnectionConfig(mqttClientConnectionConfig);
        return mqttClientConnectionConfig;
    }

    private void readConnAck(@NotNull MqttConnAck mqttConnAck, @NotNull Channel channel) {
        if (mqttConnAck.getReasonCode().isError()) {
            MqttDisconnectUtil.fireDisconnectEvent(channel, new Mqtt5ConnAckException(mqttConnAck, "CONNECT failed as CONNACK contained an Error Code: " + mqttConnAck.getReasonCode() + "."), MqttDisconnectSource.SERVER);
            return;
        }
        if (validateClientIdentifier(mqttConnAck, channel)) {
            MqttClientConnectionConfig mqttClientConnectionConfigAddConnectionConfig = addConnectionConfig(mqttConnAck, channel);
            channel.pipeline().remove(this);
            ((MqttEncoder) channel.pipeline().get("encoder")).onConnected(mqttClientConnectionConfigAddConnectionConfig);
            this.session.startOrResume(mqttConnAck, mqttClientConnectionConfigAddConnectionConfig, channel.pipeline(), channel.eventLoop());
            int keepAlive = mqttClientConnectionConfigAddConnectionConfig.getKeepAlive();
            if (keepAlive > 0) {
                channel.pipeline().addAfter("decoder", "ping", new MqttPingHandler(keepAlive, this.connectFlushTime, System.nanoTime()));
            }
            this.clientConfig.getRawState().set(MqttClientState.CONNECTED);
            ImmutableList connectedListeners = this.clientConfig.getConnectedListeners();
            if (!connectedListeners.isEmpty()) {
                MqttClientConnectedContext mqttClientConnectedContextOf = MqttClientConnectedContextImpl.of(this.clientConfig, this.connect, mqttConnAck);
                ImmutableList.ImmutableListIterator it = connectedListeners.iterator();
                while (it.hasNext()) {
                    try {
                        ((MqttClientConnectedListener) it.next()).onConnected(mqttClientConnectedContextOf);
                    } catch (Throwable th) {
                        LOGGER.error("Unexpected exception thrown by connected listener.", th);
                    }
                }
            }
            this.connAckFlow.onSuccess(mqttConnAck);
        }
    }

    private void readOtherThanConnAck(@NotNull Object obj, @NotNull Channel channel) {
        if (!(obj instanceof MqttMessage)) {
            MqttDisconnectUtil.close(channel, "No data must be received before CONNECT is sent");
            return;
        }
        MqttDisconnectUtil.disconnect(channel, Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, ((MqttMessage) obj).getType() + " message must not be received before CONNACK");
    }

    private boolean validateClientIdentifier(@NotNull MqttConnAck mqttConnAck, @NotNull Channel channel) {
        MqttClientIdentifierImpl rawClientIdentifier = this.clientConfig.getRawClientIdentifier();
        MqttClientIdentifierImpl rawAssignedClientIdentifier = mqttConnAck.getRawAssignedClientIdentifier();
        if (rawClientIdentifier == MqttClientIdentifierImpl.REQUEST_CLIENT_IDENTIFIER_FROM_SERVER) {
            if (this.clientConfig.getMqttVersion() == MqttVersion.MQTT_5_0 && rawAssignedClientIdentifier == null) {
                MqttDisconnectUtil.disconnect(channel, Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, new Mqtt5ConnAckException(mqttConnAck, "Server did not assign a Client Identifier"));
                return false;
            }
        } else if (rawAssignedClientIdentifier != null) {
            LOGGER.warn("Server overwrote the Client Identifier {} with {}", rawClientIdentifier, rawAssignedClientIdentifier);
        }
        if (rawAssignedClientIdentifier == null) {
            return true;
        }
        this.clientConfig.setClientIdentifier(rawAssignedClientIdentifier);
        return true;
    }

    private void writeConnect(@NotNull ChannelHandlerContext channelHandlerContext) {
        if (this.connectWritten) {
            return;
        }
        this.connectWritten = true;
        this.connectFlushTime = System.nanoTime();
        channelHandlerContext.writeAndFlush(this.connect.getRawEnhancedAuthMechanism() == null ? this.connect.createStateful(this.clientConfig.getRawClientIdentifier(), null) : this.connect).addListener((GenericFutureListener<? extends Future<? super Void>>) this);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelActive(@NotNull ChannelHandlerContext channelHandlerContext) {
        writeConnect(channelHandlerContext);
        channelHandlerContext.fireChannelActive();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelRead(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj) {
        cancelTimeout();
        if (obj instanceof MqttConnAck) {
            readConnAck((MqttConnAck) obj, channelHandlerContext.channel());
        } else {
            readOtherThanConnAck(obj, channelHandlerContext.channel());
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler
    protected long getTimeoutMs() {
        return this.clientConfig.getCurrentTransportConfig().getMqttConnectTimeoutMs();
    }

    @Override // com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler
    @NotNull
    protected Mqtt5DisconnectReasonCode getTimeoutReasonCode() {
        return Mqtt5DisconnectReasonCode.PROTOCOL_ERROR;
    }

    @Override // com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler
    @NotNull
    protected String getTimeoutReasonString() {
        return "Timeout while waiting for CONNACK";
    }

    @Override // com.hivemq.client.internal.mqtt.handler.MqttConnectionAwareHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler
    public void handlerAdded(@NotNull ChannelHandlerContext channelHandlerContext) {
        super.handlerAdded(channelHandlerContext);
        if (channelHandlerContext.channel().isActive()) {
            writeConnect(channelHandlerContext);
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler, com.hivemq.client.internal.mqtt.handler.MqttConnectionAwareHandler
    protected void onDisconnectEvent(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttDisconnectEvent mqttDisconnectEvent) {
        super.onDisconnectEvent(channelHandlerContext, mqttDisconnectEvent);
        MqttConnAckSingle.reconnect(this.clientConfig, mqttDisconnectEvent.getSource(), mqttDisconnectEvent.getCause(), this.connect, this.connAckFlow, channelHandlerContext.channel().eventLoop());
    }

    @Override // com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler
    protected void operationSuccessful(@NotNull ChannelHandlerContext channelHandlerContext) {
        if (this.connect.getRawEnhancedAuthMechanism() == null) {
            scheduleTimeout(channelHandlerContext.channel());
        }
        channelHandlerContext.pipeline().addAfter("encoder", "decoder", this.decoder);
    }
}