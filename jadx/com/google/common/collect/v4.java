package com.google.common.collect;

import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: ForwardingConcurrentMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class v4<K, V> extends f5<K, V> implements ConcurrentMap<K, V> {
    protected v4() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.f5
    /* JADX INFO: renamed from: Z4 */
    public abstract ConcurrentMap<K, V> P4();

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @tb.a
    @y5.a
    public V putIfAbsent(K key, V value) {
        return P4().putIfAbsent(key, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @y5.a
    public boolean remove(@tb.a Object key, @tb.a Object value) {
        return P4().remove(key, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @tb.a
    @y5.a
    public V replace(K key, V value) {
        return P4().replace(key, value);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @y5.a
    public boolean replace(K key, V oldValue, V newValue) {
        return P4().replace(key, oldValue, newValue);
    }
}