package com.hivemq.client.internal.mqtt;

import androidx.compose.animation.core.r1;
import com.hivemq.client.internal.mqtt.MqttClientSslConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.MqttClientSslConfig;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.TrustManagerFactory;

/* JADX INFO: loaded from: classes5.dex */
public class MqttClientSslConfigImpl implements MqttClientSslConfig {

    @NotNull
    static final MqttClientSslConfigImpl DEFAULT;

    @Nullable
    static final HostnameVerifier DEFAULT_HOSTNAME_VERIFIER;

    @Nullable
    private final ImmutableList<String> cipherSuites;
    private final int handshakeTimeoutMs;

    @Nullable
    private final HostnameVerifier hostnameVerifier;

    @Nullable
    private final KeyManagerFactory keyManagerFactory;

    @Nullable
    private final ImmutableList<String> protocols;

    @Nullable
    private final TrustManagerFactory trustManagerFactory;

    static {
        HostnameVerifier defaultHostnameVerifier;
        try {
            new SSLParameters().setEndpointIdentificationAlgorithm("HTTPS");
            defaultHostnameVerifier = null;
        } catch (NoSuchMethodError unused) {
            defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
        }
        HostnameVerifier hostnameVerifier = defaultHostnameVerifier;
        DEFAULT_HOSTNAME_VERIFIER = hostnameVerifier;
        DEFAULT = new MqttClientSslConfigImpl(null, null, null, null, 10000, hostnameVerifier);
    }

    MqttClientSslConfigImpl(@Nullable KeyManagerFactory keyManagerFactory, @Nullable TrustManagerFactory trustManagerFactory, @Nullable ImmutableList<String> immutableList, @Nullable ImmutableList<String> immutableList2, int i10, @Nullable HostnameVerifier hostnameVerifier) {
        this.keyManagerFactory = keyManagerFactory;
        this.trustManagerFactory = trustManagerFactory;
        this.cipherSuites = immutableList;
        this.protocols = immutableList2;
        this.handshakeTimeoutMs = i10;
        this.hostnameVerifier = hostnameVerifier;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttClientSslConfigImpl)) {
            return false;
        }
        MqttClientSslConfigImpl mqttClientSslConfigImpl = (MqttClientSslConfigImpl) obj;
        return Objects.equals(this.keyManagerFactory, mqttClientSslConfigImpl.keyManagerFactory) && Objects.equals(this.trustManagerFactory, mqttClientSslConfigImpl.trustManagerFactory) && Objects.equals(this.cipherSuites, mqttClientSslConfigImpl.cipherSuites) && Objects.equals(this.protocols, mqttClientSslConfigImpl.protocols) && this.handshakeTimeoutMs == mqttClientSslConfigImpl.handshakeTimeoutMs && Objects.equals(this.hostnameVerifier, mqttClientSslConfigImpl.hostnameVerifier);
    }

    @Override // com.hivemq.client.mqtt.MqttClientSslConfig
    @NotNull
    public Optional<List<String>> getCipherSuites() {
        return Optional.ofNullable(this.cipherSuites);
    }

    @Override // com.hivemq.client.mqtt.MqttClientSslConfig
    public long getHandshakeTimeoutMs() {
        return this.handshakeTimeoutMs;
    }

    @Override // com.hivemq.client.mqtt.MqttClientSslConfig
    @NotNull
    public Optional<HostnameVerifier> getHostnameVerifier() {
        return Optional.ofNullable(this.hostnameVerifier);
    }

    @Override // com.hivemq.client.mqtt.MqttClientSslConfig
    @NotNull
    public Optional<KeyManagerFactory> getKeyManagerFactory() {
        return Optional.ofNullable(this.keyManagerFactory);
    }

    @Override // com.hivemq.client.mqtt.MqttClientSslConfig
    @NotNull
    public Optional<List<String>> getProtocols() {
        return Optional.ofNullable(this.protocols);
    }

    @Nullable
    public ImmutableList<String> getRawCipherSuites() {
        return this.cipherSuites;
    }

    @Nullable
    public HostnameVerifier getRawHostnameVerifier() {
        return this.hostnameVerifier;
    }

    @Nullable
    public KeyManagerFactory getRawKeyManagerFactory() {
        return this.keyManagerFactory;
    }

    @Nullable
    public ImmutableList<String> getRawProtocols() {
        return this.protocols;
    }

    @Nullable
    public TrustManagerFactory getRawTrustManagerFactory() {
        return this.trustManagerFactory;
    }

    @Override // com.hivemq.client.mqtt.MqttClientSslConfig
    @NotNull
    public Optional<TrustManagerFactory> getTrustManagerFactory() {
        return Optional.ofNullable(this.trustManagerFactory);
    }

    public int hashCode() {
        return Objects.hashCode(this.hostnameVerifier) + r1.a(this.handshakeTimeoutMs, (Objects.hashCode(this.protocols) + ((Objects.hashCode(this.cipherSuites) + ((Objects.hashCode(this.trustManagerFactory) + (Objects.hashCode(this.keyManagerFactory) * 31)) * 31)) * 31)) * 31, 31);
    }

    @Override // com.hivemq.client.mqtt.MqttClientSslConfig
    public MqttClientSslConfigImplBuilder.Default extend() {
        return new MqttClientSslConfigImplBuilder.Default(this);
    }
}