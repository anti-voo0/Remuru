package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.MqttProxyConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.net.InetSocketAddress;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttProxyConfig {
    public static final int DEFAULT_HANDSHAKE_TIMEOUT_MS = 10000;
    public static final int DEFAULT_HTTP_PROXY_PORT = 80;

    @NotNull
    public static final String DEFAULT_PROXY_HOST = "localhost";

    @NotNull
    public static final MqttProxyProtocol DEFAULT_PROXY_PROTOCOL = MqttProxyProtocol.SOCKS_5;
    public static final int DEFAULT_SOCKS_PROXY_PORT = 1080;

    @NotNull
    static MqttProxyConfigBuilder builder() {
        return new MqttProxyConfigImplBuilder.Default();
    }

    @NotNull
    MqttProxyConfigBuilder extend();

    @NotNull
    InetSocketAddress getAddress();

    int getHandshakeTimeoutMs();

    @NotNull
    Optional<String> getPassword();

    @NotNull
    MqttProxyProtocol getProtocol();

    @NotNull
    Optional<String> getUsername();
}