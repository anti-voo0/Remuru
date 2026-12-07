package com.hivemq.client.mqtt.mqtt5.message.disconnect;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5DisconnectBuilderBase<B extends Mqtt5DisconnectBuilderBase<B>> {
    @CheckReturnValue
    @NotNull
    B noSessionExpiry();

    @CheckReturnValue
    @NotNull
    B reasonCode(@NotNull Mqtt5DisconnectReasonCode mqtt5DisconnectReasonCode);

    @CheckReturnValue
    @NotNull
    B reasonString(@Nullable MqttUtf8String mqttUtf8String);

    @CheckReturnValue
    @NotNull
    B reasonString(@Nullable String str);

    @CheckReturnValue
    @NotNull
    B serverReference(@Nullable MqttUtf8String mqttUtf8String);

    @CheckReturnValue
    @NotNull
    B serverReference(@Nullable String str);

    @CheckReturnValue
    @NotNull
    B sessionExpiryInterval(long j10);

    @CheckReturnValue
    Mqtt5UserPropertiesBuilder.Nested<? extends B> userProperties();

    @CheckReturnValue
    @NotNull
    B userProperties(@NotNull Mqtt5UserProperties mqtt5UserProperties);
}