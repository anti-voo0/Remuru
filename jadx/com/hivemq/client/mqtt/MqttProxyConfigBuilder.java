package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttProxyConfigBuilder extends MqttProxyConfigBuilderBase<MqttProxyConfigBuilder> {

    @DoNotImplement
    public interface Nested<P> extends MqttProxyConfigBuilderBase<Nested<P>> {
        @NotNull
        P applyProxyConfig();
    }

    @CheckReturnValue
    @NotNull
    MqttProxyConfig build();
}