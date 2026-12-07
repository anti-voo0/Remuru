package com.google.common.graph;

import com.google.common.collect.mb;
import com.google.common.collect.o7;
import com.google.common.collect.y6;
import com.google.common.collect.y9;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: AbstractBaseGraph.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
abstract class e<N> implements x<N> {

    /* JADX INFO: compiled from: AbstractBaseGraph.java */
    class a extends AbstractSet<h0<N>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public mb<h0<N>> iterator() {
            return i0.e(e.this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object obj) {
            if (!(obj instanceof h0)) {
                return false;
            }
            h0<?> h0Var = (h0) obj;
            return e.this.S(h0Var) && e.this.e().contains(h0Var.f()) && e.this.a(h0Var.f()).contains(h0Var.i());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return com.google.common.primitives.l.A(e.this.R());
        }
    }

    /* JADX INFO: compiled from: AbstractBaseGraph.java */
    class b extends a1<N> {
        b(x graph, Object node) {
            super(graph, node);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public mb<h0<N>> iterator() {
            return this.f83813b.c() ? o7.e0(o7.i(o7.b0(this.f83813b.b(this.f83812a).iterator(), new com.google.common.base.t() { // from class: com.google.common.graph.f
                @Override // com.google.common.base.t
                public final Object apply(Object obj) {
                    return h0.m(obj, this.f83868a.f83812a);
                }
            }), o7.b0(y9.f(this.f83813b.a(this.f83812a), y6.M(this.f83812a)).iterator(), new com.google.common.base.t() { // from class: com.google.common.graph.g
                @Override // com.google.common.base.t
                public final Object apply(Object obj) {
                    return h0.m(this.f83871a.f83812a, obj);
                }
            }))) : o7.e0(o7.b0(this.f83813b.d(this.f83812a).iterator(), new com.google.common.base.t() { // from class: com.google.common.graph.h
                @Override // com.google.common.base.t
                public final Object apply(Object obj) {
                    return h0.q(this.f83872a.f83812a, obj);
                }
            }));
        }
    }

    e() {
    }

    protected long R() {
        Iterator<N> it = e().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            j10 += (long) j(it.next());
        }
        com.google.common.base.j0.g0((1 & j10) == 0);
        return j10 >>> 1;
    }

    protected final boolean S(h0<?> endpoints) {
        return endpoints.c() == c();
    }

    protected final <T> Set<T> T(Set<T> set, final N node) {
        return b1.e5(set, new com.google.common.base.s0() { // from class: com.google.common.graph.c
            @Override // com.google.common.base.s0
            public final Object get() {
                return Boolean.valueOf(this.f83844a.e().contains(node));
            }
        }, new com.google.common.base.s0() { // from class: com.google.common.graph.d
            @Override // com.google.common.base.s0
            public final Object get() {
                return String.format("Node %s that was used to generate this set is no longer in the graph.", node);
            }
        });
    }

    protected final <T> Set<T> U(Set<T> set, final N nodeU, final N nodeV) {
        return b1.e5(set, new com.google.common.base.s0() { // from class: com.google.common.graph.a
            @Override // com.google.common.base.s0
            public final Object get() {
                e eVar = this.f83808a;
                return Boolean.valueOf(eVar.e().contains(nodeU) && eVar.e().contains(nodeV));
            }
        }, new com.google.common.base.s0() { // from class: com.google.common.graph.b
            @Override // com.google.common.base.s0
            public final Object get() {
                return String.format("Node %s or node %s that were used to generate this set are no longer in the graph.", nodeU, nodeV);
            }
        });
    }

    protected final void V(h0<?> endpoints) {
        endpoints.getClass();
        com.google.common.base.j0.e(S(endpoints), "Mismatch: endpoints' ordering is not compatible with directionality of the graph");
    }

    @Override // com.google.common.graph.x
    public int f(N node) {
        return c() ? b((Object) node).size() : j(node);
    }

    @Override // com.google.common.graph.x
    public Set<h0<N>> g() {
        return new a();
    }

    @Override // com.google.common.graph.x
    public boolean h(N nodeU, N nodeV) {
        nodeU.getClass();
        nodeV.getClass();
        return e().contains(nodeU) && a((Object) nodeU).contains(nodeV);
    }

    @Override // com.google.common.graph.x
    public boolean i(h0<N> endpoints) {
        endpoints.getClass();
        if (!S(endpoints)) {
            return false;
        }
        N nF = endpoints.f();
        return e().contains(nF) && a((Object) nF).contains(endpoints.i());
    }

    @Override // com.google.common.graph.x
    public int j(N node) {
        if (c()) {
            return com.google.common.math.f.t(b((Object) node).size(), a((Object) node).size());
        }
        Set<N> setD = d(node);
        return com.google.common.math.f.t(setD.size(), (m() && setD.contains(node)) ? 1 : 0);
    }

    @Override // com.google.common.graph.x
    public int l(N node) {
        return c() ? a((Object) node).size() : j(node);
    }

    @Override // com.google.common.graph.x
    public Set<h0<N>> n(N n10) {
        n10.getClass();
        com.google.common.base.j0.u(e().contains(n10), "Node %s is not an element of this graph.", n10);
        return (Set<h0<N>>) T(new b(this, n10), n10);
    }

    @Override // com.google.common.graph.x
    public f0<N> q() {
        return f0.i();
    }
}