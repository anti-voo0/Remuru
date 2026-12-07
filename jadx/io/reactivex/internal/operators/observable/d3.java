package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableSequenceEqualSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d3<T> extends io.reactivex.k0<Boolean> implements rb.d<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<? extends T> f101402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<? extends T> f101403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.d<? super T, ? super T> f101404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101405d;

    /* JADX INFO: compiled from: ObservableSequenceEqualSingle.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f101406j = -6178010334400373240L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Boolean> f101407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.d<? super T, ? super T> f101408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.disposables.a f101409c = new io.reactivex.internal.disposables.a(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.g0<? extends T> f101410d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.g0<? extends T> f101411e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final b<T>[] f101412f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f101413g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        T f101414h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        T f101415i;

        a(io.reactivex.n0<? super Boolean> n0Var, int i10, io.reactivex.g0<? extends T> g0Var, io.reactivex.g0<? extends T> g0Var2, qb.d<? super T, ? super T> dVar) {
            this.f101407a = n0Var;
            this.f101410d = g0Var;
            this.f101411e = g0Var2;
            this.f101408b = dVar;
            this.f101412f = new b[]{new b<>(this, 0, i10), new b<>(this, 1, i10)};
        }

        void a(io.reactivex.internal.queue.c<T> cVar, io.reactivex.internal.queue.c<T> cVar2) {
            this.f101413g = true;
            cVar.clear();
            cVar2.clear();
        }

        void b() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T>[] bVarArr = this.f101412f;
            b<T> bVar = bVarArr[0];
            io.reactivex.internal.queue.c<T> cVar = bVar.f101417b;
            b<T> bVar2 = bVarArr[1];
            io.reactivex.internal.queue.c<T> cVar2 = bVar2.f101417b;
            int iAddAndGet = 1;
            while (!this.f101413g) {
                boolean z10 = bVar.f101419d;
                if (z10 && (th2 = bVar.f101420e) != null) {
                    a(cVar, cVar2);
                    this.f101407a.onError(th2);
                    return;
                }
                boolean z11 = bVar2.f101419d;
                if (z11 && (th = bVar2.f101420e) != null) {
                    a(cVar, cVar2);
                    this.f101407a.onError(th);
                    return;
                }
                if (this.f101414h == null) {
                    this.f101414h = cVar.poll();
                }
                boolean z12 = this.f101414h == null;
                if (this.f101415i == null) {
                    this.f101415i = cVar2.poll();
                }
                T t10 = this.f101415i;
                boolean z13 = t10 == null;
                if (z10 && z11 && z12 && z13) {
                    this.f101407a.onSuccess(Boolean.TRUE);
                    return;
                }
                if (z10 && z11 && z12 != z13) {
                    a(cVar, cVar2);
                    this.f101407a.onSuccess(Boolean.FALSE);
                    return;
                }
                if (!z12 && !z13) {
                    try {
                        if (!this.f101408b.a(this.f101414h, t10)) {
                            a(cVar, cVar2);
                            this.f101407a.onSuccess(Boolean.FALSE);
                            return;
                        } else {
                            this.f101414h = null;
                            this.f101415i = null;
                        }
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        a(cVar, cVar2);
                        this.f101407a.onError(th3);
                        return;
                    }
                }
                if (z12 || z13) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.clear();
            cVar2.clear();
        }

        boolean c(io.reactivex.disposables.c cVar, int i10) {
            return this.f101409c.b(i10, cVar);
        }

        void d() {
            b<T>[] bVarArr = this.f101412f;
            this.f101410d.b(bVarArr[0]);
            this.f101411e.b(bVarArr[1]);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101413g) {
                return;
            }
            this.f101413g = true;
            this.f101409c.dispose();
            if (getAndIncrement() == 0) {
                b<T>[] bVarArr = this.f101412f;
                bVarArr[0].f101417b.clear();
                bVarArr[1].f101417b.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101413g;
        }
    }

    /* JADX INFO: compiled from: ObservableSequenceEqualSingle.java */
    static final class b<T> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T> f101416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.queue.c<T> f101417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f101418c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f101419d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Throwable f101420e;

        b(a<T> aVar, int i10, int i11) {
            this.f101416a = aVar;
            this.f101418c = i10;
            this.f101417b = new io.reactivex.internal.queue.c<>(i11);
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101419d = true;
            this.f101416a.b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101420e = th;
            this.f101419d = true;
            this.f101416a.b();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101417b.offer(t10);
            this.f101416a.b();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f101416a.c(cVar, this.f101418c);
        }
    }

    public d3(io.reactivex.g0<? extends T> g0Var, io.reactivex.g0<? extends T> g0Var2, qb.d<? super T, ? super T> dVar, int i10) {
        this.f101402a = g0Var;
        this.f101403b = g0Var2;
        this.f101404c = dVar;
        this.f101405d = i10;
    }

    @Override // rb.d
    public io.reactivex.b0<Boolean> a() {
        return io.reactivex.plugins.a.R(new c3(this.f101402a, this.f101403b, this.f101404c, this.f101405d));
    }

    @Override // io.reactivex.k0
    public void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        a aVar = new a(n0Var, this.f101405d, this.f101402a, this.f101403b, this.f101404c);
        n0Var.onSubscribe(aVar);
        aVar.d();
    }
}