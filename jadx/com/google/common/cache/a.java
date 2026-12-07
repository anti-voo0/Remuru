package com.google.common.cache;

import com.google.common.collect.m6;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: AbstractCache.java */
/* JADX INFO: loaded from: classes4.dex */
@h
@com.google.common.annotations.b
public abstract class a<K, V> implements c<K, V> {

    /* JADX INFO: renamed from: com.google.common.cache.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractCache.java */
    public static final class C0854a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p f82043a = q.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p f82044b = q.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p f82045c = q.a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p f82046d = q.a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p f82047e = q.a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p f82048f = q.a();

        private static long h(long value) {
            if (value >= 0) {
                return value;
            }
            return Long.MAX_VALUE;
        }

        @Override // com.google.common.cache.a.b
        public void a(int count) {
            this.f82043a.add(count);
        }

        @Override // com.google.common.cache.a.b
        public void b() {
            this.f82048f.increment();
        }

        @Override // com.google.common.cache.a.b
        public void c(long loadTime) {
            this.f82045c.increment();
            this.f82047e.add(loadTime);
        }

        @Override // com.google.common.cache.a.b
        public void d(int count) {
            this.f82044b.add(count);
        }

        @Override // com.google.common.cache.a.b
        public void e(long loadTime) {
            this.f82046d.increment();
            this.f82047e.add(loadTime);
        }

        @Override // com.google.common.cache.a.b
        public g f() {
            return new g(h(this.f82043a.a()), h(this.f82044b.a()), h(this.f82045c.a()), h(this.f82046d.a()), h(this.f82047e.a()), h(this.f82048f.a()));
        }

        public void g(b other) {
            g gVarF = other.f();
            this.f82043a.add(gVarF.c());
            this.f82044b.add(gVarF.j());
            this.f82045c.add(gVarF.h());
            this.f82046d.add(gVarF.f());
            this.f82047e.add(gVarF.n());
            this.f82048f.add(gVarF.b());
        }
    }

    /* JADX INFO: compiled from: AbstractCache.java */
    public interface b {
        void a(int count);

        void b();

        void c(long loadTime);

        void d(int count);

        void e(long loadTime);

        g f();
    }

    protected a() {
    }

    @Override // com.google.common.cache.c
    public V E0(K key, Callable<? extends V> valueLoader) throws ExecutionException {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.c
    public g E2() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.c
    public void J1(Iterable<? extends Object> keys) {
        Iterator<? extends Object> it = keys.iterator();
        if (it.hasNext()) {
            L3(it.next());
            throw null;
        }
    }

    @Override // com.google.common.cache.c
    public void L3(Object key) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.c
    public ConcurrentMap<K, V> e() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.c
    public void put(K key, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.c
    public void putAll(Map<? extends K, ? extends V> m10) {
        Iterator<Map.Entry<? extends K, ? extends V>> it = m10.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<? extends K, ? extends V> next = it.next();
            put(next.getKey(), next.getValue());
            throw null;
        }
    }

    @Override // com.google.common.cache.c
    public void q0() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.c
    public long size() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.cache.c
    public m6<K, V> u2(Iterable<? extends Object> keys) {
        V vI1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : keys) {
            if (!linkedHashMap.containsKey(obj) && (vI1 = I1(obj)) != null) {
                linkedHashMap.put(obj, vI1);
            }
        }
        return m6.h(linkedHashMap);
    }

    @Override // com.google.common.cache.c
    public void w() {
    }
}