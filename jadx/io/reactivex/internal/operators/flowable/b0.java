package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableConcatWithCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.i f99034b;

    public b0(io.reactivex.l<T> lVar, io.reactivex.i iVar) {
        super(lVar);
        this.f99034b = iVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99034b));
    }

    /* JADX INFO: compiled from: FlowableConcatWithCompletable.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.q<T>, io.reactivex.f, org.reactivestreams.w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99035e = -7346385463600070225L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f99037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.i f99038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f99039d;

        a(org.reactivestreams.v<? super T> vVar, io.reactivex.i iVar) {
            this.f99036a = vVar;
            this.f99038c = iVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99037b.cancel();
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99039d) {
                this.f99036a.onComplete();
                return;
            }
            this.f99039d = true;
            this.f99037b = io.reactivex.internal.subscriptions.j.CANCELLED;
            io.reactivex.i iVar = this.f99038c;
            this.f99038c = null;
            iVar.subscribe(this);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99036a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99036a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99037b, wVar)) {
                this.f99037b = wVar;
                this.f99036a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f99037b.request(j10);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }
    }
}