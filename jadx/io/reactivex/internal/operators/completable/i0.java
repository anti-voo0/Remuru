package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: CompletablePeek.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super io.reactivex.disposables.c> f98852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super Throwable> f98853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.a f98854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final qb.a f98855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final qb.a f98856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final qb.a f98857g;

    /* JADX INFO: compiled from: CompletablePeek.java */
    final class a implements io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f98859b;

        a(io.reactivex.f fVar) {
            this.f98858a = fVar;
        }

        void a() {
            try {
                i0.this.f98856f.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            try {
                i0.this.f98857g.run();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
            this.f98859b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f98859b.isDisposed();
        }

        @Override // io.reactivex.f
        public void onComplete() {
            if (this.f98859b == io.reactivex.internal.disposables.d.DISPOSED) {
                return;
            }
            try {
                i0.this.f98854d.run();
                i0.this.f98855e.run();
                this.f98858a.onComplete();
                a();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f98858a.onError(th);
            }
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            if (this.f98859b == io.reactivex.internal.disposables.d.DISPOSED) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            try {
                i0.this.f98853c.accept(th);
                i0.this.f98855e.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                th = new CompositeException(th, th2);
            }
            this.f98858a.onError(th);
            a();
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            try {
                i0.this.f98852b.accept(cVar);
                if (io.reactivex.internal.disposables.d.h(this.f98859b, cVar)) {
                    this.f98859b = cVar;
                    this.f98858a.onSubscribe(this);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                cVar.dispose();
                this.f98859b = io.reactivex.internal.disposables.d.DISPOSED;
                io.reactivex.internal.disposables.e.g(th, this.f98858a);
            }
        }
    }

    public i0(io.reactivex.i iVar, qb.g<? super io.reactivex.disposables.c> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, qb.a aVar2, qb.a aVar3, qb.a aVar4) {
        this.f98851a = iVar;
        this.f98852b = gVar;
        this.f98853c = gVar2;
        this.f98854d = aVar;
        this.f98855e = aVar2;
        this.f98856f = aVar3;
        this.f98857g = aVar4;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98851a.subscribe(new a(fVar));
    }
}