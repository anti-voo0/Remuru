package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: FilteredEntrySetMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class k4<K, V> extends i4<K, V> implements q4<K, V> {
    k4(x9<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> predicate) {
        super(unfiltered, predicate);
    }

    @Override // com.google.common.collect.i4, com.google.common.collect.j8, com.google.common.collect.v7
    public Collection b(@tb.a Object key) {
        return (Set) super.b(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public Collection c(@a9 Object key, Iterable values) {
        return (Set) super.c(key, values);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public Collection entries() {
        return (Set) super.entries();
    }

    @Override // com.google.common.collect.i4, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public Collection v(@a9 Object key) {
        return (Set) super.v(key);
    }

    @Override // com.google.common.collect.i4, com.google.common.collect.o4
    public j8 i() {
        return (x9) this.f82662f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i4, com.google.common.collect.h
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Set<Map.Entry<K, V>> d() {
        return y9.i(((x9) this.f82662f).entries(), this.f82663g);
    }

    @Override // com.google.common.collect.i4, com.google.common.collect.j8, com.google.common.collect.v7
    public Set<V> b(@tb.a Object key) {
        return (Set) super.b(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public Set<V> c(@a9 K key, Iterable<? extends V> values) {
        return (Set) super.c((Object) key, (Iterable) values);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public Set<Map.Entry<K, V>> entries() {
        return (Set) super.entries();
    }

    @Override // com.google.common.collect.i4, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public Set<V> v(@a9 K key) {
        return (Set) super.v((Object) key);
    }

    @Override // com.google.common.collect.i4, com.google.common.collect.o4
    public x9<K, V> i() {
        return (x9) this.f82662f;
    }
}