package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.operators.flowable.a1;
import org.reactivestreams.u;
import org.reactivestreams.v;

/* JADX INFO: compiled from: ParallelFlatMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T, R> extends io.reactivex.parallel.b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<T> f102628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends u<? extends R>> f102629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f102630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f102631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f102632e;

    public f(io.reactivex.parallel.b<T> bVar, qb.o<? super T, ? extends u<? extends R>> oVar, boolean z10, int i10, int i11) {
        this.f102628a = bVar;
        this.f102629b = oVar;
        this.f102630c = z10;
        this.f102631d = i10;
        this.f102632e = i11;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102628a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super R>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<? super T>[] vVarArr2 = new v[length];
            for (int i10 = 0; i10 < length; i10++) {
                vVarArr2[i10] = a1.d(vVarArr[i10], this.f102629b, this.f102630c, this.f102631d, this.f102632e);
            }
            this.f102628a.Q(vVarArr2);
        }
    }
}