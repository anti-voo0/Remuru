package com.hivemq.client.mqtt.lifecycle;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.MqttClientConfig;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientDisconnectedContext {
    @NotNull
    Throwable getCause();

    @NotNull
    MqttClientConfig getClientConfig();

    @NotNull
    MqttClientReconnector getReconnector();

    @NotNull
    MqttDisconnectSource getSource();
}