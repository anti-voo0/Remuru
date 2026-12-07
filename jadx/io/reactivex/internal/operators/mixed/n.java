package io.reactivex.internal.operators.mixed;

import io.reactivex.b0;
import io.reactivex.i0;
import io.reactivex.n0;
import io.reactivex.q0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableConcatMapSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n<T, R> extends b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<T> f101150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends q0<? extends R>> f101151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.internal.util.j f101152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101153d;

    /* JADX INFO: compiled from: ObservableConcatMapSingle.java */
    static final class a<T, R> extends AtomicInteger implements i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f101154l = -9140123220065488293L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f101155m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final int f101156n = 1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final int f101157o = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0<? super R> f101158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends q0<? extends R>> f101159b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.util.c f101160c = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final C1105a<R> f101161d = new C1105a<>(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final rb.n<T> f101162e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.util.j f101163f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        io.reactivex.disposables.c f101164g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f101165h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f101166i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        R f101167j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile int f101168k;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableConcatMapSingle.java */
        static final class C1105a<R> extends AtomicReference<io.reactivex.disposables.c> implements n0<R> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101169b = -3051469169682093892L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, R> f101170a;

            C1105a(a<?, R> aVar) {
                this.f101170a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.n0
            public void onError(Throwable th) {
                this.f101170a.b(th);
            }

            @Override // io.reactivex.n0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.c(this, cVar);
            }

            @Override // io.reactivex.n0
            public void onSuccess(R r10) {
                this.f101170a.c(r10);
            }
        }

        a(i0<? super R> i0Var, qb.o<? super T, ? extends q0<? extends R>> oVar, int i10, io.reactivex.internal.util.j jVar) {
            this.f101158a = i0Var;
            this.f101159b = oVar;
            this.f101163f = jVar;
            this.f101162e = new io.reactivex.internal.queue.c(i10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
        
            r2.clear();
            r10.f101167j = null;
            r0.onError(io.reactivex.internal.util.k.c(r3));
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            i0<? super R> i0Var = this.f101158a;
            io.reactivex.internal.util.j jVar = this.f101163f;
            rb.n<T> nVar = this.f101162e;
            io.reactivex.internal.util.c cVar = this.f101160c;
            int iAddAndGet = 1;
            while (true) {
                if (!this.f101166i) {
                    int i10 = this.f101168k;
                    if (cVar.get() != null && (jVar == io.reactivex.internal.util.j.IMMEDIATE || (jVar == io.reactivex.internal.util.j.BOUNDARY && i10 == 0))) {
                        break;
                    }
                    if (i10 == 0) {
                        boolean z10 = this.f101165h;
                        T tPoll = nVar.poll();
                        boolean z11 = tPoll == null;
                        if (z10 && z11) {
                            Throwable thC = io.reactivex.internal.util.k.c(cVar);
                            if (thC == null) {
                                i0Var.onComplete();
                                return;
                            } else {
                                i0Var.onError(thC);
                                return;
                            }
                        }
                        if (!z11) {
                            try {
                                q0<? extends R> q0VarApply = this.f101159b.apply(tPoll);
                                io.reactivex.internal.functions.b.g(q0VarApply, "The mapper returned a null SingleSource");
                                q0<? extends R> q0Var = q0VarApply;
                                this.f101168k = 1;
                                q0Var.subscribe(this.f101161d);
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                this.f101164g.dispose();
                                nVar.clear();
                                io.reactivex.internal.util.k.a(cVar, th);
                                i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                                return;
                            }
                        }
                    } else if (i10 == 2) {
                        R r10 = this.f101167j;
                        this.f101167j = null;
                        i0Var.onNext(r10);
                        this.f101168k = 0;
                    }
                } else {
                    nVar.clear();
                    this.f101167j = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        void b(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101160c;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101163f != io.reactivex.internal.util.j.END) {
                this.f101164g.dispose();
            }
            this.f101168k = 0;
            a();
        }

        void c(R r10) {
            this.f101167j = r10;
            this.f101168k = 2;
            a();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101166i = true;
            this.f101164g.dispose();
            C1105a<R> c1105a = this.f101161d;
            c1105a.getClass();
            io.reactivex.internal.disposables.d.a(c1105a);
            if (getAndIncrement() == 0) {
                this.f101162e.clear();
                this.f101167j = null;
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101166i;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101165h = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101160c;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101163f == io.reactivex.internal.util.j.IMMEDIATE) {
                C1105a<R> c1105a = this.f101161d;
                c1105a.getClass();
                io.reactivex.internal.disposables.d.a(c1105a);
            }
            this.f101165h = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101162e.offer(t10);
            a();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101164g, cVar)) {
                this.f101164g = cVar;
                this.f101158a.onSubscribe(this);
            }
        }
    }

    public n(b0<T> b0Var, qb.o<? super T, ? extends q0<? extends R>> oVar, io.reactivex.internal.util.j jVar, int i10) {
        this.f101150a = b0Var;
        this.f101151b = oVar;
        this.f101152c = jVar;
        this.f101153d = i10;
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super R> i0Var) {
        if (r.c(this.f101150a, this.f101151b, i0Var)) {
            return;
        }
        this.f101150a.b(new a(i0Var, this.f101151b, this.f101153d, this.f101152c));
    }
}