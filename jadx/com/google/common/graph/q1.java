package com.google.common.graph;

import com.google.common.collect.y6;
import com.google.common.graph.c1;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: StandardNetwork.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
class q1<N, E> extends t<N, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f83928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f83929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f83930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0<N> f83931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f0<E> f83932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final c1<N, k1<N, E>> f83933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final c1<E, N> f83934g;

    q1(j1<? super N, ? super E> j1Var, Map<N, k1<N, E>> map, Map<E, N> map2) {
        this.f83928a = j1Var.f83887a;
        this.f83929b = j1Var.f83884f;
        this.f83930c = j1Var.f83888b;
        f0<? super N> f0Var = j1Var.f83889c;
        f0Var.getClass();
        this.f83931d = f0Var;
        f0<? super Object> f0Var2 = j1Var.f83885g;
        f0Var2.getClass();
        this.f83932e = f0Var2;
        this.f83933f = map instanceof TreeMap ? new d1<>(map) : new c1<>(map);
        this.f83934g = new c1<>(map2);
    }

    @Override // com.google.common.graph.i1
    public boolean B() {
        return this.f83929b;
    }

    @Override // com.google.common.graph.i1
    public h0<N> I(E edge) {
        N nB0 = b0(edge);
        k1 k1Var = (k1) this.f83933f.f(nB0);
        Objects.requireNonNull(k1Var);
        return h0.l(this, nB0, k1Var.d(edge));
    }

    final k1<N, E> a0(N node) {
        k1<N, E> k1Var = (k1) this.f83933f.f(node);
        if (k1Var != null) {
            return k1Var;
        }
        throw new IllegalArgumentException(String.format("Node %s is not an element of this graph.", node));
    }

    final N b0(E e10) {
        N n10 = (N) this.f83934g.f(e10);
        if (n10 != null) {
            return n10;
        }
        throw new IllegalArgumentException(String.format("Edge %s is not an element of this graph.", e10));
    }

    @Override // com.google.common.graph.i1
    public boolean c() {
        return this.f83928a;
    }

    final boolean c0(E edge) {
        return this.f83934g.e(edge);
    }

    @Override // com.google.common.graph.i1
    public Set<N> d(N n10) {
        return (Set<N>) X(a0(n10).a(), n10);
    }

    final boolean d0(N node) {
        return this.f83933f.e(node);
    }

    @Override // com.google.common.graph.i1
    public Set<N> e() {
        c1<N, k1<N, E>> c1Var = this.f83933f;
        c1Var.getClass();
        return new c1.a();
    }

    @Override // com.google.common.graph.i1
    public Set<E> g() {
        c1<E, N> c1Var = this.f83934g;
        c1Var.getClass();
        return new c1.a();
    }

    @Override // com.google.common.graph.i1
    public f0<N> k() {
        return this.f83931d;
    }

    @Override // com.google.common.graph.i1
    public boolean m() {
        return this.f83930c;
    }

    @Override // com.google.common.graph.i1
    public Set<E> n(N n10) {
        return (Set<E>) X(a0(n10).k(), n10);
    }

    @Override // com.google.common.graph.t, com.google.common.graph.i1
    public Set<E> u(N n10, N n11) {
        k1<N, E> k1VarA0 = a0(n10);
        if (!this.f83930c && n10 == n11) {
            return y6.J();
        }
        com.google.common.base.j0.u(this.f83933f.e(n11), "Node %s is not an element of this graph.", n11);
        return (Set<E>) Y(k1VarA0.l(n11), n10, n11);
    }

    @Override // com.google.common.graph.i1
    public f0<E> v() {
        return this.f83932e;
    }

    @Override // com.google.common.graph.i1
    public Set<E> w(N n10) {
        return (Set<E>) X(a0(n10).e(), n10);
    }

    @Override // com.google.common.graph.i1
    public Set<E> z(N n10) {
        return (Set<E>) X(a0(n10).g(), n10);
    }

    @Override // com.google.common.graph.i1, com.google.common.graph.s1
    public Set<N> a(N n10) {
        return (Set<N>) X(a0(n10).b(), n10);
    }

    @Override // com.google.common.graph.i1, com.google.common.graph.m1
    public Set<N> b(N n10) {
        return (Set<N>) X(a0(n10).c(), n10);
    }

    q1(j1<? super N, ? super E> builder) {
        this(builder, builder.f83889c.c(((Integer) builder.f83891e.i(10)).intValue()), builder.f83885g.c(((Integer) builder.f83886h.i(20)).intValue()));
    }
}