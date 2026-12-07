package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ForwardingMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public abstract class h5<K, V> extends l5 implements j8<K, V> {
    protected h5() {
    }

    @Override // com.google.common.collect.j8
    public boolean F4(@tb.a Object key, @tb.a Object value) {
        return P4().F4(key, value);
    }

    @Override // com.google.common.collect.j8
    @y5.a
    public boolean G3(@a9 K key, Iterable<? extends V> values) {
        return P4().G3(key, values);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.l5
    public abstract j8<K, V> b5();

    @Override // com.google.common.collect.j8
    @y5.a
    public boolean S0(j8<? extends K, ? extends V> multimap) {
        return P4().S0(multimap);
    }

    @y5.a
    public Collection<V> b(@tb.a Object key) {
        return P4().b(key);
    }

    @y5.a
    public Collection<V> c(@a9 K key, Iterable<? extends V> values) {
        return P4().c(key, values);
    }

    @Override // com.google.common.collect.j8
    public void clear() {
        P4().clear();
    }

    @Override // com.google.common.collect.j8
    public boolean containsKey(@tb.a Object key) {
        return P4().containsKey(key);
    }

    @Override // com.google.common.collect.j8
    public boolean containsValue(@tb.a Object value) {
        return P4().containsValue(value);
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    public Map<K, Collection<V>> e() {
        return P4().e();
    }

    @Override // com.google.common.collect.j8
    public Collection<Map.Entry<K, V>> entries() {
        return P4().entries();
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    public boolean equals(@tb.a Object object) {
        return object == this || P4().equals(object);
    }

    /* JADX INFO: renamed from: get */
    public Collection<V> v(@a9 K key) {
        return P4().v(key);
    }

    @Override // com.google.common.collect.j8
    public int hashCode() {
        return P4().hashCode();
    }

    @Override // com.google.common.collect.j8
    public boolean isEmpty() {
        return P4().isEmpty();
    }

    @Override // com.google.common.collect.j8
    public Set<K> keySet() {
        return P4().keySet();
    }

    @Override // com.google.common.collect.j8
    @y5.a
    public boolean put(@a9 K key, @a9 V value) {
        return P4().put(key, value);
    }

    @Override // com.google.common.collect.j8
    @y5.a
    public boolean remove(@tb.a Object key, @tb.a Object value) {
        return P4().remove(key, value);
    }

    @Override // com.google.common.collect.j8
    public int size() {
        return P4().size();
    }

    @Override // com.google.common.collect.j8
    public Collection<V> values() {
        return P4().values();
    }

    @Override // com.google.common.collect.j8
    public p8<K> z() {
        return P4().z();
    }
}