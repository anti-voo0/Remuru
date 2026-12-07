package com.hivemq.client.internal.mqtt.message.publish.puback.mqtt3;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.message.publish.puback.MqttPubAck;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3MessageType;
import com.hivemq.client.mqtt.mqtt3.message.publish.puback.Mqtt3PubAck;
import com.hivemq.client.mqtt.mqtt5.message.publish.puback.Mqtt5PubAckReasonCode;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class Mqtt3PubAckView implements Mqtt3PubAck {

    @NotNull
    public static final Mqtt3PubAckView INSTANCE = new Mqtt3PubAckView();

    private Mqtt3PubAckView() {
    }

    @NotNull
    public static MqttPubAck delegate(int i10) {
        return new MqttPubAck(i10, Mqtt5PubAckReasonCode.SUCCESS, null, MqttUserPropertiesImpl.NO_USER_PROPERTIES);
    }

    public boolean equals(@Nullable Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return Mqtt3MessageType.PUBACK.ordinal();
    }

    @NotNull
    public String toString() {
        return "MqttPubAck{}";
    }
}