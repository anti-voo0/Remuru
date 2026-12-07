package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Multimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@y5.f("Use ImmutableMultimap, HashMultimap, or another implementation")
@com.google.common.annotations.b
public interface j8<K, V> {
    boolean F4(@y5.c("K") @tb.a Object key, @y5.c("V") @tb.a Object value);

    @y5.a
    boolean G3(@a9 K key, Iterable<? extends V> values);

    @y5.a
    boolean S0(j8<? extends K, ? extends V> multimap);

    @y5.a
    Collection<V> b(@y5.c("K") @tb.a Object key);

    @y5.a
    Collection<V> c(@a9 K key, Iterable<? extends V> values);

    void clear();

    boolean containsKey(@y5.c("K") @tb.a Object key);

    boolean containsValue(@y5.c("V") @tb.a Object value);

    Map<K, Collection<V>> e();

    Collection<Map.Entry<K, V>> entries();

    boolean equals(@tb.a Object obj);

    /* JADX INFO: renamed from: get */
    Collection<V> v(@a9 K key);

    int hashCode();

    boolean isEmpty();

    Set<K> keySet();

    @y5.a
    boolean put(@a9 K key, @a9 V value);

    @y5.a
    boolean remove(@y5.c("K") @tb.a Object key, @y5.c("V") @tb.a Object value);

    int size();

    Collection<V> values();

    p8<K> z();
}