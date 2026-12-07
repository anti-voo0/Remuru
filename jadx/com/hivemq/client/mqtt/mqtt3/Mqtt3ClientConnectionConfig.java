package com.hivemq.client.mqtt.mqtt3;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.MqttClientConnectionConfig;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3ClientConnectionConfig extends MqttClientConnectionConfig {

    @DoNotImplement
    public interface RestrictionsForClient {
        int getSendMaximum();
    }

    @NotNull
    RestrictionsForClient getRestrictionsForClient();
}