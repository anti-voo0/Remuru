package com.hivemq.client.internal.mqtt.handler.publish.incoming;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.handler.subscribe.MqttSubscriptionHandler;
import com.hivemq.client.internal.mqtt.ioc.ClientComponent;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribe;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAck;
import com.hivemq.client.rx.FlowableWithSingle;
import com.hivemq.client.rx.reactivestreams.WithSingleSubscriber;
import org.reactivestreams.v;

/* JADX INFO: loaded from: classes5.dex */
public class MqttSubscribedPublishFlowable extends FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck> {

    @NotNull
    private final MqttClientConfig clientConfig;
    private final boolean manualAcknowledgement;

    @NotNull
    private final MqttSubscribe subscribe;

    public MqttSubscribedPublishFlowable(@NotNull MqttSubscribe mqttSubscribe, @NotNull MqttClientConfig mqttClientConfig, boolean z10) {
        this.subscribe = mqttSubscribe;
        this.clientConfig = mqttClientConfig;
        this.manualAcknowledgement = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(@NotNull v<? super Mqtt5Publish> vVar) {
        ClientComponent clientComponent = this.clientConfig.getClientComponent();
        MqttIncomingQosHandler mqttIncomingQosHandlerIncomingQosHandler = clientComponent.incomingQosHandler();
        MqttSubscriptionHandler mqttSubscriptionHandlerSubscriptionHandler = clientComponent.subscriptionHandler();
        MqttSubscribedPublishFlow mqttSubscribedPublishFlow = new MqttSubscribedPublishFlow(vVar, this.clientConfig, mqttIncomingQosHandlerIncomingQosHandler, this.manualAcknowledgement);
        vVar.onSubscribe(mqttSubscribedPublishFlow);
        mqttSubscriptionHandlerSubscriptionHandler.subscribe(this.subscribe, mqttSubscribedPublishFlow);
    }

    @Override // com.hivemq.client.rx.FlowableWithSingle
    protected void subscribeBothActual(@NotNull WithSingleSubscriber<? super Mqtt5Publish, ? super Mqtt5SubAck> withSingleSubscriber) {
        subscribeActual(withSingleSubscriber);
    }
}