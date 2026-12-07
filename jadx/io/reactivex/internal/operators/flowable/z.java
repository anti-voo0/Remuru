package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.y;

/* JADX INFO: compiled from: FlowableConcatMapEagerPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f100560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> f100561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f100562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f100563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.internal.util.j f100564e;

    public z(org.reactivestreams.u<T> uVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, int i11, io.reactivex.internal.util.j jVar) {
        this.f100560a = uVar;
        this.f100561b = oVar;
        this.f100562c = i10;
        this.f100563d = i11;
        this.f100564e = jVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        this.f100560a.subscribe(new y.a(vVar, this.f100561b, this.f100562c, this.f100563d, this.f100564e));
    }
}