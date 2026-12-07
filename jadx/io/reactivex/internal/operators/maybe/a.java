package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: AbstractMaybeWithUpstream.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class a<T, R> extends io.reactivex.s<R> implements rb.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final io.reactivex.y<T> f100599a;

    a(io.reactivex.y<T> yVar) {
        this.f100599a = yVar;
    }

    @Override // rb.f
    public final io.reactivex.y<T> source() {
        return this.f100599a;
    }
}