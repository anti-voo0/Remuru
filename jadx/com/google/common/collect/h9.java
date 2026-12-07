package com.google.common.collect;

import java.lang.Comparable;
import java.util.Set;

/* JADX INFO: compiled from: RangeSet.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
@y5.f("Use ImmutableRangeSet or TreeRangeSet")
public interface h9<C extends Comparable> {
    void a(e9<C> range);

    boolean b(C value);

    e9<C> c();

    void clear();

    h9<C> d();

    boolean e(e9<C> otherRange);

    boolean equals(@tb.a Object obj);

    void f(Iterable<e9<C>> ranges);

    boolean g(h9<C> other);

    @tb.a
    e9<C> h(C value);

    int hashCode();

    boolean i(e9<C> otherRange);

    boolean isEmpty();

    boolean j(Iterable<e9<C>> other);

    h9<C> k(e9<C> view);

    Set<e9<C>> l();

    Set<e9<C>> m();

    void n(h9<C> other);

    void o(e9<C> range);

    void p(Iterable<e9<C>> ranges);

    void q(h9<C> other);

    String toString();
}