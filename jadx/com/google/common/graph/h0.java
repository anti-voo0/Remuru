package com.google.common.graph;

import com.google.common.collect.mb;
import com.google.common.collect.o7;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: EndpointPair.java */
/* JADX INFO: loaded from: classes4.dex */
@y5.j(containerOf = {"N"})
@g0
@com.google.common.annotations.a
public abstract class h0<N> implements Iterable<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f83873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N f83874b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: EndpointPair.java */
    static final class b<N> extends h0<N> {
        private b(N source, N target) {
            super(source, target);
        }

        @Override // com.google.common.graph.h0
        public boolean c() {
            return true;
        }

        @Override // com.google.common.graph.h0
        public boolean equals(@tb.a Object obj) {
            if (obj != this) {
                if (!(obj instanceof h0)) {
                    return false;
                }
                h0 h0Var = (h0) obj;
                if (true != h0Var.c() || !f().equals(h0Var.n()) || !i().equals(h0Var.o())) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.graph.h0
        public int hashCode() {
            return Arrays.hashCode(new Object[]{f(), i()});
        }

        @Override // com.google.common.graph.h0, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // com.google.common.graph.h0
        public N n() {
            return f();
        }

        @Override // com.google.common.graph.h0
        public N o() {
            return i();
        }

        public String toString() {
            return "<" + f() + " -> " + i() + ">";
        }

        b(Object obj, Object obj2, a aVar) {
            super(obj, obj2);
        }
    }

    /* JADX INFO: compiled from: EndpointPair.java */
    private static final class c<N> extends h0<N> {
        private c(N nodeU, N nodeV) {
            super(nodeU, nodeV);
        }

        @Override // com.google.common.graph.h0
        public boolean c() {
            return false;
        }

        @Override // com.google.common.graph.h0
        public boolean equals(@tb.a Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof h0)) {
                return false;
            }
            h0 h0Var = (h0) obj;
            if (h0Var.c()) {
                return false;
            }
            return f().equals(h0Var.f()) ? i().equals(h0Var.i()) : f().equals(h0Var.i()) && i().equals(h0Var.f());
        }

        @Override // com.google.common.graph.h0
        public int hashCode() {
            return i().hashCode() + f().hashCode();
        }

        @Override // com.google.common.graph.h0, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return iterator();
        }

        @Override // com.google.common.graph.h0
        public N n() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        @Override // com.google.common.graph.h0
        public N o() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        public String toString() {
            return "[" + f() + ", " + i() + "]";
        }

        c(Object obj, Object obj2, a aVar) {
            super(obj, obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <N> h0<N> j(m0<?> graph, N nodeU, N nodeV) {
        return graph.c() ? m(nodeU, nodeV) : q(nodeU, nodeV);
    }

    static <N> h0<N> l(i1<?, ?> network, N nodeU, N nodeV) {
        return network.c() ? m(nodeU, nodeV) : q(nodeU, nodeV);
    }

    public static <N> h0<N> m(N source, N target) {
        return new b(source, target, null);
    }

    public static <N> h0<N> q(N nodeU, N nodeV) {
        return new c(nodeV, nodeU, null);
    }

    public final N b(N node) {
        if (node.equals(this.f83873a)) {
            return this.f83874b;
        }
        if (node.equals(this.f83874b)) {
            return this.f83873a;
        }
        throw new IllegalArgumentException("EndpointPair " + this + " does not contain node " + node);
    }

    public abstract boolean c();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final mb<N> iterator() {
        return o7.A(this.f83873a, this.f83874b);
    }

    public abstract boolean equals(@tb.a Object obj);

    public final N f() {
        return this.f83873a;
    }

    public abstract int hashCode();

    public final N i() {
        return this.f83874b;
    }

    public abstract N n();

    public abstract N o();

    private h0(N nodeU, N nodeV) {
        nodeU.getClass();
        this.f83873a = nodeU;
        nodeV.getClass();
        this.f83874b = nodeV;
    }
}