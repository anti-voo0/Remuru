package io.reactivex.internal.operators.flowable;

import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableBufferBoundarySupplier.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p<T, U extends Collection<? super T>, B> extends io.reactivex.internal.operators.flowable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Callable<? extends org.reactivestreams.u<B>> f99907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Callable<U> f99908c;

    /* JADX INFO: compiled from: FlowableBufferBoundarySupplier.java */
    static final class a<T, U extends Collection<? super T>, B> extends io.reactivex.subscribers.b<B> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, U, B> f99909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f99910c;

        a(b<T, U, B> bVar) {
            this.f99909b = bVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99910c) {
                return;
            }
            this.f99910c = true;
            this.f99909b.l();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99910c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99910c = true;
                this.f99909b.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(B b10) {
            if (this.f99910c) {
                return;
            }
            this.f99910c = true;
            dispose();
            this.f99909b.l();
        }
    }

    /* JADX INFO: compiled from: FlowableBufferBoundarySupplier.java */
    static final class b<T, U extends Collection<? super T>, B> extends io.reactivex.internal.subscribers.n<T, U, U> implements io.reactivex.q<T>, org.reactivestreams.w, io.reactivex.disposables.c {
        final Callable<U> D2;
        final Callable<? extends org.reactivestreams.u<B>> E2;
        org.reactivestreams.w F2;
        final AtomicReference<io.reactivex.disposables.c> G2;
        U H2;

        b(org.reactivestreams.v<? super U> vVar, Callable<U> callable, Callable<? extends org.reactivestreams.u<B>> callable2) {
            super(vVar, new io.reactivex.internal.queue.a());
            this.G2 = new AtomicReference<>();
            this.D2 = callable;
            this.E2 = callable2;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.A2) {
                return;
            }
            this.A2 = true;
            this.F2.cancel();
            k();
            if (b()) {
                this.f103263z2.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.F2.cancel();
            k();
        }

        @Override // io.reactivex.internal.subscribers.n, io.reactivex.internal.util.u
        public /* bridge */ /* synthetic */ boolean e(org.reactivestreams.v vVar, Object obj) {
            j(vVar, (Collection) obj);
            return true;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.G2.get() == io.reactivex.internal.disposables.d.DISPOSED;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public boolean j(org.reactivestreams.v<? super U> vVar, U u10) {
            this.f103262y2.onNext((Object) u10);
            return true;
        }

        void k() {
            io.reactivex.internal.disposables.d.a(this.G2);
        }

        void l() {
            try {
                U uCall = this.D2.call();
                io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                U u10 = uCall;
                try {
                    org.reactivestreams.u<B> uVarCall = this.E2.call();
                    io.reactivex.internal.functions.b.g(uVarCall, "The boundary publisher supplied is null");
                    org.reactivestreams.u<B> uVar = uVarCall;
                    a aVar = new a(this);
                    if (io.reactivex.internal.disposables.d.c(this.G2, aVar)) {
                        synchronized (this) {
                            try {
                                U u11 = this.H2;
                                if (u11 == null) {
                                    return;
                                }
                                this.H2 = u10;
                                uVar.subscribe(aVar);
                                g(u11, false, this);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.A2 = true;
                    this.F2.cancel();
                    this.f103262y2.onError(th2);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                cancel();
                this.f103262y2.onError(th3);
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
                org.reactivestreams.v<? super V> vVar = this.f103262y2;
                try {
                    U uCall = this.D2.call();
                    io.reactivex.internal.functions.b.g(uCall, "The buffer supplied is null");
                    this.H2 = uCall;
                    try {
                        org.reactivestreams.u<B> uVarCall = this.E2.call();
                        io.reactivex.internal.functions.b.g(uVarCall, "The boundary publisher supplied is null");
                        org.reactivestreams.u<B> uVar = uVarCall;
                        a aVar = new a(this);
                        this.G2.set(aVar);
                        vVar.onSubscribe(this);
                        if (this.A2) {
                            return;
                        }
                        wVar.request(Long.MAX_VALUE);
                        uVar.subscribe(aVar);
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.A2 = true;
                        wVar.cancel();
                        io.reactivex.internal.subscriptions.g.b(th, vVar);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.A2 = true;
                    wVar.cancel();
                    io.reactivex.internal.subscriptions.g.b(th2, vVar);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            i(j10);
        }
    }

    public p(io.reactivex.l<T> lVar, Callable<? extends org.reactivestreams.u<B>> callable, Callable<U> callable2) {
        super(lVar);
        this.f99907b = callable;
        this.f99908c = callable2;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super U> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new b(new io.reactivex.subscribers.e(vVar, false), this.f99908c, this.f99907b));
    }
}