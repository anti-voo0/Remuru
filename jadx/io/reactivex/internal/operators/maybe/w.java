package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Throwable f100931a;

    public w(Throwable th) {
        this.f100931a = th;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        vVar.onSubscribe(io.reactivex.internal.disposables.e.INSTANCE);
        vVar.onError(this.f100931a);
    }
}