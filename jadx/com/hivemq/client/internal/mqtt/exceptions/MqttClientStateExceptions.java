package com.hivemq.client.internal.mqtt.exceptions;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.exceptions.MqttClientStateException;

/* JADX INFO: loaded from: classes5.dex */
public final class MqttClientStateExceptions {
    private MqttClientStateExceptions() {
    }

    @NotNull
    public static MqttClientStateException alreadyConnected() {
        return new MqttClientStateException("MQTT client is already connected or connecting.");
    }

    @NotNull
    public static MqttClientStateException notConnected() {
        return new MqttClientStateException("MQTT client is not connected.");
    }
}