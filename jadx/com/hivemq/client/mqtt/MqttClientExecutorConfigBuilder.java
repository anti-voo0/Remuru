package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientExecutorConfigBuilder extends MqttClientExecutorConfigBuilderBase<MqttClientExecutorConfigBuilder> {

    @DoNotImplement
    public interface Nested<P> extends MqttClientExecutorConfigBuilderBase<Nested<P>> {
        @NotNull
        P applyExecutorConfig();
    }

    @CheckReturnValue
    @NotNull
    MqttClientExecutorConfig build();
}