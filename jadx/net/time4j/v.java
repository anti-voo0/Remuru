package net.time4j;

import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: IntegerDateElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class v extends a<Integer> implements q0<Integer, l0> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f114422i = 14;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f114423j = 15;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f114424k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f114425l = 17;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f114426m = 18;
    private static final long serialVersionUID = -1337148214680014674L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f114427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Integer f114428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient Integer f114429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient char f114430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient net.time4j.engine.t<net.time4j.engine.r<?>, BigDecimal> f114431h;

    private v(String str, int i10, Integer num, Integer num2, char c10) {
        super(str);
        this.f114427d = i10;
        this.f114428e = num;
        this.f114429f = num2;
        this.f114430g = c10;
        this.f114431h = new r0(this, false);
    }

    static v P(String str, int i10, int i11, int i12, char c10) {
        return new v(str, i10, Integer.valueOf(i11), Integer.valueOf(i12), c10);
    }

    private Object readResolve() throws ObjectStreamException {
        Object objT1 = l0.t1(name());
        if (objT1 != null) {
            return objT1;
        }
        throw new InvalidObjectException(name());
    }

    @Override // net.time4j.q0
    public net.time4j.engine.v<l0> J(int i10) {
        return new t0(this, Boolean.FALSE, i10);
    }

    @Override // net.time4j.engine.e
    protected boolean K() {
        return true;
    }

    @Override // net.time4j.q0
    public net.time4j.engine.v<l0> K0(int i10) {
        return new t0(this, null, i10);
    }

    public Integer Q() {
        return this.f114429f;
    }

    @Override // net.time4j.q0
    public net.time4j.engine.v<l0> Q0(int i10) {
        return new t0(this, Boolean.TRUE, i10);
    }

    public Integer R() {
        return this.f114428e;
    }

    int V() {
        return this.f114427d;
    }

    @Override // net.time4j.engine.q
    public Object Y0() {
        return this.f114428e;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.q0
    public /* bridge */ /* synthetic */ q<l0> f0(Number number) {
        return N((Integer) number);
    }

    @Override // net.time4j.engine.q
    public Class<Integer> getType() {
        return Integer.class;
    }

    @Override // net.time4j.engine.e, net.time4j.engine.q
    public char l() {
        return this.f114430g;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.q0
    public net.time4j.engine.t<net.time4j.engine.r<?>, BigDecimal> t() {
        return this.f114431h;
    }

    @Override // net.time4j.engine.q
    public Object y0() {
        return this.f114429f;
    }
}