package com.google.common.graph;

import com.google.common.graph.x0;

/* JADX INFO: compiled from: NetworkBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.a
@g0
public final class j1<N, E> extends k<N> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f83884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    f0<? super E> f83885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    com.google.common.base.e0<Integer> f83886h;

    private j1(boolean directed) {
        super(directed);
        this.f83884f = false;
        this.f83885g = f0.d();
        this.f83886h = com.google.common.base.e0.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N1 extends N, E1 extends E> j1<N1, E1> d() {
        return this;
    }

    public static j1<Object, Object> e() {
        return new j1<>(true);
    }

    public static <N, E> j1<N, E> i(i1<N, E> network) {
        j1<N, E> j1Var = new j1<>(network.c());
        j1Var.f83884f = network.B();
        j1Var.f83888b = network.m();
        f0<N> f0VarK = network.k();
        f0VarK.getClass();
        j1Var.f83889c = f0VarK;
        f0<? super E> f0VarV = network.v();
        f0VarV.getClass();
        j1Var.f83885g = f0VarV;
        return j1Var;
    }

    public static j1<Object, Object> l() {
        return new j1<>(false);
    }

    @y5.a
    public j1<N, E> a(boolean allowsParallelEdges) {
        this.f83884f = allowsParallelEdges;
        return this;
    }

    @y5.a
    public j1<N, E> b(boolean allowsSelfLoops) {
        this.f83888b = allowsSelfLoops;
        return this;
    }

    public <N1 extends N, E1 extends E> g1<N1, E1> c() {
        return new o1(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E1 extends E> j1<N, E1> f(f0<E1> edgeOrder) {
        edgeOrder.getClass();
        this.f83885g = edgeOrder;
        return this;
    }

    @y5.a
    public j1<N, E> g(int expectedEdgeCount) {
        q0.d(expectedEdgeCount);
        this.f83886h = com.google.common.base.e0.f(Integer.valueOf(expectedEdgeCount));
        return this;
    }

    @y5.a
    public j1<N, E> h(int expectedNodeCount) {
        q0.d(expectedNodeCount);
        this.f83891e = com.google.common.base.e0.f(Integer.valueOf(expectedNodeCount));
        return this;
    }

    public <N1 extends N, E1 extends E> x0.a<N1, E1> j() {
        return new x0.a<>(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <N1 extends N> j1<N1, E> k(f0<N1> nodeOrder) {
        nodeOrder.getClass();
        this.f83889c = nodeOrder;
        return this;
    }
}