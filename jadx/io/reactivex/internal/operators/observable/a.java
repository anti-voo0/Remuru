package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: AbstractObservableWithUpstream.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class a<T, U> extends io.reactivex.b0<U> implements rb.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final io.reactivex.g0<T> f101221a;

    a(io.reactivex.g0<T> g0Var) {
        this.f101221a = g0Var;
    }

    @Override // rb.g
    public final io.reactivex.g0<T> source() {
        return this.f101221a;
    }
}