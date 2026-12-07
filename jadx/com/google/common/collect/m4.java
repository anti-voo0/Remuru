package com.google.common.collect;

import com.google.common.collect.a8;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: FilteredKeyMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
class m4<K, V> extends h<K, V> implements o4<K, V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final j8<K, V> f82909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final com.google.common.base.k0<? super K> f82910g;

    /* JADX INFO: compiled from: FilteredKeyMultimap.java */
    static class a<K, V> extends c5<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        final K f82911a;

        a(@a9 K key) {
            this.f82911a = key;
        }

        @Override // com.google.common.collect.c5, com.google.common.collect.u4, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected /* bridge */ /* synthetic */ Object P4() {
            b5();
            return Collections.EMPTY_LIST;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.c5, com.google.common.collect.u4
        public /* bridge */ /* synthetic */ Collection P4() {
            b5();
            return Collections.EMPTY_LIST;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean add(@a9 V v10) {
            add(0, v10);
            throw null;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean addAll(Collection<? extends V> collection) {
            addAll(0, collection);
            throw null;
        }

        @Override // com.google.common.collect.c5
        protected List<V> b5() {
            return Collections.EMPTY_LIST;
        }

        @Override // com.google.common.collect.c5, java.util.List
        public void add(int index, @a9 V element) {
            com.google.common.base.j0.d0(index, 0);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f82911a);
        }

        @Override // com.google.common.collect.c5, java.util.List
        @y5.a
        public boolean addAll(int index, Collection<? extends V> elements) {
            elements.getClass();
            com.google.common.base.j0.d0(index, 0);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f82911a);
        }
    }

    /* JADX INFO: compiled from: FilteredKeyMultimap.java */
    static class b<K, V> extends n5<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        final K f82912a;

        b(@a9 K key) {
            this.f82912a = key;
        }

        @Override // com.google.common.collect.n5, com.google.common.collect.u4, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected /* bridge */ /* synthetic */ Object P4() {
            b5();
            return Collections.EMPTY_SET;
        }

        @Override // com.google.common.collect.n5, com.google.common.collect.u4
        protected /* bridge */ /* synthetic */ Collection P4() {
            b5();
            return Collections.EMPTY_SET;
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean add(@a9 V element) {
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f82912a);
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean addAll(Collection<? extends V> collection) {
            collection.getClass();
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f82912a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.n5
        public Set<V> b5() {
            return Collections.EMPTY_SET;
        }
    }

    /* JADX INFO: compiled from: FilteredKeyMultimap.java */
    class c extends u4<Map.Entry<K, V>> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.u4, com.google.common.collect.l5
        public Collection<Map.Entry<K, V>> P4() {
            return b3.d(m4.this.f82909f.entries(), m4.this.R1());
        }

        @Override // com.google.common.collect.u4, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            if (!(o10 instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o10;
            if (m4.this.f82909f.containsKey(entry.getKey()) && m4.this.f82910g.apply(entry.getKey())) {
                return m4.this.f82909f.remove(entry.getKey(), entry.getValue());
            }
            return false;
        }
    }

    m4(j8<K, V> unfiltered, com.google.common.base.k0<? super K> keyPredicate) {
        unfiltered.getClass();
        this.f82909f = unfiltered;
        keyPredicate.getClass();
        this.f82910g = keyPredicate;
    }

    @Override // com.google.common.collect.o4
    public com.google.common.base.k0<? super Map.Entry<K, V>> R1() {
        return com.google.common.base.l0.h(this.f82910g, a8.r.KEY);
    }

    @Override // com.google.common.collect.h
    Map<K, Collection<V>> a() {
        return a8.G(this.f82909f.e(), this.f82910g);
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    public Collection<V> b(@tb.a Object key) {
        return containsKey(key) ? this.f82909f.b(key) : l();
    }

    @Override // com.google.common.collect.j8
    public void clear() {
        keySet().clear();
    }

    @Override // com.google.common.collect.j8
    public boolean containsKey(@tb.a Object key) {
        if (this.f82909f.containsKey(key)) {
            return this.f82910g.apply(key);
        }
        return false;
    }

    @Override // com.google.common.collect.h
    Collection<Map.Entry<K, V>> d() {
        return new c();
    }

    @Override // com.google.common.collect.h
    Set<K> f() {
        return y9.i(this.f82909f.keySet(), this.f82910g);
    }

    @Override // com.google.common.collect.h
    p8<K> g() {
        return q8.j(this.f82909f.z(), this.f82910g);
    }

    @Override // com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public Collection<V> v(@a9 K key) {
        return this.f82910g.apply(key) ? this.f82909f.v(key) : this.f82909f instanceof x9 ? new b(key) : new a(key);
    }

    @Override // com.google.common.collect.h
    Collection<V> h() {
        return new p4(this);
    }

    public j8<K, V> i() {
        return this.f82909f;
    }

    @Override // com.google.common.collect.h
    Iterator<Map.Entry<K, V>> j() {
        throw new AssertionError("should never be called");
    }

    Collection<V> l() {
        return this.f82909f instanceof x9 ? Collections.EMPTY_SET : Collections.EMPTY_LIST;
    }

    @Override // com.google.common.collect.j8
    public int size() {
        Iterator<V> it = e().values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((Collection) it.next()).size();
        }
        return size;
    }
}