package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.MqttClientSslConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.util.List;
import java.util.Optional;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManagerFactory;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientSslConfig {
    public static final long DEFAULT_HANDSHAKE_TIMEOUT_MS = 10000;

    @NotNull
    static MqttClientSslConfigBuilder builder() {
        return new MqttClientSslConfigImplBuilder.Default();
    }

    @NotNull
    MqttClientSslConfigBuilder extend();

    @NotNull
    Optional<List<String>> getCipherSuites();

    long getHandshakeTimeoutMs();

    @NotNull
    Optional<HostnameVerifier> getHostnameVerifier();

    @NotNull
    Optional<KeyManagerFactory> getKeyManagerFactory();

    @NotNull
    Optional<List<String>> getProtocols();

    @NotNull
    Optional<TrustManagerFactory> getTrustManagerFactory();
}