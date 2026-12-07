package com.hivemq.client.mqtt.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.AsyncRuntimeException;

/* JADX INFO: loaded from: classes5.dex */
public class MqttClientStateException extends AsyncRuntimeException {
    public MqttClientStateException(@NotNull String str) {
        super(str);
    }

    private MqttClientStateException(@NotNull MqttClientStateException mqttClientStateException) {
        super((AsyncRuntimeException) mqttClientStateException);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.util.AsyncRuntimeException
    @NotNull
    public MqttClientStateException copy() {
        return new MqttClientStateException(this);
    }
}