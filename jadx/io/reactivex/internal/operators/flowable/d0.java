package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableConcatWithSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f99178b;

    /* JADX INFO: compiled from: FlowableConcatWithSingle.java */
    static final class a<T> extends io.reactivex.internal.subscribers.t<T, T> implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f99179j = -7346385463600070225L;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f99180h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        io.reactivex.q0<? extends T> f99181i;

        a(org.reactivestreams.v<? super T> vVar, io.reactivex.q0<? extends T> q0Var) {
            super(vVar);
            this.f99181i = q0Var;
            this.f99180h = new AtomicReference<>();
        }

        @Override // io.reactivex.internal.subscribers.t, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            io.reactivex.internal.disposables.d.a(this.f99180h);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f103299b = io.reactivex.internal.subscriptions.j.CANCELLED;
            io.reactivex.q0<? extends T> q0Var = this.f99181i;
            this.f99181i = null;
            q0Var.subscribe(this);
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

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f99180h, cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            a(t10);
        }
    }

    public d0(io.reactivex.l<T> lVar, io.reactivex.q0<? extends T> q0Var) {
        super(lVar);
        this.f99178b = q0Var;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99178b));
    }
}