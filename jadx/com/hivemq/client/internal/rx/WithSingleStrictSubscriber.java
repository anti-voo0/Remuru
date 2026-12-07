package com.hivemq.client.internal.rx;

import androidx.camera.camera2.internal.u;
import androidx.compose.animation.core.a2;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.rx.FlowableWithSingleSubscriber;
import com.hivemq.client.rx.reactivestreams.WithSingleSubscriber;
import io.reactivex.internal.subscriptions.j;
import io.reactivex.internal.util.d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: loaded from: classes5.dex */
public class WithSingleStrictSubscriber<F, S> implements FlowableWithSingleSubscriber<F, S>, w {

    @Nullable
    private Throwable error;

    @NotNull
    private final WithSingleSubscriber<F, S> subscriber;

    @NotNull
    private final AtomicReference<w> subscription = new AtomicReference<>();

    @NotNull
    private final AtomicLong requested = new AtomicLong();

    @NotNull
    private final AtomicInteger wip = new AtomicInteger();

    public WithSingleStrictSubscriber(@NotNull WithSingleSubscriber<F, S> withSingleSubscriber) {
        this.subscriber = withSingleSubscriber;
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        AtomicReference<w> atomicReference = this.subscription;
        j jVar = j.CANCELLED;
        w andSet = atomicReference.getAndSet(jVar);
        if (andSet == null || andSet == this || andSet == jVar) {
            return;
        }
        andSet.cancel();
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        if (this.wip.getAndIncrement() == 0) {
            this.subscriber.onComplete();
        }
    }

    @Override // org.reactivestreams.v
    public void onError(@NotNull Throwable th) {
        this.error = th;
        if (this.wip.getAndIncrement() == 0) {
            this.subscriber.onError(th);
            this.error = null;
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(@NotNull F f10) {
        if (this.wip.compareAndSet(0, 1)) {
            this.subscriber.onNext(f10);
            if (this.wip.decrementAndGet() != 0) {
                Throwable th = this.error;
                if (th == null) {
                    this.subscriber.onComplete();
                } else {
                    this.subscriber.onError(th);
                    this.error = null;
                }
            }
        }
    }

    @Override // com.hivemq.client.rx.reactivestreams.WithSingleSubscriber
    public void onSingle(@NotNull S s10) {
        this.subscriber.onSingle(s10);
    }

    @Override // org.reactivestreams.v
    public void onSubscribe(@NotNull w wVar) {
        if (!a2.a(this.subscription, null, this)) {
            wVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
            return;
        }
        this.subscriber.onSubscribe(this);
        if (!a2.a(this.subscription, this, wVar)) {
            wVar.cancel();
            return;
        }
        long andSet = this.requested.getAndSet(0L);
        if (andSet != 0) {
            wVar.request(andSet);
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        if (j10 <= 0) {
            cancel();
            onError(new IllegalArgumentException(u.a("§3.9 violated: positive request amount required but it was ", j10)));
            return;
        }
        w wVar = this.subscription.get();
        if (wVar != null && wVar != this) {
            wVar.request(j10);
            return;
        }
        d.a(this.requested, j10);
        w wVar2 = this.subscription.get();
        if (wVar2 == null || wVar2 == this) {
            return;
        }
        long andSet = this.requested.getAndSet(0L);
        if (andSet != 0) {
            wVar2.request(andSet);
        }
    }
}