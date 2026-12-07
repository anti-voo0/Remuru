package com.hivemq.client.mqtt.datatypes;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttSharedTopicFilterBuilder extends MqttTopicFilterBuilderBase.SharedBase<MqttSharedTopicFilterBuilder, Complete, End> {

    @DoNotImplement
    public interface Complete extends MqttSharedTopicFilterBuilder, End, MqttTopicFilterBuilderBase.SharedBase.Complete<MqttSharedTopicFilterBuilder, Complete, End> {
    }

    @DoNotImplement
    public interface End extends MqttTopicFilterBuilderBase.End {
        @CheckReturnValue
        @NotNull
        MqttSharedTopicFilter build();
    }

    @DoNotImplement
    public interface Nested<P> extends MqttTopicFilterBuilderBase.SharedBase<Nested<P>, Complete<P>, End<P>> {

        @DoNotImplement
        public interface Complete<P> extends Nested<P>, End<P>, MqttTopicFilterBuilderBase.SharedBase.Complete<Nested<P>, Complete<P>, End<P>> {
        }

        @DoNotImplement
        public interface End<P> extends MqttTopicFilterBuilderBase.End {
            @NotNull
            P applyTopicFilter();
        }
    }
}