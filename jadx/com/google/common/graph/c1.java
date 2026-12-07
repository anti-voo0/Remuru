package com.google.common.graph;

import com.google.common.collect.mb;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MapIteratorCache.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
class c1<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<K, V> f83850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.a
    private volatile transient Map.Entry<K, V> f83851b;

    /* JADX INFO: compiled from: MapIteratorCache.java */
    class a extends AbstractSet<K> {

        /* JADX INFO: renamed from: com.google.common.graph.c1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MapIteratorCache.java */
        class C0889a extends mb<K> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f83853a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f83854b;

            C0889a(final a this$1, final Iterator val$entryIterator) {
                this.f83853a = val$entryIterator;
                this.f83854b = this$1;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f83853a.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry entry = (Map.Entry) this.f83853a.next();
                c1.this.f83851b = entry;
                return (K) entry.getKey();
            }
        }

        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public mb<K> iterator() {
            return new C0889a(this, c1.this.f83850a.entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object key) {
            return c1.this.e(key);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return c1.this.f83850a.size();
        }
    }

    c1(Map<K, V> backingMap) {
        backingMap.getClass();
        this.f83850a = backingMap;
    }

    final void c() {
        d();
        this.f83850a.clear();
    }

    void d() {
        this.f83851b = null;
    }

    final boolean e(@tb.a Object key) {
        return g(key) != null || this.f83850a.containsKey(key);
    }

    @tb.a
    V f(Object key) {
        key.getClass();
        V vG = g(key);
        return vG == null ? this.f83850a.get(key) : vG;
    }

    @tb.a
    V g(@tb.a Object key) {
        Map.Entry<K, V> entry = this.f83851b;
        if (entry == null || entry.getKey() != key) {
            return null;
        }
        return entry.getValue();
    }

    @tb.a
    final V h(Object key) {
        key.getClass();
        return this.f83850a.get(key);
    }

    @tb.a
    @y5.a
    final V i(K key, V value) {
        key.getClass();
        value.getClass();
        d();
        return this.f83850a.put(key, value);
    }

    @tb.a
    @y5.a
    final V j(Object key) {
        key.getClass();
        d();
        return this.f83850a.remove(key);
    }

    final Set<K> k() {
        return new a();
    }
}