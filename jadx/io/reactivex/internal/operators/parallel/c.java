package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ParallelDoOnNextTry.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> extends io.reactivex.parallel.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<T> f102597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super T> f102598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> f102599c;

    /* JADX INFO: compiled from: ParallelDoOnNextTry.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f102600a;

        static {
            int[] iArr = new int[io.reactivex.parallel.a.values().length];
            f102600a = iArr;
            try {
                iArr[io.reactivex.parallel.a.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f102600a[io.reactivex.parallel.a.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f102600a[io.reactivex.parallel.a.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: ParallelDoOnNextTry.java */
    static final class b<T> implements rb.a<T>, w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final rb.a<? super T> f102601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super T> f102602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> f102603c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        w f102604d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f102605e;

        b(rb.a<? super T> aVar, qb.g<? super T> gVar, qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> cVar) {
            this.f102601a = aVar;
            this.f102602b = gVar;
            this.f102603c = cVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f102604d.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102605e) {
                return;
            }
            this.f102605e = true;
            this.f102601a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102605e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102605e = true;
                this.f102601a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (tryOnNext(t10) || this.f102605e) {
                return;
            }
            this.f102604d.request(1L);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102604d, wVar)) {
                this.f102604d = wVar;
                this.f102601a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f102604d.request(j10);
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            int i10;
            if (!this.f102605e) {
                long j10 = 0;
                do {
                    try {
                        this.f102602b.accept(t10);
                        return this.f102601a.tryOnNext(t10);
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        try {
                            j10++;
                            io.reactivex.parallel.a aVarApply = this.f102603c.apply(Long.valueOf(j10), th);
                            io.reactivex.internal.functions.b.g(aVarApply, "The errorHandler returned a null item");
                            i10 = a.f102600a[aVarApply.ordinal()];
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
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.parallel.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ParallelDoOnNextTry.java */
    static final class C1128c<T> implements rb.a<T>, w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f102606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super T> f102607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> f102608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        w f102609d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f102610e;

        C1128c(v<? super T> vVar, qb.g<? super T> gVar, qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> cVar) {
            this.f102606a = vVar;
            this.f102607b = gVar;
            this.f102608c = cVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f102609d.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102610e) {
                return;
            }
            this.f102610e = true;
            this.f102606a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102610e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102610e = true;
                this.f102606a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (tryOnNext(t10)) {
                return;
            }
            this.f102609d.request(1L);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102609d, wVar)) {
                this.f102609d = wVar;
                this.f102606a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f102609d.request(j10);
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            int i10;
            if (!this.f102610e) {
                long j10 = 0;
                do {
                    try {
                        this.f102607b.accept(t10);
                        this.f102606a.onNext(t10);
                        return true;
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        try {
                            j10++;
                            io.reactivex.parallel.a aVarApply = this.f102608c.apply(Long.valueOf(j10), th);
                            io.reactivex.internal.functions.b.g(aVarApply, "The errorHandler returned a null item");
                            i10 = a.f102600a[aVarApply.ordinal()];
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
            }
            return false;
        }
    }

    public c(io.reactivex.parallel.b<T> bVar, qb.g<? super T> gVar, qb.c<? super Long, ? super Throwable, io.reactivex.parallel.a> cVar) {
        this.f102597a = bVar;
        this.f102598b = gVar;
        this.f102599c = cVar;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102597a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super T>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<? super T>[] vVarArr2 = new v[length];
            for (int i10 = 0; i10 < length; i10++) {
                v<? super T> vVar = vVarArr[i10];
                if (vVar instanceof rb.a) {
                    vVarArr2[i10] = new b((rb.a) vVar, this.f102598b, this.f102599c);
                } else {
                    vVarArr2[i10] = new C1128c(vVar, this.f102598b, this.f102599c);
                }
            }
            this.f102597a.Q(vVarArr2);
        }
    }
}