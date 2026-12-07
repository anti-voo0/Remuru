package com.hivemq.client.mqtt.datatypes;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttTopicBuilder extends MqttTopicBuilderBase<Complete> {

    @DoNotImplement
    public interface Complete extends MqttTopicBuilder, MqttTopicBuilderBase<Complete> {
        @CheckReturnValue
        @NotNull
        MqttTopic build();
    }

    @DoNotImplement
    public interface Nested<P> extends MqttTopicBuilderBase<Complete<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, MqttTopicBuilderBase<Complete<P>> {
            @NotNull
            P applyTopic();
        }
    }

    @CheckReturnValue
    @NotNull
    MqttTopicFilterBuilder filter();

    @CheckReturnValue
    @NotNull
    MqttSharedTopicFilterBuilder share(@NotNull String str);
}