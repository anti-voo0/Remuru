package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: ImmutableMapKeySet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
final class o6<K, V> extends k7<K> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m6<K, V> f83092i;

    /* JADX INFO: compiled from: ImmutableMapKeySet.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static class a<K> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f83093b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m6<K, ?> f83094a;

        a(m6<K, ?> map) {
            this.f83094a = map;
        }

        Object a() {
            return this.f83094a.keySet();
        }
    }

    o6(m6<K, V> map) {
        this.f83092i = map;
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object object) {
        return this.f83092i.containsKey(object);
    }

    @Override // com.google.common.collect.k7
    K get(int index) {
        return this.f83092i.entrySet().b().get(index).getKey();
    }

    @Override // com.google.common.collect.k7, com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    public Iterator iterator() {
        return this.f83092i.p();
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return true;
    }

    @Override // com.google.common.collect.k7, com.google.common.collect.y6, com.google.common.collect.g6
    /* JADX INFO: renamed from: l */
    public mb<K> iterator() {
        return this.f83092i.p();
    }

    @Override // com.google.common.collect.k7, com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return new a(this.f83092i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f83092i.size();
    }
}