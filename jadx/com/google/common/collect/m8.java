package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.b3;
import com.google.common.collect.e;
import com.google.common.collect.h;
import com.google.common.collect.l6;
import com.google.common.collect.m8;
import com.google.common.collect.o7;
import com.google.common.collect.p8;
import com.google.common.collect.q8;
import com.google.common.collect.y9;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Stream;

/* JADX INFO: compiled from: Multimaps.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public final class m8 {

    /* JADX INFO: compiled from: Multimaps.java */
    static final class a<K, V> extends a8.r0<K, Collection<V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @f7.m
        private final j8<K, V> f82944d;

        /* JADX INFO: renamed from: com.google.common.collect.m8$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Multimaps.java */
        class C0876a extends a8.s<K, Collection<V>> {
            C0876a() {
            }

            @Override // com.google.common.collect.a8.s
            Map<K, Collection<V>> i() {
                return a.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return a8.m(a.this.f82944d.keySet(), new com.google.common.base.t() { // from class: com.google.common.collect.l8
                    @Override // com.google.common.base.t
                    public final Object apply(Object obj) {
                        return m8.a.this.f82944d.v(obj);
                    }
                });
            }

            @Override // com.google.common.collect.a8.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tb.a Object o10) {
                if (!contains(o10)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o10;
                Objects.requireNonNull(entry);
                a.this.h(entry.getKey());
                return true;
            }
        }

        a(j8<K, V> multimap) {
            multimap.getClass();
            this.f82944d = multimap;
        }

        @Override // com.google.common.collect.a8.r0
        protected Set<Map.Entry<K, Collection<V>>> a() {
            return new C0876a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f82944d.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return this.f82944d.containsKey(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(@tb.a Object key) {
            if (this.f82944d.containsKey(key)) {
                return this.f82944d.v(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(@tb.a Object key) {
            if (this.f82944d.containsKey(key)) {
                return this.f82944d.b(key);
            }
            return null;
        }

        void h(@tb.a Object key) {
            this.f82944d.keySet().remove(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f82944d.isEmpty();
        }

        @Override // com.google.common.collect.a8.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<K> keySet() {
            return this.f82944d.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f82944d.keySet().size();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Multimaps.java */
    static class b<K, V> extends com.google.common.collect.d<K, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private static final long f82946k = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        transient com.google.common.base.s0<? extends List<V>> f82947j;

        b(Map<K, Collection<V>> map, com.google.common.base.s0<? extends List<V>> factory) {
            super(map);
            factory.getClass();
            this.f82947j = factory;
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void I(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            this.f82947j = (com.google.common.base.s0) object;
            Object object2 = stream.readObject();
            Objects.requireNonNull(object2);
            C((Map) object2);
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void J(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.f82947j);
            stream.writeObject(s());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.d, com.google.common.collect.e
        /* JADX INFO: renamed from: G */
        public List<V> t() {
            return (List) this.f82947j.get();
        }

        @Override // com.google.common.collect.e, com.google.common.collect.h
        Map<K, Collection<V>> a() {
            return v();
        }

        @Override // com.google.common.collect.e, com.google.common.collect.h
        Set<K> f() {
            return w();
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    private static class c<K, V> extends com.google.common.collect.e<K, V> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private static final long f82948j = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        transient com.google.common.base.s0<? extends Collection<V>> f82949i;

        c(Map<K, Collection<V>> map, com.google.common.base.s0<? extends Collection<V>> factory) {
            super(map);
            factory.getClass();
            this.f82949i = factory;
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void G(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            this.f82949i = (com.google.common.base.s0) object;
            Object object2 = stream.readObject();
            Objects.requireNonNull(object2);
            C((Map) object2);
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void H(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.f82949i);
            stream.writeObject(s());
        }

        @Override // com.google.common.collect.e
        <E> Collection<E> D(Collection<E> collection) {
            return collection instanceof NavigableSet ? y9.P((NavigableSet) collection) : collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : collection instanceof Set ? Collections.unmodifiableSet((Set) collection) : collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
        }

        @Override // com.google.common.collect.e
        Collection<V> E(@a9 K key, Collection<V> collection) {
            return collection instanceof List ? F(key, (List) collection, null) : collection instanceof NavigableSet ? new e.m(key, (NavigableSet) collection, null) : collection instanceof SortedSet ? new e.o(key, (SortedSet) collection, null) : collection instanceof Set ? new e.n(key, (Set) collection) : new e.k(key, collection, null);
        }

        @Override // com.google.common.collect.e, com.google.common.collect.h
        Map<K, Collection<V>> a() {
            return v();
        }

        @Override // com.google.common.collect.e, com.google.common.collect.h
        Set<K> f() {
            return w();
        }

        @Override // com.google.common.collect.e
        protected Collection<V> t() {
            return (Collection) this.f82949i.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Multimaps.java */
    static class d<K, V> extends com.google.common.collect.m<K, V> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private static final long f82950k = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        transient com.google.common.base.s0<? extends Set<V>> f82951j;

        d(Map<K, Collection<V>> map, com.google.common.base.s0<? extends Set<V>> factory) {
            super(map);
            factory.getClass();
            this.f82951j = factory;
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void I(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            this.f82951j = (com.google.common.base.s0) object;
            Object object2 = stream.readObject();
            Objects.requireNonNull(object2);
            C((Map) object2);
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void J(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.f82951j);
            stream.writeObject(s());
        }

        @Override // com.google.common.collect.m, com.google.common.collect.e
        <E> Collection<E> D(Collection<E> collection) {
            return collection instanceof NavigableSet ? y9.P((NavigableSet) collection) : collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
        }

        @Override // com.google.common.collect.m, com.google.common.collect.e
        Collection<V> E(@a9 K key, Collection<V> collection) {
            return collection instanceof NavigableSet ? new e.m(key, (NavigableSet) collection, null) : collection instanceof SortedSet ? new e.o(key, (SortedSet) collection, null) : new e.n(key, (Set) collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m, com.google.common.collect.e
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public Set<V> t() {
            return (Set) this.f82951j.get();
        }

        @Override // com.google.common.collect.e, com.google.common.collect.h
        Map<K, Collection<V>> a() {
            return v();
        }

        @Override // com.google.common.collect.e, com.google.common.collect.h
        Set<K> f() {
            return w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Multimaps.java */
    static class e<K, V> extends p<K, V> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private static final long f82952m = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        transient com.google.common.base.s0<? extends SortedSet<V>> f82953k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @tb.a
        transient Comparator<? super V> f82954l;

        e(Map<K, Collection<V>> map, com.google.common.base.s0<? extends SortedSet<V>> factory) {
            super(map);
            factory.getClass();
            this.f82953k = factory;
            this.f82954l = ((SortedSet) factory.get()).comparator();
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void L(ObjectInputStream stream) throws ClassNotFoundException, IOException {
            stream.defaultReadObject();
            Object object = stream.readObject();
            Objects.requireNonNull(object);
            com.google.common.base.s0<? extends SortedSet<V>> s0Var = (com.google.common.base.s0) object;
            this.f82953k = s0Var;
            this.f82954l = ((SortedSet) s0Var.get()).comparator();
            Object object2 = stream.readObject();
            Objects.requireNonNull(object2);
            C((Map) object2);
        }

        @com.google.common.annotations.c
        @com.google.common.annotations.d
        private void M(ObjectOutputStream stream) throws IOException {
            stream.defaultWriteObject();
            stream.writeObject(this.f82953k);
            stream.writeObject(s());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.p, com.google.common.collect.m, com.google.common.collect.e
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public SortedSet<V> t() {
            return (SortedSet) this.f82953k.get();
        }

        @Override // com.google.common.collect.ia
        @tb.a
        public Comparator<? super V> W0() {
            return this.f82954l;
        }

        @Override // com.google.common.collect.e, com.google.common.collect.h
        Map<K, Collection<V>> a() {
            return v();
        }

        @Override // com.google.common.collect.e, com.google.common.collect.h
        Set<K> f() {
            return w();
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    static abstract class f<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        f() {
        }

        abstract j8<K, V> b();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tb.a Object o10) {
            if (!(o10 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o10;
            return b().F4(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@tb.a Object o10) {
            if (!(o10 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o10;
            return b().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return b().size();
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    static class g<K, V> extends com.google.common.collect.i<K> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @f7.m
        final j8<K, V> f82955c;

        /* JADX INFO: compiled from: Multimaps.java */
        class a extends db<Map.Entry<K, Collection<V>>, p8.a<K>> {

            /* JADX INFO: renamed from: com.google.common.collect.m8$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Multimaps.java */
            class C0877a extends q8.f<K> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f82957a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f82958b;

                C0877a(final a this$1, final Map.Entry val$backingEntry) {
                    this.f82957a = val$backingEntry;
                    this.f82958b = this$1;
                }

                @Override // com.google.common.collect.p8.a
                @a9
                public K a() {
                    return (K) this.f82957a.getKey();
                }

                @Override // com.google.common.collect.p8.a
                public int getCount() {
                    return ((Collection) this.f82957a.getValue()).size();
                }
            }

            a(Iterator backingIterator) {
                super(backingIterator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.db
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public p8.a<K> a(final Map.Entry<K, Collection<V>> backingEntry) {
                return new C0877a(this, backingEntry);
            }
        }

        g(j8<K, V> multimap) {
            this.f82955c = multimap;
        }

        @Override // com.google.common.collect.i, com.google.common.collect.p8
        public int P3(@tb.a Object element, int occurrences) {
            a3.b(occurrences, "occurrences");
            if (occurrences == 0) {
                return o4(element);
            }
            Collection collection = (Collection) a8.p0(this.f82955c.e(), element);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (occurrences >= size) {
                collection.clear();
                return size;
            }
            Iterator it = collection.iterator();
            for (int i10 = 0; i10 < occurrences; i10++) {
                it.next();
                it.remove();
            }
            return size;
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f82955c.clear();
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
        public boolean contains(@tb.a Object element) {
            return this.f82955c.containsKey(element);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.p8
        public Set<K> d() {
            return this.f82955c.keySet();
        }

        @Override // com.google.common.collect.i
        int e() {
            return this.f82955c.e().size();
        }

        @Override // com.google.common.collect.i
        Iterator<K> f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.i
        Iterator<p8.a<K>> i() {
            return new a(this.f82955c.e().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.p8
        public Iterator<K> iterator() {
            return new a8.e(this.f82955c.entries().iterator());
        }

        @Override // com.google.common.collect.p8
        public int o4(@tb.a Object element) {
            Collection collection = (Collection) a8.p0(this.f82955c.e(), element);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
        public int size() {
            return this.f82955c.size();
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    private static class h<K, V> extends com.google.common.collect.h<K, V> implements x9<K, V>, Serializable {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f82959g = 7845222491160860175L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Map<K, V> f82960f;

        /* JADX INFO: compiled from: Multimaps.java */
        class a extends y9.k<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f82961a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f82962b;

            /* JADX INFO: renamed from: com.google.common.collect.m8$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Multimaps.java */
            class C0878a implements Iterator<V> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f82963a;

                C0878a() {
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.f82963a != 0) {
                        return false;
                    }
                    a aVar = a.this;
                    return aVar.f82962b.f82960f.containsKey(aVar.f82961a);
                }

                @Override // java.util.Iterator
                @a9
                public V next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    this.f82963a++;
                    a aVar = a.this;
                    return aVar.f82962b.f82960f.get(aVar.f82961a);
                }

                @Override // java.util.Iterator
                public void remove() {
                    a3.e(this.f82963a == 1);
                    this.f82963a = -1;
                    a aVar = a.this;
                    aVar.f82962b.f82960f.remove(aVar.f82961a);
                }
            }

            a(final h this$0, final Object val$key) {
                this.f82961a = val$key;
                this.f82962b = this$0;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<V> iterator() {
                return new C0878a();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.f82962b.f82960f.containsKey(this.f82961a) ? 1 : 0;
            }
        }

        h(Map<K, V> map) {
            map.getClass();
            this.f82960f = map;
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean F4(@tb.a Object key, @tb.a Object value) {
            return this.f82960f.entrySet().contains(new h6(key, value));
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean G3(@a9 K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean S0(j8<? extends K, ? extends V> multimap) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h
        Map<K, Collection<V>> a() {
            return new a(this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
        public /* bridge */ /* synthetic */ Collection c(@a9 Object key, Iterable values) {
            c(key, values);
            throw null;
        }

        @Override // com.google.common.collect.j8
        public void clear() {
            this.f82960f.clear();
        }

        @Override // com.google.common.collect.j8
        public boolean containsKey(@tb.a Object key) {
            return this.f82960f.containsKey(key);
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean containsValue(@tb.a Object value) {
            return this.f82960f.containsValue(value);
        }

        @Override // com.google.common.collect.h
        Collection<Map.Entry<K, V>> d() {
            throw new AssertionError("unreachable");
        }

        @Override // com.google.common.collect.h
        Set<K> f() {
            return this.f82960f.keySet();
        }

        @Override // com.google.common.collect.h
        p8<K> g() {
            return new g(this);
        }

        @Override // com.google.common.collect.h
        Collection<V> h() {
            return this.f82960f.values();
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public int hashCode() {
            return this.f82960f.hashCode();
        }

        @Override // com.google.common.collect.h
        Iterator<Map.Entry<K, V>> j() {
            return this.f82960f.entrySet().iterator();
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean put(@a9 K key, @a9 V value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean remove(@tb.a Object key, @tb.a Object value) {
            return this.f82960f.entrySet().remove(new h6(key, value));
        }

        @Override // com.google.common.collect.j8
        public int size() {
            return this.f82960f.size();
        }

        @Override // com.google.common.collect.j8, com.google.common.collect.v7
        public Set<V> b(@tb.a Object key) {
            HashSet hashSet = new HashSet(2);
            if (!this.f82960f.containsKey(key)) {
                return hashSet;
            }
            hashSet.add(this.f82960f.remove(key));
            return hashSet;
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
        public Set<V> c(@a9 K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public Set<Map.Entry<K, V>> entries() {
            return this.f82960f.entrySet();
        }

        @Override // com.google.common.collect.j8, com.google.common.collect.v7
        /* JADX INFO: renamed from: get */
        public Set<V> v(@a9 final K key) {
            return new a(this, key);
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    private static final class i<K, V1, V2> extends j<K, V1, V2> implements v7<K, V2> {
        i(v7<K, V1> fromMultimap, a8.t<? super K, ? super V1, V2> transformer) {
            super(fromMultimap, transformer);
        }

        @Override // com.google.common.collect.m8.j, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
        public Collection c(@a9 Object key, Iterable values) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.m8.j
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List<V2> m(@a9 K key, Collection<V1> values) {
            return w7.D((List) values, a8.n(this.f82966g, key));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.m8.j, com.google.common.collect.j8, com.google.common.collect.v7
        public List<V2> b(@tb.a Object key) {
            return m(key, this.f82965f.b(key));
        }

        @Override // com.google.common.collect.m8.j, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
        public List<V2> c(@a9 K key, Iterable<? extends V2> values) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.m8.j, com.google.common.collect.j8, com.google.common.collect.v7
        /* JADX INFO: renamed from: get */
        public List<V2> v(@a9 K key) {
            return m(key, this.f82965f.v(key));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Multimaps.java */
    static class j<K, V1, V2> extends com.google.common.collect.h<K, V2> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final j8<K, V1> f82965f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final a8.t<? super K, ? super V1, V2> f82966g;

        j(j8<K, V1> fromMultimap, final a8.t<? super K, ? super V1, V2> transformer) {
            fromMultimap.getClass();
            this.f82965f = fromMultimap;
            transformer.getClass();
            this.f82966g = transformer;
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean G3(@a9 K key, Iterable<? extends V2> values) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean S0(j8<? extends K, ? extends V2> multimap) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h
        Map<K, Collection<V2>> a() {
            return new a8.i0(this.f82965f.e(), new a8.t() { // from class: com.google.common.collect.n8
                @Override // com.google.common.collect.a8.t
                public final Object a(Object obj, Object obj2) {
                    return this.f83076a.m(obj, (Collection) obj2);
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.j8, com.google.common.collect.v7
        public Collection<V2> b(@tb.a Object key) {
            return m(key, this.f82965f.b(key));
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
        public Collection<V2> c(@a9 K key, Iterable<? extends V2> values) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j8
        public void clear() {
            this.f82965f.clear();
        }

        @Override // com.google.common.collect.j8
        public boolean containsKey(@tb.a Object key) {
            return this.f82965f.containsKey(key);
        }

        @Override // com.google.common.collect.h
        Collection<Map.Entry<K, V2>> d() {
            return new h.a();
        }

        @Override // com.google.common.collect.h
        Set<K> f() {
            return this.f82965f.keySet();
        }

        @Override // com.google.common.collect.h
        p8<K> g() {
            return this.f82965f.z();
        }

        @Override // com.google.common.collect.j8, com.google.common.collect.v7
        /* JADX INFO: renamed from: get */
        public Collection<V2> v(@a9 final K key) {
            return m(key, this.f82965f.v(key));
        }

        @Override // com.google.common.collect.h
        Collection<V2> h() {
            return new b3.f(this.f82965f.entries(), a8.h(this.f82966g));
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean isEmpty() {
            return this.f82965f.isEmpty();
        }

        @Override // com.google.common.collect.h
        Iterator<Map.Entry<K, V2>> j() {
            return new o7.g(this.f82965f.entries().iterator(), a8.g(this.f82966g));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Collection<V2> m(@a9 K key, Collection<V1> values) {
            com.google.common.base.t tVarN = a8.n(this.f82966g, key);
            return values instanceof List ? w7.D((List) values, tVarN) : new b3.f(values, tVarN);
        }

        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean put(@a9 K key, @a9 V2 value) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.h, com.google.common.collect.j8
        public boolean remove(@tb.a Object key, @tb.a Object value) {
            return v(key).remove(value);
        }

        @Override // com.google.common.collect.j8
        public int size() {
            return this.f82965f.size();
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    private static class k<K, V> extends l<K, V> implements v7<K, V> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f82967h = 0;

        k(v7<K, V> delegate) {
            super(delegate);
        }

        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5
        /* JADX INFO: renamed from: R4, reason: merged with bridge method [inline-methods] */
        public v7<K, V> P4() {
            return (v7) this.f82969a;
        }

        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public /* bridge */ /* synthetic */ Collection b(@tb.a Object key) {
            b(key);
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public /* bridge */ /* synthetic */ Collection c(@a9 Object key, Iterable values) {
            c(key, values);
            throw null;
        }

        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public List<V> b(@tb.a Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public List<V> c(@a9 K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        /* JADX INFO: renamed from: get */
        public List<V> v(@a9 K key) {
            return Collections.unmodifiableList(P4().v((Object) key));
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    private static class l<K, V> extends h5<K, V> implements Serializable {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f82968g = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j8<K, V> f82969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @z5.b
        @tb.a
        transient Collection<Map.Entry<K, V>> f82970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z5.b
        @tb.a
        transient p8<K> f82971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @z5.b
        @tb.a
        transient Set<K> f82972d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @z5.b
        @tb.a
        transient Collection<V> f82973e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @z5.b
        @tb.a
        transient Map<K, Collection<V>> f82974f;

        l(final j8<K, V> delegate) {
            delegate.getClass();
            this.f82969a = delegate;
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8
        public boolean G3(@a9 K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.h5, com.google.common.collect.l5
        public j8<K, V> P4() {
            return this.f82969a;
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8
        public boolean S0(j8<? extends K, ? extends V> multimap) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public Collection<V> b(@tb.a Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public Collection<V> c(@a9 K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public Map<K, Collection<V>> e() {
            Map<K, Collection<V>> map = this.f82974f;
            if (map != null) {
                return map;
            }
            Map<K, Collection<V>> mapUnmodifiableMap = Collections.unmodifiableMap(new a8.i0(this.f82969a.e(), new a8.m(new o8())));
            this.f82974f = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection = this.f82970b;
            if (collection != null) {
                return collection;
            }
            Collection<Map.Entry<K, V>> collectionI = m8.I(this.f82969a.entries());
            this.f82970b = collectionI;
            return collectionI;
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        /* JADX INFO: renamed from: get */
        public Collection<V> v(@a9 K key) {
            return m8.Q(this.f82969a.v(key));
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8
        public Set<K> keySet() {
            Set<K> set = this.f82972d;
            if (set != null) {
                return set;
            }
            Set<K> setUnmodifiableSet = Collections.unmodifiableSet(this.f82969a.keySet());
            this.f82972d = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8
        public boolean put(@a9 K key, @a9 V value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8
        public boolean remove(@tb.a Object key, @tb.a Object value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8
        public Collection<V> values() {
            Collection<V> collection = this.f82973e;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f82969a.values());
            this.f82973e = collectionUnmodifiableCollection;
            return collectionUnmodifiableCollection;
        }

        @Override // com.google.common.collect.h5, com.google.common.collect.j8
        public p8<K> z() {
            p8<K> p8Var = this.f82971c;
            if (p8Var != null) {
                return p8Var;
            }
            p8<K> p8VarB = q8.B(this.f82969a.z());
            this.f82971c = p8VarB;
            return p8VarB;
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    private static class m<K, V> extends l<K, V> implements x9<K, V> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f82975h = 0;

        m(x9<K, V> delegate) {
            super(delegate);
        }

        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5
        /* JADX INFO: renamed from: R4, reason: merged with bridge method [inline-methods] */
        public x9<K, V> P4() {
            return (x9) this.f82969a;
        }

        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public Set<V> b(@tb.a Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public Set<V> c(@a9 K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8
        public Set<Map.Entry<K, V>> entries() {
            return a8.M0(P4().entries());
        }

        @Override // com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        /* JADX INFO: renamed from: get */
        public Set<V> v(@a9 K key) {
            return Collections.unmodifiableSet(P4().v((Object) key));
        }
    }

    /* JADX INFO: compiled from: Multimaps.java */
    private static class n<K, V> extends m<K, V> implements ia<K, V> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f82976i = 0;

        n(ia<K, V> delegate) {
            super((j8) delegate);
        }

        @Override // com.google.common.collect.m8.m
        /* JADX INFO: renamed from: S4, reason: merged with bridge method [inline-methods] */
        public ia<K, V> P4() {
            return (ia) ((x9) this.f82969a);
        }

        @Override // com.google.common.collect.ia
        @tb.a
        public Comparator<? super V> W0() {
            return P4().W0();
        }

        @Override // com.google.common.collect.m8.m, com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public /* bridge */ /* synthetic */ Collection b(@tb.a Object key) {
            b(key);
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.m8.m, com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public /* bridge */ /* synthetic */ Collection c(@a9 Object key, Iterable values) {
            c(key, values);
            throw null;
        }

        @Override // com.google.common.collect.m8.m, com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public /* bridge */ /* synthetic */ Set b(@tb.a Object key) {
            b(key);
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.m8.m, com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public /* bridge */ /* synthetic */ Set c(@a9 Object key, Iterable values) {
            c(key, values);
            throw null;
        }

        @Override // com.google.common.collect.m8.m, com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public SortedSet<V> b(@tb.a Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.m8.m, com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        public SortedSet<V> c(@a9 K key, Iterable<? extends V> values) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.m8.m, com.google.common.collect.m8.l, com.google.common.collect.h5, com.google.common.collect.j8, com.google.common.collect.v7
        /* JADX INFO: renamed from: get */
        public SortedSet<V> v(@a9 K key) {
            return Collections.unmodifiableSortedSet(P4().v((Object) key));
        }
    }

    private m8() {
    }

    @com.google.common.annotations.d
    public static <K, V> j8<K, V> A(j8<K, V> multimap) {
        return ma.m(multimap, null);
    }

    @com.google.common.annotations.d
    public static <K, V> x9<K, V> B(x9<K, V> multimap) {
        return ma.v(multimap, null);
    }

    @com.google.common.annotations.d
    public static <K, V> ia<K, V> C(ia<K, V> multimap) {
        return ma.y(multimap, null);
    }

    @c6
    public static <T, K, V, M extends j8<K, V>> Collector<T, ?, M> D(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends V> valueFunction, Supplier<M> multimapSupplier) {
        return y2.X(keyFunction, valueFunction, multimapSupplier);
    }

    public static <K, V1, V2> v7<K, V2> E(v7<K, V1> fromMap, a8.t<? super K, ? super V1, V2> transformer) {
        return new i((j8) fromMap, (a8.t) transformer);
    }

    public static <K, V1, V2> j8<K, V2> F(j8<K, V1> fromMap, a8.t<? super K, ? super V1, V2> transformer) {
        return new j(fromMap, transformer);
    }

    public static <K, V1, V2> v7<K, V2> G(v7<K, V1> fromMultimap, final com.google.common.base.t<? super V1, V2> function) {
        function.getClass();
        return new i((j8) fromMultimap, (a8.t) new a8.m(function));
    }

    public static <K, V1, V2> j8<K, V2> H(j8<K, V1> fromMultimap, final com.google.common.base.t<? super V1, V2> function) {
        function.getClass();
        return new j(fromMultimap, new a8.m(function));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> Collection<Map.Entry<K, V>> I(Collection<Map.Entry<K, V>> entries) {
        return entries instanceof Set ? a8.M0((Set) entries) : new a8.m0(Collections.unmodifiableCollection(entries));
    }

    @Deprecated
    public static <K, V> v7<K, V> J(l6<K, V> delegate) {
        delegate.getClass();
        return delegate;
    }

    public static <K, V> v7<K, V> K(v7<K, V> delegate) {
        return ((delegate instanceof k) || (delegate instanceof l6)) ? delegate : new k((j8) delegate);
    }

    @Deprecated
    public static <K, V> j8<K, V> L(q6<K, V> delegate) {
        delegate.getClass();
        return delegate;
    }

    public static <K, V> j8<K, V> M(j8<K, V> delegate) {
        return ((delegate instanceof l) || (delegate instanceof q6)) ? delegate : new l(delegate);
    }

    @Deprecated
    public static <K, V> x9<K, V> N(z6<K, V> delegate) {
        delegate.getClass();
        return delegate;
    }

    public static <K, V> x9<K, V> O(x9<K, V> delegate) {
        return ((delegate instanceof m) || (delegate instanceof z6)) ? delegate : new m((j8) delegate);
    }

    public static <K, V> ia<K, V> P(ia<K, V> delegate) {
        return delegate instanceof n ? delegate : new n((j8) delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <V> Collection<V> Q(Collection<V> collection) {
        return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : collection instanceof Set ? Collections.unmodifiableSet((Set) collection) : collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
    }

    public static <K, V> Map<K, List<V>> c(v7<K, V> v7Var) {
        return v7Var.e();
    }

    public static <K, V> Map<K, Collection<V>> d(j8<K, V> multimap) {
        return multimap.e();
    }

    public static <K, V> Map<K, Set<V>> e(x9<K, V> x9Var) {
        return x9Var.e();
    }

    public static <K, V> Map<K, SortedSet<V>> f(ia<K, V> iaVar) {
        return iaVar.e();
    }

    static boolean g(j8<?, ?> multimap, @tb.a Object object) {
        if (object == multimap) {
            return true;
        }
        if (object instanceof j8) {
            return multimap.e().equals(((j8) object).e());
        }
        return false;
    }

    public static <K, V> j8<K, V> h(j8<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        entryPredicate.getClass();
        if (unfiltered instanceof x9) {
            return i((x9) unfiltered, entryPredicate);
        }
        if (unfiltered instanceof o4) {
            return j((o4) unfiltered, entryPredicate);
        }
        unfiltered.getClass();
        return new i4(unfiltered, entryPredicate);
    }

    public static <K, V> x9<K, V> i(x9<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        entryPredicate.getClass();
        if (unfiltered instanceof q4) {
            return k((q4) unfiltered, entryPredicate);
        }
        unfiltered.getClass();
        return new k4((j8) unfiltered, (com.google.common.base.k0) entryPredicate);
    }

    private static <K, V> j8<K, V> j(o4<K, V> multimap, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        return new i4(multimap.i(), com.google.common.base.l0.d(multimap.R1(), entryPredicate));
    }

    private static <K, V> x9<K, V> k(q4<K, V> multimap, com.google.common.base.k0<? super Map.Entry<K, V>> entryPredicate) {
        return new k4((j8) multimap.i(), com.google.common.base.l0.d(multimap.R1(), entryPredicate));
    }

    public static <K, V> v7<K, V> l(v7<K, V> unfiltered, final com.google.common.base.k0<? super K> keyPredicate) {
        if (!(unfiltered instanceof l4)) {
            return new l4((j8) unfiltered, (com.google.common.base.k0) keyPredicate);
        }
        return new l4(r2.f82909f, com.google.common.base.l0.d(((l4) unfiltered).f82910g, keyPredicate));
    }

    public static <K, V> j8<K, V> m(j8<K, V> unfiltered, final com.google.common.base.k0<? super K> keyPredicate) {
        if (unfiltered instanceof x9) {
            return n((x9) unfiltered, keyPredicate);
        }
        if (unfiltered instanceof v7) {
            return l((v7) unfiltered, keyPredicate);
        }
        if (!(unfiltered instanceof m4)) {
            return unfiltered instanceof o4 ? j((o4) unfiltered, com.google.common.base.l0.h(keyPredicate, a8.r.KEY)) : new m4(unfiltered, keyPredicate);
        }
        m4 m4Var = (m4) unfiltered;
        return new m4(m4Var.f82909f, com.google.common.base.l0.d(m4Var.f82910g, keyPredicate));
    }

    public static <K, V> x9<K, V> n(x9<K, V> unfiltered, final com.google.common.base.k0<? super K> keyPredicate) {
        if (!(unfiltered instanceof n4)) {
            return unfiltered instanceof q4 ? k((q4) unfiltered, com.google.common.base.l0.h(keyPredicate, a8.r.KEY)) : new n4((j8) unfiltered, (com.google.common.base.k0) keyPredicate);
        }
        return new n4(r2.f82909f, com.google.common.base.l0.d(((n4) unfiltered).f82910g, keyPredicate));
    }

    public static <K, V> j8<K, V> o(j8<K, V> unfiltered, final com.google.common.base.k0<? super V> valuePredicate) {
        return h(unfiltered, com.google.common.base.l0.h(valuePredicate, a8.r.VALUE));
    }

    public static <K, V> x9<K, V> p(x9<K, V> unfiltered, final com.google.common.base.k0<? super V> valuePredicate) {
        return i(unfiltered, com.google.common.base.l0.h(valuePredicate, a8.r.VALUE));
    }

    @c6
    public static <T, K, V, M extends j8<K, V>> Collector<T, ?, M> q(Function<? super T, ? extends K> keyFunction, Function<? super T, ? extends Stream<? extends V>> valueFunction, Supplier<M> multimapSupplier) {
        return y2.F(keyFunction, valueFunction, multimapSupplier);
    }

    public static <K, V> x9<K, V> r(Map<K, V> map) {
        return new h(map);
    }

    public static <K, V> l6<K, V> s(Iterable<V> values, com.google.common.base.t<? super V, K> keyFunction) {
        return t(values.iterator(), keyFunction);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V> l6<K, V> t(Iterator<V> values, com.google.common.base.t<? super V, K> keyFunction) {
        keyFunction.getClass();
        l6.a aVar = new l6.a();
        while (values.hasNext()) {
            V next = values.next();
            com.google.common.base.j0.F(next, values);
            aVar.t(keyFunction.apply(next), next);
        }
        return aVar.o();
    }

    @y5.a
    public static <K, V, M extends j8<K, V>> M u(j8<? extends V, ? extends K> source, M dest) {
        dest.getClass();
        for (Map.Entry<? extends V, ? extends K> entry : source.entries()) {
            dest.put(entry.getValue(), entry.getKey());
        }
        return dest;
    }

    public static <K, V> v7<K, V> v(Map<K, Collection<V>> map, final com.google.common.base.s0<? extends List<V>> factory) {
        return new b(map, factory);
    }

    public static <K, V> j8<K, V> w(Map<K, Collection<V>> map, final com.google.common.base.s0<? extends Collection<V>> factory) {
        return new c(map, factory);
    }

    public static <K, V> x9<K, V> x(Map<K, Collection<V>> map, final com.google.common.base.s0<? extends Set<V>> factory) {
        return new d(map, factory);
    }

    public static <K, V> ia<K, V> y(Map<K, Collection<V>> map, final com.google.common.base.s0<? extends SortedSet<V>> factory) {
        return new e(map, factory);
    }

    @com.google.common.annotations.d
    public static <K, V> v7<K, V> z(v7<K, V> multimap) {
        return ma.k(multimap, null);
    }
}