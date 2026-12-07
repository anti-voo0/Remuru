package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableUsing.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r0<R> extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<R> f98932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super R, ? extends io.reactivex.i> f98933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super R> f98934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f98935d;

    /* JADX INFO: compiled from: CompletableUsing.java */
    static final class a<R> extends AtomicReference<Object> implements io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f98936e = -674404550052917487L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super R> f98938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f98939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f98940d;

        a(io.reactivex.f fVar, R r10, qb.g<? super R> gVar, boolean z10) {
            super(r10);
            this.f98937a = fVar;
            this.f98938b = gVar;
            this.f98939c = z10;
        }

        void a() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.f98938b.accept(andSet);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f98940d.dispose();
            this.f98940d = io.reactivex.internal.disposables.d.DISPOSED;
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f98940d.isDisposed();
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f98940d = io.reactivex.internal.disposables.d.DISPOSED;
            if (this.f98939c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f98938b.accept(andSet);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f98937a.onError(th);
                    return;
                }
            }
            this.f98937a.onComplete();
            if (this.f98939c) {
                return;
            }
            a();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98940d = io.reactivex.internal.disposables.d.DISPOSED;
            if (this.f98939c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f98938b.accept(andSet);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.f98937a.onError(th);
            if (this.f98939c) {
                return;
            }
            a();
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f98940d, cVar)) {
                this.f98940d = cVar;
                this.f98937a.onSubscribe(this);
            }
        }
    }

    public r0(Callable<R> callable, qb.o<? super R, ? extends io.reactivex.i> oVar, qb.g<? super R> gVar, boolean z10) {
        this.f98932a = callable;
        this.f98933b = oVar;
        this.f98934c = gVar;
        this.f98935d = z10;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        try {
            R rCall = this.f98932a.call();
            try {
                io.reactivex.i iVarApply = this.f98933b.apply(rCall);
                io.reactivex.internal.functions.b.g(iVarApply, "The completableFunction returned a null CompletableSource");
                iVarApply.subscribe(new a(fVar, rCall, this.f98934c, this.f98935d));
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                if (this.f98935d) {
                    try {
                        this.f98934c.accept(rCall);
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        io.reactivex.internal.disposables.e.g(new CompositeException(th, th2), fVar);
                        return;
                    }
                }
                io.reactivex.internal.disposables.e.g(th, fVar);
                if (this.f98935d) {
                    return;
                }
                try {
                    this.f98934c.accept(rCall);
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    io.reactivex.plugins.a.Y(th3);
                }
            }
        } catch (Throwable th4) {
            io.reactivex.exceptions.a.b(th4);
            io.reactivex.internal.disposables.e.g(th4, fVar);
        }
    }
}