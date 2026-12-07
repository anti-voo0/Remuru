package com.hivemq.client.mqtt.mqtt3.message.connect;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3ConnectBuilder extends Mqtt3ConnectBuilderBase<Mqtt3ConnectBuilder> {

    @DoNotImplement
    public interface Nested<P> extends Mqtt3ConnectBuilderBase<Nested<P>> {
        @NotNull
        P applyConnect();
    }

    @DoNotImplement
    public interface Send<P> extends Mqtt3ConnectBuilderBase<Send<P>> {
        @NotNull
        P send();
    }

    @CheckReturnValue
    @NotNull
    Mqtt3Connect build();
}