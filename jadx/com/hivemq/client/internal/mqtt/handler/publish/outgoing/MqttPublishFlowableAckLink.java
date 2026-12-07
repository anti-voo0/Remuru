package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.logging.InternalLogger;
import com.hivemq.client.internal.logging.InternalLoggerFactory;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import io.reactivex.l;
import io.reactivex.q;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: loaded from: classes5.dex */
public class MqttPublishFlowableAckLink extends l<MqttPublishWithFlow> {

    @NotNull
    private final MqttAckFlowableFlow ackFlow;

    @NotNull
    private final l<MqttPublish> source;

    private static class AckLinkSubscriber implements q<MqttPublish>, w, LinkedFlow {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @NotNull
        private static final InternalLogger LOGGER = InternalLoggerFactory.getLogger(AckLinkSubscriber.class);
        static final int STATE_CANCELLED = 3;
        static final int STATE_DONE = 2;
        static final int STATE_IN_PROGRESS = 1;
        static final int STATE_NONE = 0;

        @NotNull
        private final MqttAckFlowableFlow ackFlow;
        private long published;

        @NotNull
        private final v<? super MqttPublishWithFlow> subscriber;

        @Nullable
        private w subscription;

        @NotNull
        private final AtomicInteger state = new AtomicInteger(0);

        @NotNull
        private final AtomicInteger requestState = new AtomicInteger(0);

        AckLinkSubscriber(@NotNull v<? super MqttPublishWithFlow> vVar, @NotNull MqttAckFlowableFlow mqttAckFlowableFlow) {
            this.subscriber = vVar;
            this.ackFlow = mqttAckFlowableFlow;
        }

        private void cancelActual() {
            if (this.requestState.getAndSet(3) == 0) {
                this.subscription.cancel();
            }
            this.subscriber.onComplete();
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            LOGGER.error("MqttPublishFlowables is global and must never cancel. This must not happen and is a bug.");
        }

        @Override // com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttPublishFlowableAckLink.LinkedFlow
        public void cancelLink() {
            if (this.state.getAndSet(3) == 0) {
                cancelActual();
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.state.compareAndSet(0, 2)) {
                this.subscriber.onComplete();
                this.ackFlow.onComplete(this.published);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(@NotNull Throwable th) {
            if (!this.state.compareAndSet(0, 2)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.subscriber.onComplete();
                this.ackFlow.onError(th, this.published);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(@NotNull w wVar) {
            this.subscription = wVar;
            this.subscriber.onSubscribe(this);
            this.ackFlow.link(this);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (this.requestState.compareAndSet(0, 1)) {
                this.subscription.request(j10);
                if (this.requestState.compareAndSet(1, 0)) {
                    return;
                }
                this.subscription.cancel();
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(@NotNull MqttPublish mqttPublish) {
            if (this.state.compareAndSet(0, 1)) {
                this.subscriber.onNext(new MqttPublishWithFlow(mqttPublish, this.ackFlow));
                this.published++;
                if (this.state.compareAndSet(1, 0)) {
                    return;
                }
                cancelActual();
            }
        }
    }

    interface LinkedFlow {

        @NotNull
        public static final LinkedFlow CANCELLED = new c();

        static /* synthetic */ void a() {
        }

        void cancelLink();
    }

    MqttPublishFlowableAckLink(@NotNull l<MqttPublish> lVar, @NotNull MqttAckFlowableFlow mqttAckFlowableFlow) {
        this.source = lVar;
        this.ackFlow = mqttAckFlowableFlow;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(@NotNull v<? super MqttPublishWithFlow> vVar) {
        this.source.subscribe((q<? super MqttPublish>) new AckLinkSubscriber(vVar, this.ackFlow));
    }
}