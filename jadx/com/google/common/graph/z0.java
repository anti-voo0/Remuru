package com.google.common.graph;

import com.google.common.collect.a8;
import com.google.common.collect.m6;
import com.google.common.graph.e;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: ImmutableValueGraph.java */
/* JADX INFO: loaded from: classes4.dex */
@y5.j(containerOf = {"N", "V"})
@g0
@com.google.common.annotations.a
public final class z0<N, V> extends r1<N, V> {

    /* JADX INFO: compiled from: ImmutableValueGraph.java */
    public static class a<N, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h1<N, V> f83987a;

        a(z1<N, V> graphBuilder) {
            z1<N, V> z1VarD = graphBuilder.d();
            z1VarD.i(f0.g());
            this.f83987a = new p1(z1VarD);
        }

        @y5.a
        public a<N, V> a(N node) {
            this.f83987a.p(node);
            return this;
        }

        public z0<N, V> b() {
            return z0.g0(this.f83987a);
        }

        @y5.a
        public a<N, V> c(h0<N> endpoints, V value) {
            this.f83987a.F(endpoints, value);
            return this;
        }

        @y5.a
        public a<N, V> d(N nodeU, N nodeV, V value) {
            this.f83987a.x(nodeU, nodeV, value);
            return this;
        }
    }

    private z0(y1<N, V> graph) {
        super(z1.g(graph), h0(graph), ((e.a) graph.g()).size());
    }

    public static /* synthetic */ Object c0(y1 y1Var, Object obj, Object obj2) {
        Object objC = y1Var.C(obj, obj2, null);
        Objects.requireNonNull(objC);
        return objC;
    }

    private static <N, V> o0<N, V> e0(final y1<N, V> graph, final N node) {
        com.google.common.base.t tVar = new com.google.common.base.t() { // from class: com.google.common.graph.y0
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return z0.c0(graph, node, obj);
            }
        };
        return graph.c() ? b0.v(node, graph.n(node), tVar) : v1.l(a8.j(graph.d(node), tVar));
    }

    @Deprecated
    public static <N, V> z0<N, V> f0(z0<N, V> graph) {
        graph.getClass();
        return graph;
    }

    public static <N, V> z0<N, V> g0(y1<N, V> graph) {
        return graph instanceof z0 ? (z0) graph : new z0<>(graph);
    }

    private static <N, V> m6<N, o0<N, V>> h0(y1<N, V> graph) {
        m6.b bVar = new m6.b();
        for (Object obj : graph.e()) {
            bVar.i(obj, e0(graph, obj));
        }
        return bVar.d();
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.y1
    @tb.a
    public /* bridge */ /* synthetic */ Object C(Object nodeU, Object nodeV, @tb.a Object defaultValue) {
        return super.C(nodeU, nodeV, defaultValue);
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.x, com.google.common.graph.s1
    public /* bridge */ /* synthetic */ Set a(Object node) {
        return super.a(node);
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.x, com.google.common.graph.m1
    public /* bridge */ /* synthetic */ Set b(Object node) {
        return super.b(node);
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.x, com.google.common.graph.m0
    public /* bridge */ /* synthetic */ boolean c() {
        return super.c();
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.x, com.google.common.graph.m0
    public /* bridge */ /* synthetic */ Set d(Object node) {
        return super.d(node);
    }

    public t0<N> d0() {
        return new t0<>(this);
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.x, com.google.common.graph.m0
    public /* bridge */ /* synthetic */ Set e() {
        return super.e();
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ boolean h(Object nodeU, Object nodeV) {
        return super.h(nodeU, nodeV);
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ boolean i(h0 endpoints) {
        return super.i(endpoints);
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.x, com.google.common.graph.m0
    public /* bridge */ /* synthetic */ f0 k() {
        return super.k();
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.x, com.google.common.graph.m0
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ Set n(Object node) {
        return super.n(node);
    }

    @Override // com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
    public f0<N> q() {
        return f0.g();
    }

    @Override // com.google.common.graph.w, com.google.common.graph.y1
    public m0 t() {
        return new t0(this);
    }

    @Override // com.google.common.graph.r1, com.google.common.graph.y1
    @tb.a
    public /* bridge */ /* synthetic */ Object y(h0 endpoints, @tb.a Object defaultValue) {
        return super.y(endpoints, defaultValue);
    }
}