package net.time4j;

import java.lang.Comparable;

/* JADX INFO: compiled from: AbstractDateElement.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class a<V extends Comparable<V>> extends net.time4j.format.d<V> implements c<V, l0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient q<l0> f112545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient q<l0> f112546c;

    a(String str) {
        super(str);
        this.f112545b = new l(this, 0, null);
        this.f112546c = new l(this, 1, null);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, V> B(net.time4j.tz.l lVar) {
        return new n1(this, lVar);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, V> I0(net.time4j.tz.k kVar) {
        return B(net.time4j.tz.l.c0(kVar));
    }

    @Override // net.time4j.c
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public q<l0> q0(V v10) {
        return new l(this, -1, v10);
    }

    public q<l0> N(V v10) {
        return new l(this, 6, v10);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, V> V0() {
        return x0(net.time4j.tz.p.f114398k);
    }

    @Override // net.time4j.c
    public q<l0> b() {
        return this.f112545b;
    }

    @Override // net.time4j.c
    public q<l0> c() {
        return this.f112546c;
    }

    @Override // net.time4j.c
    public q<l0> e() {
        return new l(this, 5, null);
    }

    @Override // net.time4j.c
    public q<l0> f() {
        return new l(this, 4, null);
    }

    @Override // net.time4j.c
    public q<l0> i() {
        return new l(this, 2, null);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, V> i0() {
        return B(net.time4j.tz.l.e0());
    }

    @Override // net.time4j.c
    public q<l0> m() {
        return new l(this, 3, null);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, V> x0(net.time4j.tz.p pVar) {
        return new n1(this, pVar);
    }
}