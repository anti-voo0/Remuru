package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientSslConfigBuilder extends MqttClientSslConfigBuilderBase<MqttClientSslConfigBuilder> {

    @DoNotImplement
    public interface Nested<P> extends MqttClientSslConfigBuilderBase<Nested<P>> {
        @NotNull
        P applySslConfig();
    }

    @CheckReturnValue
    @NotNull
    MqttClientSslConfig build();
}