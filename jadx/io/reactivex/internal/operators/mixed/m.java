package io.reactivex.internal.operators.mixed;

import io.reactivex.b0;
import io.reactivex.i0;
import io.reactivex.v;
import io.reactivex.y;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableConcatMapMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m<T, R> extends b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<T> f101129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends y<? extends R>> f101130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.internal.util.j f101131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101132d;

    /* JADX INFO: compiled from: ObservableConcatMapMaybe.java */
    static final class a<T, R> extends AtomicInteger implements i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f101133l = -9140123220065488293L;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f101134m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final int f101135n = 1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final int f101136o = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0<? super R> f101137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends y<? extends R>> f101138b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.util.c f101139c = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final C1104a<R> f101140d = new C1104a<>(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final rb.n<T> f101141e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.util.j f101142f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        io.reactivex.disposables.c f101143g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f101144h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f101145i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        R f101146j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile int f101147k;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableConcatMapMaybe.java */
        static final class C1104a<R> extends AtomicReference<io.reactivex.disposables.c> implements v<R> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101148b = -3051469169682093892L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, R> f101149a;

            C1104a(a<?, R> aVar) {
                this.f101149a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.v
            public void onComplete() {
                this.f101149a.b();
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                this.f101149a.c(th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.c(this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(R r10) {
                this.f101149a.d(r10);
            }
        }

        a(i0<? super R> i0Var, qb.o<? super T, ? extends y<? extends R>> oVar, int i10, io.reactivex.internal.util.j jVar) {
            this.f101137a = i0Var;
            this.f101138b = oVar;
            this.f101142f = jVar;
            this.f101141e = new io.reactivex.internal.queue.c(i10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
        
            r2.clear();
            r10.f101146j = null;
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
            i0<? super R> i0Var = this.f101137a;
            io.reactivex.internal.util.j jVar = this.f101142f;
            rb.n<T> nVar = this.f101141e;
            io.reactivex.internal.util.c cVar = this.f101139c;
            int iAddAndGet = 1;
            while (true) {
                if (!this.f101145i) {
                    int i10 = this.f101147k;
                    if (cVar.get() != null && (jVar == io.reactivex.internal.util.j.IMMEDIATE || (jVar == io.reactivex.internal.util.j.BOUNDARY && i10 == 0))) {
                        break;
                    }
                    if (i10 == 0) {
                        boolean z10 = this.f101144h;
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
                                y<? extends R> yVarApply = this.f101138b.apply(tPoll);
                                io.reactivex.internal.functions.b.g(yVarApply, "The mapper returned a null MaybeSource");
                                y<? extends R> yVar = yVarApply;
                                this.f101147k = 1;
                                yVar.subscribe(this.f101140d);
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                this.f101143g.dispose();
                                nVar.clear();
                                io.reactivex.internal.util.k.a(cVar, th);
                                i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                                return;
                            }
                        }
                    } else if (i10 == 2) {
                        R r10 = this.f101146j;
                        this.f101146j = null;
                        i0Var.onNext(r10);
                        this.f101147k = 0;
                    }
                } else {
                    nVar.clear();
                    this.f101146j = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        void b() {
            this.f101147k = 0;
            a();
        }

        void c(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101139c;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101142f != io.reactivex.internal.util.j.END) {
                this.f101143g.dispose();
            }
            this.f101147k = 0;
            a();
        }

        void d(R r10) {
            this.f101146j = r10;
            this.f101147k = 2;
            a();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101145i = true;
            this.f101143g.dispose();
            C1104a<R> c1104a = this.f101140d;
            c1104a.getClass();
            io.reactivex.internal.disposables.d.a(c1104a);
            if (getAndIncrement() == 0) {
                this.f101141e.clear();
                this.f101146j = null;
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101145i;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101144h = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101139c;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101142f == io.reactivex.internal.util.j.IMMEDIATE) {
                C1104a<R> c1104a = this.f101140d;
                c1104a.getClass();
                io.reactivex.internal.disposables.d.a(c1104a);
            }
            this.f101144h = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101141e.offer(t10);
            a();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101143g, cVar)) {
                this.f101143g = cVar;
                this.f101137a.onSubscribe(this);
            }
        }
    }

    public m(b0<T> b0Var, qb.o<? super T, ? extends y<? extends R>> oVar, io.reactivex.internal.util.j jVar, int i10) {
        this.f101129a = b0Var;
        this.f101130b = oVar;
        this.f101131c = jVar;
        this.f101132d = i10;
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super R> i0Var) {
        if (r.b(this.f101129a, this.f101130b, i0Var)) {
            return;
        }
        this.f101129a.b(new a(i0Var, this.f101130b, this.f101132d, this.f101131c));
    }
}