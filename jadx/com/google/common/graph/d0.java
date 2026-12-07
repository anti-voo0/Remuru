package com.google.common.graph;

import com.google.common.collect.e6;
import com.google.common.collect.x5;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: DirectedNetworkConnections.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class d0<N, E> extends i<N, E> {
    d0(Map<E, N> inEdgeMap, Map<E, N> outEdgeMap, int selfLoopCount) {
        super(inEdgeMap, outEdgeMap, selfLoopCount);
    }

    static <N, E> d0<N, E> n() {
        return new d0<>(x5.i(2), x5.i(2), 0);
    }

    static <N, E> d0<N, E> o(Map<E, N> inEdges, Map<E, N> outEdges, int selfLoopCount) {
        return new d0<>(e6.L(inEdges), e6.L(outEdges), selfLoopCount);
    }

    @Override // com.google.common.graph.k1
    public Set<N> b() {
        return Collections.unmodifiableSet(((com.google.common.collect.w) this.f83876b).values());
    }

    @Override // com.google.common.graph.k1
    public Set<N> c() {
        return Collections.unmodifiableSet(((com.google.common.collect.w) this.f83875a).values());
    }

    @Override // com.google.common.graph.k1
    public Set<E> l(N node) {
        return new e0(((com.google.common.collect.w) this.f83876b).w2(), node);
    }
}