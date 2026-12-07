package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.a1;

/* JADX INFO: compiled from: FlowableFlatMapPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e1<T, U> extends io.reactivex.l<U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f99240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> f99241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f99242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f99243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f99244e;

    public e1(org.reactivestreams.u<T> uVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar, boolean z10, int i10, int i11) {
        this.f99240a = uVar;
        this.f99241b = oVar;
        this.f99242c = z10;
        this.f99243d = i10;
        this.f99244e = i11;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super U> vVar) {
        if (m3.b(this.f99240a, vVar, this.f99241b)) {
            return;
        }
        this.f99240a.subscribe(new a1.b(vVar, this.f99241b, this.f99242c, this.f99243d, this.f99244e));
    }
}