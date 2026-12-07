package com.google.common.collect;

import com.google.common.collect.a8;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedMap;

/* JADX INFO: compiled from: ForwardingNavigableMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
public abstract class j5<K, V> extends p5<K, V> implements NavigableMap<K, V> {

    /* JADX INFO: compiled from: ForwardingNavigableMap.java */
    protected class a extends a8.q<K, V> {

        /* JADX INFO: renamed from: com.google.common.collect.j5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ForwardingNavigableMap.java */
        class C0868a implements Iterator<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @tb.a
            private Map.Entry<K, V> f82727a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @tb.a
            private Map.Entry<K, V> f82728b;

            C0868a() {
                this.f82728b = a.this.b5().lastEntry();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                Map.Entry<K, V> entry = this.f82728b;
                if (entry == null) {
                    throw new NoSuchElementException();
                }
                this.f82727a = entry;
                this.f82728b = a.this.b5().lowerEntry(this.f82728b.getKey());
                return entry;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f82728b != null;
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.f82727a == null) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                a.this.b5().remove(this.f82727a.getKey());
                this.f82727a = null;
            }
        }

        public a() {
        }

        @Override // com.google.common.collect.a8.q
        protected Iterator<Map.Entry<K, V>> a5() {
            return new C0868a();
        }

        @Override // com.google.common.collect.a8.q
        NavigableMap<K, V> b5() {
            return j5.this;
        }
    }

    /* JADX INFO: compiled from: ForwardingNavigableMap.java */
    protected class b extends a8.e0<K, V> {
        public b() {
            super((Map) j5.this);
        }
    }

    protected j5() {
    }

    @Override // com.google.common.collect.p5
    protected SortedMap<K, V> a5(@a9 K fromKey, @a9 K toKey) {
        return subMap(fromKey, true, toKey, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.p5
    /* JADX INFO: renamed from: c5, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract NavigableMap<K, V> P4();

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> ceilingEntry(@a9 K key) {
        return b5().ceilingEntry(key);
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K ceilingKey(@a9 K key) {
        return b5().ceilingKey(key);
    }

    @tb.a
    protected Map.Entry<K, V> d5(@a9 K key) {
        return tailMap(key, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> descendingKeySet() {
        return b5().descendingKeySet();
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> descendingMap() {
        return b5().descendingMap();
    }

    @tb.a
    protected K e5(@a9 K k10) {
        return (K) a8.T(ceilingEntry(k10));
    }

    protected NavigableSet<K> f5() {
        return descendingMap().navigableKeySet();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> firstEntry() {
        return b5().firstEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> floorEntry(@a9 K key) {
        return b5().floorEntry(key);
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K floorKey(@a9 K key) {
        return b5().floorKey(key);
    }

    @tb.a
    protected Map.Entry<K, V> g5() {
        return (Map.Entry) n7.v(entrySet(), null);
    }

    protected K h5() {
        Map.Entry<K, V> entryFirstEntry = firstEntry();
        if (entryFirstEntry != null) {
            return entryFirstEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> headMap(@a9 K toKey, boolean inclusive) {
        return b5().headMap(toKey, inclusive);
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> higherEntry(@a9 K key) {
        return b5().higherEntry(key);
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K higherKey(@a9 K key) {
        return b5().higherKey(key);
    }

    @tb.a
    protected Map.Entry<K, V> i5(@a9 K key) {
        return headMap(key, true).lastEntry();
    }

    @tb.a
    protected K j5(@a9 K k10) {
        return (K) a8.T(floorEntry(k10));
    }

    protected SortedMap<K, V> k5(@a9 K toKey) {
        return headMap(toKey, false);
    }

    @tb.a
    protected Map.Entry<K, V> l5(@a9 K key) {
        return tailMap(key, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> lastEntry() {
        return b5().lastEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> lowerEntry(@a9 K key) {
        return b5().lowerEntry(key);
    }

    @Override // java.util.NavigableMap
    @tb.a
    public K lowerKey(@a9 K key) {
        return b5().lowerKey(key);
    }

    @tb.a
    protected K m5(@a9 K k10) {
        return (K) a8.T(higherEntry(k10));
    }

    @tb.a
    protected Map.Entry<K, V> n5() {
        return (Map.Entry) n7.v(descendingMap().entrySet(), null);
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> navigableKeySet() {
        return b5().navigableKeySet();
    }

    protected K o5() {
        Map.Entry<K, V> entryLastEntry = lastEntry();
        if (entryLastEntry != null) {
            return entryLastEntry.getKey();
        }
        throw new NoSuchElementException();
    }

    @tb.a
    protected Map.Entry<K, V> p5(@a9 K key) {
        return headMap(key, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> pollFirstEntry() {
        return b5().pollFirstEntry();
    }

    @Override // java.util.NavigableMap
    @tb.a
    public Map.Entry<K, V> pollLastEntry() {
        return b5().pollLastEntry();
    }

    @tb.a
    protected K q5(@a9 K k10) {
        return (K) a8.T(lowerEntry(k10));
    }

    @tb.a
    protected Map.Entry<K, V> r5() {
        return (Map.Entry) o7.T(entrySet().iterator());
    }

    @tb.a
    protected Map.Entry<K, V> s5() {
        return (Map.Entry) o7.T(descendingMap().entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> subMap(@a9 K fromKey, boolean fromInclusive, @a9 K toKey, boolean toInclusive) {
        return b5().subMap(fromKey, fromInclusive, toKey, toInclusive);
    }

    protected SortedMap<K, V> t5(@a9 K fromKey) {
        return tailMap(fromKey, true);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> tailMap(@a9 K fromKey, boolean inclusive) {
        return b5().tailMap(fromKey, inclusive);
    }
}