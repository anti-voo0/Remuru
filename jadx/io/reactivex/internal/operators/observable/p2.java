package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableRefCount.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p2<T> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.observables.a<T> f102029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f102030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f102031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f102032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.j0 f102033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    a f102034f;

    /* JADX INFO: compiled from: ObservableRefCount.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements Runnable, qb.g<io.reactivex.disposables.c> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f102035f = -4552101107598366241L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p2<?> f102036a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f102037b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f102038c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f102039d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f102040e;

        a(p2<?> p2Var) {
            this.f102036a = p2Var;
        }

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.c cVar) throws Exception {
            io.reactivex.internal.disposables.d.c(this, cVar);
            synchronized (this.f102036a) {
                try {
                    if (this.f102040e) {
                        ((io.reactivex.internal.disposables.g) this.f102036a.f102029a).c(cVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f102036a.l8(this);
        }
    }

    /* JADX INFO: compiled from: ObservableRefCount.java */
    static final class b<T> extends AtomicBoolean implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102041e = -7419642935409022375L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102042a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p2<T> f102043b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a f102044c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f102045d;

        b(io.reactivex.i0<? super T> i0Var, p2<T> p2Var, a aVar) {
            this.f102042a = i0Var;
            this.f102043b = p2Var;
            this.f102044c = aVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102045d.dispose();
            if (compareAndSet(false, true)) {
                this.f102043b.h8(this.f102044c);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102045d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.f102043b.k8(this.f102044c);
                this.f102042a.onComplete();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (!compareAndSet(false, true)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102043b.k8(this.f102044c);
                this.f102042a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102042a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102045d, cVar)) {
                this.f102045d = cVar;
                this.f102042a.onSubscribe(this);
            }
        }
    }

    public p2(io.reactivex.observables.a<T> aVar) {
        this(aVar, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        a aVar;
        boolean z10;
        io.reactivex.disposables.c cVar;
        synchronized (this) {
            try {
                aVar = this.f102034f;
                if (aVar == null) {
                    aVar = new a(this);
                    this.f102034f = aVar;
                }
                long j10 = aVar.f102038c;
                if (j10 == 0 && (cVar = aVar.f102037b) != null) {
                    cVar.dispose();
                }
                long j11 = j10 + 1;
                aVar.f102038c = j11;
                if (aVar.f102039d || j11 != this.f102030b) {
                    z10 = false;
                } else {
                    z10 = true;
                    aVar.f102039d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f102029a.b(new b(i0Var, this, aVar));
        if (z10) {
            this.f102029a.l8(aVar);
        }
    }

    void h8(a aVar) {
        synchronized (this) {
            try {
                a aVar2 = this.f102034f;
                if (aVar2 != null && aVar2 == aVar) {
                    long j10 = aVar.f102038c - 1;
                    aVar.f102038c = j10;
                    if (j10 == 0 && aVar.f102039d) {
                        if (this.f102031c == 0) {
                            l8(aVar);
                            return;
                        }
                        io.reactivex.internal.disposables.h hVar = new io.reactivex.internal.disposables.h();
                        aVar.f102037b = hVar;
                        io.reactivex.internal.disposables.d.c(hVar, this.f102033e.g(aVar, this.f102031c, this.f102032d));
                    }
                }
            } finally {
            }
        }
    }

    void i8(a aVar) {
        io.reactivex.disposables.c cVar = aVar.f102037b;
        if (cVar != null) {
            cVar.dispose();
            aVar.f102037b = null;
        }
    }

    void j8(a aVar) {
        io.reactivex.observables.a<T> aVar2 = this.f102029a;
        if (aVar2 instanceof io.reactivex.disposables.c) {
            ((io.reactivex.disposables.c) aVar2).dispose();
        } else if (aVar2 instanceof io.reactivex.internal.disposables.g) {
            ((io.reactivex.internal.disposables.g) aVar2).c(aVar.get());
        }
    }

    void k8(a aVar) {
        synchronized (this) {
            try {
                if (this.f102029a instanceof i2) {
                    a aVar2 = this.f102034f;
                    if (aVar2 != null && aVar2 == aVar) {
                        this.f102034f = null;
                        i8(aVar);
                    }
                    long j10 = aVar.f102038c - 1;
                    aVar.f102038c = j10;
                    if (j10 == 0) {
                        j8(aVar);
                    }
                } else {
                    a aVar3 = this.f102034f;
                    if (aVar3 != null && aVar3 == aVar) {
                        i8(aVar);
                        long j11 = aVar.f102038c - 1;
                        aVar.f102038c = j11;
                        if (j11 == 0) {
                            this.f102034f = null;
                            j8(aVar);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void l8(a aVar) {
        synchronized (this) {
            try {
                if (aVar.f102038c == 0 && aVar == this.f102034f) {
                    this.f102034f = null;
                    io.reactivex.disposables.c cVar = aVar.get();
                    io.reactivex.internal.disposables.d.a(aVar);
                    io.reactivex.observables.a<T> aVar2 = this.f102029a;
                    if (aVar2 instanceof io.reactivex.disposables.c) {
                        ((io.reactivex.disposables.c) aVar2).dispose();
                    } else if (aVar2 instanceof io.reactivex.internal.disposables.g) {
                        if (cVar == null) {
                            aVar.f102040e = true;
                        } else {
                            ((io.reactivex.internal.disposables.g) aVar2).c(cVar);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public p2(io.reactivex.observables.a<T> aVar, int i10, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f102029a = aVar;
        this.f102030b = i10;
        this.f102031c = j10;
        this.f102032d = timeUnit;
        this.f102033e = j0Var;
    }
}