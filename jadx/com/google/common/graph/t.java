package com.google.common.graph;

import com.google.common.collect.a8;
import com.google.common.collect.o7;
import com.google.common.collect.y6;
import com.google.common.collect.y9;
import com.google.common.graph.e;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AbstractNetwork.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.a
@g0
public abstract class t<N, E> implements i1<N, E> {

    /* JADX INFO: compiled from: AbstractNetwork.java */
    class a extends j<N> {

        /* JADX INFO: renamed from: com.google.common.graph.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractNetwork.java */
        class C0890a extends AbstractSet<h0<N>> {
            C0890a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tb.a Object obj) {
                if (!(obj instanceof h0)) {
                    return false;
                }
                h0 h0Var = (h0) obj;
                return a.this.S(h0Var) && a.this.e().contains(h0Var.f()) && a.this.a(h0Var.f()).contains(h0Var.i());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<h0<N>> iterator() {
                return o7.b0(t.this.g().iterator(), new com.google.common.base.t() { // from class: com.google.common.graph.s
                    @Override // com.google.common.base.t
                    public final Object apply(Object obj) {
                        return t.this.I(obj);
                    }
                });
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return t.this.g().size();
            }
        }

        a() {
        }

        @Override // com.google.common.graph.x, com.google.common.graph.m0
        public boolean c() {
            return t.this.c();
        }

        @Override // com.google.common.graph.x, com.google.common.graph.m0
        public Set<N> d(N node) {
            return t.this.d(node);
        }

        @Override // com.google.common.graph.x, com.google.common.graph.m0
        public Set<N> e() {
            return t.this.e();
        }

        @Override // com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
        public Set<h0<N>> g() {
            return t.this.B() ? new e.a() : new C0890a();
        }

        @Override // com.google.common.graph.x, com.google.common.graph.m0
        public f0<N> k() {
            return t.this.k();
        }

        @Override // com.google.common.graph.x, com.google.common.graph.m0
        public boolean m() {
            return t.this.m();
        }

        @Override // com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
        public f0<N> q() {
            return f0.i();
        }

        @Override // com.google.common.graph.x, com.google.common.graph.s1
        public Set<N> a(N node) {
            return t.this.a((Object) node);
        }

        @Override // com.google.common.graph.x, com.google.common.graph.m1
        public Set<N> b(N node) {
            return t.this.b((Object) node);
        }
    }

    /* JADX INFO: compiled from: AbstractNetwork.java */
    class b implements com.google.common.base.k0<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f83947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f83948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t f83949c;

        b(final t this$0, final Object val$nodePresent, final Object val$nodeToCheck) {
            this.f83947a = val$nodePresent;
            this.f83948b = val$nodeToCheck;
            this.f83949c = this$0;
        }

        @Override // com.google.common.base.k0
        public boolean apply(E edge) {
            return this.f83949c.I(edge).b(this.f83947a).equals(this.f83948b);
        }
    }

    private com.google.common.base.k0<E> T(final N nodePresent, final N nodeToCheck) {
        return new b(this, nodePresent, nodeToCheck);
    }

    private static <N, E> Map<E, h0<N>> U(final i1<N, E> network) {
        return a8.j(network.g(), new com.google.common.base.t() { // from class: com.google.common.graph.r
            @Override // com.google.common.base.t
            public final Object apply(Object obj) {
                return network.I(obj);
            }
        });
    }

    @Override // com.google.common.graph.i1
    public Set<E> A(E e10) {
        h0 h0VarI = I(e10);
        return (Set<E>) V(y9.f(y9.O(n(h0VarI.f()), n(h0VarI.i())), y6.M(e10)), e10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.i1
    public Set<E> G(h0<N> endpoints) {
        Z(endpoints);
        return u(endpoints.f(), endpoints.i());
    }

    @Override // com.google.common.graph.i1
    @tb.a
    public E H(N nodeU, N nodeV) {
        Set<E> setU = u(nodeU, nodeV);
        int size = setU.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return setU.iterator().next();
        }
        throw new IllegalArgumentException(String.format("Cannot call edgeConnecting() when parallel edges exist between %s and %s. Consider calling edgesConnecting() instead.", nodeU, nodeV));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.i1
    @tb.a
    public E K(h0<N> h0Var) {
        Z(h0Var);
        return (E) H(h0Var.f(), h0Var.i());
    }

    protected final <T> Set<T> V(Set<T> set, final E edge) {
        return b1.e5(set, new com.google.common.base.s0() { // from class: com.google.common.graph.p
            @Override // com.google.common.base.s0
            public final Object get() {
                return Boolean.valueOf(this.f83901a.g().contains(edge));
            }
        }, new com.google.common.base.s0() { // from class: com.google.common.graph.q
            @Override // com.google.common.base.s0
            public final Object get() {
                return String.format("Edge %s that was used to generate this set is no longer in the graph.", edge);
            }
        });
    }

    protected final boolean W(h0<?> endpoints) {
        return endpoints.c() == c();
    }

    protected final <T> Set<T> X(Set<T> set, final N node) {
        return b1.e5(set, new com.google.common.base.s0() { // from class: com.google.common.graph.l
            @Override // com.google.common.base.s0
            public final Object get() {
                return Boolean.valueOf(this.f83892a.e().contains(node));
            }
        }, new com.google.common.base.s0() { // from class: com.google.common.graph.m
            @Override // com.google.common.base.s0
            public final Object get() {
                return String.format("Node %s that was used to generate this set is no longer in the graph.", node);
            }
        });
    }

    protected final <T> Set<T> Y(Set<T> set, final N nodeU, final N nodeV) {
        return b1.e5(set, new com.google.common.base.s0() { // from class: com.google.common.graph.n
            @Override // com.google.common.base.s0
            public final Object get() {
                t tVar = this.f83895a;
                return Boolean.valueOf(tVar.e().contains(nodeU) && tVar.e().contains(nodeV));
            }
        }, new com.google.common.base.s0() { // from class: com.google.common.graph.o
            @Override // com.google.common.base.s0
            public final Object get() {
                return String.format("Node %s or node %s that were used to generate this set are no longer in the graph.", nodeU, nodeV);
            }
        });
    }

    protected final void Z(h0<?> endpoints) {
        endpoints.getClass();
        com.google.common.base.j0.e(W(endpoints), "Mismatch: endpoints' ordering is not compatible with directionality of the graph");
    }

    @Override // com.google.common.graph.i1
    public final boolean equals(@tb.a Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        if (c() == i1Var.c() && e().equals(i1Var.e())) {
            return ((AbstractMap) U(this)).equals(U(i1Var));
        }
        return false;
    }

    @Override // com.google.common.graph.i1
    public int f(N node) {
        return c() ? w(node).size() : j(node);
    }

    @Override // com.google.common.graph.i1
    public boolean h(N nodeU, N nodeV) {
        nodeU.getClass();
        nodeV.getClass();
        return e().contains(nodeU) && a((Object) nodeU).contains(nodeV);
    }

    @Override // com.google.common.graph.i1
    public final int hashCode() {
        return ((AbstractMap) U(this)).hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.i1
    public boolean i(h0<N> endpoints) {
        endpoints.getClass();
        if (W(endpoints)) {
            return h(endpoints.f(), endpoints.i());
        }
        return false;
    }

    @Override // com.google.common.graph.i1
    public int j(N node) {
        return c() ? com.google.common.math.f.t(w(node).size(), z(node).size()) : com.google.common.math.f.t(n(node).size(), u(node, node).size());
    }

    @Override // com.google.common.graph.i1
    public int l(N node) {
        return c() ? z(node).size() : j(node);
    }

    @Override // com.google.common.graph.i1
    public m0<N> t() {
        return new a();
    }

    public String toString() {
        return "isDirected: " + c() + ", allowsParallelEdges: " + B() + ", allowsSelfLoops: " + m() + ", nodes: " + e() + ", edges: " + U(this);
    }

    @Override // com.google.common.graph.i1
    public Set<E> u(N n10, N n11) {
        Set setZ = z(n10);
        Set setW = w(n11);
        return (Set<E>) Y(setZ.size() <= setW.size() ? Collections.unmodifiableSet(y9.i(setZ, new b(this, n10, n11))) : Collections.unmodifiableSet(y9.i(setW, new b(this, n11, n10))), n10, n11);
    }
}