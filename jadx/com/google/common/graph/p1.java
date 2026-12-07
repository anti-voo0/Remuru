package com.google.common.graph;

import com.google.common.collect.k6;
import com.google.common.collect.mb;
import java.util.Objects;

/* JADX INFO: compiled from: StandardMutableValueGraph.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class p1<N, V> extends r1<N, V> implements h1<N, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f0<N> f83920f;

    p1(k<? super N> builder) {
        super(builder);
        f0<N> f0Var = builder.f83890d;
        f0Var.getClass();
        this.f83920f = f0Var;
    }

    @y5.a
    private o0<N, V> c0(N node) {
        o0<N, V> o0VarD0 = d0();
        com.google.common.base.j0.g0(this.f83940d.i(node, o0VarD0) == null);
        return o0VarD0;
    }

    private o0<N, V> d0() {
        return c() ? b0.u(this.f83920f) : v1.k(this.f83920f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.h1
    @tb.a
    @y5.a
    public V F(h0<N> h0Var, V v10) {
        V(h0Var);
        return (V) x(h0Var.f(), h0Var.i(), v10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.h1
    @y5.a
    public boolean o(N node) {
        com.google.common.base.j0.F(node, "node");
        o0 o0Var = (o0) this.f83940d.f(node);
        if (o0Var == 0) {
            return false;
        }
        if (m() && o0Var.f(node) != null) {
            o0Var.g(node);
            this.f83941e--;
        }
        mb it = k6.z(o0Var.b()).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            o0 o0Var2 = (o0) this.f83940d.h(next);
            Objects.requireNonNull(o0Var2);
            o0Var2.g(node);
            Objects.requireNonNull(o0Var.f(next));
            this.f83941e--;
        }
        if (c()) {
            mb it2 = k6.z(o0Var.c()).iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                o0 o0Var3 = (o0) this.f83940d.h(next2);
                Objects.requireNonNull(o0Var3);
                com.google.common.base.j0.g0(o0Var3.f(node) != null);
                o0Var.g(next2);
                this.f83941e--;
            }
        }
        this.f83940d.j(node);
        q0.e(this.f83941e);
        return true;
    }

    @Override // com.google.common.graph.h1
    @y5.a
    public boolean p(N node) {
        com.google.common.base.j0.F(node, "node");
        if (this.f83940d.e(node)) {
            return false;
        }
        c0(node);
        return true;
    }

    @Override // com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
    public f0<N> q() {
        return this.f83920f;
    }

    @Override // com.google.common.graph.h1
    @tb.a
    @y5.a
    public V r(N n10, N n11) {
        com.google.common.base.j0.F(n10, "nodeU");
        com.google.common.base.j0.F(n11, "nodeV");
        o0 o0Var = (o0) this.f83940d.f(n10);
        o0 o0Var2 = (o0) this.f83940d.f(n11);
        if (o0Var == null || o0Var2 == null) {
            return null;
        }
        V v10 = (V) o0Var.f(n11);
        if (v10 != null) {
            o0Var2.g(n10);
            long j10 = this.f83941e - 1;
            this.f83941e = j10;
            q0.e(j10);
        }
        return v10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.h1
    @tb.a
    @y5.a
    public V s(h0<N> h0Var) {
        V(h0Var);
        return (V) r(h0Var.f(), h0Var.i());
    }

    @Override // com.google.common.graph.h1
    @tb.a
    @y5.a
    public V x(N nodeU, N nodeV, V value) {
        com.google.common.base.j0.F(nodeU, "nodeU");
        com.google.common.base.j0.F(nodeV, "nodeV");
        com.google.common.base.j0.F(value, "value");
        if (!m()) {
            com.google.common.base.j0.u(!nodeU.equals(nodeV), "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", nodeU);
        }
        o0<N, V> o0VarC0 = (o0) this.f83940d.f(nodeU);
        if (o0VarC0 == null) {
            o0VarC0 = c0(nodeU);
        }
        V vI = o0VarC0.i(nodeV, value);
        o0<N, V> o0VarC02 = (o0) this.f83940d.f(nodeV);
        if (o0VarC02 == null) {
            o0VarC02 = c0(nodeV);
        }
        o0VarC02.d(nodeU, value);
        if (vI == null) {
            long j10 = this.f83941e + 1;
            this.f83941e = j10;
            q0.g(j10);
        }
        return vI;
    }
}