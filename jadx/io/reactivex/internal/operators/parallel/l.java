package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import org.reactivestreams.v;
import org.reactivestreams.w;
import qb.q;

/* JADX INFO: compiled from: ParallelPeek.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l<T> extends io.reactivex.parallel.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<T> f102697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super T> f102698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super T> f102699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.g<? super Throwable> f102700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final qb.a f102701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final qb.a f102702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final qb.g<? super w> f102703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final q f102704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final qb.a f102705i;

    /* JADX INFO: compiled from: ParallelPeek.java */
    static final class a<T> implements io.reactivex.q<T>, w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f102706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final l<T> f102707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        w f102708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f102709d;

        a(v<? super T> vVar, l<T> lVar) {
            this.f102706a = vVar;
            this.f102707b = lVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            try {
                this.f102707b.f102705i.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
            this.f102708c.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102709d) {
                return;
            }
            this.f102709d = true;
            try {
                this.f102707b.f102701e.run();
                this.f102706a.onComplete();
                try {
                    this.f102707b.f102702f.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f102706a.onError(th2);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102709d) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f102709d = true;
            try {
                this.f102707b.f102700d.accept(th);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                th = new CompositeException(th, th2);
            }
            this.f102706a.onError(th);
            try {
                this.f102707b.f102702f.run();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                io.reactivex.plugins.a.Y(th3);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f102709d) {
                return;
            }
            try {
                this.f102707b.f102698b.accept(t10);
                this.f102706a.onNext(t10);
                try {
                    this.f102707b.f102699c.accept(t10);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    onError(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                onError(th2);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102708c, wVar)) {
                this.f102708c = wVar;
                try {
                    this.f102707b.f102703g.accept(wVar);
                    this.f102706a.onSubscribe(this);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    wVar.cancel();
                    this.f102706a.onSubscribe(io.reactivex.internal.subscriptions.g.INSTANCE);
                    onError(th);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            try {
                this.f102707b.f102704h.getClass();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
            this.f102708c.request(j10);
        }
    }

    public l(io.reactivex.parallel.b<T> bVar, qb.g<? super T> gVar, qb.g<? super T> gVar2, qb.g<? super Throwable> gVar3, qb.a aVar, qb.a aVar2, qb.g<? super w> gVar4, q qVar, qb.a aVar3) {
        this.f102697a = bVar;
        io.reactivex.internal.functions.b.g(gVar, "onNext is null");
        this.f102698b = gVar;
        io.reactivex.internal.functions.b.g(gVar2, "onAfterNext is null");
        this.f102699c = gVar2;
        io.reactivex.internal.functions.b.g(gVar3, "onError is null");
        this.f102700d = gVar3;
        io.reactivex.internal.functions.b.g(aVar, "onComplete is null");
        this.f102701e = aVar;
        io.reactivex.internal.functions.b.g(aVar2, "onAfterTerminated is null");
        this.f102702f = aVar2;
        io.reactivex.internal.functions.b.g(gVar4, "onSubscribe is null");
        this.f102703g = gVar4;
        io.reactivex.internal.functions.b.g(qVar, "onRequest is null");
        this.f102704h = qVar;
        io.reactivex.internal.functions.b.g(aVar3, "onCancel is null");
        this.f102705i = aVar3;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102697a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super T>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<? super T>[] vVarArr2 = new v[length];
            for (int i10 = 0; i10 < length; i10++) {
                vVarArr2[i10] = new a(vVarArr[i10], this);
            }
            this.f102697a.Q(vVarArr2);
        }
    }
}