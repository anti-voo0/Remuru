package com.hivemq.client.mqtt.mqtt5.message.publish.puback;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5Message;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5MessageType;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5PubAck extends Mqtt5Message {
    @NotNull
    Mqtt5PubAckReasonCode getReasonCode();

    @NotNull
    Optional<MqttUtf8String> getReasonString();

    @Override // com.hivemq.client.mqtt.mqtt5.message.Mqtt5Message
    @NotNull
    default Mqtt5MessageType getType() {
        return Mqtt5MessageType.PUBACK;
    }

    @NotNull
    Mqtt5UserProperties getUserProperties();
}