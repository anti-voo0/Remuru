package com.google.common.graph;

import java.util.Map;

/* JADX INFO: compiled from: MapRetrievalCache.java */
/* JADX INFO: loaded from: classes4.dex */
@g0
final class d1<K, V> extends c1<K, V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.a
    private volatile transient a<K, V> f83856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @tb.a
    private volatile transient a<K, V> f83857d;

    /* JADX INFO: compiled from: MapRetrievalCache.java */
    private static final class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final K f83858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final V f83859b;

        a(K key, V value) {
            this.f83858a = key;
            this.f83859b = value;
        }
    }

    d1(Map<K, V> backingMap) {
        super(backingMap);
    }

    private void l(a<K, V> entry) {
        this.f83857d = this.f83856c;
        this.f83856c = entry;
    }

    private void m(K key, V value) {
        l(new a<>(key, value));
    }

    @Override // com.google.common.graph.c1
    void d() {
        super.d();
        this.f83856c = null;
        this.f83857d = null;
    }

    @Override // com.google.common.graph.c1
    @tb.a
    V f(Object obj) {
        obj.getClass();
        V vG = g(obj);
        if (vG != null) {
            return vG;
        }
        V v10 = (V) h(obj);
        if (v10 != null) {
            m(obj, v10);
        }
        return v10;
    }

    @Override // com.google.common.graph.c1
    @tb.a
    V g(@tb.a Object obj) {
        V v10 = (V) super.g(obj);
        if (v10 != null) {
            return v10;
        }
        a<K, V> aVar = this.f83856c;
        if (aVar != null && aVar.f83858a == obj) {
            return aVar.f83859b;
        }
        a<K, V> aVar2 = this.f83857d;
        if (aVar2 == null || aVar2.f83858a != obj) {
            return null;
        }
        l(aVar2);
        return aVar2.f83859b;
    }
}