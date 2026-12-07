package com.google.common.graph;

import com.google.common.graph.f0;
import com.google.common.graph.t0;

/* JADX INFO: compiled from: GraphBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.a
@y5.f
@g0
public final class n0<N> extends k<N> {
    private n0(boolean directed) {
        super(directed);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N1 extends N> n0<N1> c() {
        return this;
    }

    public static n0<Object> e() {
        return new n0<>(true);
    }

    public static <N> n0<N> g(m0<N> graph) {
        n0<N> n0Var = new n0<>(graph.c());
        n0Var.f83888b = graph.m();
        f0 f0VarK = graph.k();
        f0VarK.getClass();
        n0Var.f83889c = f0VarK;
        n0Var.i(graph.q());
        return n0Var;
    }

    public static n0<Object> k() {
        return new n0<>(false);
    }

    @y5.a
    public n0<N> a(boolean allowsSelfLoops) {
        this.f83888b = allowsSelfLoops;
        return this;
    }

    public <N1 extends N> f1<N1> b() {
        return new n1(this);
    }

    n0<N> d() {
        n0<N> n0Var = new n0<>(this.f83887a);
        n0Var.f83888b = this.f83888b;
        n0Var.f83889c = this.f83889c;
        n0Var.f83891e = this.f83891e;
        n0Var.f83890d = this.f83890d;
        return n0Var;
    }

    @y5.a
    public n0<N> f(int expectedNodeCount) {
        q0.d(expectedNodeCount);
        this.f83891e = com.google.common.base.e0.f(Integer.valueOf(expectedNodeCount));
        return this;
    }

    public <N1 extends N> t0.a<N1> h() {
        return new t0.a<>(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <N1 extends N> n0<N1> i(f0<N1> incidentEdgeOrder) {
        com.google.common.base.j0.u(incidentEdgeOrder.h() == f0.a.UNORDERED || incidentEdgeOrder.h() == f0.a.STABLE, "The given elementOrder (%s) is unsupported. incidentEdgeOrder() only supports ElementOrder.unordered() and ElementOrder.stable().", incidentEdgeOrder);
        this.f83890d = incidentEdgeOrder;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <N1 extends N> n0<N1> j(f0<N1> nodeOrder) {
        nodeOrder.getClass();
        this.f83889c = nodeOrder;
        return this;
    }
}