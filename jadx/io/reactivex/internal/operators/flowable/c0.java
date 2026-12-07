package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableConcatWithMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.y<? extends T> f99088b;

    /* JADX INFO: compiled from: FlowableConcatWithMaybe.java */
    static final class a<T> extends io.reactivex.internal.subscribers.t<T, T> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f99089k = -7346385463600070225L;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f99090h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        io.reactivex.y<? extends T> f99091i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f99092j;

        a(org.reactivestreams.v<? super T> vVar, io.reactivex.y<? extends T> yVar) {
            super(vVar);
            this.f99091i = yVar;
            this.f99090h = new AtomicReference<>();
        }

        @Override // io.reactivex.internal.subscribers.t, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            io.reactivex.internal.disposables.d.a(this.f99090h);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99092j) {
                this.f103298a.onComplete();
                return;
            }
            this.f99092j = true;
            this.f103299b = io.reactivex.internal.subscriptions.j.CANCELLED;
            io.reactivex.y<? extends T> yVar = this.f99091i;
            this.f99091i = null;
            yVar.subscribe(this);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f103298a.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f103301d++;
            this.f103298a.onNext((Object) t10);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f99090h, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            a(t10);
        }
    }

    public c0(io.reactivex.l<T> lVar, io.reactivex.y<? extends T> yVar) {
        super(lVar);
        this.f99088b = yVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99088b));
    }
}