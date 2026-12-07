package com.google.common.collect;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: FilteredKeyListMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class l4<K, V> extends m4<K, V> implements v7<K, V> {
    l4(v7<K, V> unfiltered, com.google.common.base.k0<? super K> keyPredicate) {
        super(unfiltered, keyPredicate);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.j8, com.google.common.collect.v7
    public Collection b(@tb.a Object key) {
        return (List) super.b(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public Collection c(@a9 Object key, Iterable values) {
        return (List) super.c(key, values);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.o4
    public j8 i() {
        return (v7) this.f82909f;
    }

    public v7<K, V> m() {
        return (v7) this.f82909f;
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.j8, com.google.common.collect.v7
    public List<V> b(@tb.a Object key) {
        return (List) super.b(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public List<V> c(@a9 K key, Iterable<? extends V> values) {
        return (List) super.c((Object) key, (Iterable) values);
    }

    @Override // com.google.common.collect.m4, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public List<V> v(@a9 K key) {
        return (List) super.v((Object) key);
    }
}