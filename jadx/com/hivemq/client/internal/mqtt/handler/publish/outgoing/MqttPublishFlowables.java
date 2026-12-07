package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.logging.InternalLogger;
import com.hivemq.client.internal.logging.InternalLoggerFactory;
import com.hivemq.client.internal.mqtt.ioc.ClientScope;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import io.reactivex.l;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: loaded from: classes5.dex */
@ClientScope
public class MqttPublishFlowables extends l<l<MqttPublishWithFlow>> implements w {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @NotNull
    private static final InternalLogger LOGGER = InternalLoggerFactory.getLogger(MqttPublishFlowables.class);
    private long requested;

    @Nullable
    private v<? super l<MqttPublishWithFlow>> subscriber;

    MqttPublishFlowables() {
    }

    public void add(@NotNull l<MqttPublishWithFlow> lVar) {
        synchronized (this) {
            while (this.requested == 0) {
                try {
                    wait();
                } catch (InterruptedException e10) {
                    LOGGER.error("thread interrupted while waiting to publish.", (Throwable) e10);
                    return;
                }
            }
            this.subscriber.onNext(lVar);
            this.requested--;
        }
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        this.subscriber = null;
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        synchronized (this) {
            try {
                long jC = io.reactivex.internal.util.d.c(this.requested, j10);
                this.requested = jC;
                if (jC == j10) {
                    notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.l
    protected void subscribeActual(@NotNull v<? super l<MqttPublishWithFlow>> vVar) {
        this.subscriber = vVar;
        vVar.onSubscribe(this);
    }
}