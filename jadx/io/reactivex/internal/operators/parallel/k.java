package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ParallelMapTry.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T, R> extends io.reactivex.parallel.b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<T> f102683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends R> f102684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> f102685c;

    /* JADX INFO: compiled from: ParallelMapTry.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f102686a;

        static {
            int[] iArr = new int[io.reactivex.parallel.a.values().length];
            f102686a = iArr;
            try {
                iArr[io.reactivex.parallel.a.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102686a[io.reactivex.parallel.a.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102686a[io.reactivex.parallel.a.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: ParallelMapTry.java */
    static final class b<T, R> implements rb.a<T>, w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final rb.a<? super R> f102687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends R> f102688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> f102689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        w f102690d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f102691e;

        b(rb.a<? super R> aVar, qb.o<? super T, ? extends R> oVar, qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> cVar) {
            this.f102687a = aVar;
            this.f102688b = oVar;
            this.f102689c = cVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f102690d.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102691e) {
                return;
            }
            this.f102691e = true;
            this.f102687a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102691e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102691e = true;
                this.f102687a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (tryOnNext(t10) || this.f102691e) {
                return;
            }
            this.f102690d.request(1L);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102690d, wVar)) {
                this.f102690d = wVar;
                this.f102687a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f102690d.request(j10);
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            int i10;
            if (this.f102691e) {
                return false;
            }
            long j10 = 0;
            do {
                try {
                    R rApply = this.f102688b.apply(t10);
                    io.reactivex.internal.functions.b.g(rApply, "The mapper returned a null value");
                    return this.f102687a.tryOnNext(rApply);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    try {
                        j10++;
                        io.reactivex.parallel.a aVarApply = this.f102689c.apply(Long.valueOf(j10), th);
                        io.reactivex.internal.functions.b.g(aVarApply, "The errorHandler returned a null item");
                        i10 = a.f102686a[aVarApply.ordinal()];
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        cancel();
                        onError(new CompositeException(th, th2));
                        return false;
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
    }

    /* JADX INFO: compiled from: ParallelMapTry.java */
    static final class c<T, R> implements rb.a<T>, w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super R> f102692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends R> f102693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> f102694c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        w f102695d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f102696e;

        c(v<? super R> vVar, qb.o<? super T, ? extends R> oVar, qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> cVar) {
            this.f102692a = vVar;
            this.f102693b = oVar;
            this.f102694c = cVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f102695d.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102696e) {
                return;
            }
            this.f102696e = true;
            this.f102692a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102696e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102696e = true;
                this.f102692a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (tryOnNext(t10) || this.f102696e) {
                return;
            }
            this.f102695d.request(1L);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102695d, wVar)) {
                this.f102695d = wVar;
                this.f102692a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f102695d.request(j10);
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            int i10;
            if (this.f102696e) {
                return false;
            }
            long j10 = 0;
            do {
                try {
                    R rApply = this.f102693b.apply(t10);
                    io.reactivex.internal.functions.b.g(rApply, "The mapper returned a null value");
                    this.f102692a.onNext(rApply);
                    return true;
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    try {
                        j10++;
                        io.reactivex.parallel.a aVarApply = this.f102694c.apply(Long.valueOf(j10), th);
                        io.reactivex.internal.functions.b.g(aVarApply, "The errorHandler returned a null item");
                        i10 = a.f102686a[aVarApply.ordinal()];
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        cancel();
                        onError(new CompositeException(th, th2));
                        return false;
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
    }

    public k(io.reactivex.parallel.b<T> bVar, qb.o<? super T, ? extends R> oVar, qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> cVar) {
        this.f102683a = bVar;
        this.f102684b = oVar;
        this.f102685c = cVar;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102683a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super R>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<? super T>[] vVarArr2 = new v[length];
            for (int i10 = 0; i10 < length; i10++) {
                v<? super R> vVar = vVarArr[i10];
                if (vVar instanceof rb.a) {
                    vVarArr2[i10] = new b((rb.a) vVar, this.f102684b, this.f102685c);
                } else {
                    vVarArr2[i10] = new c(vVar, this.f102684b, this.f102685c);
                }
            }
            this.f102683a.Q(vVarArr2);
        }
    }
}