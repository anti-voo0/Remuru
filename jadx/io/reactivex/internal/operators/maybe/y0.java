package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeNever.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y0 extends io.reactivex.s<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y0 f100955a = new y0();

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super Object> vVar) {
        vVar.onSubscribe(io.reactivex.internal.disposables.e.NEVER);
    }
}