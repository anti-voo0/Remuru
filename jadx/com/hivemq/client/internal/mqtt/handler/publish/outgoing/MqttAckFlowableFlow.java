package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import androidx.compose.animation.core.a2;
import com.hivemq.client.internal.annotations.CallByThread;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttPublishFlowableAckLink;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishResult;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.ChunkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: loaded from: classes5.dex */
class MqttAckFlowableFlow extends MqttAckFlow implements w, Runnable {
    private static final int STATE_BLOCKED = 2;
    private static final int STATE_NEW_REQUESTS = 1;
    private static final int STATE_NO_NEW_REQUESTS = 0;
    private volatile long acknowledged;

    @Nullable
    private Throwable error;

    @NotNull
    private final AtomicReference<MqttPublishFlowableAckLink.LinkedFlow> linkedFlow;

    @NotNull
    private final AtomicLong newRequested;

    @NotNull
    private final MqttOutgoingQosHandler outgoingQosHandler;

    @NotNull
    private final AtomicLong published;

    @NotNull
    private final ChunkedArrayQueue<MqttPublishResult> queue;

    @NotNull
    private final AtomicInteger requestState;
    private long requested;

    @NotNull
    private final v<? super MqttPublishResult> subscriber;

    MqttAckFlowableFlow(@NotNull v<? super MqttPublishResult> vVar, @NotNull MqttClientConfig mqttClientConfig, @NotNull MqttOutgoingQosHandler mqttOutgoingQosHandler) {
        super(mqttClientConfig);
        this.newRequested = new AtomicLong();
        this.requestState = new AtomicInteger(0);
        this.published = new AtomicLong();
        this.queue = new ChunkedArrayQueue<>(32);
        this.linkedFlow = new AtomicReference<>();
        this.subscriber = vVar;
        this.outgoingQosHandler = mqttOutgoingQosHandler;
        init();
    }

    @CallByThread("Netty EventLoop")
    private long addNewRequested() {
        while (!this.requestState.compareAndSet(0, 2)) {
            this.requestState.set(0);
            long andSet = this.newRequested.getAndSet(0L);
            if (andSet > 0) {
                long jC = io.reactivex.internal.util.d.c(this.requested, andSet);
                this.requested = jC;
                return jC;
            }
        }
        return 0L;
    }

    private void cancelLink() {
        MqttPublishFlowableAckLink.LinkedFlow andSet = this.linkedFlow.getAndSet(MqttPublishFlowableAckLink.LinkedFlow.CANCELLED);
        if (andSet != null) {
            andSet.cancelLink();
        }
    }

    @CallByThread("Netty EventLoop")
    private long requested() {
        long j10 = this.requested;
        return j10 > 0 ? j10 : addNewRequested();
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttAckFlow
    @CallByThread("Netty EventLoop")
    void acknowledged(long j10) {
        if (j10 > 0) {
            long j11 = this.acknowledged + j10;
            this.acknowledged = j11;
            if (j11 == this.published.get() && setDone()) {
                Throwable th = this.error;
                if (th != null) {
                    this.subscriber.onError(th);
                } else {
                    this.subscriber.onComplete();
                }
            }
            this.outgoingQosHandler.request(j10);
        }
    }

    void link(@NotNull MqttPublishFlowableAckLink.LinkedFlow linkedFlow) {
        if (a2.a(this.linkedFlow, null, linkedFlow)) {
            return;
        }
        linkedFlow.cancelLink();
    }

    @Override // com.hivemq.client.internal.mqtt.handler.util.FlowWithEventLoop
    protected void onCancel() {
        if (this.requestState.get() == 2) {
            this.eventLoop.execute(this);
        }
        cancelLink();
    }

    void onComplete(long j10) {
        if (this.published.compareAndSet(0L, j10) && this.acknowledged == j10 && setDone()) {
            this.subscriber.onComplete();
        }
    }

    void onError(@NotNull Throwable th, long j10) {
        this.error = th;
        if (!this.published.compareAndSet(0L, j10)) {
            io.reactivex.plugins.a.Y(th);
        } else if (this.acknowledged == j10 && setDone()) {
            this.subscriber.onError(th);
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttAckFlow
    @CallByThread("Netty EventLoop")
    void onNext(@NotNull MqttPublishResult mqttPublishResult) {
        this.queue.offer(mqttPublishResult);
        run();
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        if (j10 <= 0 || isCancelled()) {
            return;
        }
        io.reactivex.internal.util.d.a(this.newRequested, j10);
        if (this.requestState.getAndSet(1) == 2) {
            this.eventLoop.execute(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (isCancelled() == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        r0 = r9.queue.poll();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        if (r0 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if (r0.acknowledged() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r4 = r4 + 1;
     */
    @Override // java.lang.Runnable
    @CallByThread("Netty EventLoop")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        long jRequested = requested();
        long j10 = 0;
        long j11 = 0;
        loop0: while (true) {
            if (j10 >= jRequested) {
                break;
            }
            while (true) {
                MqttPublishResult mqttPublishResultPoll = this.queue.poll();
                if (mqttPublishResultPoll == null) {
                    break loop0;
                }
                this.subscriber.onNext(mqttPublishResultPoll);
                if (mqttPublishResultPoll.acknowledged()) {
                    j11++;
                }
                j10++;
                if (j10 >= jRequested) {
                    break;
                }
            }
            jRequested = addNewRequested();
        }
        long j12 = this.requested;
        if (j12 != Long.MAX_VALUE) {
            this.requested = j12 - j10;
        }
        acknowledged(j11);
    }
}