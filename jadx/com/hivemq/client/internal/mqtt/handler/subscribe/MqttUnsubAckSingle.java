package com.hivemq.client.internal.mqtt.handler.subscribe;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribe;
import com.hivemq.client.internal.mqtt.message.unsubscribe.unsuback.MqttUnsubAck;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAck;
import io.reactivex.k0;
import io.reactivex.n0;

/* JADX INFO: loaded from: classes5.dex */
public class MqttUnsubAckSingle extends k0<Mqtt5UnsubAck> {

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttUnsubscribe unsubscribe;

    public MqttUnsubAckSingle(@NotNull MqttUnsubscribe mqttUnsubscribe, @NotNull MqttClientConfig mqttClientConfig) {
        this.unsubscribe = mqttUnsubscribe;
        this.clientConfig = mqttClientConfig;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(@NotNull n0<? super Mqtt5UnsubAck> n0Var) {
        MqttSubscriptionHandler mqttSubscriptionHandlerSubscriptionHandler = this.clientConfig.getClientComponent().subscriptionHandler();
        MqttSubOrUnsubAckFlow<MqttUnsubAck> mqttSubOrUnsubAckFlow = new MqttSubOrUnsubAckFlow<>(n0Var, this.clientConfig);
        n0Var.onSubscribe(mqttSubOrUnsubAckFlow);
        mqttSubscriptionHandlerSubscriptionHandler.unsubscribe(this.unsubscribe, mqttSubOrUnsubAckFlow);
    }
}