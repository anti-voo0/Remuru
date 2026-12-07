package com.google.common.graph;

import com.google.common.graph.e;
import java.util.Set;

/* JADX INFO: compiled from: AbstractGraph.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.a
@g0
public abstract class j<N> extends e<N> implements m0<N> {
    @Override // com.google.common.graph.m0
    public final boolean equals(@tb.a Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return c() == m0Var.c() && e().equals(m0Var.e()) && g().equals(m0Var.g());
    }

    @Override // com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ int f(Object node) {
        return super.f(node);
    }

    @Override // com.google.common.graph.e, com.google.common.graph.x
    public Set g() {
        return new e.a();
    }

    @Override // com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ boolean h(Object nodeU, Object nodeV) {
        return super.h(nodeU, nodeV);
    }

    @Override // com.google.common.graph.m0
    public final int hashCode() {
        return g().hashCode();
    }

    @Override // com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ boolean i(h0 endpoints) {
        return super.i(endpoints);
    }

    @Override // com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ int j(Object node) {
        return super.j(node);
    }

    @Override // com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ int l(Object node) {
        return super.l(node);
    }

    @Override // com.google.common.graph.e, com.google.common.graph.x
    public /* bridge */ /* synthetic */ Set n(Object node) {
        return super.n(node);
    }

    @Override // com.google.common.graph.e, com.google.common.graph.x
    public f0 q() {
        return f0.i();
    }

    public String toString() {
        return "isDirected: " + c() + ", allowsSelfLoops: " + m() + ", nodes: " + e() + ", edges: " + g();
    }
}