package com.google.common.collect;

import com.google.common.collect.e;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: AbstractSortedSetMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class p<K, V> extends m<K, V> implements ia<K, V> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f83133j = 430848587173315748L;

    protected p(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e
    Collection<V> E(@a9 K key, Collection<V> collection) {
        return collection instanceof NavigableSet ? new e.m(key, (NavigableSet) collection, null) : new e.o(key, (SortedSet) collection, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.m, com.google.common.collect.e
    /* JADX INFO: renamed from: I */
    public abstract SortedSet<V> t();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.m, com.google.common.collect.e
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public SortedSet<V> x() {
        return (SortedSet<V>) D(t());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.m, com.google.common.collect.e
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public <E> SortedSet<E> D(Collection<E> collection) {
        return collection instanceof NavigableSet ? y9.P((NavigableSet) collection) : Collections.unmodifiableSortedSet((SortedSet) collection);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public Map<K, Collection<V>> e() {
        return super.e();
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    public Collection<V> values() {
        return super.values();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public SortedSet<V> b(@tb.a Object key) {
        return (SortedSet) super.b(key);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public SortedSet<V> c(@a9 K key, Iterable<? extends V> values) {
        return (SortedSet) super.c((Object) key, (Iterable) values);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public SortedSet<V> v(@a9 K key) {
        return (SortedSet) super.v((Object) key);
    }
}