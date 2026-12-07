package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ImmutableMapValues.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
final class p6<K, V> extends g6<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m6<K, V> f83149d;

    /* JADX INFO: compiled from: ImmutableMapValues.java */
    class a extends mb<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final mb<Map.Entry<K, V>> f83150a;

        a() {
            this.f83150a = p6.this.f83149d.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f83150a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return this.f83150a.next().getValue();
        }
    }

    /* JADX INFO: compiled from: ImmutableMapValues.java */
    class b extends k6<V> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ k6 f83152f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p6 f83153g;

        b(final p6 this$0, final k6 val$entryList) {
            this.f83152f = val$entryList;
            this.f83153g = this$0;
        }

        @Override // java.util.List
        public V get(int i10) {
            return (V) ((Map.Entry) this.f83152f.get(i10)).getValue();
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83152f.size();
        }
    }

    /* JADX INFO: compiled from: ImmutableMapValues.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static class c<V> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f83154b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m6<?, V> f83155a;

        c(m6<?, V> map) {
            this.f83155a = map;
        }

        Object a() {
            return this.f83155a.values();
        }
    }

    p6(m6<K, V> map) {
        this.f83149d = map;
    }

    @Override // com.google.common.collect.g6
    public k6<V> b() {
        return new b(this, this.f83149d.entrySet().b());
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object object) {
        return object != null && o7.p(new a(), object);
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    public Iterator iterator() {
        return new a();
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return true;
    }

    @Override // com.google.common.collect.g6
    /* JADX INFO: renamed from: l */
    public mb<V> iterator() {
        return new a();
    }

    @Override // com.google.common.collect.g6
    @com.google.common.annotations.c
    Object n() {
        return new c(this.f83149d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f83149d.size();
    }
}