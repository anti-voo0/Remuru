package com.google.common.collect;

import java.lang.Comparable;
import java.util.Map;

/* JADX INFO: compiled from: RangeMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
@y5.f("Use ImmutableRangeMap or TreeRangeMap")
public interface g9<K extends Comparable, V> {
    void a(e9<K> range);

    e9<K> c();

    void clear();

    g9<K, V> d(e9<K> range);

    Map<e9<K>, V> e();

    boolean equals(@tb.a Object o10);

    @tb.a
    Map.Entry<e9<K>, V> f(K key);

    Map<e9<K>, V> g();

    void h(g9<K, ? extends V> rangeMap);

    int hashCode();

    void i(e9<K> range, V value);

    @tb.a
    V j(K key);

    void k(e9<K> range, V value);

    String toString();
}