package com.google.common.graph;

import com.google.common.collect.a8;
import com.google.common.collect.m6;
import com.google.common.graph.p0;
import java.util.Set;

/* JADX INFO: compiled from: ImmutableGraph.java */
/* JADX INFO: loaded from: classes4.dex */
@y5.j(containerOf = {"N"})
@g0
@com.google.common.annotations.a
public class t0<N> extends j0<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x<N> f83950a;

    /* JADX INFO: compiled from: ImmutableGraph.java */
    public static class a<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f1<N> f83951a;

        a(n0<N> graphBuilder) {
            n0<N> n0VarD = graphBuilder.d();
            n0VarD.i(f0.g());
            this.f83951a = new n1(n0VarD);
        }

        @y5.a
        public a<N> a(N node) {
            this.f83951a.p(node);
            return this;
        }

        public t0<N> b() {
            return t0.Y(this.f83951a);
        }

        @y5.a
        public a<N> c(h0<N> endpoints) {
            this.f83951a.E(endpoints);
            return this;
        }

        @y5.a
        public a<N> d(N nodeU, N nodeV) {
            this.f83951a.J(nodeU, nodeV);
            return this;
        }
    }

    t0(x<N> backingGraph) {
        this.f83950a = backingGraph;
    }

    private static <N> o0<N, p0.a> X(m0<N> graph, N node) {
        com.google.common.base.t tVarB = com.google.common.base.v.b(p0.a.EDGE_EXISTS);
        return graph.c() ? b0.v(node, graph.n(node), tVarB) : v1.l(a8.j(graph.d(node), tVarB));
    }

    public static <N> t0<N> Y(m0<N> graph) {
        return graph instanceof t0 ? (t0) graph : new t0<>(new r1(n0.g(graph), a0(graph), graph.g().size()));
    }

    @Deprecated
    public static <N> t0<N> Z(t0<N> graph) {
        graph.getClass();
        return graph;
    }

    private static <N> m6<N, o0<N, p0.a>> a0(m0<N> graph) {
        m6.b bVar = new m6.b();
        for (Object obj : graph.e()) {
            bVar.i(obj, X(graph, obj));
        }
        return bVar.d();
    }

    @Override // com.google.common.graph.j0
    x<N> W() {
        return this.f83950a;
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.x, com.google.common.graph.s1
    public /* bridge */ /* synthetic */ Set a(Object node) {
        return super.a(node);
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.x, com.google.common.graph.m1
    public /* bridge */ /* synthetic */ Set b(Object node) {
        return super.b(node);
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.x, com.google.common.graph.m0
    public /* bridge */ /* synthetic */ boolean c() {
        return super.c();
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.x, com.google.common.graph.m0
    public /* bridge */ /* synthetic */ Set d(Object node) {
        return super.d(node);
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.x, com.google.common.graph.m0
    public /* bridge */ /* synthetic */ Set e() {
        return super.e();
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ int f(Object node) {
        return super.f(node);
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ boolean h(Object nodeU, Object nodeV) {
        return super.h(nodeU, nodeV);
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ boolean i(h0 endpoints) {
        return super.i(endpoints);
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ int j(Object node) {
        return super.j(node);
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.x, com.google.common.graph.m0
    public /* bridge */ /* synthetic */ f0 k() {
        return super.k();
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ int l(Object node) {
        return super.l(node);
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.x, com.google.common.graph.m0
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ Set n(Object node) {
        return super.n(node);
    }

    @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
    public f0<N> q() {
        return f0.g();
    }
}