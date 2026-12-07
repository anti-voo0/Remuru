package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.exceptions.MqttClientStateExceptions;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import io.reactivex.internal.subscriptions.g;
import io.reactivex.l;
import org.reactivestreams.v;

/* JADX INFO: loaded from: classes5.dex */
public class MqttAckFlowable extends l<Mqtt5PublishResult> {

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final l<MqttPublish> publishFlowable;

    public MqttAckFlowable(@NotNull MqttClientConfig mqttClientConfig, @NotNull l<MqttPublish> lVar) {
        this.clientConfig = mqttClientConfig;
        this.publishFlowable = lVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(@NotNull v<? super Mqtt5PublishResult> vVar) {
        if (!this.clientConfig.getState().isConnectedOrReconnect()) {
            g.b(MqttClientStateExceptions.notConnected(), vVar);
            return;
        }
        MqttOutgoingQosHandler mqttOutgoingQosHandlerOutgoingQosHandler = this.clientConfig.getClientComponent().outgoingQosHandler();
        MqttPublishFlowables publishFlowables = mqttOutgoingQosHandlerOutgoingQosHandler.getPublishFlowables();
        MqttAckFlowableFlow mqttAckFlowableFlow = new MqttAckFlowableFlow(vVar, this.clientConfig, mqttOutgoingQosHandlerOutgoingQosHandler);
        vVar.onSubscribe(mqttAckFlowableFlow);
        publishFlowables.add(new MqttPublishFlowableAckLink(this.publishFlowable, mqttAckFlowableFlow));
    }
}