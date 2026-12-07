package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.p3;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FlowableSequenceEqualSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q3<T> extends io.reactivex.k0<Boolean> implements rb.b<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f100022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f100023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.d<? super T, ? super T> f100024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f100025d;

    /* JADX INFO: compiled from: FlowableSequenceEqualSingle.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.disposables.c, p3.b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f100026h = -6178010334400373240L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Boolean> f100027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.d<? super T, ? super T> f100028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final p3.c<T> f100029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final p3.c<T> f100030d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.util.c f100031e = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        T f100032f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        T f100033g;

        a(io.reactivex.n0<? super Boolean> n0Var, int i10, qb.d<? super T, ? super T> dVar) {
            this.f100027a = n0Var;
            this.f100028b = dVar;
            this.f100029c = new p3.c<>(this, i10);
            this.f100030d = new p3.c<>(this, i10);
        }

        @Override // io.reactivex.internal.operators.flowable.p3.b
        public void a(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f100031e;
            cVar.getClass();
            if (io.reactivex.internal.util.k.a(cVar, th)) {
                b();
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.p3.b
        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                rb.o oVar = this.f100029c.f99976e;
                rb.o oVar2 = this.f100030d.f99976e;
                if (oVar != null && oVar2 != null) {
                    while (!isDisposed()) {
                        if (this.f100031e.get() != null) {
                            c();
                            io.reactivex.n0<? super Boolean> n0Var = this.f100027a;
                            io.reactivex.internal.util.c cVar = this.f100031e;
                            cVar.getClass();
                            n0Var.onError(io.reactivex.internal.util.k.c(cVar));
                            return;
                        }
                        boolean z10 = this.f100029c.f99977f;
                        T t10 = this.f100032f;
                        if (t10 == null) {
                            try {
                                t10 = (T) oVar.poll();
                                this.f100032f = t10;
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                c();
                                io.reactivex.internal.util.c cVar2 = this.f100031e;
                                cVar2.getClass();
                                io.reactivex.internal.util.k.a(cVar2, th);
                                io.reactivex.n0<? super Boolean> n0Var2 = this.f100027a;
                                io.reactivex.internal.util.c cVar3 = this.f100031e;
                                cVar3.getClass();
                                n0Var2.onError(io.reactivex.internal.util.k.c(cVar3));
                                return;
                            }
                        }
                        boolean z11 = t10 == null;
                        boolean z12 = this.f100030d.f99977f;
                        T t11 = this.f100033g;
                        if (t11 == null) {
                            try {
                                t11 = (T) oVar2.poll();
                                this.f100033g = t11;
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.b(th2);
                                c();
                                io.reactivex.internal.util.c cVar4 = this.f100031e;
                                cVar4.getClass();
                                io.reactivex.internal.util.k.a(cVar4, th2);
                                io.reactivex.n0<? super Boolean> n0Var3 = this.f100027a;
                                io.reactivex.internal.util.c cVar5 = this.f100031e;
                                cVar5.getClass();
                                n0Var3.onError(io.reactivex.internal.util.k.c(cVar5));
                                return;
                            }
                        }
                        boolean z13 = t11 == null;
                        if (z10 && z12 && z11 && z13) {
                            this.f100027a.onSuccess(Boolean.TRUE);
                            return;
                        }
                        if (z10 && z12 && z11 != z13) {
                            c();
                            this.f100027a.onSuccess(Boolean.FALSE);
                            return;
                        }
                        if (!z11 && !z13) {
                            try {
                                if (!this.f100028b.a(t10, t11)) {
                                    c();
                                    this.f100027a.onSuccess(Boolean.FALSE);
                                    return;
                                } else {
                                    this.f100032f = null;
                                    this.f100033g = null;
                                    this.f100029c.c();
                                    this.f100030d.c();
                                }
                            } catch (Throwable th3) {
                                io.reactivex.exceptions.a.b(th3);
                                c();
                                io.reactivex.internal.util.c cVar6 = this.f100031e;
                                cVar6.getClass();
                                io.reactivex.internal.util.k.a(cVar6, th3);
                                io.reactivex.n0<? super Boolean> n0Var4 = this.f100027a;
                                io.reactivex.internal.util.c cVar7 = this.f100031e;
                                cVar7.getClass();
                                n0Var4.onError(io.reactivex.internal.util.k.c(cVar7));
                                return;
                            }
                        }
                    }
                    this.f100029c.b();
                    this.f100030d.b();
                    return;
                }
                if (isDisposed()) {
                    this.f100029c.b();
                    this.f100030d.b();
                    return;
                } else if (this.f100031e.get() != null) {
                    c();
                    io.reactivex.n0<? super Boolean> n0Var5 = this.f100027a;
                    io.reactivex.internal.util.c cVar8 = this.f100031e;
                    cVar8.getClass();
                    n0Var5.onError(io.reactivex.internal.util.k.c(cVar8));
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        void c() {
            p3.c<T> cVar = this.f100029c;
            cVar.getClass();
            io.reactivex.internal.subscriptions.j.a(cVar);
            this.f100029c.b();
            p3.c<T> cVar2 = this.f100030d;
            cVar2.getClass();
            io.reactivex.internal.subscriptions.j.a(cVar2);
            this.f100030d.b();
        }

        void d(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2) {
            uVar.subscribe(this.f100029c);
            uVar2.subscribe(this.f100030d);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            p3.c<T> cVar = this.f100029c;
            cVar.getClass();
            io.reactivex.internal.subscriptions.j.a(cVar);
            p3.c<T> cVar2 = this.f100030d;
            cVar2.getClass();
            io.reactivex.internal.subscriptions.j.a(cVar2);
            if (getAndIncrement() == 0) {
                this.f100029c.b();
                this.f100030d.b();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100029c.get() == io.reactivex.internal.subscriptions.j.CANCELLED;
        }
    }

    public q3(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, qb.d<? super T, ? super T> dVar, int i10) {
        this.f100022a = uVar;
        this.f100023b = uVar2;
        this.f100024c = dVar;
        this.f100025d = i10;
    }

    @Override // rb.b
    public io.reactivex.l<Boolean> c() {
        return io.reactivex.plugins.a.P(new p3(this.f100022a, this.f100023b, this.f100024c, this.f100025d));
    }

    @Override // io.reactivex.k0
    public void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        a aVar = new a(n0Var, this.f100025d, this.f100024c);
        n0Var.onSubscribe(aVar);
        aVar.d(this.f100022a, this.f100023b);
    }
}