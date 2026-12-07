package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttWebSocketConfigBuilder extends MqttWebSocketConfigBuilderBase<MqttWebSocketConfigBuilder> {

    @DoNotImplement
    public interface Nested<P> extends MqttWebSocketConfigBuilderBase<Nested<P>> {
        @NotNull
        P applyWebSocketConfig();
    }

    @CheckReturnValue
    @NotNull
    MqttWebSocketConfig build();
}