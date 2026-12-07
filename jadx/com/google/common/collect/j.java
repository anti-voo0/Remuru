package com.google.common.collect;

import com.google.common.collect.a8;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: AbstractNavigableMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
abstract class j<K, V> extends a8.a0<K, V> implements NavigableMap<K, V> {

    /* JADX INFO: compiled from: AbstractNavigableMap.java */
    private final class b extends a8.q<K, V> {
        private b() {
        }

        @Override // com.google.common.collect.a8.q
        Iterator<Map.Entry<K, V>> a5() {
            return j.this.b();
        }

        @Override // com.google.common.collect.a8.q
        NavigableMap<K, V> b5() {
            return j.this;
        }
    }

    j() {
    }

    abstract Iterator<Map.Entry<K, V>> b();

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> ceilingEntry(@a9 K key) {
        return tailMap(key, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K ceilingKey(@a9 K k10) {
        return (K) a8.T(ceilingEntry(k10));
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> descendingKeySet() {
        return descendingMap().navigableKeySet();
    }

    public NavigableMap<K, V> descendingMap() {
        return new b();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> firstEntry() {
        return (Map.Entry) o7.I(a(), null);
    }

    @Override // java.util.SortedMap
    @a9
    public K firstKey() {
        Map.Entry<K, V> entryFirstEntry = firstEntry();
        if (entryFirstEntry != null) {
            return entryFirstEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> floorEntry(@a9 K key) {
        return headMap(key, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K floorKey(@a9 K k10) {
        return (K) a8.T(floorEntry(k10));
    }

    @Override // java.util.AbstractMap, java.util.Map
    @tb.a
    public abstract V get(@tb.a Object key);

    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap<K, V> headMap(@a9 K toKey) {
        return headMap(toKey, false);
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> higherEntry(@a9 K key) {
        return tailMap(key, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K higherKey(@a9 K k10) {
        return (K) a8.T(higherEntry(k10));
    }

    @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
    public Set<K> keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> lastEntry() {
        return (Map.Entry) o7.I(b(), null);
    }

    @Override // java.util.SortedMap
    @a9
    public K lastKey() {
        Map.Entry<K, V> entryLastEntry = lastEntry();
        if (entryLastEntry != null) {
            return entryLastEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> lowerEntry(@a9 K key) {
        return headMap(key, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K lowerKey(@a9 K k10) {
        return (K) a8.T(lowerEntry(k10));
    }

    public NavigableSet<K> navigableKeySet() {
        return new a8.e0((Map) this);
    }

    @tb.a
    public Map.Entry<K, V> pollFirstEntry() {
        return (Map.Entry) o7.T(a());
    }

    @tb.a
    public Map.Entry<K, V> pollLastEntry() {
        return (Map.Entry) o7.T(b());
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap<K, V> subMap(@a9 K fromKey, @a9 K toKey) {
        return subMap(fromKey, true, toKey, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public SortedMap<K, V> tailMap(@a9 K fromKey) {
        return tailMap(fromKey, true);
    }
}