package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import org.reactivestreams.v;
import org.reactivestreams.w;
import qb.r;

/* JADX INFO: compiled from: ParallelFilterTry.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> extends io.reactivex.parallel.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<T> f102618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r<? super T> f102619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> f102620c;

    /* JADX INFO: compiled from: ParallelFilterTry.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f102621a;

        static {
            int[] iArr = new int[io.reactivex.parallel.a.values().length];
            f102621a = iArr;
            try {
                iArr[io.reactivex.parallel.a.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102621a[io.reactivex.parallel.a.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102621a[io.reactivex.parallel.a.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: ParallelFilterTry.java */
    static abstract class b<T> implements rb.a<T>, w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final r<? super T> f102622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> f102623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        w f102624c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f102625d;

        b(r<? super T> rVar, qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> cVar) {
            this.f102622a = rVar;
            this.f102623b = cVar;
        }

        @Override // org.reactivestreams.w
        public final void cancel() {
            this.f102624c.cancel();
        }

        @Override // org.reactivestreams.v
        public final void onNext(T t10) {
            if (tryOnNext(t10) || this.f102625d) {
                return;
            }
            this.f102624c.request(1L);
        }

        @Override // org.reactivestreams.w
        public final void request(long j10) {
            this.f102624c.request(j10);
        }
    }

    /* JADX INFO: compiled from: ParallelFilterTry.java */
    static final class c<T> extends b<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final rb.a<? super T> f102626e;

        c(rb.a<? super T> aVar, r<? super T> rVar, qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> cVar) {
            super(rVar, cVar);
            this.f102626e = aVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102625d) {
                return;
            }
            this.f102625d = true;
            this.f102626e.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102625d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102625d = true;
                this.f102626e.onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102624c, wVar)) {
                this.f102624c = wVar;
                this.f102626e.onSubscribe(this);
            }
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            int i10;
            if (!this.f102625d) {
                long j10 = 0;
                do {
                    try {
                        return this.f102622a.test(t10) && this.f102626e.tryOnNext(t10);
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        try {
                            j10++;
                            io.reactivex.parallel.a aVarApply = this.f102623b.apply(Long.valueOf(j10), th);
                            io.reactivex.internal.functions.b.g(aVarApply, "The errorHandler returned a null item");
                            i10 = a.f102621a[aVarApply.ordinal()];
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            cancel();
                            onError(new CompositeException(th, th2));
                        }
                    }
                } while (i10 == 1);
                if (i10 != 2) {
                    if (i10 != 3) {
                        cancel();
                        onError(th);
                        return false;
                    }
                    cancel();
                    onComplete();
                }
                return false;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: ParallelFilterTry.java */
    static final class d<T> extends b<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final v<? super T> f102627e;

        d(v<? super T> vVar, r<? super T> rVar, qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> cVar) {
            super(rVar, cVar);
            this.f102627e = vVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102625d) {
                return;
            }
            this.f102625d = true;
            this.f102627e.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102625d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102625d = true;
                this.f102627e.onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102624c, wVar)) {
                this.f102624c = wVar;
                this.f102627e.onSubscribe(this);
            }
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            int i10;
            if (!this.f102625d) {
                long j10 = 0;
                do {
                    try {
                        if (!this.f102622a.test(t10)) {
                            return false;
                        }
                        this.f102627e.onNext(t10);
                        return true;
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        try {
                            j10++;
                            io.reactivex.parallel.a aVarApply = this.f102623b.apply(Long.valueOf(j10), th);
                            io.reactivex.internal.functions.b.g(aVarApply, "The errorHandler returned a null item");
                            i10 = a.f102621a[aVarApply.ordinal()];
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            cancel();
                            onError(new CompositeException(th, th2));
                        }
                    }
                } while (i10 == 1);
                if (i10 != 2) {
                    if (i10 != 3) {
                        cancel();
                        onError(th);
                        return false;
                    }
                    cancel();
                    onComplete();
                }
                return false;
            }
            return false;
        }
    }

    public e(io.reactivex.parallel.b<T> bVar, r<? super T> rVar, qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> cVar) {
        this.f102618a = bVar;
        this.f102619b = rVar;
        this.f102620c = cVar;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102618a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super T>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<? super T>[] vVarArr2 = new v[length];
            for (int i10 = 0; i10 < length; i10++) {
                v<? super T> vVar = vVarArr[i10];
                if (vVar instanceof rb.a) {
                    vVarArr2[i10] = new c((rb.a) vVar, this.f102619b, this.f102620c);
                } else {
                    vVarArr2[i10] = new d(vVar, this.f102619b, this.f102620c);
                }
            }
            this.f102618a.Q(vVarArr2);
        }
    }
}