package com.hivemq.client.mqtt.mqtt3.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.AsyncRuntimeException;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3Message;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Mqtt3MessageException extends AsyncRuntimeException {
    Mqtt3MessageException(@Nullable String str, @Nullable Throwable th) {
        super(str, th);
    }

    @NotNull
    public abstract Mqtt3Message getMqttMessage();

    Mqtt3MessageException(@NotNull Mqtt3MessageException mqtt3MessageException) {
        super((AsyncRuntimeException) mqtt3MessageException);
    }
}