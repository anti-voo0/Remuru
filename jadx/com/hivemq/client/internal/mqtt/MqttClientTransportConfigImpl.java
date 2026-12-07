package com.hivemq.client.internal.mqtt;

import androidx.compose.animation.core.r1;
import com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.InetSocketAddressUtil;
import com.hivemq.client.mqtt.MqttClient;
import com.hivemq.client.mqtt.MqttClientSslConfig;
import com.hivemq.client.mqtt.MqttClientTransportConfig;
import com.hivemq.client.mqtt.MqttProxyConfig;
import com.hivemq.client.mqtt.MqttWebSocketConfig;
import java.net.InetSocketAddress;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
public class MqttClientTransportConfigImpl implements MqttClientTransportConfig {

    @NotNull
    public static final MqttClientTransportConfigImpl DEFAULT = new MqttClientTransportConfigImpl(InetSocketAddressUtil.create("localhost", MqttClient.DEFAULT_SERVER_PORT), null, null, null, null, 10000, 60000);

    @Nullable
    private final InetSocketAddress localAddress;
    private final int mqttConnectTimeoutMs;

    @Nullable
    private final MqttProxyConfigImpl proxyConfig;

    @NotNull
    private final InetSocketAddress serverAddress;
    private final int socketConnectTimeoutMs;

    @Nullable
    private final MqttClientSslConfigImpl sslConfig;

    @Nullable
    private final MqttWebSocketConfigImpl webSocketConfig;

    MqttClientTransportConfigImpl(@NotNull InetSocketAddress inetSocketAddress, @Nullable InetSocketAddress inetSocketAddress2, @Nullable MqttClientSslConfigImpl mqttClientSslConfigImpl, @Nullable MqttWebSocketConfigImpl mqttWebSocketConfigImpl, @Nullable MqttProxyConfigImpl mqttProxyConfigImpl, int i10, int i11) {
        this.serverAddress = inetSocketAddress;
        this.localAddress = inetSocketAddress2;
        this.sslConfig = mqttClientSslConfigImpl;
        this.webSocketConfig = mqttWebSocketConfigImpl;
        this.proxyConfig = mqttProxyConfigImpl;
        this.socketConnectTimeoutMs = i10;
        this.mqttConnectTimeoutMs = i11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttClientTransportConfigImpl)) {
            return false;
        }
        MqttClientTransportConfigImpl mqttClientTransportConfigImpl = (MqttClientTransportConfigImpl) obj;
        return this.serverAddress.equals(mqttClientTransportConfigImpl.serverAddress) && Objects.equals(this.localAddress, mqttClientTransportConfigImpl.localAddress) && Objects.equals(this.sslConfig, mqttClientTransportConfigImpl.sslConfig) && Objects.equals(this.webSocketConfig, mqttClientTransportConfigImpl.webSocketConfig) && Objects.equals(this.proxyConfig, mqttClientTransportConfigImpl.proxyConfig) && this.socketConnectTimeoutMs == mqttClientTransportConfigImpl.socketConnectTimeoutMs && this.mqttConnectTimeoutMs == mqttClientTransportConfigImpl.mqttConnectTimeoutMs;
    }

    @Override // com.hivemq.client.mqtt.MqttClientTransportConfig
    @NotNull
    public Optional<InetSocketAddress> getLocalAddress() {
        return Optional.ofNullable(this.localAddress);
    }

    @Override // com.hivemq.client.mqtt.MqttClientTransportConfig
    public int getMqttConnectTimeoutMs() {
        return this.mqttConnectTimeoutMs;
    }

    @Override // com.hivemq.client.mqtt.MqttClientTransportConfig
    @NotNull
    public Optional<MqttProxyConfig> getProxyConfig() {
        return Optional.ofNullable(this.proxyConfig);
    }

    @Nullable
    public InetSocketAddress getRawLocalAddress() {
        return this.localAddress;
    }

    @Nullable
    public MqttProxyConfigImpl getRawProxyConfig() {
        return this.proxyConfig;
    }

    @Nullable
    public MqttClientSslConfigImpl getRawSslConfig() {
        return this.sslConfig;
    }

    @Nullable
    public MqttWebSocketConfigImpl getRawWebSocketConfig() {
        return this.webSocketConfig;
    }

    @NotNull
    public InetSocketAddress getRemoteAddress() {
        MqttProxyConfigImpl mqttProxyConfigImpl = this.proxyConfig;
        return mqttProxyConfigImpl == null ? this.serverAddress : mqttProxyConfigImpl.getAddress();
    }

    @Override // com.hivemq.client.mqtt.MqttClientTransportConfig
    @NotNull
    public InetSocketAddress getServerAddress() {
        return this.serverAddress;
    }

    @Override // com.hivemq.client.mqtt.MqttClientTransportConfig
    public int getSocketConnectTimeoutMs() {
        return this.socketConnectTimeoutMs;
    }

    @Override // com.hivemq.client.mqtt.MqttClientTransportConfig
    @NotNull
    public Optional<MqttClientSslConfig> getSslConfig() {
        return Optional.ofNullable(this.sslConfig);
    }

    @Override // com.hivemq.client.mqtt.MqttClientTransportConfig
    @NotNull
    public Optional<MqttWebSocketConfig> getWebSocketConfig() {
        return Optional.ofNullable(this.webSocketConfig);
    }

    public int hashCode() {
        return Integer.hashCode(this.mqttConnectTimeoutMs) + r1.a(this.socketConnectTimeoutMs, (Objects.hashCode(this.proxyConfig) + ((Objects.hashCode(this.webSocketConfig) + ((Objects.hashCode(this.sslConfig) + ((Objects.hashCode(this.localAddress) + (this.serverAddress.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    @Override // com.hivemq.client.mqtt.MqttClientTransportConfig
    public MqttClientTransportConfigImplBuilder.Default extend() {
        return new MqttClientTransportConfigImplBuilder.Default(this);
    }
}