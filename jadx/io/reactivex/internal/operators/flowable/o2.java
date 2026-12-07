package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableOnBackpressureError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: compiled from: FlowableOnBackpressureError.java */
    static final class a<T> extends AtomicLong implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f99868d = -3176480756392482682L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f99870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f99871c;

        a(org.reactivestreams.v<? super T> vVar) {
            this.f99869a = vVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99870b.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99871c) {
                return;
            }
            this.f99871c = true;
            this.f99869a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99871c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99871c = true;
                this.f99869a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99871c) {
                return;
            }
            if (get() != 0) {
                this.f99869a.onNext(t10);
                io.reactivex.internal.util.d.e(this, 1L);
            } else {
                this.f99870b.cancel();
                onError(new MissingBackpressureException("could not emit value due to lack of requests"));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99870b, wVar)) {
                this.f99870b = wVar;
                this.f99869a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this, j10);
            }
        }
    }

    public o2(io.reactivex.l<T> lVar) {
        super(lVar);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar));
    }
}