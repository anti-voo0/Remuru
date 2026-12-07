package com.google.common.graph;

import com.google.common.collect.a6;
import com.google.common.collect.m6;
import com.google.common.collect.p8;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: UndirectedMultiNetworkConnections.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class w1<N, E> extends u<N, E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Reference<p8<N>> f83979b;

    /* JADX INFO: compiled from: UndirectedMultiNetworkConnections.java */
    class a extends e1<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f83980c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w1 f83981d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(final w1 this$0, Map outEdgeToNode, Object targetNode, final Object val$node) {
            super(outEdgeToNode, targetNode);
            this.f83980c = val$node;
            this.f83981d = this$0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f83981d.n().o4(this.f83980c);
        }
    }

    private w1(Map<E, N> incidentEdges) {
        super(incidentEdges);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p8<N> n() {
        p8<N> p8Var = (p8) o(this.f83979b);
        if (p8Var != null) {
            return p8Var;
        }
        a6 a6VarS = a6.s(this.f83969a.values());
        this.f83979b = new SoftReference(a6VarS);
        return a6VarS;
    }

    @tb.a
    private static <T> T o(@tb.a Reference<T> reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    static <N, E> w1<N, E> p() {
        return new w1<>(new HashMap(2, 1.0f));
    }

    static <N, E> w1<N, E> q(Map<E, N> incidentEdges) {
        return new w1<>(m6.h(incidentEdges));
    }

    @Override // com.google.common.graph.k1
    public Set<N> a() {
        return Collections.unmodifiableSet(n().d());
    }

    @Override // com.google.common.graph.u, com.google.common.graph.k1
    public N f(E e10) {
        N n10 = (N) super.f(e10);
        p8 p8Var = (p8) o(this.f83979b);
        if (p8Var != null) {
            com.google.common.base.j0.g0(p8Var.remove(n10));
        }
        return n10;
    }

    @Override // com.google.common.graph.u, com.google.common.graph.k1
    @tb.a
    public N h(E edge, boolean isSelfLoop) {
        if (isSelfLoop) {
            return null;
        }
        return f(edge);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.k1
    public void i(E edge, N node) {
        super.i(edge, node);
        p8 p8Var = (p8) o(this.f83979b);
        if (p8Var != null) {
            com.google.common.base.j0.g0(p8Var.add(node));
        }
    }

    @Override // com.google.common.graph.u, com.google.common.graph.k1
    public void j(E edge, N node, boolean isSelfLoop) {
        if (isSelfLoop) {
            return;
        }
        i(edge, node);
    }

    @Override // com.google.common.graph.k1
    public Set<E> l(N node) {
        return new a(this, this.f83969a, node, node);
    }
}