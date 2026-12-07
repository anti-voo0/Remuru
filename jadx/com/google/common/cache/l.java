package com.google.common.cache;

import com.google.common.collect.m6;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: LoadingCache.java */
/* JADX INFO: loaded from: classes4.dex */
@h
@com.google.common.annotations.b
public interface l<K, V> extends c<K, V>, com.google.common.base.t<K, V> {
    @y5.a
    V I2(K key);

    @y5.a
    m6<K, V> V2(Iterable<? extends K> keys) throws ExecutionException;

    @Override // com.google.common.base.t
    @Deprecated
    V apply(K key);

    @Override // com.google.common.cache.c
    ConcurrentMap<K, V> e();

    @y5.a
    V get(K key) throws ExecutionException;

    void y4(K key);
}