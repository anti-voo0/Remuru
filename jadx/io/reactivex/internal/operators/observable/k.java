package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableAutoConnect.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k<T> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.observables.a<? extends T> f101725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f101726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super io.reactivex.disposables.c> f101727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicInteger f101728d = new AtomicInteger();

    public k(io.reactivex.observables.a<? extends T> aVar, int i10, qb.g<? super io.reactivex.disposables.c> gVar) {
        this.f101725a = aVar;
        this.f101726b = i10;
        this.f101727c = gVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101725a.b(i0Var);
        if (this.f101728d.incrementAndGet() == this.f101726b) {
            this.f101725a.l8(this.f101727c);
        }
    }
}