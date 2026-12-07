package com.hivemq.client.mqtt.mqtt5.message.publish.pubrec;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5PubRecBuilder {
    @NotNull
    Mqtt5PubRecBuilder reasonCode(@NotNull Mqtt5PubRecReasonCode mqtt5PubRecReasonCode);

    @NotNull
    Mqtt5PubRecBuilder reasonString(@Nullable MqttUtf8String mqttUtf8String);

    @NotNull
    Mqtt5PubRecBuilder reasonString(@Nullable String str);

    @CheckReturnValue
    Mqtt5UserPropertiesBuilder.Nested<? extends Mqtt5PubRecBuilder> userProperties();

    @NotNull
    Mqtt5PubRecBuilder userProperties(@NotNull Mqtt5UserProperties mqtt5UserProperties);
}