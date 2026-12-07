package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientTransportConfigBuilder extends MqttClientTransportConfigBuilderBase<MqttClientTransportConfigBuilder> {

    @DoNotImplement
    public interface Nested<P> extends MqttClientTransportConfigBuilderBase<Nested<P>> {
        @NotNull
        P applyTransportConfig();
    }

    @CheckReturnValue
    @NotNull
    MqttClientTransportConfig build();
}