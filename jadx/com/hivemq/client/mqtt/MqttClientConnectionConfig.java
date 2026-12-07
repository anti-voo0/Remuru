package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientConnectionConfig {
    int getKeepAlive();

    @NotNull
    MqttClientTransportConfig getTransportConfig();

    boolean hasSimpleAuth();

    boolean hasWillPublish();
}