package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AbstractListMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class d<K, V> extends e<K, V> implements v7<K, V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f82477i = 6588350623831699109L;

    protected d(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.common.collect.e
    <E> Collection<E> D(Collection<E> collection) {
        return Collections.unmodifiableList((List) collection);
    }

    @Override // com.google.common.collect.e
    Collection<V> E(@a9 K key, Collection<V> collection) {
        return F(key, (List) collection, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.e
    /* JADX INFO: renamed from: G */
    public abstract List<V> t();

    List<V> H() {
        return Collections.EMPTY_LIST;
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

    @Override // com.google.common.collect.e
    /* bridge */ /* synthetic */ Collection x() {
        H();
        return Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public List<V> b(@tb.a Object key) {
        return (List) super.b(key);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public List<V> c(@a9 K key, Iterable<? extends V> values) {
        return (List) super.c((Object) key, (Iterable) values);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public List<V> v(@a9 K key) {
        return (List) super.v((Object) key);
    }
}