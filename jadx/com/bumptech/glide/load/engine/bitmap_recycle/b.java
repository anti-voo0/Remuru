package com.bumptech.glide.load.engine.bitmap_recycle;

/* JADX INFO: compiled from: ArrayPool.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f75111a = 65536;

    void b(int i10);

    void c();

    <T> T d(int i10, Class<T> cls);

    <T> T e(int i10, Class<T> cls);

    @Deprecated
    <T> void f(T t10, Class<T> cls);

    <T> void put(T t10);
}