package com.google.common.graph;

import com.google.common.graph.p0;

/* JADX INFO: compiled from: StandardMutableGraph.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class n1<N> extends j0<N> implements f1<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h1<N, p0.a> f83898a;

    n1(k<? super N> builder) {
        this.f83898a = new p1(builder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.f1
    public boolean E(h0<N> endpoints) {
        V(endpoints);
        return J(endpoints.f(), endpoints.i());
    }

    @Override // com.google.common.graph.f1
    public boolean J(N nodeU, N nodeV) {
        return this.f83898a.x(nodeU, nodeV, p0.a.EDGE_EXISTS) == null;
    }

    @Override // com.google.common.graph.j0
    x<N> W() {
        return this.f83898a;
    }

    @Override // com.google.common.graph.f1
    public boolean o(N node) {
        return this.f83898a.o(node);
    }

    @Override // com.google.common.graph.f1
    public boolean p(N node) {
        return this.f83898a.p(node);
    }

    @Override // com.google.common.graph.f1
    public boolean r(N nodeU, N nodeV) {
        return this.f83898a.r(nodeU, nodeV) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.f1
    public boolean s(h0<N> endpoints) {
        V(endpoints);
        return r(endpoints.f(), endpoints.i());
    }
}