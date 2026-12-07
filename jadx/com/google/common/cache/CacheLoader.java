package com.google.common.cache;

import com.google.common.base.s0;
import com.google.common.util.concurrent.h1;
import com.google.common.util.concurrent.t1;
import com.google.common.util.concurrent.u1;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@h
@com.google.common.annotations.b(emulated = true)
public abstract class CacheLoader<K, V> {

    public static final class InvalidCacheLoadException extends RuntimeException {
        public InvalidCacheLoadException(String message) {
            super(message);
        }
    }

    public static final class UnsupportedLoadingOperationException extends UnsupportedOperationException {
        UnsupportedLoadingOperationException() {
        }
    }

    class a extends CacheLoader<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f82038b;

        a(final Executor val$executor) {
            this.f82038b = val$executor;
        }

        @Override // com.google.common.cache.CacheLoader
        public V d(K k10) throws Exception {
            return (V) CacheLoader.this.d(k10);
        }

        @Override // com.google.common.cache.CacheLoader
        public Map<K, V> e(Iterable<? extends K> keys) throws Exception {
            return CacheLoader.this.e(keys);
        }

        @Override // com.google.common.cache.CacheLoader
        public t1<V> f(final K key, final V oldValue) {
            final CacheLoader cacheLoader = CacheLoader.this;
            u1 u1VarB = u1.b(new Callable() { // from class: com.google.common.cache.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return cacheLoader.f(key, oldValue).get();
                }
            });
            this.f82038b.execute(u1VarB);
            return u1VarB;
        }
    }

    private static final class b<K, V> extends CacheLoader<K, V> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82039b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.common.base.t<K, V> f82040a;

        public b(com.google.common.base.t<K, V> computingFunction) {
            computingFunction.getClass();
            this.f82040a = computingFunction;
        }

        @Override // com.google.common.cache.CacheLoader
        public V d(K k10) {
            com.google.common.base.t<K, V> tVar = this.f82040a;
            k10.getClass();
            return (V) tVar.apply(k10);
        }
    }

    private static final class c<V> extends CacheLoader<Object, V> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82041b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0<V> f82042a;

        public c(s0<V> computingSupplier) {
            computingSupplier.getClass();
            this.f82042a = computingSupplier;
        }

        @Override // com.google.common.cache.CacheLoader
        public V d(Object obj) {
            obj.getClass();
            return (V) this.f82042a.get();
        }
    }

    protected CacheLoader() {
    }

    @com.google.common.annotations.c
    public static <K, V> CacheLoader<K, V> a(final CacheLoader<K, V> loader, final Executor executor) {
        loader.getClass();
        executor.getClass();
        return loader.new a(executor);
    }

    public static <K, V> CacheLoader<K, V> b(com.google.common.base.t<K, V> function) {
        return new b(function);
    }

    public static <V> CacheLoader<Object, V> c(s0<V> supplier) {
        return new c(supplier);
    }

    public abstract V d(K key) throws Exception;

    public Map<K, V> e(Iterable<? extends K> keys) throws Exception {
        throw new UnsupportedLoadingOperationException();
    }

    @com.google.common.annotations.c
    public t1<V> f(K key, V oldValue) throws Exception {
        key.getClass();
        oldValue.getClass();
        return h1.o(d(key));
    }
}