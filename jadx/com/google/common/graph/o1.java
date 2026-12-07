package com.google.common.graph;

import com.google.common.collect.k6;
import com.google.common.collect.mb;
import java.util.Objects;

/* JADX INFO: compiled from: StandardMutableNetwork.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class o1<N, E> extends q1<N, E> implements g1<N, E> {
    o1(j1<? super N, ? super E> builder) {
        super(builder);
    }

    @y5.a
    private k1<N, E> e0(N node) {
        k1<N, E> k1VarF0 = f0();
        com.google.common.base.j0.g0(this.f83933f.i(node, k1VarF0) == null);
        return k1VarF0;
    }

    private k1<N, E> f0() {
        return c() ? B() ? c0.p() : d0.n() : B() ? w1.p() : x1.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.g1
    @y5.a
    public boolean D(h0<N> endpoints, E edge) {
        Z(endpoints);
        return M(endpoints.f(), endpoints.i(), edge);
    }

    @Override // com.google.common.graph.g1
    @y5.a
    public boolean L(E edge) {
        com.google.common.base.j0.F(edge, "edge");
        Object objF = this.f83934g.f(edge);
        boolean z10 = false;
        if (objF == null) {
            return false;
        }
        k1 k1Var = (k1) this.f83933f.f(objF);
        Objects.requireNonNull(k1Var);
        Object objD = k1Var.d(edge);
        k1 k1Var2 = (k1) this.f83933f.f(objD);
        Objects.requireNonNull(k1Var2);
        k1Var.f(edge);
        if (m() && objF.equals(objD)) {
            z10 = true;
        }
        k1Var2.h(edge, z10);
        this.f83934g.j(edge);
        return true;
    }

    @Override // com.google.common.graph.g1
    @y5.a
    public boolean M(N nodeU, N nodeV, E edge) {
        com.google.common.base.j0.F(nodeU, "nodeU");
        com.google.common.base.j0.F(nodeV, "nodeV");
        com.google.common.base.j0.F(edge, "edge");
        if (this.f83934g.e(edge)) {
            h0<N> h0VarI = I(edge);
            h0 h0VarL = h0.l(this, nodeU, nodeV);
            com.google.common.base.j0.z(h0VarI.equals(h0VarL), "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s.", edge, h0VarI, h0VarL);
            return false;
        }
        k1<N, E> k1VarE0 = (k1) this.f83933f.f(nodeU);
        if (!B()) {
            com.google.common.base.j0.y(k1VarE0 == null || !k1VarE0.b().contains(nodeV), "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder.", nodeU, nodeV);
        }
        boolean zEquals = nodeU.equals(nodeV);
        if (!m()) {
            com.google.common.base.j0.u(!zEquals, "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", nodeU);
        }
        if (k1VarE0 == null) {
            k1VarE0 = e0(nodeU);
        }
        k1VarE0.i(edge, nodeV);
        k1<N, E> k1VarE02 = (k1) this.f83933f.f(nodeV);
        if (k1VarE02 == null) {
            k1VarE02 = e0(nodeV);
        }
        k1VarE02.j(edge, nodeU, zEquals);
        this.f83934g.i(edge, nodeU);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.g1
    @y5.a
    public boolean o(N node) {
        com.google.common.base.j0.F(node, "node");
        k1 k1Var = (k1) this.f83933f.f(node);
        if (k1Var == null) {
            return false;
        }
        mb it = k6.z(k1Var.k()).iterator();
        while (it.hasNext()) {
            L(it.next());
        }
        this.f83933f.j(node);
        return true;
    }

    @Override // com.google.common.graph.g1
    @y5.a
    public boolean p(N node) {
        com.google.common.base.j0.F(node, "node");
        if (this.f83933f.e(node)) {
            return false;
        }
        e0(node);
        return true;
    }
}