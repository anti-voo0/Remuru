package io.reactivex.internal.operators.mixed;

import io.reactivex.b0;
import io.reactivex.g0;
import io.reactivex.i0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableAndThenObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a<R> extends b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f100967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final g0<? extends R> f100968b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompletableAndThenObservable.java */
    static final class C1096a<R> extends AtomicReference<io.reactivex.disposables.c> implements i0<R>, io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100969c = -8948264376121066672L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0<? super R> f100970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g0<? extends R> f100971b;

        C1096a(i0<? super R> i0Var, g0<? extends R> g0Var) {
            this.f100971b = g0Var;
            this.f100970a = i0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            g0<? extends R> g0Var = this.f100971b;
            if (g0Var == null) {
                this.f100970a.onComplete();
            } else {
                this.f100971b = null;
                g0Var.b(this);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f100970a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(R r10) {
            this.f100970a.onNext(r10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this, cVar);
        }
    }

    public a(io.reactivex.i iVar, g0<? extends R> g0Var) {
        this.f100967a = iVar;
        this.f100968b = g0Var;
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super R> i0Var) {
        C1096a c1096a = new C1096a(i0Var, this.f100968b);
        i0Var.onSubscribe(c1096a);
        this.f100967a.subscribe(c1096a);
    }
}