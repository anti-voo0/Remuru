package com.hivemq.client.mqtt.mqtt5.advanced.interceptor;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5ClientInterceptorsBuilder extends Mqtt5ClientInterceptorsBuilderBase<Mqtt5ClientInterceptorsBuilder> {

    @DoNotImplement
    public interface Nested<P> extends Mqtt5ClientInterceptorsBuilderBase<Nested<P>> {
        @NotNull
        P applyInterceptors();
    }

    @CheckReturnValue
    @NotNull
    Mqtt5ClientInterceptors build();
}