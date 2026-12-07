package net.time4j;

import java.io.ObjectStreamException;

/* JADX INFO: compiled from: TimeElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class y0 extends net.time4j.engine.e<m0> implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final y0 f114469a = new y0();
    private static final long serialVersionUID = -3712256393866098916L;

    private y0() {
        super("WALL_TIME");
    }

    private Object readResolve() throws ObjectStreamException {
        return f114469a;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, m0> B(net.time4j.tz.l lVar) {
        return new n1(this, lVar);
    }

    @Override // net.time4j.c1
    public q<m0> B0() {
        return t.C;
    }

    @Override // net.time4j.c1
    public q<?> E0(m0 m0Var) {
        return new d1(9, m0Var);
    }

    @Override // net.time4j.c1
    public q<?> G0(m0 m0Var) {
        return new d1(10, m0Var);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, m0> I0(net.time4j.tz.k kVar) {
        return new n1(this, net.time4j.tz.l.c0(kVar));
    }

    @Override // net.time4j.engine.e
    protected boolean K() {
        return true;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public m0 y0() {
        return m0.i1(23, 59, 59, 999999999);
    }

    public m0 N() {
        return m0.f114107p;
    }

    @Override // net.time4j.c1
    public q<m0> T() {
        return t.B;
    }

    @Override // net.time4j.c1
    public q<?> U(m0 m0Var) {
        return new d1(12, m0Var);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, m0> V0() {
        return new n1(this, net.time4j.tz.p.f114398k);
    }

    @Override // net.time4j.c1
    public q<m0> W0() {
        return t.E;
    }

    @Override // net.time4j.engine.q
    public Object Y0() {
        return m0.f114107p;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return true;
    }

    @Override // net.time4j.engine.q
    public Class<m0> getType() {
        return m0.class;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, m0> i0() {
        return new n1(this, net.time4j.tz.l.e0());
    }

    @Override // net.time4j.c1
    public q<m0> q() {
        return t.D;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return false;
    }

    @Override // net.time4j.c1
    public q<?> u0(m0 m0Var) {
        return new d1(11, m0Var);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, m0> x0(net.time4j.tz.p pVar) {
        return new n1(this, pVar);
    }
}