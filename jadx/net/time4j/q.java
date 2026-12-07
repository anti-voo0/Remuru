package net.time4j;

import net.time4j.d0;

/* JADX INFO: compiled from: ElementOperator.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class q<T> implements net.time4j.engine.v<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f114228c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f114229d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f114230e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f114231f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f114232g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f114233h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f114234i = 5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f114235j = 6;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f114236k = 7;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f114237l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f114238m = 9;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f114239n = 10;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f114240o = 11;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f114241p = 12;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f114242q = 13;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f114243r = 14;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f114244s = 15;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f114245t = 16;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f114246u = 17;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final int f114247v = 18;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final int f114248w = 19;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f114249x = 20;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f114250y = 21;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f114251z = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.q<?> f114252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f114253b;

    q(net.time4j.engine.q<?> qVar, int i10) {
        this.f114252a = qVar;
        this.f114253b = i10;
    }

    public final net.time4j.engine.v<d0> a(net.time4j.tz.p pVar) {
        return new d0.g(h(), this.f114252a, this.f114253b, net.time4j.tz.l.c0(pVar));
    }

    public final net.time4j.engine.v<d0> b() {
        return a(net.time4j.tz.p.f114398k);
    }

    net.time4j.engine.q<?> c() {
        return this.f114252a;
    }

    int d() {
        return this.f114253b;
    }

    public final net.time4j.engine.v<d0> e(net.time4j.tz.l lVar) {
        if (lVar != null) {
            return new d0.g(h(), this.f114252a, this.f114253b, lVar);
        }
        throw new NullPointerException("Missing timezone.");
    }

    public net.time4j.engine.v<d0> f() {
        return new d0.g(h(), this.f114252a, this.f114253b);
    }

    public final net.time4j.engine.v<d0> g(net.time4j.tz.k kVar) {
        return new d0.g(h(), this.f114252a, this.f114253b, net.time4j.tz.l.c0(kVar));
    }

    abstract net.time4j.engine.v<n0> h();
}