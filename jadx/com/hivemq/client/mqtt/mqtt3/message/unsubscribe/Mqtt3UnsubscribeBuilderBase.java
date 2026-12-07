package com.hivemq.client.mqtt.mqtt3.message.unsubscribe;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilder;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscribe;
import com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3UnsubscribeBuilderBase;
import java.util.Collection;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3UnsubscribeBuilderBase<C extends Mqtt3UnsubscribeBuilderBase<C>> {

    @DoNotImplement
    public interface Start<C extends Mqtt3UnsubscribeBuilderBase<C>> extends Mqtt3UnsubscribeBuilderBase<C> {
        @CheckReturnValue
        MqttTopicFilterBuilder.Nested<? extends C> topicFilter();

        @CheckReturnValue
        @NotNull
        C topicFilter(@NotNull MqttTopicFilter mqttTopicFilter);

        @CheckReturnValue
        @NotNull
        C topicFilter(@NotNull String str);
    }

    @CheckReturnValue
    MqttTopicFilterBuilder.Nested<? extends C> addTopicFilter();

    @CheckReturnValue
    @NotNull
    C addTopicFilter(@NotNull MqttTopicFilter mqttTopicFilter);

    @CheckReturnValue
    @NotNull
    C addTopicFilter(@NotNull String str);

    @CheckReturnValue
    @NotNull
    C addTopicFilters(@NotNull Collection<? extends MqttTopicFilter> collection);

    @CheckReturnValue
    @NotNull
    C addTopicFilters(@NotNull Stream<? extends MqttTopicFilter> stream);

    @CheckReturnValue
    @NotNull
    C addTopicFilters(@NotNull MqttTopicFilter... mqttTopicFilterArr);

    @CheckReturnValue
    @NotNull
    C reverse(@NotNull Mqtt3Subscribe mqtt3Subscribe);
}