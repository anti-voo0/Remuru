package com.hivemq.client.mqtt.lifecycle;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.lifecycle.MqttClientAutoReconnectImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientAutoReconnect extends MqttClientDisconnectedListener {
    public static final long DEFAULT_MAX_DELAY_S = 120;
    public static final long DEFAULT_START_DELAY_S = 1;

    @NotNull
    static MqttClientAutoReconnectBuilder builder() {
        return new MqttClientAutoReconnectImplBuilder.Default();
    }

    @NotNull
    MqttClientAutoReconnectBuilder extend();

    long getInitialDelay(@NotNull TimeUnit timeUnit);

    long getMaxDelay(@NotNull TimeUnit timeUnit);
}