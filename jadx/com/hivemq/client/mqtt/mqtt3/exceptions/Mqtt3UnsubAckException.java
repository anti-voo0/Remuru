package com.hivemq.client.mqtt.mqtt3.exceptions;

import com.hivemq.client.internal.mqtt.message.unsubscribe.unsuback.mqtt3.Mqtt3UnsubAckView;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt3.message.unsubscribe.unsuback.Mqtt3UnsubAck;

/* JADX INFO: loaded from: classes5.dex */
public class Mqtt3UnsubAckException extends Mqtt3MessageException {
    public Mqtt3UnsubAckException(@Nullable String str, @Nullable Throwable th) {
        super(str, th);
    }

    private Mqtt3UnsubAckException(@NotNull Mqtt3UnsubAckException mqtt3UnsubAckException) {
        super(mqtt3UnsubAckException);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.util.AsyncRuntimeException
    @NotNull
    public Mqtt3UnsubAckException copy() {
        return new Mqtt3UnsubAckException(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.exceptions.Mqtt3MessageException
    @NotNull
    public Mqtt3UnsubAck getMqttMessage() {
        return Mqtt3UnsubAckView.INSTANCE;
    }
}