package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.m8;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AbstractMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class h<K, V> implements j8<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Collection<Map.Entry<K, V>> f82624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<K> f82625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient p8<K> f82626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Collection<V> f82627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Map<K, Collection<V>> f82628e;

    /* JADX INFO: compiled from: AbstractMultimap.java */
    class a extends m8.f<K, V> {
        a() {
        }

        @Override // com.google.common.collect.m8.f
        j8<K, V> b() {
            return h.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return h.this.j();
        }
    }

    /* JADX INFO: compiled from: AbstractMultimap.java */
    class b extends h<K, V>.a implements Set<Map.Entry<K, V>> {
        b() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tb.a Object obj) {
            return y9.g(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return y9.k(this);
        }
    }

    /* JADX INFO: compiled from: AbstractMultimap.java */
    class c extends AbstractCollection<V> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            h.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tb.a Object o10) {
            return h.this.containsValue(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return h.this.k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return h.this.size();
        }
    }

    h() {
    }

    @Override // com.google.common.collect.j8
    public boolean F4(@tb.a Object key, @tb.a Object value) {
        Collection<V> collection = e().get(key);
        return collection != null && collection.contains(value);
    }

    @Override // com.google.common.collect.j8
    @y5.a
    public boolean G3(@a9 K key, Iterable<? extends V> values) {
        values.getClass();
        if (values instanceof Collection) {
            Collection<? extends V> collection = (Collection) values;
            return !collection.isEmpty() && v(key).addAll(collection);
        }
        Iterator<? extends V> it = values.iterator();
        return it.hasNext() && o7.a(v(key), it);
    }

    @Override // com.google.common.collect.j8
    @y5.a
    public boolean S0(j8<? extends K, ? extends V> multimap) {
        boolean zPut = false;
        for (Map.Entry<? extends K, ? extends V> entry : multimap.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }

    abstract Map<K, Collection<V>> a();

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public Collection<V> c(@a9 K key, Iterable<? extends V> values) {
        values.getClass();
        Collection<V> collectionB = b(key);
        G3(key, values);
        return collectionB;
    }

    @Override // com.google.common.collect.j8
    public boolean containsValue(@tb.a Object value) {
        Iterator<Collection<V>> it = e().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(value)) {
                return true;
            }
        }
        return false;
    }

    abstract Collection<Map.Entry<K, V>> d();

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    public Map<K, Collection<V>> e() {
        Map<K, Collection<V>> map = this.f82628e;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapA = a();
        this.f82628e = mapA;
        return mapA;
    }

    @Override // com.google.common.collect.j8
    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection = this.f82624a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionD = d();
        this.f82624a = collectionD;
        return collectionD;
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    public boolean equals(@tb.a Object object) {
        return m8.g(this, object);
    }

    abstract Set<K> f();

    abstract p8<K> g();

    abstract Collection<V> h();

    @Override // com.google.common.collect.j8
    public int hashCode() {
        return e().hashCode();
    }

    @Override // com.google.common.collect.j8
    public boolean isEmpty() {
        return size() == 0;
    }

    abstract Iterator<Map.Entry<K, V>> j();

    Iterator<V> k() {
        return new a8.f(entries().iterator());
    }

    @Override // com.google.common.collect.j8
    public Set<K> keySet() {
        Set<K> set = this.f82625b;
        if (set != null) {
            return set;
        }
        Set<K> setF = f();
        this.f82625b = setF;
        return setF;
    }

    @Override // com.google.common.collect.j8
    @y5.a
    public boolean put(@a9 K key, @a9 V value) {
        return v(key).add(value);
    }

    @Override // com.google.common.collect.j8
    @y5.a
    public boolean remove(@tb.a Object key, @tb.a Object value) {
        Collection<V> collection = e().get(key);
        return collection != null && collection.remove(value);
    }

    public String toString() {
        return e().toString();
    }

    @Override // com.google.common.collect.j8
    public Collection<V> values() {
        Collection<V> collection = this.f82627d;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionH = h();
        this.f82627d = collectionH;
        return collectionH;
    }

    @Override // com.google.common.collect.j8
    public p8<K> z() {
        p8<K> p8Var = this.f82626c;
        if (p8Var != null) {
            return p8Var;
        }
        p8<K> p8VarG = g();
        this.f82626c = p8VarG;
        return p8VarG;
    }
}