package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: ImmutableEntry.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
class h6<K, V> extends g<K, V> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f82637c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @a9
    final K f82638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @a9
    final V f82639b;

    h6(@a9 K key, @a9 V value) {
        this.f82638a = key;
        this.f82639b = value;
    }

    @Override // com.google.common.collect.g, java.util.Map.Entry
    @a9
    public final K getKey() {
        return this.f82638a;
    }

    @Override // com.google.common.collect.g, java.util.Map.Entry
    @a9
    public final V getValue() {
        return this.f82639b;
    }

    @Override // com.google.common.collect.g, java.util.Map.Entry
    @a9
    public final V setValue(@a9 V value) {
        throw new UnsupportedOperationException();
    }
}