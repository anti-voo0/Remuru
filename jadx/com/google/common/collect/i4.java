package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.i4;
import com.google.common.collect.m8;
import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: FilteredEntryMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
class i4<K, V> extends h<K, V> implements o4<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final j8<K, V> f82662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final com.google.common.base.k0<? super Map.Entry<K, V>> f82663g;

    /* JADX INFO: compiled from: FilteredEntryMultimap.java */
    class a extends a8.r0<K, Collection<V>> {

        /* JADX INFO: renamed from: com.google.common.collect.i4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilteredEntryMultimap.java */
        class C0866a extends a8.s<K, Collection<V>> {

            /* JADX INFO: renamed from: com.google.common.collect.i4$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FilteredEntryMultimap.java */
            class C0867a extends com.google.common.collect.c<Map.Entry<K, Collection<V>>> {

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final Iterator<Map.Entry<K, Collection<V>>> f82666c;

                C0867a() {
                    this.f82666c = i4.this.f82662f.e().entrySet().iterator();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.c
                @tb.a
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, Collection<V>> a() {
                    while (this.f82666c.hasNext()) {
                        Map.Entry<K, Collection<V>> next = this.f82666c.next();
                        K key = next.getKey();
                        Collection collectionM = i4.m(next.getValue(), new c(key));
                        if (!collectionM.isEmpty()) {
                            return new h6(key, collectionM);
                        }
                    }
                    b();
                    return null;
                }
            }

            C0866a() {
            }

            @Override // com.google.common.collect.a8.s
            Map<K, Collection<V>> i() {
                return a.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return new C0867a();
            }

            @Override // com.google.common.collect.a8.s, com.google.common.collect.y9.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> c10) {
                return i4.this.n(com.google.common.base.l0.n(c10));
            }

            @Override // com.google.common.collect.a8.s, com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c10) {
                return i4.this.n(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)));
            }

            @Override // com.google.common.collect.a8.s, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return o7.Y(iterator());
            }
        }

        /* JADX INFO: compiled from: FilteredEntryMultimap.java */
        class b extends a8.b0<K, Collection<V>> {
            b() {
                super(a.this);
            }

            @Override // com.google.common.collect.a8.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tb.a Object o10) {
                return a.this.remove(o10) != null;
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> c10) {
                return i4.this.n(com.google.common.base.l0.h(com.google.common.base.l0.n(c10), a8.r.KEY));
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c10) {
                return i4.this.n(com.google.common.base.l0.h(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)), a8.r.KEY));
            }
        }

        /* JADX INFO: compiled from: FilteredEntryMultimap.java */
        class c extends a8.q0<K, Collection<V>> {
            c() {
                super(a.this);
            }

            @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
            public boolean remove(@tb.a Object o10) {
                if (!(o10 instanceof Collection)) {
                    return false;
                }
                Collection collection = (Collection) o10;
                Iterator<Map.Entry<K, Collection<V>>> it = i4.this.f82662f.e().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<K, Collection<V>> next = it.next();
                    Collection collectionM = i4.m(next.getValue(), new c(next.getKey()));
                    if (!collectionM.isEmpty() && collection.equals(collectionM)) {
                        if (collectionM.size() == next.getValue().size()) {
                            it.remove();
                            return true;
                        }
                        collectionM.clear();
                        return true;
                    }
                }
                return false;
            }

            @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> c10) {
                return i4.this.n(com.google.common.base.l0.h(com.google.common.base.l0.n(c10), a8.r.VALUE));
            }

            @Override // com.google.common.collect.a8.q0, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> c10) {
                return i4.this.n(com.google.common.base.l0.h(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)), a8.r.VALUE));
            }
        }

        a() {
        }

        @Override // com.google.common.collect.a8.r0
        Set<Map.Entry<K, Collection<V>>> a() {
            return new C0866a();
        }

        @Override // com.google.common.collect.a8.r0
        /* JADX INFO: renamed from: b */
        Set<K> h() {
            return new b();
        }

        @Override // com.google.common.collect.a8.r0
        Collection<Collection<V>> c() {
            return new c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            i4.this.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tb.a Object key) {
            return get(key) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(@tb.a Object key) {
            Collection<V> collection = i4.this.f82662f.e().get(key);
            if (collection != null) {
                Collection<V> collectionM = i4.m(collection, new c(key));
                if (!collectionM.isEmpty()) {
                    return collectionM;
                }
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tb.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(@tb.a Object key) {
            Collection<V> collection = i4.this.f82662f.e().get(key);
            if (collection == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<V> it = collection.iterator();
            while (it.hasNext()) {
                V next = it.next();
                if (i4.this.o(key, next)) {
                    it.remove();
                    arrayList.add(next);
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return i4.this.f82662f instanceof x9 ? Collections.unmodifiableSet(y9.B(arrayList)) : Collections.unmodifiableList(arrayList);
        }
    }

    /* JADX INFO: compiled from: FilteredEntryMultimap.java */
    class b extends m8.g<K, V> {

        /* JADX INFO: compiled from: FilteredEntryMultimap.java */
        class a extends q8.i<K> {
            a() {
            }

            public static boolean j(com.google.common.base.k0 k0Var, Map.Entry entry) {
                return k0Var.apply(new q8.k(entry.getKey(), ((Collection) entry.getValue()).size()));
            }

            private boolean l(final com.google.common.base.k0<? super p8.a<K>> predicate) {
                return i4.this.n(new com.google.common.base.k0() { // from class: com.google.common.collect.j4
                    @Override // com.google.common.base.k0
                    public final boolean apply(Object obj) {
                        return i4.b.a.j(predicate, (Map.Entry) obj);
                    }
                });
            }

            @Override // com.google.common.collect.q8.i
            p8<K> i() {
                return b.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<p8.a<K>> iterator() {
                return b.this.i();
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> c10) {
                return l(com.google.common.base.l0.n(c10));
            }

            @Override // com.google.common.collect.y9.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c10) {
                return l(com.google.common.base.l0.q(com.google.common.base.l0.n(c10)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return i4.this.keySet().size();
            }
        }

        b() {
            super(i4.this);
        }

        @Override // com.google.common.collect.m8.g, com.google.common.collect.i, com.google.common.collect.p8
        public int P3(@tb.a Object key, int occurrences) {
            a3.b(occurrences, "occurrences");
            if (occurrences == 0) {
                return o4(key);
            }
            Collection<V> collection = i4.this.f82662f.e().get(key);
            int i10 = 0;
            if (collection == null) {
                return 0;
            }
            Iterator<V> it = collection.iterator();
            while (it.hasNext()) {
                if (i4.this.o(key, it.next()) && (i10 = i10 + 1) <= occurrences) {
                    it.remove();
                }
            }
            return i10;
        }

        @Override // com.google.common.collect.i, com.google.common.collect.p8
        public Set<p8.a<K>> entrySet() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: FilteredEntryMultimap.java */
    final class c implements com.google.common.base.k0<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        private final K f82672a;

        c(@a9 K key) {
            this.f82672a = key;
        }

        @Override // com.google.common.base.k0
        public boolean apply(@a9 V value) {
            return i4.this.o(this.f82672a, value);
        }
    }

    i4(j8<K, V> unfiltered, com.google.common.base.k0<? super Map.Entry<K, V>> predicate) {
        unfiltered.getClass();
        this.f82662f = unfiltered;
        predicate.getClass();
        this.f82663g = predicate;
    }

    static <E> Collection<E> m(Collection<E> collection, com.google.common.base.k0<? super E> predicate) {
        return collection instanceof Set ? y9.i((Set) collection, predicate) : b3.d(collection, predicate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(@a9 K key, @a9 V value) {
        return this.f82663g.apply(new h6(key, value));
    }

    @Override // com.google.common.collect.o4
    public com.google.common.base.k0<? super Map.Entry<K, V>> R1() {
        return this.f82663g;
    }

    @Override // com.google.common.collect.h
    Map<K, Collection<V>> a() {
        return new a();
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    public Collection<V> b(@tb.a Object key) {
        return (Collection) com.google.common.base.b0.a((Collection) e().remove(key), p());
    }

    @Override // com.google.common.collect.j8
    public void clear() {
        entries().clear();
    }

    @Override // com.google.common.collect.j8
    public boolean containsKey(@tb.a Object key) {
        return e().get(key) != null;
    }

    @Override // com.google.common.collect.h
    Collection<Map.Entry<K, V>> d() {
        return m(this.f82662f.entries(), this.f82663g);
    }

    @Override // com.google.common.collect.h
    Set<K> f() {
        return e().keySet();
    }

    @Override // com.google.common.collect.h
    p8<K> g() {
        return new b();
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public Collection<V> v(@a9 K key) {
        return m(this.f82662f.v(key), new c(key));
    }

    @Override // com.google.common.collect.h
    Collection<V> h() {
        return new p4(this);
    }

    @Override // com.google.common.collect.o4
    public j8<K, V> i() {
        return this.f82662f;
    }

    @Override // com.google.common.collect.h
    Iterator<Map.Entry<K, V>> j() {
        throw new AssertionError("should never be called");
    }

    boolean n(com.google.common.base.k0<? super Map.Entry<K, Collection<V>>> predicate) {
        Iterator<Map.Entry<K, Collection<V>>> it = this.f82662f.e().entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            Map.Entry<K, Collection<V>> next = it.next();
            K key = next.getKey();
            Collection collectionM = m(next.getValue(), new c(key));
            if (!collectionM.isEmpty() && predicate.apply(new h6(key, collectionM))) {
                if (collectionM.size() == next.getValue().size()) {
                    it.remove();
                } else {
                    collectionM.clear();
                }
                z10 = true;
            }
        }
        return z10;
    }

    Collection<V> p() {
        return this.f82662f instanceof x9 ? Collections.EMPTY_SET : Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.j8
    public int size() {
        return entries().size();
    }
}