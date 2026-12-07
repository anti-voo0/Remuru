package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedSet;

/* JADX INFO: compiled from: SortedSetMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public interface ia<K, V> extends x9<K, V> {
    @tb.a
    Comparator<? super V> W0();

    @Override // com.google.common.collect.x9, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    SortedSet<V> b(@tb.a Object key);

    @Override // com.google.common.collect.x9, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    SortedSet<V> c(@a9 K key, Iterable<? extends V> values);

    @Override // com.google.common.collect.x9, com.google.common.collect.j8, com.google.common.collect.v7
    Map<K, Collection<V>> e();

    @Override // com.google.common.collect.x9, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    SortedSet<V> v(@a9 K key);
}