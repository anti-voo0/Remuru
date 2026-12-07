package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableToFlowable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o0<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98920a;

    public o0(io.reactivex.i iVar) {
        this.f98920a = iVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98920a.subscribe(new io.reactivex.internal.observers.a0(vVar));
    }
}