package com.google.common.graph;

import com.google.common.collect.e6;
import com.google.common.collect.x5;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: UndirectedNetworkConnections.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class x1<N, E> extends u<N, E> {
    x1(Map<E, N> incidentEdgeMap) {
        super(incidentEdgeMap);
    }

    static <N, E> x1<N, E> m() {
        return new x1<>(x5.i(2));
    }

    static <N, E> x1<N, E> n(Map<E, N> incidentEdges) {
        return new x1<>(e6.L(incidentEdges));
    }

    @Override // com.google.common.graph.k1
    public Set<N> a() {
        return Collections.unmodifiableSet(((com.google.common.collect.w) this.f83969a).values());
    }

    @Override // com.google.common.graph.k1
    public Set<E> l(N node) {
        return new e0(((com.google.common.collect.w) this.f83969a).w2(), node);
    }
}