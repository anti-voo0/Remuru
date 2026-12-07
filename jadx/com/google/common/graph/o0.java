package com.google.common.graph;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: GraphConnections.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
interface o0<N, V> {
    Set<N> a();

    Set<N> b();

    Set<N> c();

    void d(N node, V value);

    @tb.a
    V e(N node);

    @tb.a
    @y5.a
    V f(N node);

    void g(N node);

    Iterator<h0<N>> h(N thisNode);

    @tb.a
    @y5.a
    V i(N node, V value);
}