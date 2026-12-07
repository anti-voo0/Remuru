package com.hivemq.client.mqtt.mqtt5.lifecycle;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.MqttClientTransportConfig;
import com.hivemq.client.mqtt.MqttClientTransportConfigBuilder;
import com.hivemq.client.mqtt.lifecycle.MqttClientReconnector;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5Connect;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectBuilder;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5ClientReconnector extends MqttClientReconnector {
    @NotNull
    Mqtt5ClientReconnector connect(@NotNull Mqtt5Connect mqtt5Connect);

    @CheckReturnValue
    Mqtt5ConnectBuilder.Nested<? extends Mqtt5ClientReconnector> connectWith();

    @Override // com.hivemq.client.mqtt.lifecycle.MqttClientReconnector
    @NotNull
    Mqtt5ClientReconnector delay(long j10, @NotNull TimeUnit timeUnit);

    @NotNull
    Mqtt5Connect getConnect();

    @Override // com.hivemq.client.mqtt.lifecycle.MqttClientReconnector
    @NotNull
    Mqtt5ClientReconnector reconnect(boolean z10);

    @Override // com.hivemq.client.mqtt.lifecycle.MqttClientReconnector
    @NotNull
    <T> Mqtt5ClientReconnector reconnectWhen(@NotNull CompletableFuture<T> completableFuture, @Nullable BiConsumer<? super T, ? super Throwable> biConsumer);

    @Override // com.hivemq.client.mqtt.lifecycle.MqttClientReconnector
    @NotNull
    Mqtt5ClientReconnector republishIfSessionExpired(boolean z10);

    @Override // com.hivemq.client.mqtt.lifecycle.MqttClientReconnector
    @NotNull
    Mqtt5ClientReconnector resubscribeIfSessionExpired(boolean z10);

    @Override // com.hivemq.client.mqtt.lifecycle.MqttClientReconnector
    @CheckReturnValue
    MqttClientTransportConfigBuilder.Nested<? extends Mqtt5ClientReconnector> transportConfig();

    @Override // com.hivemq.client.mqtt.lifecycle.MqttClientReconnector
    @NotNull
    Mqtt5ClientReconnector transportConfig(@NotNull MqttClientTransportConfig mqttClientTransportConfig);
}