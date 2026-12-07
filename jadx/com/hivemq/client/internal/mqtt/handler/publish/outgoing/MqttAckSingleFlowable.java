package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.annotations.CallByThread;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.exceptions.MqttClientStateExceptions;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import io.reactivex.internal.subscriptions.g;
import io.reactivex.l;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: loaded from: classes5.dex */
public class MqttAckSingleFlowable extends l<Mqtt5PublishResult> {

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttPublish publish;

    private static class Flow extends MqttAckFlow implements w, Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int STATE_CANCELLED = 3;
        private static final int STATE_NONE = 0;
        private static final int STATE_REQUESTED = 2;
        private static final int STATE_RESULT = 1;

        @NotNull
        private final MqttOutgoingQosHandler outgoingQosHandler;

        @Nullable
        private MqttPublishResult result;

        @NotNull
        private final AtomicInteger state;

        @NotNull
        private final v<? super Mqtt5PublishResult> subscriber;

        Flow(@NotNull v<? super Mqtt5PublishResult> vVar, @NotNull MqttClientConfig mqttClientConfig, @NotNull MqttOutgoingQosHandler mqttOutgoingQosHandler) {
            super(mqttClientConfig);
            this.state = new AtomicInteger(0);
            this.subscriber = vVar;
            this.outgoingQosHandler = mqttOutgoingQosHandler;
            init();
        }

        @CallByThread("Netty EventLoop")
        private void done(@NotNull MqttPublishResult mqttPublishResult) {
            if (mqttPublishResult.acknowledged()) {
                acknowledged(1L);
            }
        }

        @Override // com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttAckFlow
        @CallByThread("Netty EventLoop")
        void acknowledged(long j10) {
            if (setDone()) {
                this.subscriber.onComplete();
            }
            this.outgoingQosHandler.request(1L);
        }

        @Override // com.hivemq.client.internal.mqtt.handler.util.FlowWithEventLoop
        protected void onCancel() {
            if (this.state.getAndSet(3) == 1) {
                this.eventLoop.execute(this);
            }
        }

        @Override // com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttAckFlow
        @CallByThread("Netty EventLoop")
        void onNext(@NotNull MqttPublishResult mqttPublishResult) {
            int i10 = this.state.get();
            if (i10 == 0) {
                if (this.state.compareAndSet(0, 1)) {
                    this.result = mqttPublishResult;
                    return;
                } else {
                    onNext(mqttPublishResult);
                    return;
                }
            }
            if (i10 == 2) {
                this.subscriber.onNext(mqttPublishResult);
                done(mqttPublishResult);
            } else {
                if (i10 != 3) {
                    return;
                }
                done(mqttPublishResult);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (j10 <= 0 || this.state.getAndSet(2) != 1) {
                return;
            }
            this.eventLoop.execute(this);
        }

        @Override // java.lang.Runnable
        @CallByThread("Netty EventLoop")
        public void run() {
            MqttPublishResult mqttPublishResult = this.result;
            if (mqttPublishResult != null) {
                this.result = null;
                if (!isCancelled()) {
                    this.subscriber.onNext(mqttPublishResult);
                }
                done(mqttPublishResult);
            }
        }
    }

    public MqttAckSingleFlowable(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttPublish mqttPublish) {
        this.clientConfig = mqttClientConfig;
        this.publish = mqttPublish;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(@NotNull v<? super Mqtt5PublishResult> vVar) {
        if (!this.clientConfig.getState().isConnectedOrReconnect()) {
            g.b(MqttClientStateExceptions.notConnected(), vVar);
            return;
        }
        MqttOutgoingQosHandler mqttOutgoingQosHandlerOutgoingQosHandler = this.clientConfig.getClientComponent().outgoingQosHandler();
        MqttPublishFlowables publishFlowables = mqttOutgoingQosHandlerOutgoingQosHandler.getPublishFlowables();
        Flow flow = new Flow(vVar, this.clientConfig, mqttOutgoingQosHandlerOutgoingQosHandler);
        vVar.onSubscribe(flow);
        publishFlowables.add(l.just(new MqttPublishWithFlow(this.publish, flow)));
    }
}