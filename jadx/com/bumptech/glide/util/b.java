package com.bumptech.glide.util;

import androidx.collection.o3;

/* JADX INFO: compiled from: CachedHashCodeArrayMap.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b<K, V> extends androidx.collection.a<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f76123g;

    @Override // androidx.collection.o3, java.util.Map
    public void clear() {
        this.f76123g = 0;
        super.clear();
    }

    @Override // androidx.collection.o3, java.util.Map
    public int hashCode() {
        if (this.f76123g == 0) {
            this.f76123g = super.hashCode();
        }
        return this.f76123g;
    }

    @Override // androidx.collection.o3
    public void i(o3<? extends K, ? extends V> o3Var) {
        this.f76123g = 0;
        super.i(o3Var);
    }

    @Override // androidx.collection.o3
    public V j(int i10) {
        this.f76123g = 0;
        return (V) super.j(i10);
    }

    @Override // androidx.collection.o3
    public V k(int i10, V v10) {
        this.f76123g = 0;
        return (V) super.k(i10, v10);
    }

    @Override // androidx.collection.o3, java.util.Map
    public V put(K k10, V v10) {
        this.f76123g = 0;
        return (V) super.put(k10, v10);
    }
}