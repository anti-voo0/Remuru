package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableResumeNext.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends io.reactivex.i> f98865b;

    /* JADX INFO: compiled from: CompletableResumeNext.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f98866d = 5018523762564524046L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends io.reactivex.i> f98868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f98869c;

        a(io.reactivex.f fVar, qb.o<? super Throwable, ? extends io.reactivex.i> oVar) {
            this.f98867a = fVar;
            this.f98868b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f98867a.onComplete();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            if (this.f98869c) {
                this.f98867a.onError(th);
                return;
            }
            this.f98869c = true;
            try {
                io.reactivex.i iVarApply = this.f98868b.apply(th);
                io.reactivex.internal.functions.b.g(iVarApply, "The errorMapper returned a null CompletableSource");
                iVarApply.subscribe(this);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f98867a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this, cVar);
        }
    }

    public j0(io.reactivex.i iVar, qb.o<? super Throwable, ? extends io.reactivex.i> oVar) {
        this.f98864a = iVar;
        this.f98865b = oVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        a aVar = new a(fVar, this.f98865b);
        fVar.onSubscribe(aVar);
        this.f98864a.subscribe(aVar);
    }
}