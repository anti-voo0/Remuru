package com.google.common.cache;

import com.google.common.collect.l5;
import com.google.common.collect.m6;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: ForwardingCache.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@h
public abstract class i<K, V> extends l5 implements c<K, V> {

    /* JADX INFO: compiled from: ForwardingCache.java */
    public static abstract class a<K, V> extends i<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c<K, V> f82130a;

        protected a(c<K, V> delegate) {
            delegate.getClass();
            this.f82130a = delegate;
        }

        @Override // com.google.common.cache.i, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected Object P4() {
            return this.f82130a;
        }

        @Override // com.google.common.cache.i
        protected final c<K, V> P4() {
            return this.f82130a;
        }
    }

    protected i() {
    }

    @Override // com.google.common.cache.c
    public V E0(K k10, Callable<? extends V> callable) throws ExecutionException {
        return (V) P4().E0(k10, callable);
    }

    @Override // com.google.common.cache.c
    public g E2() {
        return P4().E2();
    }

    @Override // com.google.common.cache.c
    @tb.a
    public V I1(Object obj) {
        return (V) P4().I1(obj);
    }

    @Override // com.google.common.cache.c
    public void J1(Iterable<? extends Object> keys) {
        P4().J1(keys);
    }

    @Override // com.google.common.cache.c
    public void L3(Object key) {
        P4().L3(key);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.l5
    public abstract c<K, V> P4();

    @Override // com.google.common.cache.c
    public ConcurrentMap<K, V> e() {
        return P4().e();
    }

    @Override // com.google.common.cache.c
    public void put(K key, V value) {
        P4().put(key, value);
    }

    @Override // com.google.common.cache.c
    public void putAll(Map<? extends K, ? extends V> m10) {
        P4().putAll(m10);
    }

    @Override // com.google.common.cache.c
    public void q0() {
        P4().q0();
    }

    @Override // com.google.common.cache.c
    public long size() {
        return P4().size();
    }

    @Override // com.google.common.cache.c
    public m6<K, V> u2(Iterable<? extends Object> keys) {
        return P4().u2(keys);
    }

    @Override // com.google.common.cache.c
    public void w() {
        P4().w();
    }
}