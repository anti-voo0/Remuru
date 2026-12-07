package com.hivemq.client.internal.mqtt.handler.websocket;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientTransportConfigImpl;
import com.hivemq.client.internal.mqtt.MqttWebSocketConfigImpl;
import com.hivemq.client.internal.mqtt.ioc.ConnectionScope;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpClientCodec;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpObjectAggregator;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketClientHandshakerFactory;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketVersion;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
@ConnectionScope
public class MqttWebSocketInitializer {

    @NotNull
    private static final String HTTP_AGGREGATOR_NAME = "http.aggregator";

    @NotNull
    private static final String HTTP_CODEC_NAME = "http.codec";

    @NotNull
    private final MqttWebSocketCodec mqttWebSocketCodec;

    @Inject
    MqttWebSocketInitializer(@NotNull MqttWebSocketCodec mqttWebSocketCodec) {
        this.mqttWebSocketCodec = mqttWebSocketCodec;
    }

    public void initChannel(@NotNull Channel channel, @NotNull MqttClientConfig mqttClientConfig, @NotNull MqttWebSocketConfigImpl mqttWebSocketConfigImpl, @NotNull Consumer<Channel> consumer, @NotNull BiConsumer<Channel, Throwable> biConsumer) {
        try {
            MqttClientTransportConfigImpl currentTransportConfig = mqttClientConfig.getCurrentTransportConfig();
            InetSocketAddress serverAddress = currentTransportConfig.getServerAddress();
            channel.pipeline().addLast("http.codec", new HttpClientCodec()).addLast("http.aggregator", new HttpObjectAggregator(65535)).addLast("http.headers", new MqttWebSocketHttpHeaders(mqttWebSocketConfigImpl.getHttpHeaders())).addLast("ws.handshake", new MqttWebsocketHandshakeHandler(WebSocketClientHandshakerFactory.newHandshaker(new URI(currentTransportConfig.getRawSslConfig() == null ? "ws" : "wss", null, serverAddress.getHostString(), serverAddress.getPort(), "/" + mqttWebSocketConfigImpl.getServerPath(), mqttWebSocketConfigImpl.getQueryString(), null), WebSocketVersion.V13, mqttWebSocketConfigImpl.getSubprotocol(), true, null, 268435460, true, false), mqttWebSocketConfigImpl.getHandshakeTimeoutMs(), consumer, biConsumer)).addLast("ws.mqtt", this.mqttWebSocketCodec);
        } catch (URISyntaxException e10) {
            biConsumer.accept(channel, e10);
        }
    }
}