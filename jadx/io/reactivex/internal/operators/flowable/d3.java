package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FlowableRepeat.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d3<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99206b;

    /* JADX INFO: compiled from: FlowableRepeat.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f99207f = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.subscriptions.i f99209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final org.reactivestreams.u<? extends T> f99210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f99211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f99212e;

        a(org.reactivestreams.v<? super T> vVar, long j10, io.reactivex.internal.subscriptions.i iVar, org.reactivestreams.u<? extends T> uVar) {
            this.f99208a = vVar;
            this.f99209b = iVar;
            this.f99210c = uVar;
            this.f99211d = j10;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f99209b.e()) {
                    long j10 = this.f99212e;
                    if (j10 != 0) {
                        this.f99212e = 0L;
                        this.f99209b.g(j10);
                    }
                    this.f99210c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            long j10 = this.f99211d;
            if (j10 != Long.MAX_VALUE) {
                this.f99211d = j10 - 1;
            }
            if (j10 != 0) {
                a();
            } else {
                this.f99208a.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99208a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99212e++;
            this.f99208a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            this.f99209b.h(wVar);
        }
    }

    public d3(io.reactivex.l<T> lVar, long j10) {
        super(lVar);
        this.f99206b = j10;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.internal.subscriptions.i iVar = new io.reactivex.internal.subscriptions.i(false);
        vVar.onSubscribe(iVar);
        long j10 = this.f99206b;
        new a(vVar, j10 != Long.MAX_VALUE ? j10 - 1 : Long.MAX_VALUE, iVar, this.f98956a).a();
    }
}