package com.google.common.cache;

import com.google.common.collect.m6;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: AbstractLoadingCache.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@h
public abstract class b<K, V> extends a<K, V> implements l<K, V> {
    protected b() {
    }

    @Override // com.google.common.cache.l
    @y5.a
    public V I2(K key) {
        try {
            return get(key);
        } catch (ExecutionException e10) {
            throw new UncheckedExecutionException(e10.getCause());
        }
    }

    @Override // com.google.common.cache.l
    public m6<K, V> V2(Iterable<? extends K> keys) throws ExecutionException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (K k10 : keys) {
            if (!linkedHashMap.containsKey(k10)) {
                linkedHashMap.put(k10, get(k10));
            }
        }
        return m6.h(linkedHashMap);
    }

    @Override // com.google.common.cache.l, com.google.common.base.t
    public final V apply(K key) {
        return I2(key);
    }

    @Override // com.google.common.cache.l
    public void y4(K key) {
        throw new UnsupportedOperationException();
    }
}