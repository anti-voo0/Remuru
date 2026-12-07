package io.reactivex.internal.operators.flowable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableRefCount.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c3<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.flowables.a<T> f99111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f99112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f99113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f99114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.j0 f99115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    a f99116f;

    /* JADX INFO: compiled from: FlowableRefCount.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements Runnable, qb.g<io.reactivex.disposables.c> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f99117f = -4552101107598366241L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c3<?> f99118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f99119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f99120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f99121d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f99122e;

        a(c3<?> c3Var) {
            this.f99118a = c3Var;
        }

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(io.reactivex.disposables.c cVar) throws Exception {
            io.reactivex.internal.disposables.d.c(this, cVar);
            synchronized (this.f99118a) {
                try {
                    if (this.f99122e) {
                        ((io.reactivex.internal.disposables.g) this.f99118a.f99111a).c(cVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f99118a.h(this);
        }
    }

    /* JADX INFO: compiled from: FlowableRefCount.java */
    static final class b<T> extends AtomicBoolean implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99123e = -7419642935409022375L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c3<T> f99125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a f99126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f99127d;

        b(org.reactivestreams.v<? super T> vVar, c3<T> c3Var, a aVar) {
            this.f99124a = vVar;
            this.f99125b = c3Var;
            this.f99126c = aVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99127d.cancel();
            if (compareAndSet(false, true)) {
                this.f99125b.d(this.f99126c);
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.f99125b.g(this.f99126c);
                this.f99124a.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (!compareAndSet(false, true)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99125b.g(this.f99126c);
                this.f99124a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99124a.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99127d, wVar)) {
                this.f99127d = wVar;
                this.f99124a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f99127d.request(j10);
        }
    }

    public c3(io.reactivex.flowables.a<T> aVar) {
        this(aVar, 1, 0L, TimeUnit.NANOSECONDS, null);
    }

    void d(a aVar) {
        synchronized (this) {
            try {
                a aVar2 = this.f99116f;
                if (aVar2 != null && aVar2 == aVar) {
                    long j10 = aVar.f99120c - 1;
                    aVar.f99120c = j10;
                    if (j10 == 0 && aVar.f99121d) {
                        if (this.f99113c == 0) {
                            h(aVar);
                            return;
                        }
                        io.reactivex.internal.disposables.h hVar = new io.reactivex.internal.disposables.h();
                        aVar.f99119b = hVar;
                        io.reactivex.internal.disposables.d.c(hVar, this.f99115e.g(aVar, this.f99113c, this.f99114d));
                    }
                }
            } finally {
            }
        }
    }

    void e(a aVar) {
        io.reactivex.disposables.c cVar = aVar.f99119b;
        if (cVar != null) {
            cVar.dispose();
            aVar.f99119b = null;
        }
    }

    void f(a aVar) {
        io.reactivex.flowables.a<T> aVar2 = this.f99111a;
        if (aVar2 instanceof io.reactivex.disposables.c) {
            ((io.reactivex.disposables.c) aVar2).dispose();
        } else if (aVar2 instanceof io.reactivex.internal.disposables.g) {
            ((io.reactivex.internal.disposables.g) aVar2).c(aVar.get());
        }
    }

    void g(a aVar) {
        synchronized (this) {
            try {
                if (this.f99111a instanceof u2) {
                    a aVar2 = this.f99116f;
                    if (aVar2 != null && aVar2 == aVar) {
                        this.f99116f = null;
                        e(aVar);
                    }
                    long j10 = aVar.f99120c - 1;
                    aVar.f99120c = j10;
                    if (j10 == 0) {
                        f(aVar);
                    }
                } else {
                    a aVar3 = this.f99116f;
                    if (aVar3 != null && aVar3 == aVar) {
                        e(aVar);
                        long j11 = aVar.f99120c - 1;
                        aVar.f99120c = j11;
                        if (j11 == 0) {
                            this.f99116f = null;
                            f(aVar);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void h(a aVar) {
        synchronized (this) {
            try {
                if (aVar.f99120c == 0 && aVar == this.f99116f) {
                    this.f99116f = null;
                    io.reactivex.disposables.c cVar = aVar.get();
                    io.reactivex.internal.disposables.d.a(aVar);
                    io.reactivex.flowables.a<T> aVar2 = this.f99111a;
                    if (aVar2 instanceof io.reactivex.disposables.c) {
                        ((io.reactivex.disposables.c) aVar2).dispose();
                    } else if (aVar2 instanceof io.reactivex.internal.disposables.g) {
                        if (cVar == null) {
                            aVar.f99122e = true;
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

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar;
        boolean z10;
        io.reactivex.disposables.c cVar;
        synchronized (this) {
            try {
                aVar = this.f99116f;
                if (aVar == null) {
                    aVar = new a(this);
                    this.f99116f = aVar;
                }
                long j10 = aVar.f99120c;
                if (j10 == 0 && (cVar = aVar.f99119b) != null) {
                    cVar.dispose();
                }
                long j11 = j10 + 1;
                aVar.f99120c = j11;
                if (aVar.f99121d || j11 != this.f99112b) {
                    z10 = false;
                } else {
                    z10 = true;
                    aVar.f99121d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f99111a.subscribe((io.reactivex.q) new b(vVar, this, aVar));
        if (z10) {
            this.f99111a.h(aVar);
        }
    }

    public c3(io.reactivex.flowables.a<T> aVar, int i10, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        this.f99111a = aVar;
        this.f99112b = i10;
        this.f99113c = j10;
        this.f99114d = timeUnit;
        this.f99115e = j0Var;
    }
}