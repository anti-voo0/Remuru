package com.google.common.graph;

/* JADX INFO: compiled from: MutableNetwork.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.a
@g0
public interface g1<N, E> extends i1<N, E> {
    @y5.a
    boolean D(h0<N> endpoints, E edge);

    @y5.a
    boolean L(E edge);

    @y5.a
    boolean M(N nodeU, N nodeV, E edge);

    @y5.a
    boolean o(N node);

    @y5.a
    boolean p(N node);
}