package com.hivemq.client.mqtt.datatypes;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase.End;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilderBase.SharedBase;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttTopicFilterBuilderBase<C extends MqttTopicFilterBuilderBase<C, E, S, SC, SE>, E extends End, S extends SharedBase<S, SC, SE>, SC extends S, SE extends End> {

    @DoNotImplement
    public interface Complete<C extends MqttTopicFilterBuilderBase<C, E, S, SC, SE>, E extends End, S extends SharedBase<S, SC, SE>, SC extends S, SE extends End> extends MqttTopicFilterBuilderBase<C, E, S, SC, SE> {
        /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/String;)TSC; */
        @Override // 
        @CheckReturnValue
        @NotNull
        SharedBase share(@NotNull String str);
    }

    @DoNotImplement
    public interface End {
    }

    @DoNotImplement
    public interface SharedBase<S extends SharedBase<S, SC, SE>, SC extends S, SE extends End> extends MqttTopicFilterBuilderBase<SC, SE, S, SC, SE> {

        @DoNotImplement
        public interface Complete<S extends SharedBase<S, SC, SE>, SC extends S, SE extends End> extends Complete<SC, SE, S, SC, SE> {
        }
    }

    @CheckReturnValue
    @NotNull
    C addLevel(@NotNull String str);

    @CheckReturnValue
    @NotNull
    E multiLevelWildcard();

    @CheckReturnValue
    @NotNull
    S share(@NotNull String str);

    @CheckReturnValue
    @NotNull
    C singleLevelWildcard();
}