package com.hivemq.client.mqtt.mqtt5.message.connect;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5ConnectBuilder extends Mqtt5ConnectBuilderBase<Mqtt5ConnectBuilder> {

    @DoNotImplement
    public interface Nested<P> extends Mqtt5ConnectBuilderBase<Nested<P>> {
        @NotNull
        P applyConnect();
    }

    @DoNotImplement
    public interface Send<P> extends Mqtt5ConnectBuilderBase<Send<P>> {
        @NotNull
        P send();
    }

    @CheckReturnValue
    @NotNull
    Mqtt5Connect build();
}