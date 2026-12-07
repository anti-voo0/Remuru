package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableFromUnsafeSource.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98949a;

    public w(io.reactivex.i iVar) {
        this.f98949a = iVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f98949a.subscribe(fVar);
    }
}