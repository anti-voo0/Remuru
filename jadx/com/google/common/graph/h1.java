package com.google.common.graph;

/* JADX INFO: compiled from: MutableValueGraph.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.a
@g0
public interface h1<N, V> extends y1<N, V> {
    @tb.a
    @y5.a
    V F(h0<N> endpoints, V value);

    @y5.a
    boolean o(N node);

    @y5.a
    boolean p(N node);

    @tb.a
    @y5.a
    V r(N nodeU, N nodeV);

    @tb.a
    @y5.a
    V s(h0<N> endpoints);

    @tb.a
    @y5.a
    V x(N nodeU, N nodeV, V value);
}