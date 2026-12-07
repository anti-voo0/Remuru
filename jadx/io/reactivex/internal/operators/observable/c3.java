package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableSequenceEqual.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c3<T> extends io.reactivex.b0<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<? extends T> f101346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<? extends T> f101347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.d<? super T, ? super T> f101348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101349d;

    /* JADX INFO: compiled from: ObservableSequenceEqual.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f101350j = -6178010334400373240L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super Boolean> f101351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.d<? super T, ? super T> f101352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.disposables.a f101353c = new io.reactivex.internal.disposables.a(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.g0<? extends T> f101354d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.g0<? extends T> f101355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final b<T>[] f101356f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f101357g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        T f101358h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        T f101359i;

        a(io.reactivex.i0<? super Boolean> i0Var, int i10, io.reactivex.g0<? extends T> g0Var, io.reactivex.g0<? extends T> g0Var2, qb.d<? super T, ? super T> dVar) {
            this.f101351a = i0Var;
            this.f101354d = g0Var;
            this.f101355e = g0Var2;
            this.f101352b = dVar;
            this.f101356f = new b[]{new b<>(this, 0, i10), new b<>(this, 1, i10)};
        }

        void a(io.reactivex.internal.queue.c<T> cVar, io.reactivex.internal.queue.c<T> cVar2) {
            this.f101357g = true;
            cVar.clear();
            cVar2.clear();
        }

        void b() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T>[] bVarArr = this.f101356f;
            b<T> bVar = bVarArr[0];
            io.reactivex.internal.queue.c<T> cVar = bVar.f101361b;
            b<T> bVar2 = bVarArr[1];
            io.reactivex.internal.queue.c<T> cVar2 = bVar2.f101361b;
            int iAddAndGet = 1;
            while (!this.f101357g) {
                boolean z10 = bVar.f101363d;
                if (z10 && (th2 = bVar.f101364e) != null) {
                    a(cVar, cVar2);
                    this.f101351a.onError(th2);
                    return;
                }
                boolean z11 = bVar2.f101363d;
                if (z11 && (th = bVar2.f101364e) != null) {
                    a(cVar, cVar2);
                    this.f101351a.onError(th);
                    return;
                }
                if (this.f101358h == null) {
                    this.f101358h = cVar.poll();
                }
                boolean z12 = this.f101358h == null;
                if (this.f101359i == null) {
                    this.f101359i = cVar2.poll();
                }
                T t10 = this.f101359i;
                boolean z13 = t10 == null;
                if (z10 && z11 && z12 && z13) {
                    this.f101351a.onNext(Boolean.TRUE);
                    this.f101351a.onComplete();
                    return;
                }
                if (z10 && z11 && z12 != z13) {
                    a(cVar, cVar2);
                    this.f101351a.onNext(Boolean.FALSE);
                    this.f101351a.onComplete();
                    return;
                }
                if (!z12 && !z13) {
                    try {
                        if (!this.f101352b.a(this.f101358h, t10)) {
                            a(cVar, cVar2);
                            this.f101351a.onNext(Boolean.FALSE);
                            this.f101351a.onComplete();
                            return;
                        }
                        this.f101358h = null;
                        this.f101359i = null;
                    } catch (Throwable th3) {
                        io.reactivex.exceptions.a.b(th3);
                        a(cVar, cVar2);
                        this.f101351a.onError(th3);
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
            return this.f101353c.b(i10, cVar);
        }

        void d() {
            b<T>[] bVarArr = this.f101356f;
            this.f101354d.b(bVarArr[0]);
            this.f101355e.b(bVarArr[1]);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101357g) {
                return;
            }
            this.f101357g = true;
            this.f101353c.dispose();
            if (getAndIncrement() == 0) {
                b<T>[] bVarArr = this.f101356f;
                bVarArr[0].f101361b.clear();
                bVarArr[1].f101361b.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101357g;
        }
    }

    /* JADX INFO: compiled from: ObservableSequenceEqual.java */
    static final class b<T> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T> f101360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.queue.c<T> f101361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f101362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f101363d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Throwable f101364e;

        b(a<T> aVar, int i10, int i11) {
            this.f101360a = aVar;
            this.f101362c = i10;
            this.f101361b = new io.reactivex.internal.queue.c<>(i11);
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101363d = true;
            this.f101360a.b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101364e = th;
            this.f101363d = true;
            this.f101360a.b();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101361b.offer(t10);
            this.f101360a.b();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f101360a.c(cVar, this.f101362c);
        }
    }

    public c3(io.reactivex.g0<? extends T> g0Var, io.reactivex.g0<? extends T> g0Var2, qb.d<? super T, ? super T> dVar, int i10) {
        this.f101346a = g0Var;
        this.f101347b = g0Var2;
        this.f101348c = dVar;
        this.f101349d = i10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super Boolean> i0Var) {
        a aVar = new a(i0Var, this.f101349d, this.f101346a, this.f101347b, this.f101348c);
        i0Var.onSubscribe(aVar);
        aVar.d();
    }
}