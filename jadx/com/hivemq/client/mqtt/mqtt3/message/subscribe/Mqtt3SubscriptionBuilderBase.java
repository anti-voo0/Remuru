package com.hivemq.client.mqtt.mqtt3.message.subscribe;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilder;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscriptionBuilderBase.Complete;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3SubscriptionBuilderBase<C extends Complete<C>> {

    @DoNotImplement
    public interface Complete<C extends Complete<C>> extends Mqtt3SubscriptionBuilderBase<C> {
        @CheckReturnValue
        @NotNull
        C qos(@NotNull MqttQos mqttQos);
    }

    @CheckReturnValue
    MqttTopicFilterBuilder.Nested<? extends C> topicFilter();

    @CheckReturnValue
    @NotNull
    C topicFilter(@NotNull MqttTopicFilter mqttTopicFilter);

    @CheckReturnValue
    @NotNull
    C topicFilter(@NotNull String str);
}