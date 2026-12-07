package com.hivemq.client.mqtt.mqtt5.message.connect;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5ConnectRestrictionsBuilder extends Mqtt5ConnectRestrictionsBuilderBase<Mqtt5ConnectRestrictionsBuilder> {

    @DoNotImplement
    public interface Nested<P> extends Mqtt5ConnectRestrictionsBuilderBase<Nested<P>> {
        @NotNull
        P applyRestrictions();
    }

    @CheckReturnValue
    @NotNull
    /* JADX INFO: renamed from: build */
    Mqtt5ConnectRestrictions mo14build();
}