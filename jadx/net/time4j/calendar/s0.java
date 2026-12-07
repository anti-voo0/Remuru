package net.time4j.calendar;

import net.time4j.engine.h;
import net.time4j.g1;
import net.time4j.i1;

/* JADX INFO: compiled from: WeekdayRule.java */
/* JADX INFO: loaded from: classes7.dex */
class s0<D extends net.time4j.engine.h> implements net.time4j.engine.a0<D, g1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1 f113375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.engine.t<D, net.time4j.engine.l<D>> f113376b;

    s0(i1 i1Var, net.time4j.engine.t<D, net.time4j.engine.l<D>> tVar) {
        this.f113375a = i1Var;
        this.f113376b = tVar;
    }

    private static g1 j(long j10) {
        return g1.k(net.time4j.base.c.d(j10 + 5, 7) + 1);
    }

    @Override // net.time4j.engine.a0
    public /* bridge */ /* synthetic */ net.time4j.engine.q a(Object obj) {
        return null;
    }

    public net.time4j.engine.q<?> b(D d10) {
        return null;
    }

    public net.time4j.engine.q<?> c(D d10) {
        return null;
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g1 u(D d10) {
        net.time4j.engine.l<D> lVarApply = this.f113376b.apply(d10);
        return (d10.d() + 7) - ((long) p(d10).e(this.f113375a)) > lVarApply.e() ? j(lVarApply.e()) : this.f113375a.f().i(6);
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public g1 v(D d10) {
        net.time4j.engine.l<D> lVarApply = this.f113376b.apply(d10);
        return (d10.d() + 1) - ((long) p(d10).e(this.f113375a)) < lVarApply.g() ? j(lVarApply.g()) : this.f113375a.f();
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public g1 p(D d10) {
        return j(d10.d());
    }

    @Override // net.time4j.engine.a0
    public boolean l(D d10, g1 g1Var) {
        if (g1Var == null) {
            return false;
        }
        long jD = (d10.d() + ((long) g1Var.e(this.f113375a))) - ((long) p(d10).e(this.f113375a));
        net.time4j.engine.l<D> lVarApply = this.f113376b.apply(d10);
        return jD >= lVarApply.g() && jD <= lVarApply.e();
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public D o(D d10, g1 g1Var, boolean z10) {
        if (g1Var == null) {
            throw new IllegalArgumentException("Missing weekday.");
        }
        int iE = p(d10).e(this.f113375a);
        long jD = (d10.d() + ((long) g1Var.e(this.f113375a))) - ((long) iE);
        net.time4j.engine.l<D> lVarApply = this.f113376b.apply(d10);
        if (jD < lVarApply.g() || jD > lVarApply.e()) {
            throw new IllegalArgumentException("New day out of supported range.");
        }
        return lVarApply.f(jD);
    }

    @Override // net.time4j.engine.a0
    public /* bridge */ /* synthetic */ net.time4j.engine.q r(Object obj) {
        return null;
    }
}