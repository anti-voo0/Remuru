package com.google.common.graph;

import com.google.common.graph.c1;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: StandardValueGraph.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
class r1<N, V> extends w<N, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f83937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f83938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0<N> f83939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final c1<N, o0<N, V>> f83940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f83941e;

    /* JADX INFO: compiled from: StandardValueGraph.java */
    class a extends a1<N> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o0 f83942c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ r1 f83943d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(final r1 this$0, x graph, Object node, final o0 val$connections) {
            super(graph, node);
            this.f83942c = val$connections;
            this.f83943d = this$0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<h0<N>> iterator() {
            return this.f83942c.h(this.f83812a);
        }
    }

    r1(k<? super N> builder, Map<N, o0<N, V>> nodeConnections, long edgeCount) {
        this.f83937a = builder.f83887a;
        this.f83938b = builder.f83888b;
        f0<N> f0Var = builder.f83889c;
        f0Var.getClass();
        this.f83939c = f0Var;
        this.f83940d = nodeConnections instanceof TreeMap ? new d1<>(nodeConnections) : new c1<>(nodeConnections);
        q0.e(edgeCount);
        this.f83941e = edgeCount;
    }

    private final o0<N, V> Y(N node) {
        o0<N, V> o0Var = (o0) this.f83940d.f(node);
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Node " + node + " is not an element of this graph.");
    }

    @tb.a
    private final V a0(N n10, N n11, @tb.a V v10) {
        o0 o0Var = (o0) this.f83940d.f(n10);
        V v11 = o0Var == null ? null : (V) o0Var.e(n11);
        return v11 == null ? v10 : v11;
    }

    private final boolean b0(N nodeU, N nodeV) {
        o0 o0Var = (o0) this.f83940d.f(nodeU);
        return o0Var != null && o0Var.b().contains(nodeV);
    }

    @Override // com.google.common.graph.y1
    @tb.a
    public V C(N nodeU, N nodeV, @tb.a V defaultValue) {
        nodeU.getClass();
        nodeV.getClass();
        return a0(nodeU, nodeV, defaultValue);
    }

    @Override // com.google.common.graph.e
    protected long R() {
        return this.f83941e;
    }

    final boolean Z(@tb.a N node) {
        return this.f83940d.e(node);
    }

    @Override // com.google.common.graph.x, com.google.common.graph.m0
    public boolean c() {
        return this.f83937a;
    }

    @Override // com.google.common.graph.x, com.google.common.graph.m0
    public Set<N> d(N node) {
        return T(Y(node).a(), node);
    }

    @Override // com.google.common.graph.x, com.google.common.graph.m0
    public Set<N> e() {
        c1<N, o0<N, V>> c1Var = this.f83940d;
        c1Var.getClass();
        return new c1.a();
    }

    @Override // com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
    public boolean h(N nodeU, N nodeV) {
        nodeU.getClass();
        nodeV.getClass();
        return b0(nodeU, nodeV);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
    public boolean i(h0<N> endpoints) {
        endpoints.getClass();
        return S(endpoints) && b0(endpoints.f(), endpoints.i());
    }

    @Override // com.google.common.graph.x, com.google.common.graph.m0
    public f0<N> k() {
        return this.f83939c;
    }

    @Override // com.google.common.graph.x, com.google.common.graph.m0
    public boolean m() {
        return this.f83938b;
    }

    @Override // com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
    public Set<h0<N>> n(N node) {
        return T(new a(this, this, node, Y(node)), node);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.y1
    @tb.a
    public V y(h0<N> h0Var, @tb.a V v10) {
        V(h0Var);
        return (V) a0(h0Var.f(), h0Var.i(), v10);
    }

    @Override // com.google.common.graph.x, com.google.common.graph.s1
    public Set<N> a(N node) {
        return T(Y(node).b(), node);
    }

    @Override // com.google.common.graph.x, com.google.common.graph.m1
    public Set<N> b(N node) {
        return T(Y(node).c(), node);
    }

    r1(k<? super N> builder) {
        this(builder, builder.f83889c.c(((Integer) builder.f83891e.i(10)).intValue()), 0L);
    }
}