package io.reactivex.flowables;

import io.reactivex.disposables.c;
import io.reactivex.internal.operators.flowable.c3;
import io.reactivex.internal.operators.flowable.k;
import io.reactivex.internal.operators.flowable.t2;
import io.reactivex.internal.operators.flowable.u2;
import io.reactivex.j0;
import io.reactivex.l;
import java.util.concurrent.TimeUnit;
import pb.d;
import pb.f;
import pb.h;
import qb.g;

/* JADX INFO: compiled from: ConnectableFlowable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a<T> extends l<T> {
    /* JADX WARN: Multi-variable type inference failed */
    private a<T> i() {
        if (!(this instanceof u2)) {
            return this;
        }
        u2 u2Var = (u2) this;
        return io.reactivex.plugins.a.T(new t2(u2Var.a(), u2Var.b()));
    }

    @f
    public l<T> d() {
        return e(1);
    }

    @f
    public l<T> e(int i10) {
        return f(i10, io.reactivex.internal.functions.a.h());
    }

    @f
    public l<T> f(int i10, @f g<? super c> gVar) {
        if (i10 > 0) {
            return io.reactivex.plugins.a.P(new k(this, i10, gVar));
        }
        h(gVar);
        return io.reactivex.plugins.a.T(this);
    }

    public final c g() {
        io.reactivex.internal.util.g gVar = new io.reactivex.internal.util.g();
        h(gVar);
        return gVar.f103351a;
    }

    public abstract void h(@f g<? super c> gVar);

    @f
    @h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @d
    public l<T> j() {
        return io.reactivex.plugins.a.P(new c3(i()));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @d
    @h("none")
    public final l<T> k(int i10) {
        return m(i10, 0L, TimeUnit.NANOSECONDS, io.reactivex.schedulers.b.i());
    }

    @pb.b(pb.a.PASS_THROUGH)
    @d
    @h("io.reactivex:computation")
    public final l<T> l(int i10, long j10, TimeUnit timeUnit) {
        return m(i10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.PASS_THROUGH)
    @d
    @h("custom")
    public final l<T> m(int i10, long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.h(i10, "subscriberCount");
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new c3(i(), i10, j10, timeUnit, j0Var));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @d
    @h("io.reactivex:computation")
    public final l<T> n(long j10, TimeUnit timeUnit) {
        return m(1, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.PASS_THROUGH)
    @d
    @h("custom")
    public final l<T> o(long j10, TimeUnit timeUnit, j0 j0Var) {
        return m(1, j10, timeUnit, j0Var);
    }
}