package com.google.common.collect;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingSetMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class o5<K, V> extends h5<K, V> implements x9<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.h5
    /* JADX INFO: renamed from: Q4, reason: merged with bridge method [inline-methods] */
    public abstract x9<K, V> P4();

    @Override // com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public Set<V> b(@tb.a Object key) {
        return P4().b(key);
    }

    @Override // com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public Set<V> c(@a9 K key, Iterable<? extends V> values) {
        return P4().c((Object) key, (Iterable) values);
    }

    @Override // com.google.common.collect.h5, com.google.common.collect.j8
    public Set<Map.Entry<K, V>> entries() {
        return P4().entries();
    }

    @Override // com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public Set<V> v(@a9 K key) {
        return P4().v((Object) key);
    }
}