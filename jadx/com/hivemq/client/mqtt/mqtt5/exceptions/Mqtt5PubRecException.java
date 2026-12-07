package com.hivemq.client.mqtt.mqtt5.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.publish.pubrec.Mqtt5PubRec;

/* JADX INFO: loaded from: classes5.dex */
public class Mqtt5PubRecException extends Mqtt5MessageException {

    @NotNull
    private final Mqtt5PubRec pubRec;

    public Mqtt5PubRecException(@NotNull Mqtt5PubRec mqtt5PubRec, @NotNull String str) {
        super(str);
        this.pubRec = mqtt5PubRec;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.util.AsyncRuntimeException
    @NotNull
    public Mqtt5PubRecException copy() {
        return new Mqtt5PubRecException(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5MessageException
    @NotNull
    public Mqtt5PubRec getMqttMessage() {
        return this.pubRec;
    }

    private Mqtt5PubRecException(@NotNull Mqtt5PubRecException mqtt5PubRecException) {
        super((Mqtt5MessageException) mqtt5PubRecException);
        this.pubRec = mqtt5PubRecException.pubRec;
    }
}