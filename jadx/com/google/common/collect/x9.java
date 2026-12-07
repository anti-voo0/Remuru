package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: SetMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public interface x9<K, V> extends j8<K, V> {
    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    Set<V> b(@tb.a Object key);

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    Set<V> c(@a9 K key, Iterable<? extends V> values);

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    Map<K, Collection<V>> e();

    @Override // com.google.common.collect.j8
    Set<Map.Entry<K, V>> entries();

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    boolean equals(@tb.a Object obj);

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    Set<V> v(@a9 K key);
}