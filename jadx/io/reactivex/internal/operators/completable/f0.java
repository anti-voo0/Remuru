package io.reactivex.internal.operators.completable;

/* JADX INFO: compiled from: CompletableNever.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final io.reactivex.c f98824a = new f0();

    private f0() {
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        fVar.onSubscribe(io.reactivex.internal.disposables.e.NEVER);
    }
}