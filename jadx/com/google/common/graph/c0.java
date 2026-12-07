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

/* JADX INFO: compiled from: DirectedMultiNetworkConnections.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class c0<N, E> extends i<N, E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Reference<p8<N>> f83846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Reference<p8<N>> f83847e;

    /* JADX INFO: compiled from: DirectedMultiNetworkConnections.java */
    class a extends e1<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f83848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c0 f83849d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(final c0 this$0, Map outEdgeToNode, Object targetNode, final Object val$node) {
            super(outEdgeToNode, targetNode);
            this.f83848c = val$node;
            this.f83849d = this$0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f83849d.s().o4(this.f83848c);
        }
    }

    private c0(Map<E, N> inEdges, Map<E, N> outEdges, int selfLoopCount) {
        super(inEdges, outEdges, selfLoopCount);
    }

    @tb.a
    private static <T> T o(@tb.a Reference<T> reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    static <N, E> c0<N, E> p() {
        return new c0<>(new HashMap(2, 1.0f), new HashMap(2, 1.0f), 0);
    }

    static <N, E> c0<N, E> q(Map<E, N> inEdges, Map<E, N> outEdges, int selfLoopCount) {
        return new c0<>(m6.h(inEdges), m6.h(outEdges), selfLoopCount);
    }

    private p8<N> r() {
        p8<N> p8Var = (p8) o(this.f83846d);
        if (p8Var != null) {
            return p8Var;
        }
        a6 a6VarS = a6.s(this.f83875a.values());
        this.f83846d = new SoftReference(a6VarS);
        return a6VarS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p8<N> s() {
        p8<N> p8Var = (p8) o(this.f83847e);
        if (p8Var != null) {
            return p8Var;
        }
        a6 a6VarS = a6.s(this.f83876b.values());
        this.f83847e = new SoftReference(a6VarS);
        return a6VarS;
    }

    @Override // com.google.common.graph.k1
    public Set<N> b() {
        return Collections.unmodifiableSet(s().d());
    }

    @Override // com.google.common.graph.k1
    public Set<N> c() {
        return Collections.unmodifiableSet(r().d());
    }

    @Override // com.google.common.graph.i, com.google.common.graph.k1
    public N f(E e10) {
        N n10 = (N) super.f(e10);
        p8 p8Var = (p8) o(this.f83847e);
        if (p8Var != null) {
            com.google.common.base.j0.g0(p8Var.remove(n10));
        }
        return n10;
    }

    @Override // com.google.common.graph.i, com.google.common.graph.k1
    public N h(E e10, boolean z10) {
        N n10 = (N) super.h(e10, z10);
        p8 p8Var = (p8) o(this.f83846d);
        if (p8Var != null) {
            com.google.common.base.j0.g0(p8Var.remove(n10));
        }
        return n10;
    }

    @Override // com.google.common.graph.i, com.google.common.graph.k1
    public void i(E edge, N node) {
        super.i(edge, node);
        p8 p8Var = (p8) o(this.f83847e);
        if (p8Var != null) {
            com.google.common.base.j0.g0(p8Var.add(node));
        }
    }

    @Override // com.google.common.graph.i, com.google.common.graph.k1
    public void j(E edge, N node, boolean isSelfLoop) {
        super.j(edge, node, isSelfLoop);
        p8 p8Var = (p8) o(this.f83846d);
        if (p8Var != null) {
            com.google.common.base.j0.g0(p8Var.add(node));
        }
    }

    @Override // com.google.common.graph.k1
    public Set<E> l(N node) {
        return new a(this, this.f83876b, node, node);
    }
}