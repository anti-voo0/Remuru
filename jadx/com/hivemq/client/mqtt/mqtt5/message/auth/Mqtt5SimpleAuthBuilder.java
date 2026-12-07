package com.hivemq.client.mqtt.mqtt5.message.auth;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5SimpleAuthBuilder extends Mqtt5SimpleAuthBuilderBase<Complete> {

    @DoNotImplement
    public interface Complete extends Mqtt5SimpleAuthBuilder, Mqtt5SimpleAuthBuilderBase<Complete> {
        @CheckReturnValue
        @NotNull
        Mqtt5SimpleAuth build();
    }

    @DoNotImplement
    public interface Nested<P> extends Mqtt5SimpleAuthBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, Mqtt5SimpleAuthBuilderBase<Complete<P>> {
            @NotNull
            P applySimpleAuth();
        }
    }
}