package com.google.common.graph;

import com.google.common.collect.mb;
import com.google.common.collect.o7;
import com.google.common.collect.r4;
import com.google.common.collect.y9;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: AbstractDirectedNetworkConnections.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
abstract class i<N, E> implements k1<N, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<E, N> f83875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<E, N> f83876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83877c;

    /* JADX INFO: compiled from: AbstractDirectedNetworkConnections.java */
    class a extends AbstractSet<E> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public mb<E> iterator() {
            return o7.e0((i.this.f83877c == 0 ? r4.j(i.this.f83875a.keySet(), i.this.f83876b.keySet()) : y9.O(i.this.f83875a.keySet(), i.this.f83876b.keySet())).iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object obj) {
            return i.this.f83875a.containsKey(obj) || i.this.f83876b.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.math.f.t(i.this.f83875a.size(), i.this.f83876b.size() - i.this.f83877c);
        }
    }

    i(Map<E, N> inEdgeMap, Map<E, N> outEdgeMap, int selfLoopCount) {
        inEdgeMap.getClass();
        this.f83875a = inEdgeMap;
        outEdgeMap.getClass();
        this.f83876b = outEdgeMap;
        q0.d(selfLoopCount);
        this.f83877c = selfLoopCount;
        com.google.common.base.j0.g0(selfLoopCount <= inEdgeMap.size() && selfLoopCount <= outEdgeMap.size());
    }

    @Override // com.google.common.graph.k1
    public Set<N> a() {
        return y9.O(c(), b());
    }

    @Override // com.google.common.graph.k1
    public N d(E edge) {
        N n10 = this.f83876b.get(edge);
        Objects.requireNonNull(n10);
        return n10;
    }

    @Override // com.google.common.graph.k1
    public Set<E> e() {
        return Collections.unmodifiableSet(this.f83875a.keySet());
    }

    @Override // com.google.common.graph.k1
    public N f(E edge) {
        N nRemove = this.f83876b.remove(edge);
        Objects.requireNonNull(nRemove);
        return nRemove;
    }

    @Override // com.google.common.graph.k1
    public Set<E> g() {
        return Collections.unmodifiableSet(this.f83876b.keySet());
    }

    @Override // com.google.common.graph.k1
    public N h(E edge, boolean isSelfLoop) {
        if (isSelfLoop) {
            int i10 = this.f83877c - 1;
            this.f83877c = i10;
            q0.d(i10);
        }
        N nRemove = this.f83875a.remove(edge);
        Objects.requireNonNull(nRemove);
        return nRemove;
    }

    @Override // com.google.common.graph.k1
    public void i(E edge, N node) {
        edge.getClass();
        node.getClass();
        com.google.common.base.j0.g0(this.f83876b.put(edge, node) == null);
    }

    @Override // com.google.common.graph.k1
    public void j(E edge, N node, boolean isSelfLoop) {
        edge.getClass();
        node.getClass();
        if (isSelfLoop) {
            int i10 = this.f83877c + 1;
            this.f83877c = i10;
            q0.f(i10);
        }
        com.google.common.base.j0.g0(this.f83875a.put(edge, node) == null);
    }

    @Override // com.google.common.graph.k1
    public Set<E> k() {
        return new a();
    }
}