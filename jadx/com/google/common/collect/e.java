package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.h;
import com.google.common.collect.m8;
import com.google.common.collect.o7;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class e<K, V> extends com.google.common.collect.h<K, V> implements Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f82499h = 2447537837011683357L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient Map<K, Collection<V>> f82500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient int f82501g;

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class a extends e<K, V>.d<V> {
        a() {
            super();
        }

        @Override // com.google.common.collect.e.d
        @a9
        V a(@a9 K key, @a9 V value) {
            return value;
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class b extends e<K, V>.d<Map.Entry<K, V>> {
        b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.e.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(@a9 K key, @a9 V value) {
            return new h6(key, value);
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class c extends a8.r0<K, Collection<V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final transient Map<K, Collection<V>> f82504d;

        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a extends a8.s<K, Collection<V>> {
            a() {
            }

            @Override // com.google.common.collect.a8.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tb.a Object o10) {
                return b3.j(c.this.f82504d.entrySet(), o10);
            }

            @Override // com.google.common.collect.a8.s
            Map<K, Collection<V>> i() {
                return c.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return c.this.new b();
            }

            @Override // com.google.common.collect.a8.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tb.a Object o10) {
                if (!contains(o10)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o10;
                Objects.requireNonNull(entry);
                e.this.B(entry.getKey());
                return true;
            }
        }

        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator<Map.Entry<K, Collection<V>>> f82507a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @tb.a
            Collection<V> f82508b;

            b() {
                this.f82507a = c.this.f82504d.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f82507a.next();
                this.f82508b = next.getValue();
                return c.this.g(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f82507a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                com.google.common.base.j0.h0(this.f82508b != null, "no calls to next() since the last call to remove()");
                this.f82507a.remove();
                e.q(e.this, this.f82508b.size());
                this.f82508b.clear();
                this.f82508b = null;
            }
        }

        c(Map<K, Collection<V>> submap) {
            this.f82504d = submap;
        }

        @Override // com.google.common.collect.a8.r0
        protected Set<Map.Entry<K, Collection<V>>> a() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f82504d == e.this.f82500f) {
                e.this.clear();
            } else {
                o7.g(new b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return a8.o0(this.f82504d, key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(@tb.a Object key) {
            Collection<V> collection = (Collection) a8.p0(this.f82504d, key);
            if (collection == null) {
                return null;
            }
            return e.this.E(key, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(@tb.a Object key) {
            Collection<V> collectionRemove = this.f82504d.remove(key);
            if (collectionRemove == null) {
                return null;
            }
            Collection<V> collectionT = e.this.t();
            collectionT.addAll(collectionRemove);
            e.q(e.this, collectionRemove.size());
            collectionRemove.clear();
            return collectionT;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(@tb.a Object object) {
            return this == object || this.f82504d.equals(object);
        }

        Map.Entry<K, Collection<V>> g(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return new h6(key, e.this.E(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f82504d.hashCode();
        }

        @Override // com.google.common.collect.a8.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<K> keySet() {
            return e.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f82504d.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f82504d.toString();
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator<Map.Entry<K, Collection<V>>> f82510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        K f82511b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        Collection<V> f82512c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Iterator<V> f82513d = o7.m.INSTANCE;

        d() {
            this.f82510a = e.this.f82500f.entrySet().iterator();
        }

        abstract T a(@a9 K key, @a9 V value);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82510a.hasNext() || this.f82513d.hasNext();
        }

        @Override // java.util.Iterator
        @a9
        public T next() {
            if (!this.f82513d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f82510a.next();
                this.f82511b = next.getKey();
                Collection<V> value = next.getValue();
                this.f82512c = value;
                this.f82513d = value.iterator();
            }
            return a(this.f82511b, this.f82513d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f82513d.remove();
            Collection<V> collection = this.f82512c;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f82510a.remove();
            }
            e.o(e.this);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class C0865e extends a8.b0<K, Collection<V>> {

        /* JADX INFO: renamed from: com.google.common.collect.e$e$a */
        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a implements Iterator<K> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @tb.a
            Map.Entry<K, Collection<V>> f82516a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Iterator f82517b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ C0865e f82518c;

            a(final C0865e this$1, final Iterator val$entryIterator) {
                this.f82517b = val$entryIterator;
                this.f82518c = this$1;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f82517b.hasNext();
            }

            @Override // java.util.Iterator
            @a9
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f82517b.next();
                this.f82516a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                com.google.common.base.j0.h0(this.f82516a != null, "no calls to next() since the last call to remove()");
                Collection<V> value = this.f82516a.getValue();
                this.f82517b.remove();
                e.q(e.this, value.size());
                value.clear();
                this.f82516a = null;
            }
        }

        C0865e(final Map<K, Collection<V>> subMap) {
            super(subMap);
        }

        @Override // com.google.common.collect.a8.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            o7.g(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> c10) {
            return j().keySet().containsAll(c10);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@tb.a Object object) {
            return this == object || j().keySet().equals(object);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return j().keySet().hashCode();
        }

        @Override // com.google.common.collect.a8.b0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this, j().entrySet().iterator());
        }

        @Override // com.google.common.collect.a8.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object key) {
            int size;
            Collection collection = (Collection) j().remove(key);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                e.q(e.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private final class f extends e<K, V>.i implements NavigableMap<K, Collection<V>> {
        f(NavigableMap<K, Collection<V>> submap) {
            super(submap);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, Collection<V>> ceilingEntry(@a9 K key) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = j().ceilingEntry(key);
            if (entryCeilingEntry == null) {
                return null;
            }
            return g(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K ceilingKey(@a9 K key) {
            return j().ceilingKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new f(j().descendingMap());
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = j().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return g(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, Collection<V>> floorEntry(@a9 K key) {
            Map.Entry<K, Collection<V>> entryFloorEntry = j().floorEntry(key);
            if (entryFloorEntry == null) {
                return null;
            }
            return g(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K floorKey(@a9 K key) {
            return j().floorKey(key);
        }

        @Override // com.google.common.collect.e.i, java.util.SortedMap, java.util.NavigableMap
        public SortedMap headMap(@a9 Object toKey) {
            return headMap(toKey, false);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, Collection<V>> higherEntry(@a9 K key) {
            Map.Entry<K, Collection<V>> entryHigherEntry = j().higherEntry(key);
            if (entryHigherEntry == null) {
                return null;
            }
            return g(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K higherKey(@a9 K key) {
            return j().higherKey(key);
        }

        @Override // com.google.common.collect.e.i
        /* JADX INFO: renamed from: i */
        public SortedSet keySet() {
            return (NavigableSet) super.keySet();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.e.i
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<K> h() {
            return new g(j());
        }

        @Override // com.google.common.collect.e.i, com.google.common.collect.e.c, com.google.common.collect.a8.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set keySet() {
            return (NavigableSet) super.keySet();
        }

        public NavigableMap<K, Collection<V>> l(@a9 K toKey) {
            return headMap(toKey, false);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = j().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return g(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, Collection<V>> lowerEntry(@a9 K key) {
            Map.Entry<K, Collection<V>> entryLowerEntry = j().lowerEntry(key);
            if (entryLowerEntry == null) {
                return null;
            }
            return g(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K lowerKey(@a9 K key) {
            return j().lowerKey(key);
        }

        public NavigableSet<K> m() {
            return (NavigableSet) super.keySet();
        }

        @tb.a
        Map.Entry<K, Collection<V>> n(Iterator<Map.Entry<K, Collection<V>>> entryIterator) {
            if (!entryIterator.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = entryIterator.next();
            Collection<V> collectionT = e.this.t();
            collectionT.addAll(next.getValue());
            entryIterator.remove();
            return new h6(next.getKey(), e.this.D(collectionT));
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return (NavigableSet) super.keySet();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.e.i
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> j() {
            return (NavigableMap) ((SortedMap) this.f82504d);
        }

        public NavigableMap<K, Collection<V>> p(@a9 K fromKey, @a9 K toKey) {
            return subMap(fromKey, true, toKey, false);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return n(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return n(((a8.r0) descendingMap()).entrySet().iterator());
        }

        public NavigableMap<K, Collection<V>> q(@a9 K fromKey) {
            return tailMap(fromKey, true);
        }

        @Override // com.google.common.collect.e.i, java.util.SortedMap, java.util.NavigableMap
        public SortedMap subMap(@a9 Object fromKey, @a9 Object toKey) {
            return subMap(fromKey, true, toKey, false);
        }

        @Override // com.google.common.collect.e.i, java.util.SortedMap, java.util.NavigableMap
        public SortedMap tailMap(@a9 Object fromKey) {
            return tailMap(fromKey, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(@a9 K toKey, boolean inclusive) {
            return new f(j().headMap(toKey, inclusive));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(@a9 K fromKey, boolean fromInclusive, @a9 K toKey, boolean toInclusive) {
            return new f(j().subMap(fromKey, fromInclusive, toKey, toInclusive));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(@a9 K fromKey, boolean inclusive) {
            return new f(j().tailMap(fromKey, inclusive));
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private final class g extends e<K, V>.j implements NavigableSet<K> {
        g(NavigableMap<K, Collection<V>> subMap) {
            super(subMap);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K ceiling(@a9 K k10) {
            return j().ceilingKey(k10);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return ((C0865e) descendingSet()).iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new g(j().descendingMap());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K floor(@a9 K k10) {
            return j().floorKey(k10);
        }

        @Override // com.google.common.collect.e.j, java.util.SortedSet, java.util.NavigableSet
        public SortedSet headSet(@a9 Object toElement) {
            return headSet(toElement, false);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K higher(@a9 K k10) {
            return j().higherKey(k10);
        }

        public NavigableSet<K> l(@a9 K toElement) {
            return headSet(toElement, false);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K lower(@a9 K k10) {
            return j().lowerKey(k10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.e.j
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, Collection<V>> j() {
            return (NavigableMap) ((SortedMap) this.f82302a);
        }

        public NavigableSet<K> n(@a9 K fromElement, @a9 K toElement) {
            return subSet(fromElement, true, toElement, false);
        }

        public NavigableSet<K> o(@a9 K fromElement) {
            return tailSet(fromElement, true);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K pollFirst() {
            return (K) o7.T(iterator());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K pollLast() {
            return (K) o7.T(descendingIterator());
        }

        @Override // com.google.common.collect.e.j, java.util.SortedSet, java.util.NavigableSet
        public SortedSet subSet(@a9 Object fromElement, @a9 Object toElement) {
            return subSet(fromElement, true, toElement, false);
        }

        @Override // com.google.common.collect.e.j, java.util.SortedSet, java.util.NavigableSet
        public SortedSet tailSet(@a9 Object fromElement) {
            return tailSet(fromElement, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(@a9 K toElement, boolean inclusive) {
            return new g(j().headMap(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(@a9 K fromElement, boolean fromInclusive, @a9 K toElement, boolean toInclusive) {
            return new g(j().subMap(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(@a9 K fromElement, boolean inclusive) {
            return new g(j().tailMap(fromElement, inclusive));
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class h extends e<K, V>.l implements RandomAccess {
        h(@a9 K key, List<V> delegate, @tb.a e<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class i extends e<K, V>.c implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @tb.a
        SortedSet<K> f82522f;

        i(SortedMap<K, Collection<V>> submap) {
            super(submap);
        }

        @Override // java.util.SortedMap
        @tb.a
        public Comparator<? super K> comparator() {
            return j().comparator();
        }

        @Override // java.util.SortedMap
        @a9
        public K firstKey() {
            return j().firstKey();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.a8.r0
        public SortedSet<K> h() {
            return new j(j());
        }

        public SortedMap<K, Collection<V>> headMap(@a9 K toKey) {
            return new i(j().headMap(toKey));
        }

        @Override // com.google.common.collect.e.c, com.google.common.collect.a8.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f82522f;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetH = h();
            this.f82522f = sortedSetH;
            return sortedSetH;
        }

        SortedMap<K, Collection<V>> j() {
            return (SortedMap) this.f82504d;
        }

        @Override // java.util.SortedMap
        @a9
        public K lastKey() {
            return j().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(@a9 K fromKey, @a9 K toKey) {
            return new i(j().subMap(fromKey, toKey));
        }

        public SortedMap<K, Collection<V>> tailMap(@a9 K fromKey) {
            return new i(j().tailMap(fromKey));
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    private class j extends e<K, V>.C0865e implements SortedSet<K> {
        j(SortedMap<K, Collection<V>> subMap) {
            super(subMap);
        }

        @Override // java.util.SortedSet
        @tb.a
        public Comparator<? super K> comparator() {
            return j().comparator();
        }

        @Override // java.util.SortedSet
        @a9
        public K first() {
            return j().firstKey();
        }

        public SortedSet<K> headSet(@a9 K toElement) {
            return new j(j().headMap(toElement));
        }

        SortedMap<K, Collection<V>> j() {
            return (SortedMap) this.f82302a;
        }

        @Override // java.util.SortedSet
        @a9
        public K last() {
            return j().lastKey();
        }

        public SortedSet<K> subSet(@a9 K fromElement, @a9 K toElement) {
            return new j(j().subMap(fromElement, toElement));
        }

        public SortedSet<K> tailSet(@a9 K fromElement) {
            return new j(j().tailMap(fromElement));
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class m extends e<K, V>.o implements NavigableSet<V> {
        m(@a9 K key, NavigableSet<V> delegate, @tb.a e<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }

        private NavigableSet<V> n(NavigableSet<V> wrapped) {
            return new m(this.f82525a, wrapped, c() == null ? this : c());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public V ceiling(@a9 V v10) {
            return l().ceiling(v10);
        }

        @Override // java.util.NavigableSet
        public Iterator<V> descendingIterator() {
            return new k.a(l().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> descendingSet() {
            return n(l().descendingSet());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public V floor(@a9 V v10) {
            return l().floor(v10);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> headSet(@a9 V toElement, boolean inclusive) {
            return n(l().headSet(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        @tb.a
        public V higher(@a9 V v10) {
            return l().higher(v10);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public V lower(@a9 V v10) {
            return l().lower(v10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.e.o
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableSet<V> l() {
            return (NavigableSet) ((SortedSet) e());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public V pollFirst() {
            return (V) o7.T(iterator());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public V pollLast() {
            return (V) o7.T(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> subSet(@a9 V fromElement, boolean fromInclusive, @a9 V toElement, boolean toInclusive) {
            return n(l().subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<V> tailSet(@a9 V fromElement, boolean inclusive) {
            return n(l().tailSet(fromElement, inclusive));
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class n extends e<K, V>.k implements Set<V> {
        n(@a9 K key, Set<V> delegate) {
            super(key, delegate, null);
        }

        @Override // com.google.common.collect.e.k, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c10) {
            if (c10.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zI = y9.I((Set) this.f82526b, c10);
            if (zI) {
                e.p(e.this, this.f82526b.size() - size);
                j();
            }
            return zI;
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class o extends e<K, V>.k implements SortedSet<V> {
        o(@a9 K key, SortedSet<V> delegate, @tb.a e<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }

        @Override // java.util.SortedSet
        @tb.a
        public Comparator<? super V> comparator() {
            return l().comparator();
        }

        @Override // java.util.SortedSet
        @a9
        public V first() {
            i();
            return l().first();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> headSet(@a9 V toElement) {
            i();
            return new o(f(), l().headSet(toElement), c() == null ? this : c());
        }

        SortedSet<V> l() {
            return (SortedSet) e();
        }

        @Override // java.util.SortedSet
        @a9
        public V last() {
            i();
            return l().last();
        }

        @Override // java.util.SortedSet
        public SortedSet<V> subSet(@a9 V fromElement, @a9 V toElement) {
            i();
            return new o(f(), l().subSet(fromElement, toElement), c() == null ? this : c());
        }

        @Override // java.util.SortedSet
        public SortedSet<V> tailSet(@a9 V fromElement) {
            i();
            return new o(f(), l().tailSet(fromElement), c() == null ? this : c());
        }
    }

    protected e(Map<K, Collection<V>> map) {
        com.google.common.base.j0.d(map.isEmpty());
        this.f82500f = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Iterator<E> A(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(@tb.a Object key) {
        Collection collection = (Collection) a8.q0(this.f82500f, key);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f82501g -= size;
        }
    }

    static /* synthetic */ int n(e eVar) {
        int i10 = eVar.f82501g;
        eVar.f82501g = i10 + 1;
        return i10;
    }

    static /* synthetic */ int o(e eVar) {
        int i10 = eVar.f82501g;
        eVar.f82501g = i10 - 1;
        return i10;
    }

    static /* synthetic */ int p(e eVar, int i10) {
        int i11 = eVar.f82501g + i10;
        eVar.f82501g = i11;
        return i11;
    }

    static /* synthetic */ int q(e eVar, int i10) {
        int i11 = eVar.f82501g - i10;
        eVar.f82501g = i11;
        return i11;
    }

    private Collection<V> y(@a9 K key) {
        Collection<V> collection = this.f82500f.get(key);
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionU = u(key);
        this.f82500f.put(key, collectionU);
        return collectionU;
    }

    final void C(Map<K, Collection<V>> map) {
        this.f82500f = map;
        this.f82501g = 0;
        for (Collection<V> collection : map.values()) {
            com.google.common.base.j0.d(!collection.isEmpty());
            this.f82501g = collection.size() + this.f82501g;
        }
    }

    <E> Collection<E> D(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    Collection<V> E(@a9 K key, Collection<V> collection) {
        return new k(key, collection, null);
    }

    final List<V> F(@a9 K key, List<V> list, @tb.a e<K, V>.k ancestor) {
        return list instanceof RandomAccess ? new h(key, list, ancestor) : new l(key, list, ancestor);
    }

    @Override // com.google.common.collect.h
    Map<K, Collection<V>> a() {
        return new c(this.f82500f);
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    public Collection<V> b(@tb.a Object obj) {
        Collection<V> collectionRemove = this.f82500f.remove(obj);
        if (collectionRemove == null) {
            return x();
        }
        Collection collectionT = t();
        collectionT.addAll(collectionRemove);
        this.f82501g -= collectionRemove.size();
        collectionRemove.clear();
        return (Collection<V>) D(collectionT);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public Collection<V> c(@a9 K k10, Iterable<? extends V> iterable) {
        Iterator<? extends V> it = iterable.iterator();
        if (!it.hasNext()) {
            return b(k10);
        }
        Collection<V> collectionY = y(k10);
        Collection<V> collectionT = t();
        collectionT.addAll(collectionY);
        this.f82501g -= collectionY.size();
        collectionY.clear();
        while (it.hasNext()) {
            if (collectionY.add(it.next())) {
                this.f82501g++;
            }
        }
        return (Collection<V>) D(collectionT);
    }

    @Override // com.google.common.collect.j8
    public void clear() {
        Iterator<Collection<V>> it = this.f82500f.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f82500f.clear();
        this.f82501g = 0;
    }

    @Override // com.google.common.collect.j8
    public boolean containsKey(@tb.a Object key) {
        return this.f82500f.containsKey(key);
    }

    @Override // com.google.common.collect.h
    Collection<Map.Entry<K, V>> d() {
        return this instanceof x9 ? new h.b() : new h.a();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public Collection<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.h
    Set<K> f() {
        return new C0865e(this.f82500f);
    }

    @Override // com.google.common.collect.h
    p8<K> g() {
        return new m8.g(this);
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public Collection<V> v(@a9 K key) {
        Collection<V> collectionU = this.f82500f.get(key);
        if (collectionU == null) {
            collectionU = u(key);
        }
        return E(key, collectionU);
    }

    @Override // com.google.common.collect.h
    Collection<V> h() {
        return new h.c();
    }

    @Override // com.google.common.collect.h
    Iterator<Map.Entry<K, V>> j() {
        return new b();
    }

    @Override // com.google.common.collect.h
    Iterator<V> k() {
        return new a();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public boolean put(@a9 K key, @a9 V value) {
        Collection<V> collection = this.f82500f.get(key);
        if (collection != null) {
            if (!collection.add(value)) {
                return false;
            }
            this.f82501g++;
            return true;
        }
        Collection<V> collectionU = u(key);
        if (!collectionU.add(value)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f82501g++;
        this.f82500f.put(key, collectionU);
        return true;
    }

    Map<K, Collection<V>> s() {
        return this.f82500f;
    }

    @Override // com.google.common.collect.j8
    public int size() {
        return this.f82501g;
    }

    abstract Collection<V> t();

    Collection<V> u(@a9 K key) {
        return t();
    }

    final Map<K, Collection<V>> v() {
        Map<K, Collection<V>> map = this.f82500f;
        return map instanceof NavigableMap ? new f((NavigableMap) this.f82500f) : map instanceof SortedMap ? new i((SortedMap) this.f82500f) : new c(this.f82500f);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public Collection<V> values() {
        return super.values();
    }

    final Set<K> w() {
        Map<K, Collection<V>> map = this.f82500f;
        return map instanceof NavigableMap ? new g((NavigableMap) this.f82500f) : map instanceof SortedMap ? new j((SortedMap) this.f82500f) : new C0865e(this.f82500f);
    }

    Collection<V> x() {
        return (Collection<V>) D(t());
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class k extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        final K f82525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Collection<V> f82526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        final e<K, V>.k f82527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        final Collection<V> f82528d;

        k(@a9 K key, Collection<V> delegate, @tb.a e<K, V>.k ancestor) {
            this.f82525a = key;
            this.f82526b = delegate;
            this.f82527c = ancestor;
            this.f82528d = ancestor == null ? null : ancestor.e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(@a9 V value) {
            i();
            boolean zIsEmpty = this.f82526b.isEmpty();
            boolean zAdd = this.f82526b.add(value);
            if (zAdd) {
                e.n(e.this);
                if (zIsEmpty) {
                    b();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f82526b.addAll(collection);
            if (zAddAll) {
                e.p(e.this, this.f82526b.size() - size);
                if (size == 0) {
                    b();
                }
            }
            return zAddAll;
        }

        void b() {
            e<K, V>.k kVar = this.f82527c;
            if (kVar != null) {
                kVar.b();
            } else {
                e.this.f82500f.put(this.f82525a, this.f82526b);
            }
        }

        @tb.a
        e<K, V>.k c() {
            return this.f82527c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f82526b.clear();
            e.q(e.this, size);
            j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tb.a Object o10) {
            i();
            return this.f82526b.contains(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> c10) {
            i();
            return this.f82526b.containsAll(c10);
        }

        Collection<V> e() {
            return this.f82526b;
        }

        @Override // java.util.Collection
        public boolean equals(@tb.a Object object) {
            if (object == this) {
                return true;
            }
            i();
            return this.f82526b.equals(object);
        }

        @a9
        K f() {
            return this.f82525a;
        }

        @Override // java.util.Collection
        public int hashCode() {
            i();
            return this.f82526b.hashCode();
        }

        void i() {
            Collection<V> collection;
            e<K, V>.k kVar = this.f82527c;
            if (kVar != null) {
                kVar.i();
                if (this.f82527c.e() != this.f82528d) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f82526b.isEmpty() || (collection = (Collection) e.this.f82500f.get(this.f82525a)) == null) {
                    return;
                }
                this.f82526b = collection;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            i();
            return new a();
        }

        void j() {
            e<K, V>.k kVar = this.f82527c;
            if (kVar != null) {
                kVar.j();
            } else if (this.f82526b.isEmpty()) {
                e.this.f82500f.remove(this.f82525a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@tb.a Object o10) {
            i();
            boolean zRemove = this.f82526b.remove(o10);
            if (zRemove) {
                e.o(e.this);
                j();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c10) {
            if (c10.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f82526b.removeAll(c10);
            if (zRemoveAll) {
                e.p(e.this, this.f82526b.size() - size);
                j();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> c10) {
            c10.getClass();
            int size = size();
            boolean zRetainAll = this.f82526b.retainAll(c10);
            if (zRetainAll) {
                e.p(e.this, this.f82526b.size() - size);
                j();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            i();
            return this.f82526b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            i();
            return this.f82526b.toString();
        }

        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        class a implements Iterator<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Iterator<V> f82530a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final Collection<V> f82531b;

            a() {
                Collection<V> collection = k.this.f82526b;
                this.f82531b = collection;
                this.f82530a = e.A(collection);
            }

            Iterator<V> a() {
                b();
                return this.f82530a;
            }

            void b() {
                k.this.i();
                if (k.this.f82526b != this.f82531b) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                b();
                return this.f82530a.hasNext();
            }

            @Override // java.util.Iterator
            @a9
            public V next() {
                b();
                return this.f82530a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f82530a.remove();
                e.o(e.this);
                k.this.j();
            }

            a(Iterator<V> delegateIterator) {
                this.f82531b = k.this.f82526b;
                this.f82530a = delegateIterator;
            }
        }
    }

    /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
    class l extends e<K, V>.k implements List<V> {

        /* JADX INFO: compiled from: AbstractMapBasedMultimap.java */
        private class a extends e<K, V>.k.a implements ListIterator<V> {
            a() {
                super();
            }

            private ListIterator<V> c() {
                return (ListIterator) a();
            }

            @Override // java.util.ListIterator
            public void add(@a9 V value) {
                boolean zIsEmpty = l.this.isEmpty();
                ((ListIterator) a()).add(value);
                e.n(e.this);
                if (zIsEmpty) {
                    l.this.b();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return ((ListIterator) a()).hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return ((ListIterator) a()).nextIndex();
            }

            @Override // java.util.ListIterator
            @a9
            public V previous() {
                return (V) ((ListIterator) a()).previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return ((ListIterator) a()).previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(@a9 V value) {
                ((ListIterator) a()).set(value);
            }

            public a(int index) {
                super(l.this.l().listIterator(index));
            }
        }

        l(@a9 K key, List<V> delegate, @tb.a e<K, V>.k ancestor) {
            super(key, delegate, ancestor);
        }

        @Override // java.util.List
        public void add(int index, @a9 V element) {
            i();
            boolean zIsEmpty = e().isEmpty();
            l().add(index, element);
            e.n(e.this);
            if (zIsEmpty) {
                b();
            }
        }

        @Override // java.util.List
        public boolean addAll(int index, Collection<? extends V> c10) {
            if (c10.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = l().addAll(index, c10);
            if (zAddAll) {
                e.p(e.this, e().size() - size);
                if (size == 0) {
                    b();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        @a9
        public V get(int index) {
            i();
            return l().get(index);
        }

        @Override // java.util.List
        public int indexOf(@tb.a Object o10) {
            i();
            return l().indexOf(o10);
        }

        List<V> l() {
            return (List) e();
        }

        @Override // java.util.List
        public int lastIndexOf(@tb.a Object o10) {
            i();
            return l().lastIndexOf(o10);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            i();
            return new a();
        }

        @Override // java.util.List
        @a9
        public V remove(int index) {
            i();
            V vRemove = l().remove(index);
            e.o(e.this);
            j();
            return vRemove;
        }

        @Override // java.util.List
        @a9
        public V set(int index, @a9 V element) {
            i();
            return l().set(index, element);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int fromIndex, int toIndex) {
            i();
            return e.this.F(f(), l().subList(fromIndex, toIndex), c() == null ? this : c());
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int index) {
            i();
            return new a(index);
        }
    }
}