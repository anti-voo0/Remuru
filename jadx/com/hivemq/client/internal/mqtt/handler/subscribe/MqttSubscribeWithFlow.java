package com.hivemq.client.internal.mqtt.handler.subscribe;

import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribe;
import com.hivemq.client.internal.mqtt.message.subscribe.suback.MqttSubAck;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
class MqttSubscribeWithFlow extends MqttSubOrUnsubWithFlow {

    @Nullable
    private final MqttSubscriptionFlow<MqttSubAck> flow;

    @NotNull
    final MqttSubscribe subscribe;
    final int subscriptionIdentifier;

    MqttSubscribeWithFlow(@NotNull MqttSubscribe mqttSubscribe, int i10, @Nullable MqttSubscriptionFlow<MqttSubAck> mqttSubscriptionFlow) {
        this.subscribe = mqttSubscribe;
        this.subscriptionIdentifier = i10;
        this.flow = mqttSubscriptionFlow;
    }

    @Override // com.hivemq.client.internal.mqtt.handler.subscribe.MqttSubOrUnsubWithFlow
    @Nullable
    MqttSubscriptionFlow<MqttSubAck> getFlow() {
        return this.flow;
    }
}