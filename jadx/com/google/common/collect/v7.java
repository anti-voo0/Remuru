package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ListMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public interface v7<K, V> extends j8<K, V> {
    @Override // 
    @y5.a
    List<V> b(@tb.a Object key);

    @Override // 
    @y5.a
    List<V> c(@a9 K key, Iterable<? extends V> values);

    Map<K, Collection<V>> e();

    boolean equals(@tb.a Object obj);

    @Override // 
    /* JADX INFO: renamed from: get */
    List<V> v(@a9 K key);
}