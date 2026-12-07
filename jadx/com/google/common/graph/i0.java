package com.google.common.graph;

import com.google.common.collect.y6;
import com.google.common.collect.y9;
import com.google.common.graph.h0;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: EndpointPairIterator.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
abstract class i0<N> extends com.google.common.collect.c<h0<N>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x<N> f83879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<N> f83880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @tb.a
    N f83881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Iterator<N> f83882f;

    /* JADX INFO: compiled from: EndpointPairIterator.java */
    private static final class b<N> extends i0<N> {
        private b(x<N> graph) {
            super(graph);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.c
        @tb.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public h0<N> a() {
            do {
                if (this.f83882f.hasNext()) {
                    N n10 = this.f83881e;
                    Objects.requireNonNull(n10);
                    return new h0.b(n10, this.f83882f.next(), r1);
                }
            } while (d());
            b();
            return null;
        }

        b(x xVar, a aVar) {
            super(xVar);
        }
    }

    /* JADX INFO: compiled from: EndpointPairIterator.java */
    private static final class c<N> extends i0<N> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @tb.a
        private Set<N> f83883g;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.c
        @tb.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public h0<N> a() {
            do {
                Objects.requireNonNull(this.f83883g);
                while (this.f83882f.hasNext()) {
                    N next = this.f83882f.next();
                    if (!this.f83883g.contains(next)) {
                        N n10 = this.f83881e;
                        Objects.requireNonNull(n10);
                        return h0.q(n10, next);
                    }
                }
                this.f83883g.add(this.f83881e);
            } while (d());
            this.f83883g = null;
            b();
            return null;
        }

        private c(x<N> graph) {
            super(graph);
            this.f83883g = y9.y(graph.e().size() + 1);
        }
    }

    static <N> i0<N> e(x<N> graph) {
        return graph.c() ? new b(graph) : new c(graph);
    }

    final boolean d() {
        com.google.common.base.j0.g0(!this.f83882f.hasNext());
        if (!this.f83880d.hasNext()) {
            return false;
        }
        N next = this.f83880d.next();
        this.f83881e = next;
        this.f83882f = this.f83879c.a((Object) next).iterator();
        return true;
    }

    private i0(x<N> graph) {
        this.f83881e = null;
        this.f83882f = y6.J().iterator();
        this.f83879c = graph;
        this.f83880d = graph.e().iterator();
    }
}