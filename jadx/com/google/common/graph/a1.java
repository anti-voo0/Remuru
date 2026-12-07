package com.google.common.graph;

import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: compiled from: IncidentEdgeSet.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
abstract class a1<N> extends AbstractSet<h0<N>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final N f83812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final x<N> f83813b;

    a1(x<N> graph, N node) {
        this.f83813b = graph;
        this.f83812a = node;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object obj) {
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (this.f83813b.c()) {
            if (!h0Var.c()) {
                return false;
            }
            Object objN = h0Var.n();
            Object objO = h0Var.o();
            if (this.f83812a.equals(objN) && this.f83813b.a((Object) this.f83812a).contains(objO)) {
                return true;
            }
            return this.f83812a.equals(objO) && this.f83813b.b((Object) this.f83812a).contains(objN);
        }
        if (h0Var.c()) {
            return false;
        }
        Set<N> setD = this.f83813b.d(this.f83812a);
        Object objF = h0Var.f();
        Object objI = h0Var.i();
        if (this.f83812a.equals(objI) && setD.contains(objF)) {
            return true;
        }
        return this.f83812a.equals(objF) && setD.contains(objI);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(@tb.a Object o10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f83813b.c() ? (this.f83813b.f(this.f83812a) + this.f83813b.l(this.f83812a)) - (this.f83813b.a((Object) this.f83812a).contains(this.f83812a) ? 1 : 0) : this.f83813b.d(this.f83812a).size();
    }
}