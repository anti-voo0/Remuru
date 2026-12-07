package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: FilteredKeySetMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class n4<K, V> extends m4<K, V> implements q4<K, V> {

    /* JADX INFO: compiled from: FilteredKeySetMultimap.java */
    class a extends m4<K, V>.c implements Set<Map.Entry<K, V>> {
        a() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tb.a Object o10) {
            return y9.g(this, o10);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return y9.k(this);
        }
    }

    n4(x9<K, V> unfiltered, com.google.common.base.k0<? super K> keyPredicate) {
        super(unfiltered, keyPredicate);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.j8, com.google.common.collect.v7
    public Collection b(@tb.a Object key) {
        return (Set) super.b(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public Collection c(@a9 Object key, Iterable values) {
        return (Set) super.c(key, values);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.h
    Collection d() {
        return new a();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public Collection entries() {
        return (Set) super.entries();
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public Collection v(@a9 Object key) {
        return (Set) super.v(key);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.o4
    public j8 i() {
        return (x9) this.f82909f;
    }

    Set<Map.Entry<K, V>> m() {
        return new a();
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.j8, com.google.common.collect.v7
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

    @Override // com.google.common.collect.m4, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public Set<V> v(@a9 K key) {
        return (Set) super.v((Object) key);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.o4
    public x9<K, V> i() {
        return (x9) this.f82909f;
    }
}