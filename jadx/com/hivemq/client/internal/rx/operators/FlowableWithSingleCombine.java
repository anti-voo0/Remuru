package com.hivemq.client.internal.rx.operators;

import com.hivemq.client.internal.rx.WithSingleConditionalSubscriber;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.rx.FlowableWithSingle;
import com.hivemq.client.rx.FlowableWithSingleSubscriber;
import com.hivemq.client.rx.reactivestreams.WithSingleSubscriber;
import io.reactivex.internal.util.d;
import io.reactivex.l;
import io.reactivex.q;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.v;
import org.reactivestreams.w;
import rb.a;

/* JADX INFO: loaded from: classes5.dex */
class FlowableWithSingleCombine<F, S> extends l<Object> {

    @NotNull
    private final FlowableWithSingle<F, S> source;

    private static class CombineSubscriber<F, S> implements FlowableWithSingleSubscriber<F, S>, w {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @NotNull
        private static final Object COMPLETE = new Object();

        @Nullable
        private Object done;

        @Nullable
        private Object queued;

        @NotNull
        private final AtomicLong requested = new AtomicLong();

        @NotNull
        private final v<? super Object> subscriber;

        @Nullable
        private w subscription;

        CombineSubscriber(@NotNull v<? super Object> vVar) {
            this.subscriber = vVar;
        }

        private void next(@NotNull Object obj) {
            if (this.requested.get() == 0) {
                synchronized (this) {
                    try {
                        if (this.requested.get() == 0) {
                            this.queued = obj;
                            return;
                        }
                    } finally {
                    }
                }
            }
            d.e(this.requested, 1L);
            this.subscriber.onNext(obj);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.subscription.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            synchronized (this) {
                try {
                    if (this.queued != null) {
                        this.done = COMPLETE;
                    } else {
                        this.subscriber.onComplete();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onError(@NotNull Throwable th) {
            synchronized (this) {
                try {
                    if (this.queued != null) {
                        this.done = th;
                    } else {
                        this.subscriber.onError(th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(@NotNull F f10) {
            next(f10);
        }

        @Override // com.hivemq.client.rx.reactivestreams.WithSingleSubscriber
        public void onSingle(@NotNull S s10) {
            next(new SingleElement(s10));
        }

        @Override // org.reactivestreams.v
        public void onSubscribe(@NotNull w wVar) {
            this.subscription = wVar;
            this.subscriber.onSubscribe(this);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (j10 > 0) {
                if (d.a(this.requested, j10) != 0) {
                    this.subscription.request(j10);
                    return;
                }
                synchronized (this) {
                    try {
                        Object obj = this.queued;
                        if (obj != null) {
                            this.queued = null;
                            d.e(this.requested, 1L);
                            this.subscriber.onNext(obj);
                            j10--;
                            Object obj2 = this.done;
                            if (obj2 != null) {
                                this.done = null;
                                if (obj2 instanceof Throwable) {
                                    this.subscriber.onError((Throwable) obj2);
                                } else {
                                    this.subscriber.onComplete();
                                }
                                return;
                            }
                        }
                        if (j10 > 0) {
                            this.subscription.request(j10);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    private static class SingleElement {

        @NotNull
        final Object element;

        SingleElement(@NotNull Object obj) {
            this.element = obj;
        }
    }

    private static abstract class SplitSubscriber<F, S, T extends WithSingleSubscriber<? super F, ? super S>> implements a<Object>, w {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @NotNull
        final T subscriber;

        @Nullable
        private w subscription;

        private static class Conditional<F, S> extends SplitSubscriber<F, S, WithSingleConditionalSubscriber<? super F, ? super S>> {
            Conditional(@NotNull WithSingleConditionalSubscriber<? super F, ? super S> withSingleConditionalSubscriber) {
                super(withSingleConditionalSubscriber);
            }

            @Override // com.hivemq.client.internal.rx.operators.FlowableWithSingleCombine.SplitSubscriber
            boolean tryOnNextActual(@NotNull F f10) {
                return ((WithSingleConditionalSubscriber) this.subscriber).tryOnNext(f10);
            }
        }

        private static class Default<F, S> extends SplitSubscriber<F, S, WithSingleSubscriber<? super F, ? super S>> {
            Default(@NotNull WithSingleSubscriber<? super F, ? super S> withSingleSubscriber) {
                super(withSingleSubscriber);
            }

            @Override // com.hivemq.client.internal.rx.operators.FlowableWithSingleCombine.SplitSubscriber
            boolean tryOnNextActual(@NotNull F f10) {
                this.subscriber.onNext(f10);
                return true;
            }
        }

        SplitSubscriber(@NotNull T t10) {
            this.subscriber = t10;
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
            this.subscriber.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(@NotNull Object obj) {
            if (tryOnNext(obj)) {
                return;
            }
            this.subscription.request(1L);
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

        /* JADX WARN: Multi-variable type inference failed */
        @Override // rb.a
        public boolean tryOnNext(@NotNull Object obj) {
            if (!(obj instanceof SingleElement)) {
                return tryOnNextActual(obj);
            }
            this.subscriber.onSingle(((SingleElement) obj).element);
            return false;
        }

        abstract boolean tryOnNextActual(@NotNull F f10);
    }

    FlowableWithSingleCombine(@NotNull FlowableWithSingle<F, S> flowableWithSingle) {
        this.source = flowableWithSingle;
    }

    static <F, S> void split(@NotNull l<Object> lVar, @NotNull WithSingleSubscriber<? super F, ? super S> withSingleSubscriber) {
        if (withSingleSubscriber instanceof WithSingleConditionalSubscriber) {
            lVar.subscribe((q<? super Object>) new SplitSubscriber.Conditional((WithSingleConditionalSubscriber) withSingleSubscriber));
        } else {
            lVar.subscribe((q<? super Object>) new SplitSubscriber.Default(withSingleSubscriber));
        }
    }

    @Override // io.reactivex.l
    protected void subscribeActual(@NotNull v<? super Object> vVar) {
        this.source.subscribeBoth((FlowableWithSingleSubscriber) new CombineSubscriber(vVar));
    }
}