package com.hivemq.client.mqtt.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.AsyncRuntimeException;

/* JADX INFO: loaded from: classes5.dex */
public class MqttDecodeException extends AsyncRuntimeException {
    public MqttDecodeException(@NotNull String str) {
        super(str);
    }

    private MqttDecodeException(@NotNull MqttDecodeException mqttDecodeException) {
        super((AsyncRuntimeException) mqttDecodeException);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.util.AsyncRuntimeException
    @NotNull
    public MqttDecodeException copy() {
        return new MqttDecodeException(this);
    }
}