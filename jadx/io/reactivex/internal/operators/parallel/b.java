package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.operators.flowable.x;
import org.reactivestreams.u;
import org.reactivestreams.v;

/* JADX INFO: compiled from: ParallelConcatMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<T, R> extends io.reactivex.parallel.b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<T> f102593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends u<? extends R>> f102594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f102595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.internal.util.j f102596d;

    public b(io.reactivex.parallel.b<T> bVar, qb.o<? super T, ? extends u<? extends R>> oVar, int i10, io.reactivex.internal.util.j jVar) {
        this.f102593a = bVar;
        io.reactivex.internal.functions.b.g(oVar, "mapper");
        this.f102594b = oVar;
        this.f102595c = i10;
        io.reactivex.internal.functions.b.g(jVar, "errorMode");
        this.f102596d = jVar;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102593a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super R>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<? super T>[] vVarArr2 = new v[length];
            for (int i10 = 0; i10 < length; i10++) {
                vVarArr2[i10] = x.d(vVarArr[i10], this.f102594b, this.f102595c, this.f102596d);
            }
            this.f102593a.Q(vVarArr2);
        }
    }
}