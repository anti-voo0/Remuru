package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: MaybePeek.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d1<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super io.reactivex.disposables.c> f100665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super T> f100666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.g<? super Throwable> f100667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final qb.a f100668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final qb.a f100669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final qb.a f100670g;

    /* JADX INFO: compiled from: MaybePeek.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d1<T> f100672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100673c;

        a(io.reactivex.v<? super T> vVar, d1<T> d1Var) {
            this.f100671a = vVar;
            this.f100672b = d1Var;
        }

        void a() {
            try {
                this.f100672b.f100669f.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
        }

        void b(Throwable th) {
            try {
                this.f100672b.f100667d.accept(th);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                th = new CompositeException(th, th2);
            }
            this.f100673c = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100671a.onError(th);
            a();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            try {
                this.f100672b.f100670g.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
            this.f100673c.dispose();
            this.f100673c = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100673c.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            io.reactivex.disposables.c cVar = this.f100673c;
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar == dVar) {
                return;
            }
            try {
                this.f100672b.f100668e.run();
                this.f100673c = dVar;
                this.f100671a.onComplete();
                a();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                b(th);
            }
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            if (this.f100673c == io.reactivex.internal.disposables.d.DISPOSED) {
                io.reactivex.plugins.a.Y(th);
            } else {
                b(th);
            }
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100673c, cVar)) {
                try {
                    this.f100672b.f100665b.accept(cVar);
                    this.f100673c = cVar;
                    this.f100671a.onSubscribe(this);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    cVar.dispose();
                    this.f100673c = io.reactivex.internal.disposables.d.DISPOSED;
                    io.reactivex.internal.disposables.e.h(th, this.f100671a);
                }
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            io.reactivex.disposables.c cVar = this.f100673c;
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar == dVar) {
                return;
            }
            try {
                this.f100672b.f100666c.accept(t10);
                this.f100673c = dVar;
                this.f100671a.onSuccess(t10);
                a();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                b(th);
            }
        }
    }

    public d1(io.reactivex.y<T> yVar, qb.g<? super io.reactivex.disposables.c> gVar, qb.g<? super T> gVar2, qb.g<? super Throwable> gVar3, qb.a aVar, qb.a aVar2, qb.a aVar3) {
        super(yVar);
        this.f100665b = gVar;
        this.f100666c = gVar2;
        this.f100667d = gVar3;
        this.f100668e = aVar;
        this.f100669f = aVar2;
        this.f100670g = aVar3;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this));
    }
}