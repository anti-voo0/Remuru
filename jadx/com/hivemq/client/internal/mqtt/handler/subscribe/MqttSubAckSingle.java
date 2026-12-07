package com.hivemq.client.internal.mqtt.handler.subscribe;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribe;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAck;
import io.reactivex.k0;
import io.reactivex.n0;

/* JADX INFO: loaded from: classes5.dex */
public class MqttSubAckSingle extends k0<Mqtt5SubAck> {

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttSubscribe subscribe;

    public MqttSubAckSingle(@NotNull MqttSubscribe mqttSubscribe, @NotNull MqttClientConfig mqttClientConfig) {
        this.subscribe = mqttSubscribe;
        this.clientConfig = mqttClientConfig;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(@NotNull n0<? super Mqtt5SubAck> n0Var) {
        MqttSubscriptionHandler mqttSubscriptionHandlerSubscriptionHandler = this.clientConfig.getClientComponent().subscriptionHandler();
        MqttSubOrUnsubAckFlow mqttSubOrUnsubAckFlow = new MqttSubOrUnsubAckFlow(n0Var, this.clientConfig);
        n0Var.onSubscribe(mqttSubOrUnsubAckFlow);
        mqttSubscriptionHandlerSubscriptionHandler.subscribe(this.subscribe, mqttSubOrUnsubAckFlow);
    }
}