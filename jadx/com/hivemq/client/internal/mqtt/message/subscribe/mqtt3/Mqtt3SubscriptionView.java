package com.hivemq.client.internal.mqtt.message.subscribe.mqtt3;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImpl;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscription;
import com.hivemq.client.internal.mqtt.message.subscribe.mqtt3.Mqtt3SubscriptionViewBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscription;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5RetainHandling;

/* JADX INFO: loaded from: classes5.dex */
public class Mqtt3SubscriptionView implements Mqtt3Subscription {

    @NotNull
    private final MqttSubscription delegate;

    private Mqtt3SubscriptionView(@NotNull MqttSubscription mqttSubscription) {
        this.delegate = mqttSubscription;
    }

    @NotNull
    private static MqttSubscription delegate(@NotNull MqttTopicFilterImpl mqttTopicFilterImpl, @NotNull MqttQos mqttQos) {
        return new MqttSubscription(mqttTopicFilterImpl, mqttQos, false, Mqtt5RetainHandling.SEND, false);
    }

    @NotNull
    static Mqtt3SubscriptionView of(@NotNull MqttTopicFilterImpl mqttTopicFilterImpl, @NotNull MqttQos mqttQos) {
        return new Mqtt3SubscriptionView(delegate(mqttTopicFilterImpl, mqttQos));
    }

    @NotNull
    private String toAttributeString() {
        return "topicFilter=" + getTopicFilter() + ", qos=" + getQos();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Mqtt3SubscriptionView) {
            return this.delegate.equals(((Mqtt3SubscriptionView) obj).delegate);
        }
        return false;
    }

    @NotNull
    public MqttSubscription getDelegate() {
        return this.delegate;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscription
    @NotNull
    public MqttQos getQos() {
        return this.delegate.getQos();
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscription
    @NotNull
    public MqttTopicFilter getTopicFilter() {
        return this.delegate.getTopicFilter();
    }

    public int hashCode() {
        return this.delegate.hashCode();
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttSubscription{"), toAttributeString(), '}');
    }

    @NotNull
    static Mqtt3SubscriptionView of(@NotNull MqttSubscription mqttSubscription) {
        return new Mqtt3SubscriptionView(mqttSubscription);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscription
    public Mqtt3SubscriptionViewBuilder.Default extend() {
        return new Mqtt3SubscriptionViewBuilder.Default(this);
    }
}