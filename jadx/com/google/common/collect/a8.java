package com.google.common.collect;

import com.google.common.collect.b3;
import com.google.common.collect.m6;
import com.google.common.collect.o7;
import com.google.common.collect.x7;
import com.google.common.collect.y9;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Maps.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public final class a8 {

    /* JADX INFO: Add missing generic type declarations: [V1, V2] */
    /* JADX INFO: compiled from: Maps.java */
    class a<V1, V2> implements com.google.common.base.t<V1, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f82298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f82299b;

        a(final t val$transformer, final Object val$key) {
            this.f82298a = val$transformer;
            this.f82299b = val$key;
        }

        @Override // com.google.common.base.t
        @a9
        public V2 apply(@a9 V1 v12) {
            return (V2) this.f82298a.a(this.f82299b, v12);
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static abstract class a0<K, V> extends AbstractMap<K, V> {

        /* JADX INFO: compiled from: Maps.java */
        class a extends s<K, V> {
            a() {
            }

            @Override // com.google.common.collect.a8.s
            Map<K, V> i() {
                return a0.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return a0.this.a();
            }
        }

        a0() {
        }

        abstract Iterator<Map.Entry<K, V>> a();

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            o7.g(a());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public abstract int size();
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    /* JADX INFO: compiled from: Maps.java */
    class b<K, V1, V2> implements com.google.common.base.t<Map.Entry<K, V1>, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f82301a;

        b(final t val$transformer) {
            this.f82301a = val$transformer;
        }

        @Override // com.google.common.base.t
        @a9
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public V2 apply(Map.Entry<K, V1> entry) {
            return (V2) this.f82301a.a(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class b0<K, V> extends y9.k<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @f7.m
        final Map<K, V> f82302a;

        b0(Map<K, V> map) {
            map.getClass();
            this.f82302a = map;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            j().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            return j().containsKey(o10);
        }

        /* JADX INFO: renamed from: i */
        Map<K, V> j() {
            return this.f82302a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return j().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new e(j().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            if (!contains(o10)) {
                return false;
            }
            j().remove(o10);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return j().size();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V2] */
    /* JADX INFO: compiled from: Maps.java */
    class c<K, V2> extends com.google.common.collect.g<K, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map.Entry f82303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f82304b;

        c(final Map.Entry val$entry, final t val$transformer) {
            this.f82303a = val$entry;
            this.f82304b = val$transformer;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public K getKey() {
            return (K) this.f82303a.getKey();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public V2 getValue() {
            return (V2) this.f82304b.a(this.f82303a.getKey(), this.f82303a.getValue());
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class c0<K, V> implements x7<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<K, V> f82305a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<K, V> f82306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map<K, V> f82307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Map<K, x7.a<V>> f82308d;

        c0(Map<K, V> onlyOnLeft, Map<K, V> onlyOnRight, Map<K, V> onBoth, Map<K, x7.a<V>> differences) {
            this.f82305a = a8.N0(onlyOnLeft);
            this.f82306b = a8.N0(onlyOnRight);
            this.f82307c = a8.N0(onBoth);
            this.f82308d = a8.N0(differences);
        }

        @Override // com.google.common.collect.x7
        public Map<K, x7.a<V>> a() {
            return this.f82308d;
        }

        @Override // com.google.common.collect.x7
        public Map<K, V> b() {
            return this.f82306b;
        }

        @Override // com.google.common.collect.x7
        public Map<K, V> c() {
            return this.f82305a;
        }

        @Override // com.google.common.collect.x7
        public Map<K, V> d() {
            return this.f82307c;
        }

        @Override // com.google.common.collect.x7
        public boolean e() {
            return this.f82305a.isEmpty() && this.f82306b.isEmpty() && this.f82308d.isEmpty();
        }

        @Override // com.google.common.collect.x7
        public boolean equals(@tb.a Object object) {
            if (object == this) {
                return true;
            }
            if (object instanceof x7) {
                x7 x7Var = (x7) object;
                if (c().equals(x7Var.c()) && b().equals(x7Var.b()) && d().equals(x7Var.d()) && a().equals(x7Var.a())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.x7
        public int hashCode() {
            return Arrays.hashCode(new Object[]{c(), b(), d(), a()});
        }

        public String toString() {
            if (e()) {
                return "equal";
            }
            StringBuilder sb2 = new StringBuilder("not equal");
            if (!this.f82305a.isEmpty()) {
                sb2.append(": only on left=");
                sb2.append(this.f82305a);
            }
            if (!this.f82306b.isEmpty()) {
                sb2.append(": only on right=");
                sb2.append(this.f82306b);
            }
            if (!this.f82308d.isEmpty()) {
                sb2.append(": value differences=");
                sb2.append(this.f82308d);
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    /* JADX INFO: compiled from: Maps.java */
    class d<K, V1, V2> implements com.google.common.base.t<Map.Entry<K, V1>, Map.Entry<K, V2>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t f82309a;

        d(final t val$transformer) {
            this.f82309a = val$transformer;
        }

        @Override // com.google.common.base.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V2> apply(final Map.Entry<K, V1> entry) {
            return a8.C0(this.f82309a, entry);
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    @com.google.common.annotations.c
    private static final class d0<K, V> extends com.google.common.collect.j<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableSet<K> f82310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.base.t<? super K, V> f82311b;

        d0(NavigableSet<K> ks, com.google.common.base.t<? super K, V> vFunction) {
            ks.getClass();
            this.f82310a = ks;
            vFunction.getClass();
            this.f82311b = vFunction;
        }

        @Override // com.google.common.collect.a8.a0
        Iterator<Map.Entry<K, V>> a() {
            return a8.m(this.f82310a, this.f82311b);
        }

        @Override // com.google.common.collect.j
        Iterator<Map.Entry<K, V>> b() {
            return new a0.a().iterator();
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f82310a.clear();
        }

        @Override // java.util.SortedMap
        @tb.a
        public Comparator<? super K> comparator() {
            return this.f82310a.comparator();
        }

        @Override // com.google.common.collect.j, java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return new d0(this.f82310a.descendingSet(), this.f82311b);
        }

        @Override // com.google.common.collect.j, java.util.AbstractMap, java.util.Map
        @tb.a
        public V get(@tb.a Object key) {
            if (b3.j(this.f82310a, key)) {
                return this.f82311b.apply(key);
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@a9 K toKey, boolean inclusive) {
            return new d0(this.f82310a.headSet(toKey, inclusive), this.f82311b);
        }

        @Override // com.google.common.collect.j, java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return new j(this.f82310a);
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f82310a.size();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@a9 K fromKey, boolean fromInclusive, @a9 K toKey, boolean toInclusive) {
            return new d0(this.f82310a.subSet(fromKey, fromInclusive, toKey, toInclusive), this.f82311b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@a9 K fromKey, boolean inclusive) {
            return new d0(this.f82310a.tailSet(fromKey, inclusive), this.f82311b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: compiled from: Maps.java */
    class e<K, V> extends db<Map.Entry<K, V>, K> {
        e(Iterator backingIterator) {
            super(backingIterator);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.db
        @a9
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public K a(Map.Entry<K, V> entry) {
            return entry.getKey();
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    @com.google.common.annotations.c
    static class e0<K, V> extends g0<K, V> implements NavigableSet<K> {
        e0(NavigableMap<K, V> map) {
            super((Map) map);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K ceiling(@a9 K e10) {
            return i().ceilingKey(e10);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return i().descendingKeySet();
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K floor(@a9 K e10) {
            return i().floorKey(e10);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(@a9 K toElement, boolean inclusive) {
            return i().headMap(toElement, inclusive).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K higher(@a9 K e10) {
            return i().higherKey(e10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.a8.g0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap<K, V> j() {
            return (NavigableMap) this.f82302a;
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K lower(@a9 K e10) {
            return i().lowerKey(e10);
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K pollFirst() {
            return (K) a8.T(i().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        @tb.a
        public K pollLast() {
            return (K) a8.T(i().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(@a9 K fromElement, boolean fromInclusive, @a9 K toElement, boolean toInclusive) {
            return i().subMap(fromElement, fromInclusive, toElement, toInclusive).navigableKeySet();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(@a9 K fromElement, boolean inclusive) {
            return i().tailMap(fromElement, inclusive).navigableKeySet();
        }

        @Override // com.google.common.collect.a8.g0, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> headSet(@a9 K toElement) {
            return headSet(toElement, false);
        }

        @Override // com.google.common.collect.a8.g0, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> subSet(@a9 K fromElement, @a9 K toElement) {
            return subSet(fromElement, true, toElement, false);
        }

        @Override // com.google.common.collect.a8.g0, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<K> tailSet(@a9 K fromElement) {
            return tailSet(fromElement, true);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: compiled from: Maps.java */
    class f<K, V> extends db<Map.Entry<K, V>, V> {
        f(Iterator backingIterator) {
            super(backingIterator);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.db
        @a9
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V a(Map.Entry<K, V> entry) {
            return entry.getValue();
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    private static class f0<K, V> extends o<K, V> implements SortedMap<K, V> {
        f0(SortedSet<K> set, com.google.common.base.t<? super K, V> function) {
            super(set, function);
        }

        @Override // java.util.SortedMap
        @tb.a
        public Comparator<? super K> comparator() {
            return d().comparator();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.a8.o
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public SortedSet<K> d() {
            return (SortedSet) super.d();
        }

        @Override // java.util.SortedMap
        @a9
        public K firstKey() {
            return d().first();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> headMap(@a9 K toKey) {
            return new f0((Set) d().headSet(toKey), (com.google.common.base.t) this.f82330e);
        }

        @Override // com.google.common.collect.a8.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<K> keySet() {
            return new i(d());
        }

        @Override // java.util.SortedMap
        @a9
        public K lastKey() {
            return d().last();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> subMap(@a9 K fromKey, @a9 K toKey) {
            return new f0((Set) d().subSet(fromKey, toKey), (com.google.common.base.t) this.f82330e);
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> tailMap(@a9 K fromKey) {
            return new f0((Set) d().tailSet(fromKey), (com.google.common.base.t) this.f82330e);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: compiled from: Maps.java */
    class g<K, V> extends db<K, Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.t f82312b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Iterator backingIterator, final com.google.common.base.t val$function) {
            super(backingIterator);
            this.f82312b = val$function;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.db
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(@a9 final K key) {
            return new h6(key, this.f82312b.apply(key));
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class g0<K, V> extends b0<K, V> implements SortedSet<K> {
        g0(SortedMap<K, V> map) {
            super(map);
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
            return new g0((Map) j().headMap(toElement));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.a8.b0
        public SortedMap<K, V> j() {
            return (SortedMap) this.f82302a;
        }

        @Override // java.util.SortedSet
        @a9
        public K last() {
            return j().lastKey();
        }

        public SortedSet<K> subSet(@a9 K fromElement, @a9 K toElement) {
            return new g0((Map) j().subMap(fromElement, toElement));
        }

        public SortedSet<K> tailSet(@a9 K fromElement) {
            return new g0((Map) j().tailMap(fromElement));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Maps.java */
    class h<E> extends n5<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f82313a;

        h(final Set val$set) {
            this.f82313a = val$set;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean add(@a9 E element) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean addAll(Collection<? extends E> es) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.n5, com.google.common.collect.u4
        public Set<E> b5() {
            return this.f82313a;
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class h0<K, V> extends c0<K, V> implements ea<K, V> {
        h0(SortedMap<K, V> onlyOnLeft, SortedMap<K, V> onlyOnRight, SortedMap<K, V> onBoth, SortedMap<K, x7.a<V>> differences) {
            super(onlyOnLeft, onlyOnRight, onBoth, differences);
        }

        @Override // com.google.common.collect.a8.c0, com.google.common.collect.x7
        public SortedMap<K, x7.a<V>> a() {
            return (SortedMap) this.f82308d;
        }

        @Override // com.google.common.collect.a8.c0, com.google.common.collect.x7
        public SortedMap<K, V> b() {
            return (SortedMap) this.f82306b;
        }

        @Override // com.google.common.collect.a8.c0, com.google.common.collect.x7
        public SortedMap<K, V> c() {
            return (SortedMap) this.f82305a;
        }

        @Override // com.google.common.collect.a8.c0, com.google.common.collect.x7
        public SortedMap<K, V> d() {
            return (SortedMap) this.f82307c;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Maps.java */
    class i<E> extends r5<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ SortedSet f82314a;

        i(final SortedSet val$set) {
            this.f82314a = val$set;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean add(@a9 E element) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean addAll(Collection<? extends E> es) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.r5, com.google.common.collect.n5
        /* JADX INFO: renamed from: e5, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SortedSet<E> b5() {
            return this.f82314a;
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        public SortedSet<E> headSet(@a9 E toElement) {
            return new i(super.headSet(toElement));
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        public SortedSet<E> subSet(@a9 E fromElement, @a9 E toElement) {
            return new i(super.subSet(fromElement, toElement));
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        public SortedSet<E> tailSet(@a9 E fromElement) {
            return new i(super.tailSet(fromElement));
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class i0<K, V1, V2> extends a0<K, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<K, V1> f82315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final t<? super K, ? super V1, V2> f82316b;

        i0(Map<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
            fromMap.getClass();
            this.f82315a = fromMap;
            transformer.getClass();
            this.f82316b = transformer;
        }

        @Override // com.google.common.collect.a8.a0
        Iterator<Map.Entry<K, V2>> a() {
            return new o7.g(this.f82315a.entrySet().iterator(), a8.g(this.f82316b));
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f82315a.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return this.f82315a.containsKey(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V2 get(@tb.a Object key) {
            V1 v12 = this.f82315a.get(key);
            if (v12 != null || this.f82315a.containsKey(key)) {
                return this.f82316b.a(key, v12);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.f82315a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V2 remove(@tb.a Object obj) {
            if (this.f82315a.containsKey(obj)) {
                return this.f82316b.a(obj, this.f82315a.remove(obj));
            }
            return null;
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f82315a.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V2> values() {
            return new q0(this);
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    @com.google.common.annotations.c
    private static class j0<K, V1, V2> extends k0<K, V1, V2> implements NavigableMap<K, V2> {
        j0(NavigableMap<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
            super((Map) fromMap, (t) transformer);
        }

        @tb.a
        private Map.Entry<K, V2> h(@tb.a Map.Entry<K, V1> entry) {
            if (entry == null) {
                return null;
            }
            return a8.C0(this.f82316b, entry);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.a8.k0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, V1> b() {
            return (NavigableMap) ((SortedMap) this.f82315a);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V2> ceilingEntry(@a9 K key) {
            return h(b().ceilingEntry(key));
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K ceilingKey(@a9 K key) {
            return b().ceilingKey(key);
        }

        @Override // com.google.common.collect.a8.k0, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, V2> headMap(@a9 K toKey) {
            return headMap(toKey, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return b().descendingKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> descendingMap() {
            return new j0((Map) b().descendingMap(), (t) this.f82316b);
        }

        @Override // com.google.common.collect.a8.k0, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, V2> subMap(@a9 K fromKey, @a9 K toKey) {
            return subMap(fromKey, true, toKey, false);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V2> firstEntry() {
            return h(b().firstEntry());
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V2> floorEntry(@a9 K key) {
            return h(b().floorEntry(key));
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K floorKey(@a9 K key) {
            return b().floorKey(key);
        }

        @Override // com.google.common.collect.a8.k0, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap<K, V2> tailMap(@a9 K fromKey) {
            return tailMap(fromKey, true);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V2> higherEntry(@a9 K key) {
            return h(b().higherEntry(key));
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K higherKey(@a9 K key) {
            return b().higherKey(key);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V2> lastEntry() {
            return h(b().lastEntry());
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V2> lowerEntry(@a9 K key) {
            return h(b().lowerEntry(key));
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K lowerKey(@a9 K key) {
            return b().lowerKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return b().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V2> pollFirstEntry() {
            return h(b().pollFirstEntry());
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V2> pollLastEntry() {
            return h(b().pollLastEntry());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> headMap(@a9 K toKey, boolean inclusive) {
            return new j0((Map) b().headMap(toKey, inclusive), (t) this.f82316b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> subMap(@a9 K fromKey, boolean fromInclusive, @a9 K toKey, boolean toInclusive) {
            return new j0((Map) b().subMap(fromKey, fromInclusive, toKey, toInclusive), (t) this.f82316b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V2> tailMap(@a9 K fromKey, boolean inclusive) {
            return new j0((Map) b().tailMap(fromKey, inclusive), (t) this.f82316b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: compiled from: Maps.java */
    class k<K, V> extends com.google.common.collect.g<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map.Entry f82318a;

        k(final Map.Entry val$entry) {
            this.f82318a = val$entry;
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public K getKey() {
            return (K) this.f82318a.getKey();
        }

        @Override // com.google.common.collect.g, java.util.Map.Entry
        @a9
        public V getValue() {
            return (V) this.f82318a.getValue();
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class k0<K, V1, V2> extends i0<K, V1, V2> implements SortedMap<K, V2> {
        k0(SortedMap<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
            super(fromMap, transformer);
        }

        protected SortedMap<K, V1> b() {
            return (SortedMap) this.f82315a;
        }

        @Override // java.util.SortedMap
        @tb.a
        public Comparator<? super K> comparator() {
            return b().comparator();
        }

        @Override // java.util.SortedMap
        @a9
        public K firstKey() {
            return b().firstKey();
        }

        public SortedMap<K, V2> headMap(@a9 K toKey) {
            return new k0((Map) b().headMap(toKey), (t) this.f82316b);
        }

        @Override // java.util.SortedMap
        @a9
        public K lastKey() {
            return b().lastKey();
        }

        public SortedMap<K, V2> subMap(@a9 K fromKey, @a9 K toKey) {
            return new k0((Map) b().subMap(fromKey, toKey), (t) this.f82316b);
        }

        public SortedMap<K, V2> tailMap(@a9 K fromKey) {
            return new k0((Map) b().tailMap(fromKey), (t) this.f82316b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: compiled from: Maps.java */
    class l<K, V> extends mb<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f82319a;

        l(final Iterator val$entryIterator) {
            this.f82319a = val$entryIterator;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return a8.K0((Map.Entry) this.f82319a.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82319a.hasNext();
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    private static class l0<K, V> extends f5<K, V> implements com.google.common.collect.w<K, V>, Serializable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f82320e = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<K, V> f82321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.collect.w<? extends K, ? extends V> f82322b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @f7.j
        @z5.b
        @tb.a
        com.google.common.collect.w<V, K> f82323c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @z5.b
        @tb.a
        transient Set<V> f82324d;

        l0(com.google.common.collect.w<? extends K, ? extends V> delegate, @tb.a com.google.common.collect.w<V, K> inverse) {
            this.f82321a = Collections.unmodifiableMap(delegate);
            this.f82322b = delegate;
            this.f82323c = inverse;
        }

        @Override // com.google.common.collect.w
        @tb.a
        public V N1(@a9 K key, @a9 V value) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.f5, com.google.common.collect.l5
        public Map<K, V> P4() {
            return this.f82321a;
        }

        @Override // com.google.common.collect.w
        public com.google.common.collect.w<V, K> w2() {
            com.google.common.collect.w<V, K> wVar = this.f82323c;
            if (wVar != null) {
                return wVar;
            }
            l0 l0Var = new l0(this.f82322b.w2(), this);
            this.f82323c = l0Var;
            return l0Var;
        }

        @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
        public Set<V> values() {
            Set<V> set = this.f82324d;
            if (set != null) {
                return set;
            }
            Set<V> setUnmodifiableSet = Collections.unmodifiableSet(this.f82322b.values());
            this.f82324d = setUnmodifiableSet;
            return setUnmodifiableSet;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K, V1, V2] */
    /* JADX INFO: compiled from: Maps.java */
    class m<K, V1, V2> implements t<K, V1, V2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.t f82325a;

        m(final com.google.common.base.t val$function) {
            this.f82325a = val$function;
        }

        @Override // com.google.common.collect.a8.t
        @a9
        public V2 a(@a9 K k10, @a9 V1 v12) {
            return (V2) this.f82325a.apply(v12);
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class m0<K, V> extends u4<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Collection<Map.Entry<K, V>> f82326a;

        m0(Collection<Map.Entry<K, V>> entries) {
            this.f82326a = entries;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.u4, com.google.common.collect.l5
        /* JADX INFO: renamed from: P4 */
        public Collection<Map.Entry<K, V>> P4() {
            return this.f82326a;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new l(this.f82326a.iterator());
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return Y4();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) Z4(tArr);
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    private static abstract class n<K, V> extends r0<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Map<K, V> f82327d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final com.google.common.base.k0<? super Map.Entry<K, V>> f82328e;

        n(Map<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> predicate) {
            this.f82327d = unfiltered;
            this.f82328e = predicate;
        }

        @Override // com.google.common.collect.a8.r0
        Collection<V> c() {
            return new z(this, this.f82327d, this.f82328e);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return this.f82327d.containsKey(key) && d(key, this.f82327d.get(key));
        }

        boolean d(@tb.a Object key, @a9 V value) {
            return this.f82328e.apply(new h6(key, value));
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V get(@tb.a Object key) {
            V v10 = this.f82327d.get(key);
            if (v10 == null || !d(key, v10)) {
                return null;
            }
            return v10;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return entrySet().isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V put(@a9 K key, @a9 V value) {
            com.google.common.base.j0.d(d(key, value));
            return this.f82327d.put(key, value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
                com.google.common.base.j0.d(d(entry.getKey(), entry.getValue()));
            }
            this.f82327d.putAll(map);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V remove(@tb.a Object key) {
            if (containsKey(key)) {
                return this.f82327d.remove(key);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class n0<K, V> extends m0<K, V> implements Set<Map.Entry<K, V>> {
        n0(Set<Map.Entry<K, V>> entries) {
            super(entries);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tb.a Object object) {
            return y9.g(this, object);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return y9.k(this);
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    private static class o<K, V> extends r0<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Set<K> f82329d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final com.google.common.base.t<? super K, V> f82330e;

        /* JADX INFO: compiled from: Maps.java */
        class a extends s<K, V> {
            a() {
            }

            @Override // com.google.common.collect.a8.s
            Map<K, V> i() {
                return o.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return a8.m(o.this.d(), o.this.f82330e);
            }
        }

        o(Set<K> set, com.google.common.base.t<? super K, V> function) {
            set.getClass();
            this.f82329d = set;
            function.getClass();
            this.f82330e = function;
        }

        @Override // com.google.common.collect.a8.r0
        protected Set<Map.Entry<K, V>> a() {
            return new a();
        }

        @Override // com.google.common.collect.a8.r0
        public Set<K> b() {
            return new h(d());
        }

        @Override // com.google.common.collect.a8.r0
        Collection<V> c() {
            return new b3.f(this.f82329d, this.f82330e);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            d().clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return d().contains(key);
        }

        Set<K> d() {
            return this.f82329d;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V get(@tb.a Object key) {
            if (b3.j(d(), key)) {
                return this.f82330e.apply(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V remove(@tb.a Object key) {
            if (d().remove(key)) {
                return this.f82330e.apply(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return d().size();
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    @com.google.common.annotations.c
    static class o0<K, V> extends p5<K, V> implements NavigableMap<K, V>, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableMap<K, ? extends V> f82332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @z5.b
        @tb.a
        private transient o0<K, V> f82333b;

        o0(NavigableMap<K, ? extends V> delegate) {
            this.f82332a = delegate;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.p5, com.google.common.collect.f5
        /* JADX INFO: renamed from: Z4, reason: merged with bridge method [inline-methods] */
        public SortedMap<K, V> P4() {
            return Collections.unmodifiableSortedMap(this.f82332a);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> ceilingEntry(@a9 K key) {
            return a8.P0(this.f82332a.ceilingEntry(key));
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K ceilingKey(@a9 K key) {
            return this.f82332a.ceilingKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return y9.P(this.f82332a.descendingKeySet());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            o0<K, V> o0Var = this.f82333b;
            if (o0Var != null) {
                return o0Var;
            }
            o0<K, V> o0Var2 = new o0<>(this.f82332a.descendingMap(), this);
            this.f82333b = o0Var2;
            return o0Var2;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> firstEntry() {
            return a8.P0(this.f82332a.firstEntry());
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> floorEntry(@a9 K key) {
            return a8.P0(this.f82332a.floorEntry(key));
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K floorKey(@a9 K key) {
            return this.f82332a.floorKey(key);
        }

        @Override // com.google.common.collect.p5, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(@a9 K toKey) {
            return headMap(toKey, false);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> higherEntry(@a9 K key) {
            return a8.P0(this.f82332a.higherEntry(key));
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K higherKey(@a9 K key) {
            return this.f82332a.higherKey(key);
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> lastEntry() {
            return a8.P0(this.f82332a.lastEntry());
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> lowerEntry(@a9 K key) {
            return a8.P0(this.f82332a.lowerEntry(key));
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K lowerKey(@a9 K key) {
            return this.f82332a.lowerKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return y9.P(this.f82332a.navigableKeySet());
        }

        @Override // java.util.NavigableMap
        @tb.a
        public final Map.Entry<K, V> pollFirstEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableMap
        @tb.a
        public final Map.Entry<K, V> pollLastEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.p5, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(@a9 K fromKey, @a9 K toKey) {
            return subMap(fromKey, true, toKey, false);
        }

        @Override // com.google.common.collect.p5, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(@a9 K fromKey) {
            return tailMap(fromKey, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@a9 K toKey, boolean inclusive) {
            return a8.O0(this.f82332a.headMap(toKey, inclusive));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@a9 K fromKey, boolean fromInclusive, @a9 K toKey, boolean toInclusive) {
            return a8.O0(this.f82332a.subMap(fromKey, fromInclusive, toKey, toInclusive));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@a9 K fromKey, boolean inclusive) {
            return a8.O0(this.f82332a.tailMap(fromKey, inclusive));
        }

        o0(NavigableMap<K, ? extends V> delegate, o0<K, V> descendingMap) {
            this.f82332a = delegate;
            this.f82333b = descendingMap;
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    private static final class p<A, B> extends com.google.common.base.i<A, B> implements Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f82334d = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.common.collect.w<A, B> f82335c;

        p(com.google.common.collect.w<A, B> bimap) {
            bimap.getClass();
            this.f82335c = bimap;
        }

        private static <X, Y> Y o(com.google.common.collect.w<X, Y> bimap, X input) {
            Y y10 = bimap.get(input);
            com.google.common.base.j0.u(y10 != null, "No non-null mapping present for input: %s", input);
            return y10;
        }

        @Override // com.google.common.base.i, com.google.common.base.t
        public boolean equals(@tb.a Object object) {
            if (object instanceof p) {
                return this.f82335c.equals(((p) object).f82335c);
            }
            return false;
        }

        @Override // com.google.common.base.i
        protected A h(B b10) {
            return (A) o(this.f82335c.w2(), b10);
        }

        public int hashCode() {
            return this.f82335c.hashCode();
        }

        @Override // com.google.common.base.i
        protected B i(A a10) {
            return (B) o(this.f82335c, a10);
        }

        public String toString() {
            return "Maps.asConverter(" + this.f82335c + ")";
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class p0<V> implements x7.a<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        private final V f82336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @a9
        private final V f82337b;

        private p0(@a9 V left, @a9 V right) {
            this.f82336a = left;
            this.f82337b = right;
        }

        static <V> x7.a<V> c(@a9 V left, @a9 V right) {
            return new p0(left, right);
        }

        @Override // com.google.common.collect.x7.a
        @a9
        public V a() {
            return this.f82336a;
        }

        @Override // com.google.common.collect.x7.a
        @a9
        public V b() {
            return this.f82337b;
        }

        @Override // com.google.common.collect.x7.a
        public boolean equals(@tb.a Object object) {
            if (!(object instanceof x7.a)) {
                return false;
            }
            x7.a aVar = (x7.a) object;
            return com.google.common.base.d0.a(this.f82336a, aVar.a()) && com.google.common.base.d0.a(this.f82337b, aVar.b());
        }

        @Override // com.google.common.collect.x7.a
        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f82336a, this.f82337b});
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("(");
            sb2.append(this.f82336a);
            sb2.append(", ");
            return androidx.camera.core.impl.d.a(sb2, this.f82337b, ")");
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    @com.google.common.annotations.c
    static abstract class q<K, V> extends f5<K, V> implements NavigableMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @z5.b
        @tb.a
        private transient Comparator<? super K> f82338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @z5.b
        @tb.a
        private transient Set<Map.Entry<K, V>> f82339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z5.b
        @tb.a
        private transient NavigableSet<K> f82340c;

        /* JADX INFO: compiled from: Maps.java */
        class a extends s<K, V> {
            a() {
            }

            @Override // com.google.common.collect.a8.s
            Map<K, V> i() {
                return q.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return q.this.a5();
            }
        }

        q() {
        }

        private static <T> z8<T> c5(Comparator<T> forward) {
            return z8.v(forward).l0();
        }

        @Override // com.google.common.collect.f5, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected Object P4() {
            return b5();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.f5
        public final Map<K, V> P4() {
            return b5();
        }

        Set<Map.Entry<K, V>> Z4() {
            return new a();
        }

        abstract Iterator<Map.Entry<K, V>> a5();

        abstract NavigableMap<K, V> b5();

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> ceilingEntry(@a9 K key) {
            return b5().floorEntry(key);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K ceilingKey(@a9 K key) {
            return b5().floorKey(key);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            Comparator<? super K> comparator = this.f82338a;
            if (comparator != null) {
                return comparator;
            }
            Comparator<? super K> comparator2 = b5().comparator();
            if (comparator2 == null) {
                comparator2 = s8.f83305e;
            }
            z8 z8VarC5 = c5(comparator2);
            this.f82338a = z8VarC5;
            return z8VarC5;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return b5().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return b5();
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f82339b;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> setZ4 = Z4();
            this.f82339b = setZ4;
            return setZ4;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> firstEntry() {
            return b5().lastEntry();
        }

        @Override // java.util.SortedMap
        @a9
        public K firstKey() {
            return b5().lastKey();
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> floorEntry(@a9 K key) {
            return b5().ceilingEntry(key);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K floorKey(@a9 K key) {
            return b5().ceilingKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@a9 K toKey, boolean inclusive) {
            return b5().tailMap(toKey, inclusive).descendingMap();
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> higherEntry(@a9 K key) {
            return b5().lowerEntry(key);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K higherKey(@a9 K key) {
            return b5().lowerKey(key);
        }

        @Override // com.google.common.collect.f5, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> lastEntry() {
            return b5().firstEntry();
        }

        @Override // java.util.SortedMap
        @a9
        public K lastKey() {
            return b5().firstKey();
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> lowerEntry(@a9 K key) {
            return b5().higherEntry(key);
        }

        @Override // java.util.NavigableMap
        @tb.a
        public K lowerKey(@a9 K key) {
            return b5().higherKey(key);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            NavigableSet<K> navigableSet = this.f82340c;
            if (navigableSet != null) {
                return navigableSet;
            }
            e0 e0Var = new e0((Map) this);
            this.f82340c = e0Var;
            return e0Var;
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> pollFirstEntry() {
            return b5().pollLastEntry();
        }

        @Override // java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> pollLastEntry() {
            return b5().pollFirstEntry();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@a9 K fromKey, boolean fromInclusive, @a9 K toKey, boolean toInclusive) {
            return b5().subMap(toKey, toInclusive, fromKey, fromInclusive).descendingMap();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@a9 K fromKey, boolean inclusive) {
            return b5().headMap(fromKey, inclusive).descendingMap();
        }

        @Override // com.google.common.collect.l5
        public String toString() {
            return Y4();
        }

        @Override // com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
        public Collection<V> values() {
            return new q0(this);
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap<K, V> headMap(@a9 K toKey) {
            return headMap(toKey, false);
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

    /* JADX INFO: compiled from: Maps.java */
    static class q0<K, V> extends AbstractCollection<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @f7.m
        final Map<K, V> f82342a;

        q0(Map<K, V> map) {
            map.getClass();
            this.f82342a = map;
        }

        final Map<K, V> b() {
            return this.f82342a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f82342a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tb.a Object o10) {
            return this.f82342a.containsValue(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f82342a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new f(this.f82342a.entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@tb.a Object o10) {
            try {
                return super.remove(o10);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : this.f82342a.entrySet()) {
                    if (com.google.common.base.d0.a(o10, entry.getValue())) {
                        this.f82342a.remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c10) {
            try {
                c10.getClass();
                return super.removeAll(c10);
            } catch (UnsupportedOperationException unused) {
                HashSet hashSet = new HashSet();
                for (Map.Entry<K, V> entry : this.f82342a.entrySet()) {
                    if (c10.contains(entry.getValue())) {
                        hashSet.add(entry.getKey());
                    }
                }
                return this.f82342a.keySet().removeAll(hashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> c10) {
            try {
                c10.getClass();
                return super.retainAll(c10);
            } catch (UnsupportedOperationException unused) {
                HashSet hashSet = new HashSet();
                for (Map.Entry<K, V> entry : this.f82342a.entrySet()) {
                    if (c10.contains(entry.getValue())) {
                        hashSet.add(entry.getKey());
                    }
                }
                return this.f82342a.keySet().retainAll(hashSet);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f82342a.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Maps.java */
    static abstract class r implements com.google.common.base.t<Map.Entry<?, ?>, Object> {
        public static final r KEY = new a("KEY", 0);
        public static final r VALUE = new b("VALUE", 1);
        private static final /* synthetic */ r[] $VALUES = a();

        /* JADX INFO: compiled from: Maps.java */
        enum a extends r {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.base.t
            @tb.a
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }

            @tb.a
            public Object b(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        }

        /* JADX INFO: compiled from: Maps.java */
        enum b extends r {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.base.t
            @tb.a
            public Object apply(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }

            @tb.a
            public Object b(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        }

        private r(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ r[] a() {
            return new r[]{KEY, VALUE};
        }

        public static r valueOf(String name) {
            return (r) Enum.valueOf(r.class, name);
        }

        public static r[] values() {
            return (r[]) $VALUES.clone();
        }

        r(String str, int i10, e eVar) {
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    @com.google.common.annotations.b
    static abstract class r0<K, V> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @z5.b
        @tb.a
        private transient Set<Map.Entry<K, V>> f82343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @z5.b
        @tb.a
        private transient Set<K> f82344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z5.b
        @tb.a
        private transient Collection<V> f82345c;

        r0() {
        }

        abstract Set<Map.Entry<K, V>> a();

        Set<K> b() {
            return new b0(this);
        }

        Collection<V> c() {
            return new q0(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set = this.f82343a;
            if (set != null) {
                return set;
            }
            Set<Map.Entry<K, V>> setA = a();
            this.f82343a = setA;
            return setA;
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<K> keySet() {
            Set<K> set = this.f82344b;
            if (set != null) {
                return set;
            }
            Set<K> setB = b();
            this.f82344b = setB;
            return setB;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Collection<V> collection = this.f82345c;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionC = c();
            this.f82345c = collectionC;
            return collectionC;
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static abstract class s<K, V> extends y9.k<Map.Entry<K, V>> {
        s() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            i().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            if (!(o10 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o10;
            Object key = entry.getKey();
            Object objP0 = a8.p0(i(), key);
            if (com.google.common.base.d0.a(objP0, entry.getValue())) {
                return objP0 != null || i().containsKey(key);
            }
            return false;
        }

        abstract Map<K, V> i();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return i().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            if (contains(o10) && (o10 instanceof Map.Entry)) {
                return i().keySet().remove(((Map.Entry) o10).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.y9.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c10) {
            try {
                c10.getClass();
                return y9.I(this, c10);
            } catch (UnsupportedOperationException unused) {
                return y9.J(this, c10.iterator());
            }
        }

        @Override // com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c10) {
            try {
                c10.getClass();
                return super.retainAll(c10);
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetY = y9.y(c10.size());
                for (Object obj : c10) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetY.add(((Map.Entry) obj).getKey());
                    }
                }
                return i().keySet().retainAll(hashSetY);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return i().size();
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    public interface t<K, V1, V2> {
        @a9
        V2 a(@a9 K key, @a9 V1 value);
    }

    /* JADX INFO: compiled from: Maps.java */
    static final class u<K, V> extends v<K, V> implements com.google.common.collect.w<K, V> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @f7.j
        private final com.google.common.collect.w<V, K> f82346g;

        /* JADX INFO: compiled from: Maps.java */
        class a implements com.google.common.base.k0<Map.Entry<V, K>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.google.common.base.k0 f82347a;

            a(final com.google.common.base.k0 val$forwardPredicate) {
                this.f82347a = val$forwardPredicate;
            }

            @Override // com.google.common.base.k0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean apply(Map.Entry<V, K> input) {
                return this.f82347a.apply(new h6(input.getValue(), input.getKey()));
            }
        }

        u(com.google.common.collect.w<K, V> delegate, com.google.common.base.k0<? super Map.Entry<K, V>> predicate) {
            super(delegate, predicate);
            this.f82346g = new u(delegate.w2(), new a(predicate), this);
        }

        private static <K, V> com.google.common.base.k0<Map.Entry<V, K>> h(final com.google.common.base.k0<? super Map.Entry<K, V>> forwardPredicate) {
            return new a(forwardPredicate);
        }

        @Override // com.google.common.collect.w
        @tb.a
        public V N1(@a9 K k10, @a9 V v10) {
            com.google.common.base.j0.d(d(k10, v10));
            return (V) ((com.google.common.collect.w) this.f82327d).N1(k10, v10);
        }

        com.google.common.collect.w<K, V> i() {
            return (com.google.common.collect.w) this.f82327d;
        }

        @Override // com.google.common.collect.a8.r0, java.util.AbstractMap, java.util.Map
        public Collection values() {
            return this.f82346g.keySet();
        }

        @Override // com.google.common.collect.w
        public com.google.common.collect.w<V, K> w2() {
            return this.f82346g;
        }

        @Override // com.google.common.collect.a8.r0, java.util.AbstractMap, java.util.Map
        public Set<V> values() {
            return this.f82346g.keySet();
        }

        private u(com.google.common.collect.w<K, V> delegate, com.google.common.base.k0<? super Map.Entry<K, V>> predicate, com.google.common.collect.w<V, K> inverse) {
            super(delegate, predicate);
            this.f82346g = inverse;
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    static class v<K, V> extends n<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Set<Map.Entry<K, V>> f82348f;

        /* JADX INFO: compiled from: Maps.java */
        class b extends b0<K, V> {
            b() {
                super(v.this);
            }

            @Override // com.google.common.collect.a8.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tb.a Object o10) {
                if (!v.this.containsKey(o10)) {
                    return false;
                }
                v.this.f82327d.remove(o10);
                return true;
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                v vVar = v.this;
                return v.e(vVar.f82327d, vVar.f82328e, collection);
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                v vVar = v.this;
                return v.g(vVar.f82327d, vVar.f82328e, collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return w7.s(iterator()).toArray();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public <T> T[] toArray(T[] tArr) {
                return (T[]) w7.s(iterator()).toArray(tArr);
            }
        }

        v(Map<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
            super(unfiltered, entryPredicate);
            this.f82348f = y9.i(unfiltered.entrySet(), this.f82328e);
        }

        static <K, V> boolean e(Map<K, V> map, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate, Collection<?> keyCollection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (entryPredicate.apply(next) && keyCollection.contains(next.getKey())) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        static <K, V> boolean g(Map<K, V> map, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate, Collection<?> keyCollection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (entryPredicate.apply(next) && !keyCollection.contains(next.getKey())) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // com.google.common.collect.a8.r0
        protected Set<Map.Entry<K, V>> a() {
            return new a(this, null);
        }

        @Override // com.google.common.collect.a8.r0
        Set<K> b() {
            return new b();
        }

        /* JADX INFO: compiled from: Maps.java */
        private class a extends n5<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: com.google.common.collect.a8$v$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Maps.java */
            class C0860a extends db<Map.Entry<K, V>, Map.Entry<K, V>> {

                /* JADX INFO: renamed from: com.google.common.collect.a8$v$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Maps.java */
                class C0861a extends g5<K, V> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ Map.Entry f82351a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C0860a f82352b;

                    C0861a(final C0860a this$2, final Map.Entry val$entry) {
                        this.f82351a = val$entry;
                        this.f82352b = this$2;
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.g5, com.google.common.collect.l5
                    public Map.Entry<K, V> P4() {
                        return this.f82351a;
                    }

                    @Override // com.google.common.collect.g5, java.util.Map.Entry
                    @a9
                    public V setValue(@a9 V v10) {
                        com.google.common.base.j0.d(v.this.d(getKey(), v10));
                        return (V) super.setValue(v10);
                    }
                }

                C0860a(Iterator backingIterator) {
                    super(backingIterator);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.google.common.collect.db
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> a(final Map.Entry<K, V> entry) {
                    return new C0861a(this, entry);
                }
            }

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.n5, com.google.common.collect.u4
            public Set<Map.Entry<K, V>> b5() {
                return v.this.f82348f;
            }

            @Override // com.google.common.collect.u4, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new C0860a(v.this.f82348f.iterator());
            }

            /* synthetic */ a(v vVar, e eVar) {
                this();
            }
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    @com.google.common.annotations.c
    private static class w<K, V> extends com.google.common.collect.j<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final NavigableMap<K, V> f82354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.base.k0<? super Map.Entry<K, V>> f82355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<K, V> f82356c;

        /* JADX INFO: compiled from: Maps.java */
        class a extends e0<K, V> {
            a(NavigableMap map) {
                super((Map) map);
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                return v.e(w.this.f82354a, w.this.f82355b, collection);
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                return v.g(w.this.f82354a, w.this.f82355b, collection);
            }
        }

        w(NavigableMap<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
            unfiltered.getClass();
            this.f82354a = unfiltered;
            this.f82355b = entryPredicate;
            this.f82356c = new v(unfiltered, entryPredicate);
        }

        @Override // com.google.common.collect.a8.a0
        Iterator<Map.Entry<K, V>> a() {
            return o7.w(this.f82354a.entrySet().iterator(), this.f82355b);
        }

        @Override // com.google.common.collect.j
        Iterator<Map.Entry<K, V>> b() {
            return o7.w(this.f82354a.descendingMap().entrySet().iterator(), this.f82355b);
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f82356c.clear();
        }

        @Override // java.util.SortedMap
        @tb.a
        public Comparator<? super K> comparator() {
            return this.f82354a.comparator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return this.f82356c.containsKey(key);
        }

        @Override // com.google.common.collect.j, java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            return a8.z(this.f82354a.descendingMap(), this.f82355b);
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return this.f82356c.entrySet();
        }

        @Override // com.google.common.collect.j, java.util.AbstractMap, java.util.Map
        @tb.a
        public V get(@tb.a Object key) {
            return this.f82356c.get(key);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(@a9 K toKey, boolean inclusive) {
            return a8.z(this.f82354a.headMap(toKey, inclusive), this.f82355b);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return !n7.c(this.f82354a.entrySet(), this.f82355b);
        }

        @Override // com.google.common.collect.j, java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return new a(this);
        }

        @Override // com.google.common.collect.j, java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> pollFirstEntry() {
            return (Map.Entry) n7.I(this.f82354a.entrySet(), this.f82355b);
        }

        @Override // com.google.common.collect.j, java.util.NavigableMap
        @tb.a
        public Map.Entry<K, V> pollLastEntry() {
            return (Map.Entry) n7.I(this.f82354a.descendingMap().entrySet(), this.f82355b);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V put(@a9 K key, @a9 V value) {
            return this.f82356c.put(key, value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<? extends K, ? extends V> m10) {
            this.f82356c.putAll(m10);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        public V remove(@tb.a Object key) {
            return this.f82356c.remove(key);
        }

        @Override // com.google.common.collect.a8.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f82356c.size();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(@a9 K fromKey, boolean fromInclusive, @a9 K toKey, boolean toInclusive) {
            return a8.z(this.f82354a.subMap(fromKey, fromInclusive, toKey, toInclusive), this.f82355b);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(@a9 K fromKey, boolean inclusive) {
            return a8.z(this.f82354a.tailMap(fromKey, inclusive), this.f82355b);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Collection<V> values() {
            return new z(this, this.f82354a, this.f82355b);
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    private static class x<K, V> extends v<K, V> implements SortedMap<K, V> {

        /* JADX INFO: compiled from: Maps.java */
        class a extends v<K, V>.b implements SortedSet<K> {
            a() {
                super();
            }

            @Override // java.util.SortedSet
            @tb.a
            public Comparator<? super K> comparator() {
                return x.this.j().comparator();
            }

            @Override // java.util.SortedSet
            @a9
            public K first() {
                return (K) x.this.firstKey();
            }

            @Override // java.util.SortedSet
            public SortedSet<K> headSet(@a9 K toElement) {
                return ((x) x.this.headMap(toElement)).keySet();
            }

            @Override // java.util.SortedSet
            @a9
            public K last() {
                return (K) x.this.lastKey();
            }

            @Override // java.util.SortedSet
            public SortedSet<K> subSet(@a9 K fromElement, @a9 K toElement) {
                return ((x) x.this.subMap(fromElement, toElement)).keySet();
            }

            @Override // java.util.SortedSet
            public SortedSet<K> tailSet(@a9 K fromElement) {
                return ((x) x.this.tailMap(fromElement)).keySet();
            }
        }

        x(SortedMap<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
            super(unfiltered, entryPredicate);
        }

        @Override // java.util.SortedMap
        @tb.a
        public Comparator<? super K> comparator() {
            return j().comparator();
        }

        @Override // java.util.SortedMap
        @a9
        public K firstKey() {
            return keySet().iterator().next();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.a8.v, com.google.common.collect.a8.r0
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public SortedSet<K> b() {
            return new a();
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> headMap(@a9 K toKey) {
            return new x((Map) j().headMap(toKey), (com.google.common.base.k0) this.f82328e);
        }

        @Override // com.google.common.collect.a8.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public SortedSet<K> keySet() {
            return (SortedSet) super.keySet();
        }

        SortedMap<K, V> j() {
            return (SortedMap) this.f82327d;
        }

        @Override // java.util.SortedMap
        @a9
        public K lastKey() {
            SortedMap<K, V> sortedMapJ = j();
            while (true) {
                K kLastKey = sortedMapJ.lastKey();
                if (d(kLastKey, this.f82327d.get(kLastKey))) {
                    return kLastKey;
                }
                sortedMapJ = j().headMap(kLastKey);
            }
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> subMap(@a9 K fromKey, @a9 K toKey) {
            return new x((Map) j().subMap(fromKey, toKey), (com.google.common.base.k0) this.f82328e);
        }

        @Override // java.util.SortedMap
        public SortedMap<K, V> tailMap(@a9 K fromKey) {
            return new x((Map) j().tailMap(fromKey), (com.google.common.base.k0) this.f82328e);
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    private static class y<K, V> extends n<K, V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final com.google.common.base.k0<? super K> f82359f;

        y(Map<K, V> unfiltered, com.google.common.base.k0<? super K> keyPredicate, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
            super(unfiltered, entryPredicate);
            this.f82359f = keyPredicate;
        }

        @Override // com.google.common.collect.a8.r0
        protected Set<Map.Entry<K, V>> a() {
            return y9.i(this.f82327d.entrySet(), this.f82328e);
        }

        @Override // com.google.common.collect.a8.r0
        Set<K> b() {
            return y9.i(this.f82327d.keySet(), this.f82359f);
        }

        @Override // com.google.common.collect.a8.n, java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return this.f82327d.containsKey(key) && this.f82359f.apply(key);
        }
    }

    /* JADX INFO: compiled from: Maps.java */
    private static final class z<K, V> extends q0<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<K, V> f82360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.google.common.base.k0<? super Map.Entry<K, V>> f82361c;

        z(Map<K, V> filteredMap, Map<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> predicate) {
            super(filteredMap);
            this.f82360b = unfiltered;
            this.f82361c = predicate;
        }

        @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
        public boolean remove(@tb.a Object o10) {
            Iterator<Map.Entry<K, V>> it = this.f82360b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.f82361c.apply(next) && com.google.common.base.d0.a(next.getValue(), o10)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = this.f82360b.entrySet().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.f82361c.apply(next) && collection.contains(next.getValue())) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Iterator<Map.Entry<K, V>> it = this.f82360b.entrySet().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.f82361c.apply(next) && !collection.contains(next.getValue())) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return w7.s(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) w7.s(iterator()).toArray(tArr);
        }
    }

    private a8() {
    }

    public static <K, V> SortedMap<K, V> A(SortedMap<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        entryPredicate.getClass();
        if (unfiltered instanceof x) {
            return E((x) unfiltered, entryPredicate);
        }
        unfiltered.getClass();
        return new x((Map) unfiltered, (com.google.common.base.k0) entryPredicate);
    }

    @com.google.common.annotations.c
    public static <K, V1, V2> NavigableMap<K, V2> A0(NavigableMap<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
        return new j0((Map) fromMap, (t) transformer);
    }

    private static <K, V> com.google.common.collect.w<K, V> B(u<K, V> map, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        return new u((com.google.common.collect.w) map.f82327d, com.google.common.base.l0.d(map.f82328e, entryPredicate));
    }

    public static <K, V1, V2> SortedMap<K, V2> B0(SortedMap<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
        return new k0((Map) fromMap, (t) transformer);
    }

    private static <K, V> Map<K, V> C(n<K, V> map, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        return new v(map.f82327d, com.google.common.base.l0.d(map.f82328e, entryPredicate));
    }

    static <V2, K, V1> Map.Entry<K, V2> C0(final t<? super K, ? super V1, V2> transformer, final Map.Entry<K, V1> entry) {
        transformer.getClass();
        entry.getClass();
        return new c(entry, transformer);
    }

    @com.google.common.annotations.c
    private static <K, V> NavigableMap<K, V> D(w<K, V> map, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        return new w(((w) map).f82354a, com.google.common.base.l0.d(((w) map).f82355b, entryPredicate));
    }

    public static <K, V1, V2> Map<K, V2> D0(Map<K, V1> fromMap, com.google.common.base.t<? super V1, V2> function) {
        return new i0(fromMap, i(function));
    }

    private static <K, V> SortedMap<K, V> E(x<K, V> map, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        return new x((Map) map.j(), com.google.common.base.l0.d(map.f82328e, entryPredicate));
    }

    @com.google.common.annotations.c
    public static <K, V1, V2> NavigableMap<K, V2> E0(NavigableMap<K, V1> fromMap, com.google.common.base.t<? super V1, V2> function) {
        return new j0((Map) fromMap, i(function));
    }

    public static <K, V> com.google.common.collect.w<K, V> F(com.google.common.collect.w<K, V> unfiltered, final com.google.common.base.k0<? super K> keyPredicate) {
        keyPredicate.getClass();
        return x(unfiltered, com.google.common.base.l0.h(keyPredicate, r.KEY));
    }

    public static <K, V1, V2> SortedMap<K, V2> F0(SortedMap<K, V1> fromMap, com.google.common.base.t<? super V1, V2> function) {
        return new k0((Map) fromMap, i(function));
    }

    public static <K, V> Map<K, V> G(Map<K, V> unfiltered, final com.google.common.base.k0<? super K> keyPredicate) {
        keyPredicate.getClass();
        com.google.common.base.k0 k0VarH = com.google.common.base.l0.h(keyPredicate, r.KEY);
        if (unfiltered instanceof n) {
            return C((n) unfiltered, k0VarH);
        }
        unfiltered.getClass();
        return new y(unfiltered, keyPredicate, k0VarH);
    }

    @y5.a
    public static <K, V> m6<K, V> G0(Iterable<V> values, com.google.common.base.t<? super V, K> keyFunction) {
        return values instanceof Collection ? I0(values.iterator(), keyFunction, m6.c(((Collection) values).size())) : H0(values.iterator(), keyFunction);
    }

    @com.google.common.annotations.c
    public static <K, V> NavigableMap<K, V> H(NavigableMap<K, V> unfiltered, final com.google.common.base.k0<? super K> keyPredicate) {
        return z(unfiltered, com.google.common.base.l0.h(keyPredicate, r.KEY));
    }

    @y5.a
    public static <K, V> m6<K, V> H0(Iterator<V> values, com.google.common.base.t<? super V, K> keyFunction) {
        return I0(values, keyFunction, new m6.b());
    }

    public static <K, V> SortedMap<K, V> I(SortedMap<K, V> unfiltered, final com.google.common.base.k0<? super K> keyPredicate) {
        return A(unfiltered, com.google.common.base.l0.h(keyPredicate, r.KEY));
    }

    private static <K, V> m6<K, V> I0(Iterator<V> values, com.google.common.base.t<? super V, K> keyFunction, m6.b<K, V> builder) {
        keyFunction.getClass();
        while (values.hasNext()) {
            V next = values.next();
            builder.i(keyFunction.apply(next), next);
        }
        try {
            return builder.d();
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(e10.getMessage() + ". To index multiple values under a key, use Multimaps.index.");
        }
    }

    public static <K, V> com.google.common.collect.w<K, V> J(com.google.common.collect.w<K, V> unfiltered, final com.google.common.base.k0<? super V> valuePredicate) {
        return x(unfiltered, com.google.common.base.l0.h(valuePredicate, r.VALUE));
    }

    public static <K, V> com.google.common.collect.w<K, V> J0(com.google.common.collect.w<? extends K, ? extends V> bimap) {
        return new l0(bimap, null);
    }

    public static <K, V> Map<K, V> K(Map<K, V> unfiltered, final com.google.common.base.k0<? super V> valuePredicate) {
        return y(unfiltered, com.google.common.base.l0.h(valuePredicate, r.VALUE));
    }

    static <K, V> Map.Entry<K, V> K0(final Map.Entry<? extends K, ? extends V> entry) {
        entry.getClass();
        return new k(entry);
    }

    @com.google.common.annotations.c
    public static <K, V> NavigableMap<K, V> L(NavigableMap<K, V> unfiltered, final com.google.common.base.k0<? super V> valuePredicate) {
        return z(unfiltered, com.google.common.base.l0.h(valuePredicate, r.VALUE));
    }

    static <K, V> mb<Map.Entry<K, V>> L0(final Iterator<Map.Entry<K, V>> entryIterator) {
        return new l(entryIterator);
    }

    public static <K, V> SortedMap<K, V> M(SortedMap<K, V> unfiltered, final com.google.common.base.k0<? super V> valuePredicate) {
        return A(unfiltered, com.google.common.base.l0.h(valuePredicate, r.VALUE));
    }

    static <K, V> Set<Map.Entry<K, V>> M0(Set<Map.Entry<K, V>> entrySet) {
        return new n0((Collection) Collections.unmodifiableSet(entrySet));
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static m6<String, String> N(Properties properties) {
        m6.b bVar = new m6.b();
        Enumeration<?> enumerationPropertyNames = properties.propertyNames();
        while (enumerationPropertyNames.hasMoreElements()) {
            Object objNextElement = enumerationPropertyNames.nextElement();
            Objects.requireNonNull(objNextElement);
            String str = (String) objNextElement;
            String property = properties.getProperty(str);
            Objects.requireNonNull(property);
            bVar.i(str, property);
        }
        return bVar.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> Map<K, V> N0(Map<K, ? extends V> map) {
        return map instanceof SortedMap ? Collections.unmodifiableSortedMap((SortedMap) map) : Collections.unmodifiableMap(map);
    }

    @com.google.common.annotations.b(serializable = true)
    public static <K, V> Map.Entry<K, V> O(@a9 K key, @a9 V value) {
        return new h6(key, value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.c
    public static <K, V> NavigableMap<K, V> O0(NavigableMap<K, ? extends V> map) {
        map.getClass();
        return map instanceof o0 ? map : new o0(map);
    }

    @com.google.common.annotations.b(serializable = true)
    public static <K extends Enum<K>, V> m6<K, V> P(Map<K, ? extends V> map) {
        if (map instanceof i6) {
            return (i6) map;
        }
        Iterator<Map.Entry<K, ? extends V>> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return (m6<K, V>) m9.f82982o;
        }
        Map.Entry<K, ? extends V> next = it.next();
        K key = next.getKey();
        V value = next.getValue();
        a3.a(key, value);
        EnumMap enumMap = new EnumMap(Collections.singletonMap(key, value));
        while (it.hasNext()) {
            Map.Entry<K, ? extends V> next2 = it.next();
            K key2 = next2.getKey();
            V value2 = next2.getValue();
            a3.a(key2, value2);
            enumMap.put((Enum) key2, (Object) value2);
        }
        return i6.J(enumMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tb.a
    public static <K, V> Map.Entry<K, V> P0(@tb.a Map.Entry<K, ? extends V> entry) {
        if (entry == null) {
            return null;
        }
        return new k(entry);
    }

    static <E> m6<E, Integer> Q(Collection<E> list) {
        m6.b bVar = new m6.b(list.size());
        Iterator<E> it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            bVar.i(it.next(), Integer.valueOf(i10));
            i10++;
        }
        return bVar.d();
    }

    static <V> com.google.common.base.t<Map.Entry<?, V>, V> Q0() {
        return r.VALUE;
    }

    static <K> com.google.common.base.t<Map.Entry<K, ?>, K> R() {
        return r.KEY;
    }

    static <K, V> Iterator<V> R0(Iterator<Map.Entry<K, V>> entryIterator) {
        return new f(entryIterator);
    }

    static <K, V> Iterator<K> S(Iterator<Map.Entry<K, V>> entryIterator) {
        return new e(entryIterator);
    }

    @tb.a
    static <V> V S0(@tb.a Map.Entry<?, V> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    @tb.a
    static <K> K T(@tb.a Map.Entry<K, ?> entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    static <V> com.google.common.base.k0<Map.Entry<?, V>> T0(com.google.common.base.k0<? super V> valuePredicate) {
        return com.google.common.base.l0.h(valuePredicate, r.VALUE);
    }

    static <K> com.google.common.base.k0<Map.Entry<K, ?>> U(com.google.common.base.k0<? super K> keyPredicate) {
        return com.google.common.base.l0.h(keyPredicate, r.KEY);
    }

    public static <K, V> ConcurrentMap<K, V> V() {
        return new ConcurrentHashMap();
    }

    public static <K extends Enum<K>, V> EnumMap<K, V> W(Class<K> type) {
        type.getClass();
        return new EnumMap<>(type);
    }

    public static <K extends Enum<K>, V> EnumMap<K, V> X(Map<K, ? extends V> map) {
        return new EnumMap<>(map);
    }

    public static <K, V> HashMap<K, V> Y() {
        return new HashMap<>();
    }

    public static <K, V> HashMap<K, V> Z(Map<? extends K, ? extends V> map) {
        return new HashMap<>(map);
    }

    public static <K, V> HashMap<K, V> a0(int expectedSize) {
        return new HashMap<>(o(expectedSize));
    }

    static Set b(Set set) {
        return new h(set);
    }

    public static <K, V> IdentityHashMap<K, V> b0() {
        return new IdentityHashMap<>();
    }

    static SortedSet c(SortedSet sortedSet) {
        return new i(sortedSet);
    }

    public static <K, V> LinkedHashMap<K, V> c0() {
        return new LinkedHashMap<>();
    }

    static NavigableSet d(NavigableSet navigableSet) {
        return new j(navigableSet);
    }

    public static <K, V> LinkedHashMap<K, V> d0(Map<? extends K, ? extends V> map) {
        return new LinkedHashMap<>(map);
    }

    public static <K, V> LinkedHashMap<K, V> e0(int expectedSize) {
        return new LinkedHashMap<>(o(expectedSize));
    }

    public static <A, B> com.google.common.base.i<A, B> f(final com.google.common.collect.w<A, B> bimap) {
        return new p(bimap);
    }

    public static <K extends Comparable, V> TreeMap<K, V> f0() {
        return new TreeMap<>();
    }

    static <K, V1, V2> com.google.common.base.t<Map.Entry<K, V1>, Map.Entry<K, V2>> g(final t<? super K, ? super V1, V2> transformer) {
        transformer.getClass();
        return new d(transformer);
    }

    public static <C, K extends C, V> TreeMap<K, V> g0(@tb.a Comparator<C> comparator) {
        return new TreeMap<>(comparator);
    }

    static <K, V1, V2> com.google.common.base.t<Map.Entry<K, V1>, V2> h(final t<? super K, ? super V1, V2> transformer) {
        transformer.getClass();
        return new b(transformer);
    }

    public static <K, V> TreeMap<K, V> h0(SortedMap<K, ? extends V> map) {
        return new TreeMap<>((SortedMap) map);
    }

    static <K, V1, V2> t<K, V1, V2> i(final com.google.common.base.t<? super V1, V2> function) {
        function.getClass();
        return new m(function);
    }

    static <E> Comparator<? super E> i0(@tb.a Comparator<? super E> comparator) {
        return comparator != null ? comparator : s8.f83305e;
    }

    public static <K, V> Map<K, V> j(Set<K> set, com.google.common.base.t<? super K, V> function) {
        return new o(set, function);
    }

    static <K, V> void j0(Map<K, V> self, Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            self.put(entry.getKey(), entry.getValue());
        }
    }

    @com.google.common.annotations.c
    public static <K, V> NavigableMap<K, V> k(NavigableSet<K> set, com.google.common.base.t<? super K, V> function) {
        return new d0(set, function);
    }

    static <K, V> boolean k0(Collection<Map.Entry<K, V>> c10, @tb.a Object o10) {
        if (o10 instanceof Map.Entry) {
            return c10.remove(K0((Map.Entry) o10));
        }
        return false;
    }

    public static <K, V> SortedMap<K, V> l(SortedSet<K> set, com.google.common.base.t<? super K, V> function) {
        return new f0((Set) set, (com.google.common.base.t) function);
    }

    @com.google.common.annotations.c
    private static <E> NavigableSet<E> l0(final NavigableSet<E> set) {
        return new j(set);
    }

    static <K, V> Iterator<Map.Entry<K, V>> m(Set<K> set, final com.google.common.base.t<? super K, V> function) {
        return new g(set.iterator(), function);
    }

    private static <E> Set<E> m0(final Set<E> set) {
        return new h(set);
    }

    static <K, V1, V2> com.google.common.base.t<V1, V2> n(final t<? super K, V1, V2> transformer, @a9 final K key) {
        transformer.getClass();
        return new a(transformer, key);
    }

    private static <E> SortedSet<E> n0(final SortedSet<E> set) {
        return new i(set);
    }

    static int o(int expectedSize) {
        if (expectedSize < 3) {
            a3.b(expectedSize, "expectedSize");
            return expectedSize + 1;
        }
        if (expectedSize < 1073741824) {
            return (int) Math.ceil(((double) expectedSize) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    static boolean o0(Map<?, ?> map, @tb.a Object key) {
        map.getClass();
        try {
            return map.containsKey(key);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static <K, V> boolean p(Collection<Map.Entry<K, V>> c10, @tb.a Object o10) {
        if (o10 instanceof Map.Entry) {
            return c10.contains(K0((Map.Entry) o10));
        }
        return false;
    }

    @tb.a
    static <V> V p0(Map<?, V> map, @tb.a Object key) {
        map.getClass();
        try {
            return map.get(key);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static boolean q(Map<?, ?> map, @tb.a Object key) {
        return o7.p(new e(map.entrySet().iterator()), key);
    }

    @tb.a
    static <V> V q0(Map<?, V> map, @tb.a Object key) {
        map.getClass();
        try {
            return map.remove(key);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    static boolean r(Map<?, ?> map, @tb.a Object value) {
        return o7.p(new f(map.entrySet().iterator()), value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.c
    public static <K extends Comparable<? super K>, V> NavigableMap<K, V> r0(NavigableMap<K, V> map, e9<K> range) {
        if (map.comparator() != null && map.comparator() != s8.f83305e && range.q() && range.r()) {
            com.google.common.base.j0.e(map.comparator().compare(range.f82558a.i(), range.f82559b.i()) <= 0, "map is using a custom comparator which is inconsistent with the natural ordering.");
        }
        if (range.q() && range.r()) {
            Comparable comparableI = range.f82558a.i();
            com.google.common.collect.x xVarM = range.f82558a.m();
            com.google.common.collect.x xVar = com.google.common.collect.x.CLOSED;
            return map.subMap(comparableI, xVarM == xVar, range.f82559b.i(), range.f82559b.n() == xVar);
        }
        if (range.q()) {
            return map.tailMap(range.f82558a.i(), range.f82558a.m() == com.google.common.collect.x.CLOSED);
        }
        if (range.r()) {
            return map.headMap(range.f82559b.i(), range.f82559b.n() == com.google.common.collect.x.CLOSED);
        }
        return map;
    }

    public static <K, V> x7<K, V> s(Map<? extends K, ? extends V> left, Map<? extends K, ? extends V> right) {
        return left instanceof SortedMap ? u((SortedMap) left, right) : t(left, right, com.google.common.base.m.c());
    }

    @com.google.common.annotations.d
    public static <K, V> com.google.common.collect.w<K, V> s0(com.google.common.collect.w<K, V> bimap) {
        return ma.g(bimap, null);
    }

    public static <K, V> x7<K, V> t(Map<? extends K, ? extends V> left, Map<? extends K, ? extends V> right, com.google.common.base.m<? super V> valueEquivalence) {
        valueEquivalence.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(right);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        v(left, right, valueEquivalence, linkedHashMap, linkedHashMap2, linkedHashMap3, linkedHashMap4);
        return new c0(linkedHashMap, linkedHashMap2, linkedHashMap3, linkedHashMap4);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static <K, V> NavigableMap<K, V> t0(NavigableMap<K, V> navigableMap) {
        return ma.o(navigableMap);
    }

    public static <K, V> ea<K, V> u(SortedMap<K, ? extends V> left, Map<? extends K, ? extends V> right) {
        left.getClass();
        right.getClass();
        Comparator<? super K> comparator = left.comparator();
        if (comparator == null) {
            comparator = s8.f83305e;
        }
        TreeMap treeMap = new TreeMap(comparator);
        TreeMap treeMap2 = new TreeMap(comparator);
        treeMap2.putAll(right);
        TreeMap treeMap3 = new TreeMap(comparator);
        TreeMap treeMap4 = new TreeMap(comparator);
        v(left, right, com.google.common.base.m.c(), treeMap, treeMap2, treeMap3, treeMap4);
        return new h0((Map) treeMap, (Map) treeMap2, (Map) treeMap3, (Map) treeMap4);
    }

    @c6
    public static <T, K extends Enum<K>, V> Collector<T, ?, m6<K, V>> u0(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y2.H(keyFunction, valueFunction);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <K, V> void v(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2, com.google.common.base.m<? super V> mVar, Map<K, V> map3, Map<K, V> map4, Map<K, V> map5, Map<K, x7.a<V>> map6) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if (map2.containsKey(key)) {
                V vRemove = map4.remove(key);
                if (mVar.d(value, vRemove)) {
                    map5.put(key, value);
                } else {
                    map6.put(key, p0.c(value, vRemove));
                }
            } else {
                map3.put(key, value);
            }
        }
    }

    @c6
    public static <T, K extends Enum<K>, V> Collector<T, ?, m6<K, V>> v0(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, BinaryOperator<V> mergeFunction) {
        return y2.I(keyFunction, valueFunction, mergeFunction);
    }

    static boolean w(Map<?, ?> map, @tb.a Object object) {
        if (map == object) {
            return true;
        }
        if (object instanceof Map) {
            return map.entrySet().equals(((Map) object).entrySet());
        }
        return false;
    }

    public static <K, V> m6<K, V> w0(Iterable<K> keys, com.google.common.base.t<? super K, V> valueFunction) {
        return x0(keys.iterator(), valueFunction);
    }

    public static <K, V> com.google.common.collect.w<K, V> x(com.google.common.collect.w<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        unfiltered.getClass();
        entryPredicate.getClass();
        return unfiltered instanceof u ? B((u) unfiltered, entryPredicate) : new u(unfiltered, entryPredicate);
    }

    public static <K, V> m6<K, V> x0(Iterator<K> keys, com.google.common.base.t<? super K, V> valueFunction) {
        valueFunction.getClass();
        m6.b bVar = new m6.b();
        while (keys.hasNext()) {
            K next = keys.next();
            bVar.i(next, valueFunction.apply(next));
        }
        return bVar.c();
    }

    public static <K, V> Map<K, V> y(Map<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        entryPredicate.getClass();
        if (unfiltered instanceof n) {
            return C((n) unfiltered, entryPredicate);
        }
        unfiltered.getClass();
        return new v(unfiltered, entryPredicate);
    }

    static String y0(Map<?, ?> map) {
        StringBuilder sbF = b3.f(map.size());
        sbF.append('{');
        boolean z10 = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z10) {
                sbF.append(", ");
            }
            sbF.append(entry.getKey());
            sbF.append(org.objectweb.asm.signature.b.f117579d);
            sbF.append(entry.getValue());
            z10 = false;
        }
        sbF.append('}');
        return sbF.toString();
    }

    @com.google.common.annotations.c
    public static <K, V> NavigableMap<K, V> z(NavigableMap<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        entryPredicate.getClass();
        if (unfiltered instanceof w) {
            return D((w) unfiltered, entryPredicate);
        }
        unfiltered.getClass();
        return new w(unfiltered, entryPredicate);
    }

    public static <K, V1, V2> Map<K, V2> z0(Map<K, V1> fromMap, t<? super K, ? super V1, V2> transformer) {
        return new i0(fromMap, transformer);
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: compiled from: Maps.java */
    class j<E> extends k5<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ NavigableSet f82317a;

        j(final NavigableSet val$set) {
            this.f82317a = val$set;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean add(@a9 E element) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean addAll(Collection<? extends E> es) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return new j(super.descendingSet());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.k5, com.google.common.collect.r5
        /* JADX INFO: renamed from: g5, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<E> P4() {
            return this.f82317a;
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        public SortedSet<E> headSet(@a9 E toElement) {
            return new i(super.headSet(toElement));
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        public SortedSet<E> subSet(@a9 E fromElement, @a9 E toElement) {
            return new i(super.subSet(fromElement, toElement));
        }

        @Override // com.google.common.collect.r5, java.util.SortedSet
        public SortedSet<E> tailSet(@a9 E fromElement) {
            return new i(super.tailSet(fromElement));
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        public NavigableSet<E> headSet(@a9 E toElement, boolean inclusive) {
            return new j(super.headSet(toElement, inclusive));
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        public NavigableSet<E> subSet(@a9 E fromElement, boolean fromInclusive, @a9 E toElement, boolean toInclusive) {
            return new j(super.subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // com.google.common.collect.k5, java.util.NavigableSet
        public NavigableSet<E> tailSet(@a9 E fromElement, boolean inclusive) {
            return new j(super.tailSet(fromElement, inclusive));
        }
    }
}