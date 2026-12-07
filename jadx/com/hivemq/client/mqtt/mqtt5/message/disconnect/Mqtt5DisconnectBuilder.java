package com.hivemq.client.mqtt.mqtt5.message.disconnect;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5DisconnectBuilder extends Mqtt5DisconnectBuilderBase<Mqtt5DisconnectBuilder> {

    @DoNotImplement
    public interface Nested<P> extends Mqtt5DisconnectBuilderBase<Nested<P>> {
        @NotNull
        P applyDisconnect();
    }

    @DoNotImplement
    public interface Send<P> extends Mqtt5DisconnectBuilderBase<Send<P>> {
        @NotNull
        P send();
    }

    @DoNotImplement
    public interface SendVoid extends Mqtt5DisconnectBuilderBase<SendVoid> {
        void send();
    }

    @CheckReturnValue
    @NotNull
    Mqtt5Disconnect build();
}