package com.nostra13.universalimageloader.cache.memory.impl;

import android.graphics.Bitmap;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruMemoryCache.java */
/* JADX INFO: loaded from: classes5.dex */
public class f implements com.nostra13.universalimageloader.cache.memory.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<String, Bitmap> f93103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f93104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f93105c;

    public f(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f93104b = i10;
        this.f93103a = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int b(String str, Bitmap bitmap) {
        return bitmap.getHeight() * bitmap.getRowBytes();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void c(int i10) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.f93105c < 0 || (this.f93103a.isEmpty() && this.f93105c != 0)) {
                        break;
                    }
                    if (this.f93105c <= i10 || this.f93103a.isEmpty()) {
                        break;
                    }
                    Map.Entry<String, Bitmap> next = this.f93103a.entrySet().iterator().next();
                    if (next == null) {
                        return;
                    }
                    String key = next.getKey();
                    Bitmap value = next.getValue();
                    this.f93103a.remove(key);
                    this.f93105c -= b(key, value);
                } finally {
                }
            }
        }
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public final boolean a(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f93105c += bitmap.getHeight() * bitmap.getRowBytes();
                Bitmap bitmapPut = this.f93103a.put(str, bitmap);
                if (bitmapPut != null) {
                    this.f93105c -= bitmapPut.getHeight() * bitmapPut.getRowBytes();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c(this.f93104b);
        return true;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public void clear() {
        c(-1);
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public final Bitmap get(String str) {
        Bitmap bitmap;
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            bitmap = this.f93103a.get(str);
        }
        return bitmap;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public final Bitmap remove(String str) {
        Bitmap bitmapRemove;
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                bitmapRemove = this.f93103a.remove(str);
                if (bitmapRemove != null) {
                    this.f93105c -= bitmapRemove.getHeight() * bitmapRemove.getRowBytes();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bitmapRemove;
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxSize=%d]", Integer.valueOf(this.f93104b));
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public Collection<String> z() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f93103a.keySet());
        }
        return hashSet;
    }
}