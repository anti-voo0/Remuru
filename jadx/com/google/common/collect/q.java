package com.google.common.collect;

import com.google.common.collect.na;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: AbstractTable.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
abstract class q<R, C, V> implements na<R, C, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Set<na.a<R, C, V>> f83165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient Collection<V> f83166b;

    /* JADX INFO: compiled from: AbstractTable.java */
    class a extends db<na.a<R, C, V>, V> {
        a(Iterator backingIterator) {
            super(backingIterator);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.db
        @a9
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V a(na.a<R, C, V> cell) {
            return cell.getValue();
        }
    }

    /* JADX INFO: compiled from: AbstractTable.java */
    class b extends AbstractSet<na.a<R, C, V>> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            q.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object o10) {
            if (!(o10 instanceof na.a)) {
                return false;
            }
            na.a aVar = (na.a) o10;
            Map map = (Map) a8.p0(q.this.o(), aVar.b());
            return map != null && b3.j(map.entrySet(), new h6(aVar.a(), aVar.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<na.a<R, C, V>> iterator() {
            return q.this.a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tb.a Object o10) {
            if (!(o10 instanceof na.a)) {
                return false;
            }
            na.a aVar = (na.a) o10;
            Map map = (Map) a8.p0(q.this.o(), aVar.b());
            return map != null && b3.k(map.entrySet(), new h6(aVar.a(), aVar.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return q.this.size();
        }
    }

    /* JADX INFO: compiled from: AbstractTable.java */
    class c extends AbstractCollection<V> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            q.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tb.a Object o10) {
            return q.this.containsValue(o10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return q.this.d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return q.this.size();
        }
    }

    q() {
    }

    @Override // com.google.common.collect.na
    public void A3(na<? extends R, ? extends C, ? extends V> table) {
        for (na.a<? extends R, ? extends C, ? extends V> aVar : table.U3()) {
            y1(aVar.b(), aVar.a(), aVar.getValue());
        }
    }

    @Override // com.google.common.collect.na
    public Set<na.a<R, C, V>> U3() {
        Set<na.a<R, C, V>> set = this.f83165a;
        if (set != null) {
            return set;
        }
        Set<na.a<R, C, V>> setB = b();
        this.f83165a = setB;
        return setB;
    }

    abstract Iterator<na.a<R, C, V>> a();

    Set<na.a<R, C, V>> b() {
        return new b();
    }

    Collection<V> c() {
        return new c();
    }

    @Override // com.google.common.collect.na
    public void clear() {
        o7.g(U3().iterator());
    }

    @Override // com.google.common.collect.na
    public boolean contains(@tb.a Object rowKey, @tb.a Object columnKey) {
        Map map = (Map) a8.p0(o(), rowKey);
        return map != null && a8.o0(map, columnKey);
    }

    @Override // com.google.common.collect.na
    public boolean containsValue(@tb.a Object value) {
        Iterator<Map<C, V>> it = o().values().iterator();
        while (it.hasNext()) {
            if (it.next().containsValue(value)) {
                return true;
            }
        }
        return false;
    }

    Iterator<V> d() {
        return new a(U3().iterator());
    }

    @Override // com.google.common.collect.na
    public boolean equals(@tb.a Object obj) {
        return ab.c(this, obj);
    }

    @Override // com.google.common.collect.na
    @tb.a
    public V get(@tb.a Object obj, @tb.a Object obj2) {
        Map map = (Map) a8.p0(o(), obj);
        if (map == null) {
            return null;
        }
        return (V) a8.p0(map, obj2);
    }

    @Override // com.google.common.collect.na
    public int hashCode() {
        return U3().hashCode();
    }

    @Override // com.google.common.collect.na
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.na
    @tb.a
    @y5.a
    public V remove(@tb.a Object obj, @tb.a Object obj2) {
        Map map = (Map) a8.p0(o(), obj);
        if (map == null) {
            return null;
        }
        return (V) a8.q0(map, obj2);
    }

    @Override // com.google.common.collect.na
    public Set<R> t() {
        return o().keySet();
    }

    public String toString() {
        return o().toString();
    }

    @Override // com.google.common.collect.na
    public Set<C> u4() {
        return m1().keySet();
    }

    @Override // com.google.common.collect.na
    public boolean v0(@tb.a Object columnKey) {
        return a8.o0(m1(), columnKey);
    }

    @Override // com.google.common.collect.na
    public Collection<V> values() {
        Collection<V> collection = this.f83166b;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionC = c();
        this.f83166b = collectionC;
        return collectionC;
    }

    @Override // com.google.common.collect.na
    public boolean w4(@tb.a Object rowKey) {
        return a8.o0(o(), rowKey);
    }

    @Override // com.google.common.collect.na
    @tb.a
    @y5.a
    public V y1(@a9 R rowKey, @a9 C columnKey, @a9 V value) {
        return I4(rowKey).put(columnKey, value);
    }
}