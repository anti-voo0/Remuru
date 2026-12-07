package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeEmpty.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u extends io.reactivex.s<Object> implements rb.m<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f100912a = new u();

    @Override // rb.m, java.util.concurrent.Callable
    public Object call() {
        return null;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super Object> vVar) {
        io.reactivex.internal.disposables.e.b(vVar);
    }
}