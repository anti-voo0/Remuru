package com.hivemq.client.mqtt.datatypes;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttSharedTopicFilterBuilder;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttTopicFilterBuilder extends MqttTopicFilterBuilderBase<Complete, End, MqttSharedTopicFilterBuilder, MqttSharedTopicFilterBuilder.Complete, MqttSharedTopicFilterBuilder.End> {

    @DoNotImplement
    public interface Complete extends MqttTopicFilterBuilder, End, MqttTopicFilterBuilderBase.Complete<Complete, End, MqttSharedTopicFilterBuilder, MqttSharedTopicFilterBuilder.Complete, MqttSharedTopicFilterBuilder.End> {
    }

    @DoNotImplement
    public interface End extends MqttTopicFilterBuilderBase.End {
        @CheckReturnValue
        @NotNull
        MqttTopicFilter build();
    }

    @DoNotImplement
    public interface Nested<P> extends MqttTopicFilterBuilderBase<Complete<P>, End<P>, MqttSharedTopicFilterBuilder.Nested<P>, MqttSharedTopicFilterBuilder.Nested.Complete<P>, MqttSharedTopicFilterBuilder.Nested.End<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, End<P>, MqttTopicFilterBuilderBase.Complete<Complete<P>, End<P>, MqttSharedTopicFilterBuilder.Nested<P>, MqttSharedTopicFilterBuilder.Nested.Complete<P>, MqttSharedTopicFilterBuilder.Nested.End<P>> {
        }

        @DoNotImplement
        public interface End<P> extends MqttTopicFilterBuilderBase.End {
            @NotNull
            P applyTopicFilter();
        }
    }
}