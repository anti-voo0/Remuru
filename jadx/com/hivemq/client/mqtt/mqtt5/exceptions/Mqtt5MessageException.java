package com.hivemq.client.mqtt.mqtt5.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.AsyncRuntimeException;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5Message;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Mqtt5MessageException extends AsyncRuntimeException {
    Mqtt5MessageException(@NotNull String str) {
        super(str);
    }

    @NotNull
    public abstract Mqtt5Message getMqttMessage();

    Mqtt5MessageException(@NotNull Throwable th) {
        super(th.getMessage(), th);
    }

    Mqtt5MessageException(@NotNull Mqtt5MessageException mqtt5MessageException) {
        super((AsyncRuntimeException) mqtt5MessageException);
    }
}