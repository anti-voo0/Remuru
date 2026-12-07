package com.hivemq.client.internal.mqtt.message.publish.pubrel.mqtt3;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.message.publish.pubrel.MqttPubRel;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3MessageType;
import com.hivemq.client.mqtt.mqtt3.message.publish.pubrel.Mqtt3PubRel;
import com.hivemq.client.mqtt.mqtt5.message.publish.pubrel.Mqtt5PubRelReasonCode;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class Mqtt3PubRelView implements Mqtt3PubRel {

    @NotNull
    public static final Mqtt3PubRelView INSTANCE = new Mqtt3PubRelView();

    private Mqtt3PubRelView() {
    }

    @NotNull
    public static MqttPubRel delegate(int i10) {
        return new MqttPubRel(i10, Mqtt5PubRelReasonCode.SUCCESS, null, MqttUserPropertiesImpl.NO_USER_PROPERTIES);
    }

    public boolean equals(@Nullable Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return Mqtt3MessageType.PUBREL.ordinal();
    }

    @NotNull
    public String toString() {
        return "MqttPubRel{}";
    }
}