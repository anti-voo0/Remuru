package com.google.common.graph;

import com.google.common.graph.f0;
import com.google.common.graph.z0;

/* JADX INFO: compiled from: ValueGraphBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.a
@g0
public final class z1<N, V> extends k<N> {
    private z1(boolean directed) {
        super(directed);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N1 extends N, V1 extends V> z1<N1, V1> c() {
        return this;
    }

    public static z1<Object, Object> e() {
        return new z1<>(true);
    }

    public static <N, V> z1<N, V> g(y1<N, V> graph) {
        z1<N, V> z1Var = new z1<>(graph.c());
        z1Var.f83888b = graph.m();
        f0<N> f0VarK = graph.k();
        f0VarK.getClass();
        z1Var.f83889c = f0VarK;
        z1Var.i(graph.q());
        return z1Var;
    }

    public static z1<Object, Object> k() {
        return new z1<>(false);
    }

    @y5.a
    public z1<N, V> a(boolean allowsSelfLoops) {
        this.f83888b = allowsSelfLoops;
        return this;
    }

    public <N1 extends N, V1 extends V> h1<N1, V1> b() {
        return new p1(this);
    }

    z1<N, V> d() {
        z1<N, V> z1Var = new z1<>(this.f83887a);
        z1Var.f83888b = this.f83888b;
        z1Var.f83889c = this.f83889c;
        z1Var.f83891e = this.f83891e;
        z1Var.f83890d = this.f83890d;
        return z1Var;
    }

    @y5.a
    public z1<N, V> f(int expectedNodeCount) {
        q0.d(expectedNodeCount);
        this.f83891e = com.google.common.base.e0.f(Integer.valueOf(expectedNodeCount));
        return this;
    }

    public <N1 extends N, V1 extends V> z0.a<N1, V1> h() {
        return new z0.a<>(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <N1 extends N> z1<N1, V> i(f0<N1> incidentEdgeOrder) {
        com.google.common.base.j0.u(incidentEdgeOrder.h() == f0.a.UNORDERED || incidentEdgeOrder.h() == f0.a.STABLE, "The given elementOrder (%s) is unsupported. incidentEdgeOrder() only supports ElementOrder.unordered() and ElementOrder.stable().", incidentEdgeOrder);
        this.f83890d = incidentEdgeOrder;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <N1 extends N> z1<N1, V> j(f0<N1> nodeOrder) {
        nodeOrder.getClass();
        this.f83889c = nodeOrder;
        return this;
    }
}