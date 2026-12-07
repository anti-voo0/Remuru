package com.hivemq.client.internal.mqtt.handler.publish.incoming;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.handler.subscribe.MqttSubscriptionHandler;
import com.hivemq.client.internal.mqtt.ioc.ClientComponent;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.MqttGlobalPublishFilter;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import io.reactivex.l;
import org.reactivestreams.v;

/* JADX INFO: loaded from: classes5.dex */
public class MqttGlobalIncomingPublishFlowable extends l<Mqtt5Publish> {

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttGlobalPublishFilter filter;
    private final boolean manualAcknowledgement;

    public MqttGlobalIncomingPublishFlowable(@NotNull MqttGlobalPublishFilter mqttGlobalPublishFilter, @NotNull MqttClientConfig mqttClientConfig, boolean z10) {
        this.filter = mqttGlobalPublishFilter;
        this.clientConfig = mqttClientConfig;
        this.manualAcknowledgement = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(@NotNull v<? super Mqtt5Publish> vVar) {
        ClientComponent clientComponent = this.clientConfig.getClientComponent();
        MqttIncomingQosHandler mqttIncomingQosHandlerIncomingQosHandler = clientComponent.incomingQosHandler();
        MqttSubscriptionHandler mqttSubscriptionHandlerSubscriptionHandler = clientComponent.subscriptionHandler();
        MqttGlobalIncomingPublishFlow mqttGlobalIncomingPublishFlow = new MqttGlobalIncomingPublishFlow(vVar, this.clientConfig, mqttIncomingQosHandlerIncomingQosHandler, this.filter, this.manualAcknowledgement);
        vVar.onSubscribe(mqttGlobalIncomingPublishFlow);
        mqttSubscriptionHandlerSubscriptionHandler.subscribeGlobal(mqttGlobalIncomingPublishFlow);
    }
}