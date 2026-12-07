package com.hivemq.client.mqtt.lifecycle;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@FunctionalInterface
public interface MqttClientDisconnectedListener {
    void onDisconnected(@NotNull MqttClientDisconnectedContext mqttClientDisconnectedContext);
}