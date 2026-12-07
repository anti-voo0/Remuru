package net.time4j;

import net.time4j.format.a;

/* JADX INFO: compiled from: ZonalClock.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k1 f114051c = new k1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.base.e<?> f114052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.tz.l f114053b;

    public k1(net.time4j.base.e<?> eVar, net.time4j.tz.k kVar) {
        this(eVar, net.time4j.tz.l.c0(kVar));
    }

    static k1 g() {
        return f114051c;
    }

    public net.time4j.base.e<?> a() {
        return this.f114052a;
    }

    public net.time4j.tz.k b() {
        net.time4j.tz.l lVarE0 = this.f114053b;
        if (lVarE0 == null) {
            lVarE0 = net.time4j.tz.l.e0();
        }
        return lVarE0.G();
    }

    public <C extends net.time4j.engine.m<C>> u<C> c(net.time4j.engine.k<C> kVar, String str, net.time4j.engine.g0 g0Var) {
        net.time4j.tz.l lVarE0 = this.f114053b;
        if (lVarE0 == null) {
            lVarE0 = net.time4j.tz.l.e0();
        }
        return d0.B0(this.f114052a.a()).h1(kVar, str, lVarE0.G(), g0Var);
    }

    public <C extends net.time4j.engine.m<C>> u<C> d(net.time4j.engine.k<C> kVar, net.time4j.engine.q0 q0Var, net.time4j.engine.g0 g0Var) {
        return c(kVar, q0Var.t(), g0Var);
    }

    public n0 e() {
        net.time4j.base.f fVarA = this.f114052a.a();
        net.time4j.tz.l lVarE0 = this.f114053b;
        if (lVarE0 == null) {
            lVarE0 = net.time4j.tz.l.e0();
        }
        return n0.h0(fVarA, lVarE0.I(fVarA));
    }

    public <T extends net.time4j.engine.r<T>> T f(net.time4j.engine.x<T> xVar) {
        net.time4j.tz.l lVarE0 = this.f114053b;
        if (lVarE0 == null) {
            lVarE0 = net.time4j.tz.l.e0();
        }
        a.b bVar = new a.b();
        bVar.m(lVarE0.G());
        T tK = xVar.k(this.f114052a, bVar.a());
        if (tK != null) {
            return tK;
        }
        Class<T> clsD = xVar.D();
        if (net.time4j.engine.m.class.isAssignableFrom(clsD)) {
            throw new IllegalArgumentException("Calendar variant required: ".concat(clsD.getName()));
        }
        throw new IllegalArgumentException("Insufficient data: ".concat(clsD.getName()));
    }

    public l0 h() {
        net.time4j.base.f fVarA = this.f114052a.a();
        net.time4j.tz.l lVarE0 = this.f114053b;
        if (lVarE0 == null) {
            lVarE0 = net.time4j.tz.l.e0();
        }
        return l0.e1(fVarA, lVarE0.I(fVarA));
    }

    public k1(net.time4j.base.e<?> eVar, String str) {
        this(eVar, net.time4j.tz.l.Z(str));
    }

    public k1(net.time4j.base.e<?> eVar, net.time4j.tz.l lVar) {
        if (eVar == null) {
            throw new NullPointerException("Missing time source.");
        }
        if (lVar != null) {
            this.f114052a = eVar;
            this.f114053b = lVar;
            return;
        }
        throw new NullPointerException("Missing timezone.");
    }

    private k1() {
        this.f114052a = w0.f114459g;
        this.f114053b = null;
    }
}