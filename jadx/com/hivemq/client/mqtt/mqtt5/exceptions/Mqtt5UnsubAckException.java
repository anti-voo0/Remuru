package com.hivemq.client.mqtt.mqtt5.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAck;

/* JADX INFO: loaded from: classes5.dex */
public class Mqtt5UnsubAckException extends Mqtt5MessageException {

    @NotNull
    private final Mqtt5UnsubAck unsubAck;

    public Mqtt5UnsubAckException(@NotNull Mqtt5UnsubAck mqtt5UnsubAck, @NotNull String str) {
        super(str);
        this.unsubAck = mqtt5UnsubAck;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.util.AsyncRuntimeException
    @NotNull
    public Mqtt5UnsubAckException copy() {
        return new Mqtt5UnsubAckException(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5MessageException
    @NotNull
    public Mqtt5UnsubAck getMqttMessage() {
        return this.unsubAck;
    }

    private Mqtt5UnsubAckException(@NotNull Mqtt5UnsubAckException mqtt5UnsubAckException) {
        super((Mqtt5MessageException) mqtt5UnsubAckException);
        this.unsubAck = mqtt5UnsubAckException.unsubAck;
    }
}