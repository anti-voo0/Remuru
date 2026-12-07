package net.time4j;

import java.lang.Comparable;

/* JADX INFO: compiled from: AbstractTimeElement.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class b<V extends Comparable<V>> extends net.time4j.format.d<V> implements c<V, m0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient q<m0> f112602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient q<m0> f112603c;

    b(String str) {
        super(str);
        this.f112602b = new z0(this, 0, null);
        this.f112603c = new z0(this, 1, null);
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
    public q<m0> q0(V v10) {
        return new z0(this, -1, v10);
    }

    public q<m0> N(V v10) {
        return new z0(this, 6, v10);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, V> V0() {
        return x0(net.time4j.tz.p.f114398k);
    }

    @Override // net.time4j.c
    public q<m0> b() {
        return this.f112602b;
    }

    @Override // net.time4j.c
    public q<m0> c() {
        return this.f112603c;
    }

    @Override // net.time4j.c
    public q<m0> e() {
        return new z0(this, 5, null);
    }

    @Override // net.time4j.c
    public q<m0> f() {
        return new z0(this, 4, null);
    }

    @Override // net.time4j.c
    public q<m0> i() {
        return new z0(this, 2, null);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, V> i0() {
        return B(net.time4j.tz.l.e0());
    }

    @Override // net.time4j.c
    public q<m0> m() {
        return new z0(this, 3, null);
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, V> x0(net.time4j.tz.p pVar) {
        return new n1(this, pVar);
    }
}