package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.annotations.CallByThread;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.exceptions.MqttClientStateExceptions;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import io.reactivex.internal.disposables.e;
import io.reactivex.k0;
import io.reactivex.l;
import io.reactivex.n0;

/* JADX INFO: loaded from: classes5.dex */
public class MqttAckSingle extends k0<Mqtt5PublishResult> {

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttPublish publish;

    private static class Flow extends MqttAckFlow implements io.reactivex.disposables.c {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @NotNull
        private final n0<? super Mqtt5PublishResult> observer;

        @NotNull
        private final MqttOutgoingQosHandler outgoingQosHandler;

        @Nullable
        private MqttPublishResult result;

        Flow(@NotNull n0<? super Mqtt5PublishResult> n0Var, @NotNull MqttClientConfig mqttClientConfig, @NotNull MqttOutgoingQosHandler mqttOutgoingQosHandler) {
            super(mqttClientConfig);
            this.observer = n0Var;
            this.outgoingQosHandler = mqttOutgoingQosHandler;
            init();
        }

        @CallByThread("Netty EventLoop")
        private void done(@NotNull MqttPublishResult mqttPublishResult) {
            if (setDone()) {
                Throwable rawError = mqttPublishResult.getRawError();
                if (rawError == null) {
                    this.observer.onSuccess(mqttPublishResult);
                } else {
                    this.observer.onError(rawError);
                }
            }
            this.outgoingQosHandler.request(1L);
        }

        @Override // com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttAckFlow
        @CallByThread("Netty EventLoop")
        void acknowledged(long j10) {
            MqttPublishResult mqttPublishResult = this.result;
            this.result = null;
            done(mqttPublishResult);
        }

        @Override // com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttAckFlow
        @CallByThread("Netty EventLoop")
        void onNext(@NotNull MqttPublishResult mqttPublishResult) {
            if (mqttPublishResult.acknowledged()) {
                done(mqttPublishResult);
            } else {
                this.result = mqttPublishResult;
            }
        }
    }

    public MqttAckSingle(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttPublish mqttPublish) {
        this.clientConfig = mqttClientConfig;
        this.publish = mqttPublish;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(@NotNull n0<? super Mqtt5PublishResult> n0Var) {
        if (!this.clientConfig.getState().isConnectedOrReconnect()) {
            e.l(MqttClientStateExceptions.notConnected(), n0Var);
            return;
        }
        MqttOutgoingQosHandler mqttOutgoingQosHandlerOutgoingQosHandler = this.clientConfig.getClientComponent().outgoingQosHandler();
        MqttPublishFlowables publishFlowables = mqttOutgoingQosHandlerOutgoingQosHandler.getPublishFlowables();
        Flow flow = new Flow(n0Var, this.clientConfig, mqttOutgoingQosHandlerOutgoingQosHandler);
        n0Var.onSubscribe(flow);
        publishFlowables.add(l.just(new MqttPublishWithFlow(this.publish, flow)));
    }
}