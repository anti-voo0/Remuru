package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.net.InetSocketAddress;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientTransportConfig {
    public static final int DEFAULT_MQTT_CONNECT_TIMEOUT_MS = 60000;
    public static final int DEFAULT_SOCKET_CONNECT_TIMEOUT_MS = 10000;

    @NotNull
    static MqttClientTransportConfigBuilder builder() {
        return new MqttClientTransportConfigImplBuilder.Default();
    }

    @NotNull
    MqttClientTransportConfigBuilder extend();

    @NotNull
    Optional<InetSocketAddress> getLocalAddress();

    int getMqttConnectTimeoutMs();

    @NotNull
    Optional<MqttProxyConfig> getProxyConfig();

    @NotNull
    InetSocketAddress getServerAddress();

    int getSocketConnectTimeoutMs();

    @NotNull
    Optional<MqttClientSslConfig> getSslConfig();

    @NotNull
    Optional<MqttWebSocketConfig> getWebSocketConfig();
}