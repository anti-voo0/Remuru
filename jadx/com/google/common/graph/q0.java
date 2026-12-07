package com.google.common.graph;

import com.google.common.collect.a8;
import com.google.common.collect.mb;
import com.google.common.collect.n7;
import com.google.common.collect.o7;
import com.google.common.collect.y6;
import com.google.common.graph.c1;
import com.google.common.graph.e;
import com.google.common.graph.q0;
import com.google.common.graph.t0;
import com.google.common.graph.t1;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: Graphs.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.a
@g0
public final class q0 extends s0 {

    /* JADX INFO: compiled from: Graphs.java */
    private static final class a<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final N f83922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        Queue<N> f83923b;

        a(N node) {
            this.f83922a = node;
        }
    }

    /* JADX INFO: compiled from: Graphs.java */
    private enum b {
        PENDING,
        COMPLETE
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Graphs.java */
    static class c<N> extends j0<N> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m0<N> f83924a;

        /* JADX INFO: compiled from: Graphs.java */
        class a extends a1<N> {
            a(x graph, Object node) {
                super(graph, node);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<h0<N>> iterator() {
                return o7.b0(c.this.W().n(this.f83812a).iterator(), new com.google.common.base.t() { // from class: com.google.common.graph.r0
                    @Override // com.google.common.base.t
                    public final Object apply(Object obj) {
                        h0 h0Var = (h0) obj;
                        return h0.j(q0.c.this.W(), h0Var.i(), h0Var.f());
                    }
                });
            }
        }

        c(m0<N> graph) {
            this.f83924a = graph;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.graph.j0
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public m0<N> W() {
            return this.f83924a;
        }

        @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
        public int f(N node) {
            return W().l(node);
        }

        @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
        public boolean h(N nodeU, N nodeV) {
            return W().h(nodeV, nodeU);
        }

        @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
        public boolean i(h0<N> endpoints) {
            return W().i(q0.s(endpoints));
        }

        @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
        public int l(N node) {
            return W().f(node);
        }

        @Override // com.google.common.graph.j0, com.google.common.graph.j, com.google.common.graph.e, com.google.common.graph.x
        public Set<h0<N>> n(N node) {
            return new a(this, node);
        }

        @Override // com.google.common.graph.j0, com.google.common.graph.x, com.google.common.graph.s1
        public Set<N> a(N node) {
            return W().b((Object) node);
        }

        @Override // com.google.common.graph.j0, com.google.common.graph.x, com.google.common.graph.m1
        public Set<N> b(N node) {
            return W().a((Object) node);
        }
    }

    /* JADX INFO: compiled from: Graphs.java */
    private static class d<N, E> extends k0<N, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i1<N, E> f83926a;

        d(i1<N, E> network) {
            this.f83926a = network;
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.t, com.google.common.graph.i1
        public Set<E> G(h0<N> endpoints) {
            return a0().G(q0.s(endpoints));
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.t, com.google.common.graph.i1
        @tb.a
        public E H(N nodeU, N nodeV) {
            return a0().H(nodeV, nodeU);
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.i1
        public h0<N> I(E edge) {
            h0<N> h0VarI = a0().I(edge);
            return h0.l(this.f83926a, h0VarI.i(), h0VarI.f());
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.t, com.google.common.graph.i1
        @tb.a
        public E K(h0<N> endpoints) {
            return a0().K(q0.s(endpoints));
        }

        @Override // com.google.common.graph.k0
        i1<N, E> a0() {
            return this.f83926a;
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.t, com.google.common.graph.i1
        public int f(N node) {
            return a0().l(node);
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.t, com.google.common.graph.i1
        public boolean h(N nodeU, N nodeV) {
            return a0().h(nodeV, nodeU);
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.t, com.google.common.graph.i1
        public boolean i(h0<N> endpoints) {
            return a0().i(q0.s(endpoints));
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.t, com.google.common.graph.i1
        public int l(N node) {
            return a0().f(node);
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.t, com.google.common.graph.i1
        public Set<E> u(N nodeU, N nodeV) {
            return a0().u(nodeV, nodeU);
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.i1
        public Set<E> w(N node) {
            return a0().z(node);
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.i1
        public Set<E> z(N node) {
            return a0().w(node);
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.i1, com.google.common.graph.s1
        public Set<N> a(N node) {
            return a0().b((Object) node);
        }

        @Override // com.google.common.graph.k0, com.google.common.graph.i1, com.google.common.graph.m1
        public Set<N> b(N node) {
            return a0().a((Object) node);
        }
    }

    /* JADX INFO: compiled from: Graphs.java */
    private static class e<N, V> extends l0<N, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y1<N, V> f83927a;

        e(y1<N, V> graph) {
            this.f83927a = graph;
        }

        @Override // com.google.common.graph.l0, com.google.common.graph.y1
        @tb.a
        public V C(N nodeU, N nodeV, @tb.a V defaultValue) {
            return Y().C(nodeV, nodeU, defaultValue);
        }

        @Override // com.google.common.graph.l0
        y1<N, V> Y() {
            return this.f83927a;
        }

        @Override // com.google.common.graph.l0, com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
        public int f(N node) {
            return Y().l(node);
        }

        @Override // com.google.common.graph.l0, com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
        public boolean h(N nodeU, N nodeV) {
            return Y().h(nodeV, nodeU);
        }

        @Override // com.google.common.graph.l0, com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
        public boolean i(h0<N> endpoints) {
            return Y().i(q0.s(endpoints));
        }

        @Override // com.google.common.graph.l0, com.google.common.graph.w, com.google.common.graph.e, com.google.common.graph.x
        public int l(N node) {
            return Y().f(node);
        }

        @Override // com.google.common.graph.l0, com.google.common.graph.y1
        @tb.a
        public V y(h0<N> endpoints, @tb.a V defaultValue) {
            return Y().y(q0.s(endpoints), defaultValue);
        }

        @Override // com.google.common.graph.l0, com.google.common.graph.x, com.google.common.graph.s1
        public Set<N> a(N node) {
            return Y().b((Object) node);
        }

        @Override // com.google.common.graph.l0, com.google.common.graph.x, com.google.common.graph.m1
        public Set<N> b(N node) {
            return Y().a((Object) node);
        }
    }

    private q0() {
    }

    private static boolean c(m0<?> graph, Object nextNode, @tb.a Object previousNode) {
        return graph.c() || !com.google.common.base.d0.a(previousNode, nextNode);
    }

    @y5.a
    static int d(int value) {
        com.google.common.base.j0.k(value >= 0, "Not true that %s is non-negative.", value);
        return value;
    }

    @y5.a
    static long e(long value) {
        com.google.common.base.j0.p(value >= 0, "Not true that %s is non-negative.", value);
        return value;
    }

    @y5.a
    static int f(int value) {
        com.google.common.base.j0.k(value > 0, "Not true that %s is positive.", value);
        return value;
    }

    @y5.a
    static long g(long value) {
        com.google.common.base.j0.p(value > 0, "Not true that %s is positive.", value);
        return value;
    }

    public static <N> f1<N> h(m0<N> graph) {
        n0 n0VarG = n0.g(graph);
        n0VarG.f(graph.e().size());
        n1 n1Var = new n1(n0VarG);
        Iterator<N> it = graph.e().iterator();
        while (it.hasNext()) {
            n1Var.p(it.next());
        }
        for (h0<N> h0Var : graph.g()) {
            n1Var.J(h0Var.f(), h0Var.i());
        }
        return n1Var;
    }

    public static <N, E> g1<N, E> i(i1<N, E> network) {
        j1 j1VarI = j1.i(network);
        j1VarI.h(network.e().size());
        j1VarI.g(network.g().size());
        o1 o1Var = new o1(j1VarI);
        Iterator<N> it = network.e().iterator();
        while (it.hasNext()) {
            o1Var.p(it.next());
        }
        for (E e10 : network.g()) {
            h0<N> h0VarI = network.I(e10);
            o1Var.M(h0VarI.f(), h0VarI.i(), e10);
        }
        return o1Var;
    }

    public static <N, V> h1<N, V> j(y1<N, V> y1Var) {
        z1 z1VarG = z1.g(y1Var);
        z1VarG.f(y1Var.e().size());
        p1 p1Var = new p1(z1VarG);
        Iterator<N> it = y1Var.e().iterator();
        while (it.hasNext()) {
            p1Var.p(it.next());
        }
        mb<h0<N>> mbVarB = ((e.a) y1Var.g()).iterator();
        while (mbVarB.hasNext()) {
            h0<N> next = mbVarB.next();
            N nF = next.f();
            N nI = next.i();
            V vC = y1Var.C(next.f(), next.i(), null);
            Objects.requireNonNull(vC);
            p1Var.x(nF, nI, vC);
        }
        return p1Var;
    }

    public static <N> boolean k(m0<N> graph) {
        int size = graph.g().size();
        if (size == 0) {
            return false;
        }
        if (!graph.c() && size >= graph.e().size()) {
            return true;
        }
        HashMap mapA0 = a8.a0(graph.e().size());
        Iterator<N> it = graph.e().iterator();
        while (it.hasNext()) {
            if (q(graph, mapA0, it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean l(i1<?, ?> network) {
        if (network.c() || !network.B() || network.g().size() <= network.t().g().size()) {
            return k(network.t());
        }
        return true;
    }

    public static <N> f1<N> m(m0<N> m0Var, Iterable<? extends N> iterable) {
        n1 n1Var;
        if (iterable instanceof Collection) {
            n0 n0VarG = n0.g(m0Var);
            n0VarG.f(((Collection) iterable).size());
            n1Var = new n1(n0VarG);
        } else {
            n1Var = new n1(n0.g(m0Var));
        }
        Iterator<? extends N> it = iterable.iterator();
        while (it.hasNext()) {
            n1Var.p(it.next());
        }
        for (N n10 : n1Var.e()) {
            for (N n11 : m0Var.a((Object) n10)) {
                if (n1Var.e().contains(n11)) {
                    n1Var.J(n10, n11);
                }
            }
        }
        return n1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <N, E> g1<N, E> n(i1<N, E> i1Var, Iterable<? extends N> iterable) {
        o1 o1Var;
        if (iterable instanceof Collection) {
            j1 j1VarI = j1.i(i1Var);
            j1VarI.h(((Collection) iterable).size());
            o1Var = new o1(j1VarI);
        } else {
            o1Var = new o1(j1.i(i1Var));
        }
        Iterator<? extends N> it = iterable.iterator();
        while (it.hasNext()) {
            ((o1) o1Var).p(it.next());
        }
        mb mbVarB = ((c1.a) ((q1) o1Var).e()).iterator();
        while (true) {
            c1.a.C0889a c0889a = (c1.a.C0889a) mbVarB;
            if (!c0889a.f83853a.hasNext()) {
                return (g1<N, E>) o1Var;
            }
            Object next = c0889a.next();
            for (E e10 : i1Var.z(next)) {
                Object objB = i1Var.I(e10).b(next);
                if (c1.this.e(objB)) {
                    ((o1) o1Var).M(next, objB, e10);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <N, V> h1<N, V> o(y1<N, V> y1Var, Iterable<? extends N> iterable) {
        p1 p1Var;
        if (iterable instanceof Collection) {
            z1 z1VarG = z1.g(y1Var);
            z1VarG.f(((Collection) iterable).size());
            p1Var = new p1(z1VarG);
        } else {
            p1Var = new p1(z1.g(y1Var));
        }
        Iterator<? extends N> it = iterable.iterator();
        while (it.hasNext()) {
            ((p1) p1Var).p(it.next());
        }
        mb mbVarB = ((c1.a) ((r1) p1Var).e()).iterator();
        while (true) {
            c1.a.C0889a c0889a = (c1.a.C0889a) mbVarB;
            if (!c0889a.f83853a.hasNext()) {
                return (h1<N, V>) p1Var;
            }
            Object next = c0889a.next();
            for (Object obj : y1Var.a(next)) {
                if (c1.this.e(obj)) {
                    Object objC = y1Var.C(next, obj, null);
                    Objects.requireNonNull(objC);
                    ((p1) p1Var).x(next, obj, objC);
                }
            }
        }
    }

    public static <N> y6<N> p(m0<N> graph, N node) {
        com.google.common.base.j0.u(graph.e().contains(node), "Node %s is not an element of this graph.", node);
        return y6.z(new t1.a(graph, graph).b(node));
    }

    private static <N> boolean q(m0<N> graph, Map<Object, b> visitedNodes, N startNode) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(new a(startNode));
        while (!arrayDeque.isEmpty()) {
            a aVar = (a) arrayDeque.removeLast();
            a aVar2 = (a) arrayDeque.peekLast();
            arrayDeque.addLast(aVar);
            N n10 = aVar.f83922a;
            N n11 = aVar2 == null ? null : aVar2.f83922a;
            if (aVar.f83923b == null) {
                b bVar = visitedNodes.get(n10);
                if (bVar == b.COMPLETE) {
                    arrayDeque.removeLast();
                } else {
                    b bVar2 = b.PENDING;
                    if (bVar == bVar2) {
                        return true;
                    }
                    visitedNodes.put(n10, bVar2);
                    aVar.f83923b = new ArrayDeque(graph.a((Object) n10));
                }
            }
            if (!aVar.f83923b.isEmpty()) {
                N nRemove = aVar.f83923b.remove();
                if (c(graph, nRemove, n11)) {
                    arrayDeque.addLast(new a(nRemove));
                }
            }
            arrayDeque.removeLast();
            visitedNodes.put(n10, b.COMPLETE);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <N> t0<N> r(m0<N> graph) {
        n0 n0VarG = n0.g(graph);
        n0VarG.f83888b = true;
        t0.a aVar = new t0.a(n0VarG);
        if (graph.c()) {
            for (N n10 : graph.e()) {
                mb it = p(graph, n10).iterator();
                while (it.hasNext()) {
                    aVar.d(n10, it.next());
                }
            }
        } else {
            HashSet hashSet = new HashSet();
            for (N n11 : graph.e()) {
                if (!hashSet.contains(n11)) {
                    y6 y6VarP = p(graph, n11);
                    hashSet.addAll(y6VarP);
                    int i10 = 1;
                    for (Object obj : y6VarP) {
                        int i11 = i10 + 1;
                        Iterator it2 = n7.D(y6VarP, i10).iterator();
                        while (it2.hasNext()) {
                            aVar.d(obj, it2.next());
                        }
                        i10 = i11;
                    }
                }
            }
        }
        return aVar.b();
    }

    static <N> h0<N> s(h0<N> endpoints) {
        return endpoints.c() ? h0.m(endpoints.o(), endpoints.n()) : endpoints;
    }

    public static <N> m0<N> t(m0<N> graph) {
        return !graph.c() ? graph : graph instanceof c ? ((c) graph).f83924a : new c(graph);
    }

    public static <N, E> i1<N, E> u(i1<N, E> network) {
        return !network.c() ? network : network instanceof d ? ((d) network).f83926a : new d(network);
    }

    public static <N, V> y1<N, V> v(y1<N, V> graph) {
        return !graph.c() ? graph : graph instanceof e ? ((e) graph).f83927a : new e(graph);
    }
}