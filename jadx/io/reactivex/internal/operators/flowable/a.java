package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: AbstractFlowableWithUpstream.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class a<T, R> extends io.reactivex.l<R> implements rb.h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final io.reactivex.l<T> f98956a;

    a(io.reactivex.l<T> lVar) {
        io.reactivex.internal.functions.b.g(lVar, "source is null");
        this.f98956a = lVar;
    }

    @Override // rb.h
    public final org.reactivestreams.u<T> source() {
        return this.f98956a;
    }
}