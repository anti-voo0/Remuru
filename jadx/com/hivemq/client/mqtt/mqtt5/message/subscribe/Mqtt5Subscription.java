package com.hivemq.client.mqtt.mqtt5.message.subscribe;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscriptionBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5Subscription {
    public static final boolean DEFAULT_NO_LOCAL = false;
    public static final boolean DEFAULT_RETAIN_AS_PUBLISHED = false;

    @NotNull
    public static final MqttQos DEFAULT_QOS = MqttQos.EXACTLY_ONCE;

    @NotNull
    public static final Mqtt5RetainHandling DEFAULT_RETAIN_HANDLING = Mqtt5RetainHandling.SEND;

    @NotNull
    static Mqtt5SubscriptionBuilder builder() {
        return new MqttSubscriptionBuilder.Default();
    }

    @NotNull
    Mqtt5SubscriptionBuilder extend();

    @NotNull
    MqttQos getQos();

    @NotNull
    Mqtt5RetainHandling getRetainHandling();

    @NotNull
    MqttTopicFilter getTopicFilter();

    boolean isNoLocal();

    boolean isRetainAsPublished();
}