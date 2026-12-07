package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.MqttClientBuilderBase;
import com.hivemq.client.mqtt.MqttClientExecutorConfigBuilder;
import com.hivemq.client.mqtt.MqttClientSslConfigBuilder;
import com.hivemq.client.mqtt.MqttClientTransportConfigBuilder;
import com.hivemq.client.mqtt.MqttWebSocketConfigBuilder;
import com.hivemq.client.mqtt.datatypes.MqttClientIdentifier;
import com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnect;
import com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnectBuilder;
import com.hivemq.client.mqtt.lifecycle.MqttClientConnectedListener;
import com.hivemq.client.mqtt.lifecycle.MqttClientDisconnectedListener;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientBuilderBase<B extends MqttClientBuilderBase<B>> {
    @CheckReturnValue
    @NotNull
    B addConnectedListener(@NotNull MqttClientConnectedListener mqttClientConnectedListener);

    @CheckReturnValue
    @NotNull
    B addDisconnectedListener(@NotNull MqttClientDisconnectedListener mqttClientDisconnectedListener);

    @CheckReturnValue
    @NotNull
    B automaticReconnect(@Nullable MqttClientAutoReconnect mqttClientAutoReconnect);

    @CheckReturnValue
    MqttClientAutoReconnectBuilder.Nested<? extends B> automaticReconnect();

    @CheckReturnValue
    @NotNull
    B automaticReconnectWithDefaultConfig();

    @CheckReturnValue
    @NotNull
    B executorConfig(@NotNull MqttClientExecutorConfig mqttClientExecutorConfig);

    @CheckReturnValue
    MqttClientExecutorConfigBuilder.Nested<? extends B> executorConfig();

    @CheckReturnValue
    @NotNull
    B identifier(@NotNull MqttClientIdentifier mqttClientIdentifier);

    @CheckReturnValue
    @NotNull
    B identifier(@NotNull String str);

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: serverAddress */
    B mo6serverAddress(@NotNull InetSocketAddress inetSocketAddress);

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: serverHost */
    B mo7serverHost(@NotNull String str);

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: serverHost */
    B mo8serverHost(@NotNull InetAddress inetAddress);

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: serverPort */
    B mo9serverPort(int i10);

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: sslConfig */
    B mo10sslConfig(@Nullable MqttClientSslConfig mqttClientSslConfig);

    @CheckReturnValue
    MqttClientSslConfigBuilder.Nested<? extends B> sslConfig();

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: sslWithDefaultConfig */
    B mo11sslWithDefaultConfig();

    @CheckReturnValue
    @NotNull
    B transportConfig(@NotNull MqttClientTransportConfig mqttClientTransportConfig);

    @CheckReturnValue
    MqttClientTransportConfigBuilder.Nested<? extends B> transportConfig();

    @NotNull
    @Deprecated
    default B useSsl(@Nullable MqttClientSslConfig mqttClientSslConfig) {
        return (B) mo10sslConfig(mqttClientSslConfig);
    }

    @NotNull
    @Deprecated
    default B useSslWithDefaultConfig() {
        return (B) mo11sslWithDefaultConfig();
    }

    @NotNull
    @Deprecated
    default B useWebSocket(@Nullable MqttWebSocketConfig mqttWebSocketConfig) {
        return (B) mo12webSocketConfig(mqttWebSocketConfig);
    }

    @NotNull
    @Deprecated
    default B useWebSocketWithDefaultConfig() {
        return (B) mo13webSocketWithDefaultConfig();
    }

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: webSocketConfig */
    B mo12webSocketConfig(@Nullable MqttWebSocketConfig mqttWebSocketConfig);

    @CheckReturnValue
    MqttWebSocketConfigBuilder.Nested<? extends B> webSocketConfig();

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: webSocketWithDefaultConfig */
    B mo13webSocketWithDefaultConfig();

    @Deprecated
    default MqttClientSslConfigBuilder.Nested<? extends B> useSsl() {
        return sslConfig();
    }

    @Deprecated
    default MqttWebSocketConfigBuilder.Nested<? extends B> useWebSocket() {
        return webSocketConfig();
    }
}