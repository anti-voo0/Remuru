package com.hivemq.client.internal.mqtt.handler.publish.incoming;

import com.hivemq.client.internal.annotations.CallByThread;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImpl;
import com.hivemq.client.internal.mqtt.handler.subscribe.MqttSubscriptionFlow;
import com.hivemq.client.internal.mqtt.message.subscribe.suback.MqttSubAck;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.HandleList;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.rx.FlowableWithSingleSubscriber;
import org.reactivestreams.v;

/* JADX INFO: loaded from: classes5.dex */
public class MqttSubscribedPublishFlow extends MqttIncomingPublishFlow implements MqttSubscriptionFlow<MqttSubAck> {

    @NotNull
    private final HandleList<MqttTopicFilterImpl> topicFilters;

    MqttSubscribedPublishFlow(@NotNull v<? super Mqtt5Publish> vVar, @NotNull MqttClientConfig mqttClientConfig, @NotNull MqttIncomingQosHandler mqttIncomingQosHandler, boolean z10) {
        super(vVar, mqttClientConfig, mqttIncomingQosHandler, z10);
        this.topicFilters = new HandleList<>();
    }

    @NotNull
    HandleList<MqttTopicFilterImpl> getTopicFilters() {
        return this.topicFilters;
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow, io.reactivex.k
    @CallByThread("Netty EventLoop")
    public /* bridge */ /* synthetic */ void onComplete() {
        super.onComplete();
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow, io.reactivex.k
    @CallByThread("Netty EventLoop")
    public /* bridge */ /* synthetic */ void onError(@NotNull Throwable th) {
        super.onError(th);
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow
    @CallByThread("Netty EventLoop")
    public /* bridge */ /* synthetic */ void onNext(@NotNull Mqtt5Publish mqtt5Publish) {
        super.onNext(mqtt5Publish);
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow, org.reactivestreams.w
    public /* bridge */ /* synthetic */ void request(long j10) {
        super.request(j10);
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow, java.lang.Runnable
    @CallByThread("Netty EventLoop")
    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttIncomingPublishFlow
    void runCancel() {
        this.incomingPublishService.incomingPublishFlows.cancel(this);
        super.runCancel();
    }

    @Override // com.hivemq.client.internal.mqtt.handler.subscribe.MqttSubscriptionFlow
    public void onSuccess(@NotNull MqttSubAck mqttSubAck) {
        v vVar = this.subscriber;
        if (vVar instanceof FlowableWithSingleSubscriber) {
            ((FlowableWithSingleSubscriber) vVar).onSingle(mqttSubAck);
        }
    }
}