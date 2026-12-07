package com.hivemq.client.rx;

import androidx.compose.animation.core.a2;
import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.internal.rx.WithSingleStrictSubscriber;
import com.hivemq.client.internal.rx.operators.FlowableWithSingleMap;
import com.hivemq.client.internal.rx.operators.FlowableWithSingleMapError;
import com.hivemq.client.internal.rx.operators.FlowableWithSingleObserveOn;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.rx.reactivestreams.PublisherWithSingle;
import com.hivemq.client.rx.reactivestreams.WithSingleSubscriber;
import io.reactivex.j0;
import io.reactivex.l;
import java.util.NoSuchElementException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;
import pb.b;
import pb.h;
import qb.g;
import qb.o;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FlowableWithSingle<F, S> extends l<F> implements PublisherWithSingle<F, S> {
    public static /* synthetic */ Object d(g gVar, Object obj) throws Exception {
        gVar.accept(obj);
        return obj;
    }

    @CheckReturnValue
    @NotNull
    @h("none")
    @b(pb.a.PASS_THROUGH)
    public final FlowableWithSingle<F, S> doOnSingle(@NotNull final g<? super S> gVar) {
        Checks.notNull(gVar, "Single consumer");
        return FlowableWithSingleMap.mapSingle(this, new o() { // from class: com.hivemq.client.rx.a
            @Override // qb.o
            public final Object apply(Object obj) throws Exception {
                FlowableWithSingle.d(gVar, obj);
                return obj;
            }
        });
    }

    @CheckReturnValue
    @NotNull
    @h("none")
    @b(pb.a.PASS_THROUGH)
    public final <FM, SM> FlowableWithSingle<FM, SM> mapBoth(@NotNull o<? super F, ? extends FM> oVar, @NotNull o<? super S, ? extends SM> oVar2) {
        Checks.notNull(oVar, "Flowable mapper");
        Checks.notNull(oVar2, "Single mapper");
        return FlowableWithSingleMap.mapBoth(this, oVar, oVar2);
    }

    @CheckReturnValue
    @NotNull
    @h("none")
    @b(pb.a.PASS_THROUGH)
    public final FlowableWithSingle<F, S> mapError(@NotNull o<? super Throwable, ? extends Throwable> oVar) {
        Checks.notNull(oVar, "Mapper");
        return new FlowableWithSingleMapError(this, oVar);
    }

    @CheckReturnValue
    @NotNull
    @h("none")
    @b(pb.a.PASS_THROUGH)
    public final <SM> FlowableWithSingle<F, SM> mapSingle(@NotNull o<? super S, ? extends SM> oVar) {
        Checks.notNull(oVar, "Single mapper");
        return FlowableWithSingleMap.mapSingle(this, oVar);
    }

    @CheckReturnValue
    @NotNull
    @h("custom")
    @b(pb.a.FULL)
    public final FlowableWithSingle<F, S> observeOnBoth(@NotNull j0 j0Var) {
        return observeOnBoth(j0Var, false, l.bufferSize());
    }

    @Override // com.hivemq.client.rx.reactivestreams.PublisherWithSingle
    @b(pb.a.SPECIAL)
    @h("none")
    public final void subscribeBoth(@NotNull WithSingleSubscriber<? super F, ? super S> withSingleSubscriber) {
        if (withSingleSubscriber instanceof FlowableWithSingleSubscriber) {
            subscribeBoth((FlowableWithSingleSubscriber) withSingleSubscriber);
        } else {
            Checks.notNull(withSingleSubscriber, "Subscriber");
            subscribeBothActual(new WithSingleStrictSubscriber(withSingleSubscriber));
        }
    }

    protected abstract void subscribeBothActual(@NotNull WithSingleSubscriber<? super F, ? super S> withSingleSubscriber);

    @CheckReturnValue
    @NotNull
    @h("none")
    @b(pb.a.UNBOUNDED_IN)
    public final CompletableFuture<S> subscribeSingleFuture() {
        SingleFutureSubscriber singleFutureSubscriber = new SingleFutureSubscriber(this);
        CompletableFuture<S> futureBeforeSubscribe = singleFutureSubscriber.getFutureBeforeSubscribe();
        singleFutureSubscriber.subscribe();
        return futureBeforeSubscribe;
    }

    private static class SingleFutureSubscriber<F, S> extends l<F> implements FlowableWithSingleSubscriber<F, S>, w {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @NotNull
        private final FlowableWithSingle<F, S> source;

        @Nullable
        private v<? super F> subscriber;

        @NotNull
        private final AtomicReference<w> subscription = new AtomicReference<>();

        @NotNull
        private final AtomicReference<CompletableFuture<S>> future = new AtomicReference<>(new CompletableFuture<S>() { // from class: com.hivemq.client.rx.FlowableWithSingle.SingleFutureSubscriber.1
            @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                SingleFutureSubscriber.this.future.set(null);
                SingleFutureSubscriber.this.cancel();
                return super.cancel(z10);
            }
        });

        SingleFutureSubscriber(@NotNull FlowableWithSingle<F, S> flowableWithSingle) {
            this.source = flowableWithSingle;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            w andSet = this.subscription.getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            cancel(andSet);
        }

        @NotNull
        CompletableFuture<S> getFutureBeforeSubscribe() {
            return this.future.get();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            CompletableFuture<S> andSet = this.future.getAndSet(null);
            if (andSet != null) {
                andSet.completeExceptionally(new NoSuchElementException());
            }
            this.subscriber.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(@NotNull Throwable th) {
            CompletableFuture<S> andSet = this.future.getAndSet(null);
            if (andSet != null) {
                andSet.completeExceptionally(th);
            }
            this.subscriber.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(@NotNull F f10) {
            this.subscriber.onNext(f10);
        }

        @Override // com.hivemq.client.rx.reactivestreams.WithSingleSubscriber
        public void onSingle(@NotNull S s10) {
            CompletableFuture<S> andSet = this.future.getAndSet(null);
            if (andSet != null) {
                andSet.complete(s10);
            }
        }

        @Override // org.reactivestreams.v
        public void onSubscribe(@NotNull w wVar) {
            if (!a2.a(this.subscription, null, wVar)) {
                cancel(wVar);
            }
            this.subscriber.onSubscribe(this);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            w wVar = this.subscription.get();
            if (wVar != this) {
                wVar.request(j10);
            }
        }

        @Override // io.reactivex.l
        protected void subscribeActual(@NotNull v<? super F> vVar) {
            this.subscriber = vVar;
            this.source.subscribeBoth((FlowableWithSingleSubscriber) this);
        }

        private void cancel(@NotNull w wVar) {
            wVar.cancel();
            CompletableFuture<S> andSet = this.future.getAndSet(null);
            if (andSet != null) {
                andSet.cancel(false);
            }
        }
    }

    @CheckReturnValue
    @NotNull
    @h("custom")
    @b(pb.a.FULL)
    public final FlowableWithSingle<F, S> observeOnBoth(@NotNull j0 j0Var, boolean z10) {
        return observeOnBoth(j0Var, z10, l.bufferSize());
    }

    @CheckReturnValue
    @NotNull
    @h("custom")
    @b(pb.a.FULL)
    public final FlowableWithSingle<F, S> observeOnBoth(@NotNull j0 j0Var, boolean z10, int i10) {
        Checks.notNull(j0Var, "Scheduler");
        return new FlowableWithSingleObserveOn(this, j0Var, z10, i10);
    }

    @CheckReturnValue
    @NotNull
    @h("none")
    @b(pb.a.UNBOUNDED_IN)
    public final CompletableFuture<S> subscribeSingleFuture(@NotNull g<? super F> gVar) {
        SingleFutureSubscriber singleFutureSubscriber = new SingleFutureSubscriber(this);
        CompletableFuture<S> futureBeforeSubscribe = singleFutureSubscriber.getFutureBeforeSubscribe();
        singleFutureSubscriber.subscribe(gVar);
        return futureBeforeSubscribe;
    }

    @b(pb.a.SPECIAL)
    @h("none")
    public final void subscribeBoth(@NotNull FlowableWithSingleSubscriber<? super F, ? super S> flowableWithSingleSubscriber) {
        Checks.notNull(flowableWithSingleSubscriber, "Subscriber");
        subscribeBothActual(flowableWithSingleSubscriber);
    }

    @CheckReturnValue
    @NotNull
    @h("none")
    @b(pb.a.UNBOUNDED_IN)
    public final CompletableFuture<S> subscribeSingleFuture(@NotNull g<? super F> gVar, @NotNull g<? super Throwable> gVar2) {
        SingleFutureSubscriber singleFutureSubscriber = new SingleFutureSubscriber(this);
        CompletableFuture<S> futureBeforeSubscribe = singleFutureSubscriber.getFutureBeforeSubscribe();
        singleFutureSubscriber.subscribe(gVar, gVar2);
        return futureBeforeSubscribe;
    }

    @CheckReturnValue
    @NotNull
    @h("none")
    @b(pb.a.UNBOUNDED_IN)
    public final CompletableFuture<S> subscribeSingleFuture(@NotNull g<? super F> gVar, @NotNull g<? super Throwable> gVar2, @NotNull qb.a aVar) {
        SingleFutureSubscriber singleFutureSubscriber = new SingleFutureSubscriber(this);
        CompletableFuture<S> futureBeforeSubscribe = singleFutureSubscriber.getFutureBeforeSubscribe();
        singleFutureSubscriber.subscribe(gVar, gVar2, aVar);
        return futureBeforeSubscribe;
    }

    @CheckReturnValue
    @NotNull
    @h("none")
    @b(pb.a.UNBOUNDED_IN)
    public final CompletableFuture<S> subscribeSingleFuture(@NotNull v<? super F> vVar) {
        SingleFutureSubscriber singleFutureSubscriber = new SingleFutureSubscriber(this);
        CompletableFuture<S> futureBeforeSubscribe = singleFutureSubscriber.getFutureBeforeSubscribe();
        singleFutureSubscriber.subscribe(vVar);
        return futureBeforeSubscribe;
    }
}