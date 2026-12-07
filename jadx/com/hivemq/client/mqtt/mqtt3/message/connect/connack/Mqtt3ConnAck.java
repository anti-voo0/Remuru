package com.hivemq.client.mqtt.mqtt3.message.connect.connack;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3Message;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3MessageType;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3ConnAck extends Mqtt3Message {
    @NotNull
    Mqtt3ConnAckReturnCode getReturnCode();

    @Override // com.hivemq.client.mqtt.mqtt3.message.Mqtt3Message
    @NotNull
    default Mqtt3MessageType getType() {
        return Mqtt3MessageType.CONNACK;
    }

    boolean isSessionPresent();
}