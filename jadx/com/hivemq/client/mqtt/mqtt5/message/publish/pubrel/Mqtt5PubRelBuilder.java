package com.hivemq.client.mqtt.mqtt5.message.publish.pubrel;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5PubRelBuilder {
    @NotNull
    Mqtt5PubRelReasonCode getReasonCode();

    @NotNull
    Mqtt5PubRelBuilder reasonString(@Nullable MqttUtf8String mqttUtf8String);

    @NotNull
    Mqtt5PubRelBuilder reasonString(@Nullable String str);

    @CheckReturnValue
    Mqtt5UserPropertiesBuilder.Nested<? extends Mqtt5PubRelBuilder> userProperties();

    @NotNull
    Mqtt5PubRelBuilder userProperties(@NotNull Mqtt5UserProperties mqtt5UserProperties);
}