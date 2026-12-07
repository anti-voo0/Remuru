package com.hivemq.client.internal.mqtt.handler;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientSslConfigImpl;
import com.hivemq.client.internal.mqtt.MqttProxyConfigImpl;
import com.hivemq.client.internal.mqtt.MqttWebSocketConfigImpl;
import com.hivemq.client.internal.mqtt.codec.encoder.MqttEncoder;
import com.hivemq.client.internal.mqtt.handler.auth.MqttAuthHandler;
import com.hivemq.client.internal.mqtt.handler.connect.MqttConnAckFlow;
import com.hivemq.client.internal.mqtt.handler.connect.MqttConnAckSingle;
import com.hivemq.client.internal.mqtt.handler.connect.MqttConnectHandler;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectHandler;
import com.hivemq.client.internal.mqtt.handler.proxy.MqttProxyInitializer;
import com.hivemq.client.internal.mqtt.handler.ssl.MqttSslInitializer;
import com.hivemq.client.internal.mqtt.handler.websocket.MqttWebSocketInitializer;
import com.hivemq.client.internal.mqtt.ioc.ConnectionScope;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.shaded.dagger.Lazy;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.SocketChannel;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.exceptions.ConnectionFailedException;
import com.hivemq.client.mqtt.lifecycle.MqttDisconnectSource;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
@ConnectionScope
public class MqttChannelInitializer extends ChannelInboundHandlerAdapter {

    @NotNull
    private final MqttAuthHandler authHandler;

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttConnAckFlow connAckFlow;

    @NotNull
    private final MqttConnect connect;

    @NotNull
    private final MqttConnectHandler connectHandler;

    @NotNull
    private final MqttDisconnectHandler disconnectHandler;

    @NotNull
    private final MqttEncoder encoder;

    @NotNull
    private final Lazy<MqttWebSocketInitializer> webSocketInitializer;

    @Inject
    MqttChannelInitializer(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttConnect mqttConnect, @NotNull MqttConnAckFlow mqttConnAckFlow, @NotNull MqttEncoder mqttEncoder, @NotNull MqttConnectHandler mqttConnectHandler, @NotNull MqttDisconnectHandler mqttDisconnectHandler, @NotNull MqttAuthHandler mqttAuthHandler, @NotNull Lazy<MqttWebSocketInitializer> lazy) {
        this.clientConfig = mqttClientConfig;
        this.connect = mqttConnect;
        this.connAckFlow = mqttConnAckFlow;
        this.encoder = mqttEncoder;
        this.connectHandler = mqttConnectHandler;
        this.disconnectHandler = mqttDisconnectHandler;
        this.authHandler = mqttAuthHandler;
        this.webSocketInitializer = lazy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initMqtt(@NotNull Channel channel) {
        channel.pipeline().addLast("encoder", this.encoder).addLast("auth", this.authHandler).addLast("connect", this.connectHandler).addLast("disconnect", this.disconnectHandler);
    }

    private void initProxy(@NotNull Channel channel) {
        MqttProxyConfigImpl rawProxyConfig = this.clientConfig.getCurrentTransportConfig().getRawProxyConfig();
        if (rawProxyConfig == null) {
            initSsl(channel);
        } else {
            MqttProxyInitializer.initChannel(channel, this.clientConfig, rawProxyConfig, new Consumer() { // from class: com.hivemq.client.internal.mqtt.handler.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f91221a.initSsl((Channel) obj);
                }
            }, new b(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initSsl(@NotNull Channel channel) {
        MqttClientSslConfigImpl rawSslConfig = this.clientConfig.getCurrentTransportConfig().getRawSslConfig();
        if (rawSslConfig == null) {
            initWebsocket(channel);
        } else {
            MqttSslInitializer.initChannel(channel, this.clientConfig, rawSslConfig, new Consumer() { // from class: com.hivemq.client.internal.mqtt.handler.d
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f91301a.initWebsocket((Channel) obj);
                }
            }, new b(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initWebsocket(@NotNull Channel channel) {
        MqttWebSocketConfigImpl rawWebSocketConfig = this.clientConfig.getCurrentTransportConfig().getRawWebSocketConfig();
        if (rawWebSocketConfig == null) {
            initMqtt(channel);
        } else {
            this.webSocketInitializer.get().initChannel(channel, this.clientConfig, rawWebSocketConfig, new Consumer() { // from class: com.hivemq.client.internal.mqtt.handler.c
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f91283a.initMqtt((Channel) obj);
                }
            }, new b(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(@NotNull Channel channel, @NotNull Throwable th) {
        channel.close();
        MqttConnAckSingle.reconnect(this.clientConfig, MqttDisconnectSource.CLIENT, new ConnectionFailedException(th), this.connect, this.connAckFlow, channel.eventLoop());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler
    public void handlerAdded(@NotNull ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.pipeline().remove(this);
        ((SocketChannel) channelHandlerContext.channel()).config().setAutoClose(false).setKeepAlive(true).setTcpNoDelay(true).setConnectTimeoutMillis(this.clientConfig.getCurrentTransportConfig().getSocketConnectTimeoutMs());
        initProxy(channelHandlerContext.channel());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter
    public boolean isSharable() {
        return false;
    }
}