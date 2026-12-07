package com.hivemq.client.mqtt.lifecycle;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientAutoReconnectBuilder extends MqttClientAutoReconnectBuilderBase<MqttClientAutoReconnectBuilder> {

    @DoNotImplement
    public interface Nested<P> extends MqttClientAutoReconnectBuilderBase<Nested<P>> {
        @NotNull
        P applyAutomaticReconnect();
    }

    @CheckReturnValue
    @NotNull
    MqttClientAutoReconnect build();
}