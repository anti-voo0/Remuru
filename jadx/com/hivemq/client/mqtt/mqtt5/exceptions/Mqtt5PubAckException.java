package com.hivemq.client.mqtt.mqtt5.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.publish.puback.Mqtt5PubAck;

/* JADX INFO: loaded from: classes5.dex */
public class Mqtt5PubAckException extends Mqtt5MessageException {

    @NotNull
    private final Mqtt5PubAck pubAck;

    public Mqtt5PubAckException(@NotNull Mqtt5PubAck mqtt5PubAck, @NotNull String str) {
        super(str);
        this.pubAck = mqtt5PubAck;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.util.AsyncRuntimeException
    @NotNull
    public Mqtt5PubAckException copy() {
        return new Mqtt5PubAckException(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5MessageException
    @NotNull
    public Mqtt5PubAck getMqttMessage() {
        return this.pubAck;
    }

    private Mqtt5PubAckException(@NotNull Mqtt5PubAckException mqtt5PubAckException) {
        super((Mqtt5MessageException) mqtt5PubAckException);
        this.pubAck = mqtt5PubAckException.pubAck;
    }
}