package net.time4j;

import java.io.ObjectStreamException;

/* JADX INFO: compiled from: DateElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class k extends net.time4j.engine.e<l0> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final k f114043a = new k();
    private static final long serialVersionUID = -6519899440006935829L;

    private k() {
        super("CALENDAR_DATE");
    }

    private Object readResolve() throws ObjectStreamException {
        return f114043a;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, l0> B(net.time4j.tz.l lVar) {
        return new n1(this, lVar);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, l0> I0(net.time4j.tz.k kVar) {
        return new n1(this, net.time4j.tz.l.c0(kVar));
    }

    @Override // net.time4j.engine.e
    protected boolean K() {
        return true;
    }

    public l0 L() {
        return l0.f114056f;
    }

    public l0 N() {
        return l0.f114055e;
    }

    @Override // net.time4j.f
    public q<l0> O0() {
        return g.B;
    }

    @Override // net.time4j.f
    public q<l0> R0() {
        return g.F;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, l0> V0() {
        return new n1(this, net.time4j.tz.p.f114398k);
    }

    @Override // net.time4j.f
    public q<l0> X0() {
        return g.C;
    }

    @Override // net.time4j.engine.q
    public Object Y0() {
        return l0.f114055e;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.engine.q
    public Class<l0> getType() {
        return l0.class;
    }

    @Override // net.time4j.f
    public q<l0> h0() {
        return g.D;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, l0> i0() {
        return new n1(this, net.time4j.tz.l.e0());
    }

    @Override // net.time4j.f
    public q<l0> j0() {
        return g.E;
    }

    @Override // net.time4j.f
    public q<l0> s() {
        return g.G;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, l0> x0(net.time4j.tz.p pVar) {
        return new n1(this, pVar);
    }

    @Override // net.time4j.engine.q
    public Object y0() {
        return l0.f114056f;
    }
}