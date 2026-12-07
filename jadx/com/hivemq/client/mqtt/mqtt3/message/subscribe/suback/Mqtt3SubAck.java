package com.hivemq.client.mqtt.mqtt3.message.subscribe.suback;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3Message;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3MessageType;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3SubAck extends Mqtt3Message {
    @NotNull
    List<Mqtt3SubAckReturnCode> getReturnCodes();

    @Override // com.hivemq.client.mqtt.mqtt3.message.Mqtt3Message
    @NotNull
    default Mqtt3MessageType getType() {
        return Mqtt3MessageType.SUBACK;
    }
}