package io.reactivex.internal.operators.flowable;

import io.reactivex.j0;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableSubscribeOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a4<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f99002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f99003c;

    /* JADX INFO: compiled from: FlowableSubscribeOn.java */
    static final class a<T> extends AtomicReference<Thread> implements io.reactivex.q<T>, org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99004g = 8094547886072529208L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j0.c f99006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99007c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f99008d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f99009e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        org.reactivestreams.u<T> f99010f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.a4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableSubscribeOn.java */
        static final class RunnableC1071a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final org.reactivestreams.w f99011a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final long f99012b;

            RunnableC1071a(org.reactivestreams.w wVar, long j10) {
                this.f99011a = wVar;
                this.f99012b = j10;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f99011a.request(this.f99012b);
            }
        }

        a(org.reactivestreams.v<? super T> vVar, j0.c cVar, org.reactivestreams.u<T> uVar, boolean z10) {
            this.f99005a = vVar;
            this.f99006b = cVar;
            this.f99010f = uVar;
            this.f99009e = !z10;
        }

        void a(long j10, org.reactivestreams.w wVar) {
            if (this.f99009e || Thread.currentThread() == get()) {
                wVar.request(j10);
            } else {
                this.f99006b.b(new RunnableC1071a(wVar, j10));
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f99007c);
            this.f99006b.dispose();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99005a.onComplete();
            this.f99006b.dispose();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99005a.onError(th);
            this.f99006b.dispose();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99005a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this.f99007c, wVar)) {
                long andSet = this.f99008d.getAndSet(0L);
                if (andSet != 0) {
                    a(andSet, wVar);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                org.reactivestreams.w wVar = this.f99007c.get();
                if (wVar != null) {
                    a(j10, wVar);
                    return;
                }
                io.reactivex.internal.util.d.a(this.f99008d, j10);
                org.reactivestreams.w wVar2 = this.f99007c.get();
                if (wVar2 != null) {
                    long andSet = this.f99008d.getAndSet(0L);
                    if (andSet != 0) {
                        a(andSet, wVar2);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            org.reactivestreams.u<T> uVar = this.f99010f;
            this.f99010f = null;
            uVar.subscribe(this);
        }
    }

    public a4(io.reactivex.l<T> lVar, io.reactivex.j0 j0Var, boolean z10) {
        super(lVar);
        this.f99002b = j0Var;
        this.f99003c = z10;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        j0.c cVarD = this.f99002b.d();
        a aVar = new a(vVar, cVarD, this.f98956a, this.f99003c);
        vVar.onSubscribe(aVar);
        cVarD.b(aVar);
    }
}