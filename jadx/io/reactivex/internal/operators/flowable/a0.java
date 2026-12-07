package io.reactivex.internal.operators.flowable;

/* JADX INFO: compiled from: FlowableConcatMapPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a0<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f98957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> f98958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f98959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.internal.util.j f98960d;

    public a0(org.reactivestreams.u<T> uVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, io.reactivex.internal.util.j jVar) {
        this.f98957a = uVar;
        this.f98958b = oVar;
        this.f98959c = i10;
        this.f98960d = jVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        if (m3.b(this.f98957a, vVar, this.f98958b)) {
            return;
        }
        this.f98957a.subscribe(x.d(vVar, this.f98958b, this.f98959c, this.f98960d));
    }
}