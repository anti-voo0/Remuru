package com.hivemq.client.mqtt.mqtt5.datatypes;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5UserPropertiesBuilder extends Mqtt5UserPropertiesBuilderBase<Mqtt5UserPropertiesBuilder> {

    @DoNotImplement
    public interface Nested<P> extends Mqtt5UserPropertiesBuilderBase<Nested<P>> {
        @NotNull
        P applyUserProperties();
    }

    @CheckReturnValue
    @NotNull
    Mqtt5UserProperties build();
}