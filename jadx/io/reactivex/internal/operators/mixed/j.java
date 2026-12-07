package io.reactivex.internal.operators.mixed;

import io.reactivex.b0;
import io.reactivex.g0;
import io.reactivex.i0;
import io.reactivex.v;
import io.reactivex.y;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeFlatMapObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j<T, R> extends b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final y<T> f101099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends g0<? extends R>> f101100b;

    /* JADX INFO: compiled from: MaybeFlatMapObservable.java */
    static final class a<T, R> extends AtomicReference<io.reactivex.disposables.c> implements i0<R>, v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f101101c = -8948264376121066672L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0<? super R> f101102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends g0<? extends R>> f101103b;

        a(i0<? super R> i0Var, qb.o<? super T, ? extends g0<? extends R>> oVar) {
            this.f101102a = i0Var;
            this.f101103b = oVar;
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
            this.f101102a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101102a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(R r10) {
            this.f101102a.onNext(r10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                g0<? extends R> g0VarApply = this.f101103b.apply(t10);
                io.reactivex.internal.functions.b.g(g0VarApply, "The mapper returned a null Publisher");
                g0VarApply.b(this);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101102a.onError(th);
            }
        }
    }

    public j(y<T> yVar, qb.o<? super T, ? extends g0<? extends R>> oVar) {
        this.f101099a = yVar;
        this.f101100b = oVar;
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super R> i0Var) {
        a aVar = new a(i0Var, this.f101100b);
        i0Var.onSubscribe(aVar);
        this.f101099a.subscribe(aVar);
    }
}