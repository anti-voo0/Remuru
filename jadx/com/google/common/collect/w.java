package com.google.common.collect;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: BiMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public interface w<K, V> extends Map<K, V> {
    @tb.a
    @y5.a
    V N1(@a9 K key, @a9 V value);

    @tb.a
    @y5.a
    V put(@a9 K key, @a9 V value);

    void putAll(Map<? extends K, ? extends V> map);

    @Override // com.google.common.collect.w
    Set<V> values();

    w<V, K> w2();
}