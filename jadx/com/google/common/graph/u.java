package com.google.common.graph;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: AbstractUndirectedNetworkConnections.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
abstract class u<N, E> implements k1<N, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<E, N> f83969a;

    u(Map<E, N> incidentEdgeMap) {
        incidentEdgeMap.getClass();
        this.f83969a = incidentEdgeMap;
    }

    @Override // com.google.common.graph.k1
    public Set<N> b() {
        return a();
    }

    @Override // com.google.common.graph.k1
    public Set<N> c() {
        return a();
    }

    @Override // com.google.common.graph.k1
    public N d(E edge) {
        N n10 = this.f83969a.get(edge);
        Objects.requireNonNull(n10);
        return n10;
    }

    @Override // com.google.common.graph.k1
    public Set<E> e() {
        return k();
    }

    @Override // com.google.common.graph.k1
    public N f(E edge) {
        N nRemove = this.f83969a.remove(edge);
        Objects.requireNonNull(nRemove);
        return nRemove;
    }

    @Override // com.google.common.graph.k1
    public Set<E> g() {
        return k();
    }

    @Override // com.google.common.graph.k1
    @tb.a
    public N h(E edge, boolean isSelfLoop) {
        if (isSelfLoop) {
            return null;
        }
        return f(edge);
    }

    @Override // com.google.common.graph.k1
    public void i(E edge, N node) {
        com.google.common.base.j0.g0(this.f83969a.put(edge, node) == null);
    }

    @Override // com.google.common.graph.k1
    public void j(E edge, N node, boolean isSelfLoop) {
        if (isSelfLoop) {
            return;
        }
        i(edge, node);
    }

    @Override // com.google.common.graph.k1
    public Set<E> k() {
        return Collections.unmodifiableSet(this.f83969a.keySet());
    }
}