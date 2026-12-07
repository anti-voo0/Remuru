package com.hivemq.client.mqtt.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.AsyncRuntimeException;

/* JADX INFO: loaded from: classes5.dex */
public class MqttSessionExpiredException extends AsyncRuntimeException {
    public MqttSessionExpiredException(@NotNull String str, @NotNull Throwable th) {
        super(str, th);
    }

    private MqttSessionExpiredException(@NotNull MqttSessionExpiredException mqttSessionExpiredException) {
        super((AsyncRuntimeException) mqttSessionExpiredException);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.util.AsyncRuntimeException
    @NotNull
    public MqttSessionExpiredException copy() {
        return new MqttSessionExpiredException(this);
    }
}