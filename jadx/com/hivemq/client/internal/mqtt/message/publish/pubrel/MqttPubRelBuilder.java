package com.hivemq.client.internal.mqtt.message.publish.pubrel;

import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImplBuilder;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.message.publish.pubrec.MqttPubRec;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelBuilder;
import com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelReasonCode;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public class MqttPubRelBuilder implements Mqtt5PubRelBuilder {
    private final int packetIdentifier;

    @Nullable
    private MqttUtf8StringImpl reasonString;

    @NotNull
    private Mqtt5PubRelReasonCode reasonCode = MqttPubRel.DEFAULT_REASON_CODE;

    @NotNull
    private MqttUserPropertiesImpl userProperties = MqttUserPropertiesImpl.NO_USER_PROPERTIES;

    public MqttPubRelBuilder(@NotNull MqttPubRec mqttPubRec) {
        this.packetIdentifier = mqttPubRec.getPacketIdentifier();
    }

    @NotNull
    public MqttPubRel build() {
        return new MqttPubRel(this.packetIdentifier, this.reasonCode, this.reasonString, this.userProperties);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelBuilder
    @NotNull
    public Mqtt5PubRelReasonCode getReasonCode() {
        return this.reasonCode;
    }

    @NotNull
    public MqttPubRelBuilder reasonCode(@NotNull Mqtt5PubRelReasonCode mqtt5PubRelReasonCode) {
        this.reasonCode = mqtt5PubRelReasonCode;
        return this;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelBuilder
    @NotNull
    public MqttPubRelBuilder reasonString(@Nullable String str) {
        this.reasonString = MqttChecks.reasonString(str);
        return this;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelBuilder
    @NotNull
    public MqttPubRelBuilder userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
        this.userProperties = MqttChecks.userProperties(mqtt5UserProperties);
        return this;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelBuilder
    @NotNull
    public MqttPubRelBuilder reasonString(@Nullable MqttUtf8String mqttUtf8String) {
        this.reasonString = MqttChecks.reasonString(mqttUtf8String);
        return this;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelBuilder
    public MqttUserPropertiesImplBuilder.Nested<MqttPubRelBuilder> userProperties() {
        return new MqttUserPropertiesImplBuilder.Nested<>(this.userProperties, new Function() { // from class: q7.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f118227a.userProperties((Mqtt5UserProperties) obj);
            }
        });
    }
}