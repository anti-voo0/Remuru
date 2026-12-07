package net.time4j;

import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: IntegerTimeElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class w extends b<Integer> implements q0<Integer, m0> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f114437i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f114438j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f114439k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f114440l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f114441m = 5;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f114442n = 6;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f114443o = 7;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f114444p = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f114445q = 9;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f114446r = 10;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f114447s = 11;
    private static final long serialVersionUID = -1337148214680014674L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f114448t = 12;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f114449u = 13;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f114450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Integer f114451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient Integer f114452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient char f114453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient net.time4j.engine.t<net.time4j.engine.r<?>, BigDecimal> f114454h;

    private w(String str, int i10, Integer num, Integer num2, char c10) {
        super(str);
        this.f114450d = i10;
        this.f114451e = num;
        this.f114452f = num2;
        this.f114453g = c10;
        this.f114454h = new r0(this, i10 == 5 || i10 == 7 || i10 == 9 || i10 == 13);
    }

    static w P(String str, boolean z10) {
        return new w(str, z10 ? 2 : 1, 1, Integer.valueOf(z10 ? 24 : 12), z10 ? 'k' : 'h');
    }

    static w Q(String str, int i10, int i11, int i12, char c10) {
        return new w(str, i10, Integer.valueOf(i11), Integer.valueOf(i12), c10);
    }

    private Object readResolve() throws ObjectStreamException {
        Object objB1 = m0.b1(name());
        if (objB1 != null) {
            return objB1;
        }
        throw new InvalidObjectException(name());
    }

    @Override // net.time4j.q0
    public net.time4j.engine.v<m0> J(int i10) {
        return new t0(this, Boolean.FALSE, i10);
    }

    @Override // net.time4j.engine.e
    protected boolean K() {
        return true;
    }

    @Override // net.time4j.q0
    public net.time4j.engine.v<m0> K0(int i10) {
        return new t0(this, null, i10);
    }

    @Override // net.time4j.q0
    public net.time4j.engine.v<m0> Q0(int i10) {
        return new t0(this, Boolean.TRUE, i10);
    }

    public Integer R() {
        return this.f114452f;
    }

    public Integer V() {
        return this.f114451e;
    }

    int W() {
        return this.f114450d;
    }

    @Override // net.time4j.engine.q
    public Object Y0() {
        return this.f114451e;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return true;
    }

    @Override // net.time4j.q0
    public /* bridge */ /* synthetic */ q<m0> f0(Number number) {
        return N((Integer) number);
    }

    @Override // net.time4j.engine.q
    public Class<Integer> getType() {
        return Integer.class;
    }

    @Override // net.time4j.engine.e, net.time4j.engine.q
    public char l() {
        return this.f114453g;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return false;
    }

    @Override // net.time4j.q0
    public net.time4j.engine.t<net.time4j.engine.r<?>, BigDecimal> t() {
        return this.f114454h;
    }

    @Override // net.time4j.engine.q
    public Object y0() {
        return this.f114452f;
    }
}