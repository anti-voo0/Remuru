package com.hivemq.client.internal.rx.operators;

import com.hivemq.client.internal.rx.WithSingleConditionalSubscriber;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.rx.FlowableWithSingle;
import com.hivemq.client.rx.FlowableWithSingleSubscriber;
import com.hivemq.client.rx.reactivestreams.WithSingleSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.q;
import org.reactivestreams.v;
import org.reactivestreams.w;
import qb.o;
import rb.a;

/* JADX INFO: loaded from: classes5.dex */
public class FlowableWithSingleMapError<F, S> extends FlowableWithSingleOperator<F, S, F, S> {

    @NotNull
    private final o<? super Throwable, ? extends Throwable> errorMapper;

    private static class MapErrorSubscriber<F, T extends v<? super F>> implements q<F>, w {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @NotNull
        private final o<? super Throwable, ? extends Throwable> errorMapper;

        @NotNull
        final T subscriber;

        @Nullable
        private w subscription;

        private static class Conditional<F, T extends a<? super F>> extends MapErrorSubscriber<F, T> implements a<F> {
            Conditional(@NotNull T t10, @NotNull o<? super Throwable, ? extends Throwable> oVar) {
                super(t10, oVar);
            }

            @Override // rb.a
            public boolean tryOnNext(@NotNull F f10) {
                return ((a) this.subscriber).tryOnNext(f10);
            }
        }

        MapErrorSubscriber(@NotNull T t10, @NotNull o<? super Throwable, ? extends Throwable> oVar) {
            this.subscriber = t10;
            this.errorMapper = oVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.subscription.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.subscriber.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(@NotNull Throwable th) {
            Throwable compositeException;
            try {
                compositeException = (Throwable) Checks.notNull(this.errorMapper.apply(th), "Mapped exception");
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                compositeException = new CompositeException(th, th2);
            }
            this.subscriber.onError(compositeException);
        }

        @Override // org.reactivestreams.v
        public void onNext(@NotNull F f10) {
            this.subscriber.onNext(f10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(@NotNull w wVar) {
            this.subscription = wVar;
            this.subscriber.onSubscribe(this);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.subscription.request(j10);
        }
    }

    private static class WithSingleMapErrorSubscriber<F, S> extends MapErrorSubscriber<F, WithSingleSubscriber<? super F, ? super S>> implements FlowableWithSingleSubscriber<F, S> {

        private static class Conditional<F, S> extends MapErrorSubscriber.Conditional<F, WithSingleConditionalSubscriber<? super F, ? super S>> implements WithSingleConditionalSubscriber<F, S> {
            Conditional(@NotNull WithSingleConditionalSubscriber<? super F, ? super S> withSingleConditionalSubscriber, @NotNull o<? super Throwable, ? extends Throwable> oVar) {
                super(withSingleConditionalSubscriber, oVar);
            }

            @Override // com.hivemq.client.rx.reactivestreams.WithSingleSubscriber
            public void onSingle(@NotNull S s10) {
                ((WithSingleConditionalSubscriber) this.subscriber).onSingle(s10);
            }
        }

        WithSingleMapErrorSubscriber(@NotNull WithSingleSubscriber<? super F, ? super S> withSingleSubscriber, @NotNull o<? super Throwable, ? extends Throwable> oVar) {
            super(withSingleSubscriber, oVar);
        }

        @Override // com.hivemq.client.rx.reactivestreams.WithSingleSubscriber
        public void onSingle(@NotNull S s10) {
            ((WithSingleSubscriber) this.subscriber).onSingle(s10);
        }
    }

    public FlowableWithSingleMapError(@NotNull FlowableWithSingle<F, S> flowableWithSingle, @NotNull o<? super Throwable, ? extends Throwable> oVar) {
        super(flowableWithSingle);
        this.errorMapper = oVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.l
    protected void subscribeActual(@NotNull v<? super F> vVar) {
        if (vVar instanceof a) {
            this.source.subscribe((q) new MapErrorSubscriber.Conditional((a) vVar, this.errorMapper));
        } else {
            this.source.subscribe((q) new MapErrorSubscriber(vVar, this.errorMapper));
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.hivemq.client.rx.FlowableWithSingle
    protected void subscribeBothActual(@NotNull WithSingleSubscriber<? super F, ? super S> withSingleSubscriber) {
        if (withSingleSubscriber instanceof WithSingleConditionalSubscriber) {
            this.source.subscribeBoth((FlowableWithSingleSubscriber<? super FU, ? super SU>) new WithSingleMapErrorSubscriber.Conditional((WithSingleConditionalSubscriber) withSingleSubscriber, this.errorMapper));
        } else {
            this.source.subscribeBoth((FlowableWithSingleSubscriber<? super FU, ? super SU>) new WithSingleMapErrorSubscriber(withSingleSubscriber, this.errorMapper));
        }
    }
}