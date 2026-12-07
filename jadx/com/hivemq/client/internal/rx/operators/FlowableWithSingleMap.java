package com.hivemq.client.internal.rx.operators;

import com.hivemq.client.internal.rx.WithSingleConditionalSubscriber;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.rx.FlowableWithSingle;
import com.hivemq.client.rx.FlowableWithSingleSubscriber;
import com.hivemq.client.rx.reactivestreams.WithSingleSubscriber;
import org.reactivestreams.v;
import org.reactivestreams.w;
import qb.o;
import rb.a;

/* JADX INFO: loaded from: classes5.dex */
public class FlowableWithSingleMap<F, S, FM, SM> extends FlowableWithSingleOperator<F, S, FM, SM> {

    @Nullable
    private final o<? super F, ? extends FM> flowableMapper;

    @NotNull
    private final o<? super S, ? extends SM> singleMapper;

    private static class MapSubscriber<F, S, FM, SM, T extends v<? super FM>> implements FlowableWithSingleSubscriber<F, S>, w {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @Nullable
        final o<? super F, ? extends FM> flowableMapper;

        @NotNull
        private final o<? super S, ? extends SM> singleMapper;

        @NotNull
        final T subscriber;

        @Nullable
        private w subscription;

        private static class Conditional<F, S, FM, SM, T extends a<? super FM>> extends MapSubscriber<F, S, FM, SM, T> implements WithSingleConditionalSubscriber<F, S> {
            Conditional(@NotNull T t10, @Nullable o<? super F, ? extends FM> oVar, @NotNull o<? super S, ? extends SM> oVar2) {
                super(t10, oVar, oVar2);
            }

            @Override // rb.a
            public boolean tryOnNext(@NotNull F f10) {
                o<? super F, ? extends FM> oVar = this.flowableMapper;
                if (oVar == null) {
                    return ((a) this.subscriber).tryOnNext(f10);
                }
                try {
                    return ((a) this.subscriber).tryOnNext(Checks.notNull(oVar.apply(f10), "Mapped value"));
                } catch (Throwable th) {
                    fail(th);
                    return false;
                }
            }
        }

        MapSubscriber(@NotNull T t10, @Nullable o<? super F, ? extends FM> oVar, @NotNull o<? super S, ? extends SM> oVar2) {
            this.subscriber = t10;
            this.flowableMapper = oVar;
            this.singleMapper = oVar2;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.subscription.cancel();
        }

        void fail(@NotNull Throwable th) {
            io.reactivex.exceptions.a.b(th);
            this.subscription.cancel();
            onError(th);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.subscriber.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(@NotNull Throwable th) {
            this.subscriber.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(@NotNull F f10) {
            o<? super F, ? extends FM> oVar = this.flowableMapper;
            if (oVar == null) {
                this.subscriber.onNext(f10);
                return;
            }
            try {
                this.subscriber.onNext(Checks.notNull(oVar.apply(f10), "Mapped value"));
            } catch (Throwable th) {
                fail(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.hivemq.client.rx.reactivestreams.WithSingleSubscriber
        public void onSingle(@NotNull S s10) {
            try {
                onSingleMapped(Checks.notNull(this.singleMapper.apply(s10), "Mapped single value"));
            } catch (Throwable th) {
                fail(th);
            }
        }

        void onSingleMapped(@NotNull SM sm) {
        }

        @Override // org.reactivestreams.v
        public void onSubscribe(@NotNull w wVar) {
            this.subscription = wVar;
            this.subscriber.onSubscribe(this);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.subscription.request(j10);
        }
    }

    private static class WithSingleMapSubscriber<F, S, FM, SM> extends MapSubscriber<F, S, FM, SM, WithSingleSubscriber<? super FM, ? super SM>> {

        private static class Conditional<F, S, FM, SM> extends MapSubscriber.Conditional<F, S, FM, SM, WithSingleConditionalSubscriber<? super FM, ? super SM>> {
            Conditional(@NotNull WithSingleConditionalSubscriber<? super FM, ? super SM> withSingleConditionalSubscriber, @Nullable o<? super F, ? extends FM> oVar, @NotNull o<? super S, ? extends SM> oVar2) {
                super(withSingleConditionalSubscriber, oVar, oVar2);
            }

            @Override // com.hivemq.client.internal.rx.operators.FlowableWithSingleMap.MapSubscriber
            void onSingleMapped(@NotNull SM sm) {
                ((WithSingleConditionalSubscriber) this.subscriber).onSingle(sm);
            }
        }

        WithSingleMapSubscriber(@NotNull WithSingleSubscriber<? super FM, ? super SM> withSingleSubscriber, @Nullable o<? super F, ? extends FM> oVar, @NotNull o<? super S, ? extends SM> oVar2) {
            super(withSingleSubscriber, oVar, oVar2);
        }

        @Override // com.hivemq.client.internal.rx.operators.FlowableWithSingleMap.MapSubscriber
        void onSingleMapped(@NotNull SM sm) {
            ((WithSingleSubscriber) this.subscriber).onSingle(sm);
        }
    }

    private FlowableWithSingleMap(@NotNull FlowableWithSingle<F, S> flowableWithSingle, @Nullable o<? super F, ? extends FM> oVar, @NotNull o<? super S, ? extends SM> oVar2) {
        super(flowableWithSingle);
        this.flowableMapper = oVar;
        this.singleMapper = oVar2;
    }

    @NotNull
    public static <F, S, FM, SM> FlowableWithSingleMap<F, S, FM, SM> mapBoth(@NotNull FlowableWithSingle<F, S> flowableWithSingle, @Nullable o<? super F, ? extends FM> oVar, @NotNull o<? super S, ? extends SM> oVar2) {
        return new FlowableWithSingleMap<>(flowableWithSingle, oVar, oVar2);
    }

    @NotNull
    public static <F, S, SM> FlowableWithSingleMap<F, S, F, SM> mapSingle(@NotNull FlowableWithSingle<F, S> flowableWithSingle, @NotNull o<? super S, ? extends SM> oVar) {
        return new FlowableWithSingleMap<>(flowableWithSingle, null, oVar);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.l
    protected void subscribeActual(@NotNull v<? super FM> vVar) {
        if (vVar instanceof a) {
            this.source.subscribeBoth((FlowableWithSingleSubscriber<? super FU, ? super SU>) new MapSubscriber.Conditional((a) vVar, this.flowableMapper, this.singleMapper));
        } else {
            this.source.subscribeBoth((FlowableWithSingleSubscriber<? super FU, ? super SU>) new MapSubscriber(vVar, this.flowableMapper, this.singleMapper));
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.hivemq.client.rx.FlowableWithSingle
    protected void subscribeBothActual(@NotNull WithSingleSubscriber<? super FM, ? super SM> withSingleSubscriber) {
        if (withSingleSubscriber instanceof WithSingleConditionalSubscriber) {
            this.source.subscribeBoth((FlowableWithSingleSubscriber<? super FU, ? super SU>) new WithSingleMapSubscriber.Conditional((WithSingleConditionalSubscriber) withSingleSubscriber, this.flowableMapper, this.singleMapper));
        } else {
            this.source.subscribeBoth((FlowableWithSingleSubscriber<? super FU, ? super SU>) new WithSingleMapSubscriber(withSingleSubscriber, this.flowableMapper, this.singleMapper));
        }
    }
}