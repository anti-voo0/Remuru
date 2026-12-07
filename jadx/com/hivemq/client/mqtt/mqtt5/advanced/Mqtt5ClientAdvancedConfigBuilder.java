package com.hivemq.client.mqtt.mqtt5.advanced;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5ClientAdvancedConfigBuilder extends Mqtt5ClientAdvancedConfigBuilderBase<Mqtt5ClientAdvancedConfigBuilder> {

    @DoNotImplement
    public interface Nested<P> extends Mqtt5ClientAdvancedConfigBuilderBase<Nested<P>> {
        @NotNull
        P applyAdvancedConfig();
    }

    @CheckReturnValue
    @NotNull
    Mqtt5ClientAdvancedConfig build();
}