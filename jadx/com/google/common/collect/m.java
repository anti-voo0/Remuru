package com.google.common.collect;

import com.google.common.collect.e;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AbstractSetMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class m<K, V> extends e<K, V> implements x9<K, V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f82907i = 7431625294878419160L;

    protected m(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.common.collect.e
    <E> Collection<E> D(Collection<E> collection) {
        return Collections.unmodifiableSet((Set) collection);
    }

    @Override // com.google.common.collect.e
    Collection<V> E(@a9 K key, Collection<V> collection) {
        return new e.n(key, (Set) collection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.e
    /* JADX INFO: renamed from: G */
    public abstract Set<V> t();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.e
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public Set<V> x() {
        return Collections.EMPTY_SET;
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public Map<K, Collection<V>> e() {
        return super.e();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public boolean equals(@tb.a Object object) {
        return m8.g(this, object);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public boolean put(@a9 K key, @a9 V value) {
        return super.put(key, value);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public Set<V> b(@tb.a Object key) {
        return (Set) super.b(key);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public Set<V> c(@a9 K key, Iterable<? extends V> values) {
        return (Set) super.c((Object) key, (Iterable) values);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    public Set<Map.Entry<K, V>> entries() {
        return (Set) super.entries();
    }

    @Override // com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public Set<V> v(@a9 K key) {
        return (Set) super.v((Object) key);
    }
}