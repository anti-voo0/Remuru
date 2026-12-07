package com.google.common.cache;

import com.google.common.collect.m6;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: ForwardingLoadingCache.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@h
public abstract class j<K, V> extends i<K, V> implements l<K, V> {

    /* JADX INFO: compiled from: ForwardingLoadingCache.java */
    public static abstract class a<K, V> extends j<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l<K, V> f82131a;

        protected a(l<K, V> delegate) {
            delegate.getClass();
            this.f82131a = delegate;
        }

        @Override // com.google.common.cache.j, com.google.common.cache.i, com.google.common.collect.l5
        /* JADX INFO: renamed from: O4 */
        protected Object P4() {
            return this.f82131a;
        }

        @Override // com.google.common.cache.j, com.google.common.cache.i
        protected c P4() {
            return this.f82131a;
        }

        @Override // com.google.common.cache.j
        /* JADX INFO: renamed from: Q4 */
        protected final l<K, V> P4() {
            return this.f82131a;
        }
    }

    protected j() {
    }

    @Override // com.google.common.cache.l
    @y5.a
    public V I2(K key) {
        return P4().I2(key);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.cache.i
    /* JADX INFO: renamed from: Q4, reason: merged with bridge method [inline-methods] */
    public abstract l<K, V> P4();

    @Override // com.google.common.cache.l
    @y5.a
    public m6<K, V> V2(Iterable<? extends K> keys) throws ExecutionException {
        return P4().V2(keys);
    }

    @Override // com.google.common.cache.l, com.google.common.base.t
    public V apply(K key) {
        return P4().apply(key);
    }

    @Override // com.google.common.cache.l
    @y5.a
    public V get(K key) throws ExecutionException {
        return P4().get(key);
    }

    @Override // com.google.common.cache.l
    public void y4(K key) {
        P4().y4(key);
    }
}