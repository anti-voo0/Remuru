package com.google.common.cache;

import com.google.common.collect.m6;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: classes4.dex */
@h
@y5.f("Use CacheBuilder.newBuilder().build()")
@com.google.common.annotations.b
public interface c<K, V> {
    @y5.a
    V E0(K key, Callable<? extends V> loader) throws ExecutionException;

    g E2();

    @tb.a
    @y5.a
    V I1(@y5.c("K") Object key);

    void J1(Iterable<? extends Object> keys);

    void L3(@y5.c("K") Object key);

    ConcurrentMap<K, V> e();

    void put(K key, V value);

    void putAll(Map<? extends K, ? extends V> m10);

    void q0();

    long size();

    m6<K, V> u2(Iterable<? extends Object> keys);

    void w();
}