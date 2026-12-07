package com.hivemq.client.mqtt.mqtt3.message.connect;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3ConnectRestrictionsBuilder extends Mqtt3ConnectRestrictionsBuilderBase<Mqtt3ConnectRestrictionsBuilder> {

    @DoNotImplement
    public interface Nested<P> extends Mqtt3ConnectRestrictionsBuilderBase<Nested<P>> {
        @NotNull
        P applyRestrictions();
    }

    @CheckReturnValue
    @NotNull
    Mqtt3ConnectRestrictions build();
}