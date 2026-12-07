package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: FlowableTake.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99213b;

    /* JADX INFO: compiled from: FlowableTake.java */
    static final class a<T> extends AtomicBoolean implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f99214f = -5636543848937116287L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f99217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f99218d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f99219e;

        a(org.reactivestreams.v<? super T> vVar, long j10) {
            this.f99215a = vVar;
            this.f99216b = j10;
            this.f99219e = j10;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99218d.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99217c) {
                return;
            }
            this.f99217c = true;
            this.f99215a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99217c) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99217c = true;
            this.f99218d.cancel();
            this.f99215a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99217c) {
                return;
            }
            long j10 = this.f99219e;
            long j11 = j10 - 1;
            this.f99219e = j11;
            if (j10 > 0) {
                boolean z10 = j11 == 0;
                this.f99215a.onNext(t10);
                if (z10) {
                    this.f99218d.cancel();
                    onComplete();
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99218d, wVar)) {
                this.f99218d = wVar;
                if (this.f99216b != 0) {
                    this.f99215a.onSubscribe(this);
                    return;
                }
                wVar.cancel();
                this.f99217c = true;
                io.reactivex.internal.subscriptions.g.a(this.f99215a);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                if (get() || !compareAndSet(false, true) || j10 < this.f99216b) {
                    this.f99218d.request(j10);
                } else {
                    this.f99218d.request(Long.MAX_VALUE);
                }
            }
        }
    }

    public d4(io.reactivex.l<T> lVar, long j10) {
        super(lVar);
        this.f99213b = j10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f99213b));
    }
}