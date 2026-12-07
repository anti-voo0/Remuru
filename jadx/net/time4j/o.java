package net.time4j;

import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: DecimalTimeElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class o extends net.time4j.engine.e<BigDecimal> implements m1<BigDecimal> {
    private static final long serialVersionUID = -4837430960549551204L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient BigDecimal f114163a;

    o(String str, BigDecimal bigDecimal) {
        super(str);
        this.f114163a = bigDecimal;
    }

    private Object readResolve() throws ObjectStreamException {
        Object objB1 = m0.b1(name());
        if (objB1 != null) {
            return objB1;
        }
        throw new InvalidObjectException(name());
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, BigDecimal> B(net.time4j.tz.l lVar) {
        return new n1(this, lVar);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, BigDecimal> I0(net.time4j.tz.k kVar) {
        return new n1(this, net.time4j.tz.l.c0(kVar));
    }

    @Override // net.time4j.engine.e
    protected boolean K() {
        return true;
    }

    public BigDecimal L() {
        return this.f114163a;
    }

    public BigDecimal N() {
        return BigDecimal.ZERO;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, BigDecimal> V0() {
        return new n1(this, net.time4j.tz.p.f114398k);
    }

    @Override // net.time4j.engine.q
    public Object Y0() {
        return BigDecimal.ZERO;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return true;
    }

    @Override // net.time4j.engine.q
    public Class<BigDecimal> getType() {
        return BigDecimal.class;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, BigDecimal> i0() {
        return new n1(this, net.time4j.tz.l.e0());
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return false;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, BigDecimal> x0(net.time4j.tz.p pVar) {
        return new n1(this, pVar);
    }

    @Override // net.time4j.engine.q
    public Object y0() {
        return this.f114163a;
    }
}