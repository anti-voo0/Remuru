package io.reactivex.internal.operators.flowable;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: FlowableBufferExactBoundary.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q<T, U extends Collection<? super T>, B> extends io.reactivex.internal.operators.flowable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<B> f100005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<U> f100006c;

    /* JADX INFO: compiled from: FlowableBufferExactBoundary.java */
    static final class a<T, U extends Collection<? super T>, B> extends io.reactivex.subscribers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, U, B> f100007b;

        a(b<T, U, B> bVar) {
            this.f100007b = bVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100007b.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100007b.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(B b10) {
            this.f100007b.k();
        }
    }

    /* JADX INFO: compiled from: FlowableBufferExactBoundary.java */
    static final class b<T, U extends Collection<? super T>, B> extends io.reactivex.internal.subscribers.n<T, U, U> implements io.reactivex.q<T>, org.reactivestreams.w, io.reactivex.disposables.c {
        final Callable<U> D2;
        final org.reactivestreams.u<B> E2;
        org.reactivestreams.w F2;
        io.reactivex.disposables.c G2;
        U H2;

        b(org.reactivestreams.v<? super U> vVar, Callable<U> callable, org.reactivestreams.u<B> uVar) {
            super(vVar, new io.reactivex.internal.queue.a());
            this.D2 = callable;
            this.E2 = uVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.A2) {
                return;
            }
            this.A2 = true;
            this.G2.dispose();
            this.F2.cancel();
            if (b()) {
                this.f103263z2.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            cancel();
        }

        @Override // io.reactivex.internal.subscribers.n, io.reactivex.internal.util.u
        public /* bridge */ /* synthetic */ boolean e(org.reactivestreams.v vVar, Object obj) {
            j(vVar, (Collection) obj);
            return true;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.A2;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public boolean j(org.reactivestreams.v<? super U> vVar, U u10) {
            this.f103262y2.onNext((Object) u10);
            return true;
        }

        void k() {
            try {
                U uCall = this.D2.call();
                io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                U u10 = uCall;
                synchronized (this) {
                    try {
                        U u11 = this.H2;
                        if (u11 == null) {
                            return;
                        }
                        this.H2 = u10;
                        g(u11, false, this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                cancel();
                this.f103262y2.onError(th2);
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            synchronized (this) {
                try {
                    U u10 = this.H2;
                    if (u10 == null) {
                        return;
                    }
                    this.H2 = null;
                    this.f103263z2.offer(u10);
                    this.B2 = true;
                    if (b()) {
                        io.reactivex.internal.util.v.e(this.f103263z2, this.f103262y2, false, this, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            cancel();
            this.f103262y2.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            synchronized (this) {
                try {
                    U u10 = this.H2;
                    if (u10 == null) {
                        return;
                    }
                    u10.add(t10);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.F2, wVar)) {
                this.F2 = wVar;
                try {
                    U uCall = this.D2.call();
                    io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                    this.H2 = uCall;
                    a aVar = new a(this);
                    this.G2 = aVar;
                    this.f103262y2.onSubscribe(this);
                    if (this.A2) {
                        return;
                    }
                    wVar.request(Long.MAX_VALUE);
                    this.E2.subscribe(aVar);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.A2 = true;
                    wVar.cancel();
                    io.reactivex.internal.subscriptions.g.b(th, this.f103262y2);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            i(j10);
        }
    }

    public q(io.reactivex.l<T> lVar, org.reactivestreams.u<B> uVar, Callable<U> callable) {
        super(lVar);
        this.f100005b = uVar;
        this.f100006c = callable;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super U> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new b(new io.reactivex.subscribers.e(vVar, false), this.f100006c, this.f100005b));
    }
}