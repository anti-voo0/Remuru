package net.time4j;

import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: LongElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class a0 extends b<Long> implements q0<Long, m0> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final net.time4j.engine.q<Long> f112547g = new a0();
    private static final long serialVersionUID = 5930990958663061693L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Long f112548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Long f112549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient net.time4j.engine.t<net.time4j.engine.r<?>, BigDecimal> f112550f;

    private a0() {
        this("DAY_OVERFLOW", Long.MIN_VALUE, Long.MAX_VALUE);
    }

    static a0 P(String str, long j10, long j11) {
        return new a0(str, j10, j11);
    }

    private Object readResolve() throws ObjectStreamException {
        Object objB1 = m0.b1(name());
        if (objB1 != null) {
            return objB1;
        }
        if (name().equals("DAY_OVERFLOW")) {
            return f112547g;
        }
        throw new InvalidObjectException(name());
    }

    @Override // net.time4j.q0
    public net.time4j.engine.v<m0> J(int i10) {
        return new t0(this, Boolean.FALSE, i10);
    }

    @Override // net.time4j.q0
    public net.time4j.engine.v<m0> K0(int i10) {
        return new t0(this, null, i10);
    }

    public Long Q() {
        return this.f112549e;
    }

    @Override // net.time4j.q0
    public net.time4j.engine.v<m0> Q0(int i10) {
        return new t0(this, Boolean.TRUE, i10);
    }

    public Long R() {
        return this.f112548d;
    }

    @Override // net.time4j.engine.q
    public Object Y0() {
        return this.f112548d;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return true;
    }

    @Override // net.time4j.q0
    public /* bridge */ /* synthetic */ q<m0> f0(Number number) {
        return N((Long) number);
    }

    @Override // net.time4j.engine.q
    public Class<Long> getType() {
        return Long.class;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return false;
    }

    @Override // net.time4j.q0
    public net.time4j.engine.t<net.time4j.engine.r<?>, BigDecimal> t() {
        return this.f112550f;
    }

    @Override // net.time4j.engine.q
    public Object y0() {
        return this.f112549e;
    }

    private a0(String str, long j10, long j11) {
        super(str);
        this.f112548d = Long.valueOf(j10);
        this.f112549e = Long.valueOf(j11);
        this.f112550f = new r0(this, true);
    }
}