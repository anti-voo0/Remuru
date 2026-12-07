package com.nostra13.universalimageloader.cache.memory.impl;

import android.graphics.Bitmap;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LRULimitedMemoryCache.java */
/* JADX INFO: loaded from: classes5.dex */
public class c extends com.nostra13.universalimageloader.cache.memory.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f93096h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f93097i = 1.1f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<String, Bitmap> f93098g;

    public c(int i10) {
        super(i10);
        this.f93098g = Collections.synchronizedMap(new LinkedHashMap(10, f93097i, true));
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b, com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public boolean a(String str, Bitmap bitmap) {
        if (!super.a(str, bitmap)) {
            return false;
        }
        this.f93098g.put(str, bitmap);
        return true;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.a
    protected Reference<Bitmap> b(Bitmap bitmap) {
        return new WeakReference(bitmap);
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b
    protected int c(Bitmap bitmap) {
        return bitmap.getHeight() * bitmap.getRowBytes();
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b, com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public void clear() {
        this.f93098g.clear();
        super.clear();
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b
    protected Bitmap e() {
        Bitmap value;
        synchronized (this.f93098g) {
            try {
                Iterator<Map.Entry<String, Bitmap>> it = this.f93098g.entrySet().iterator();
                if (it.hasNext()) {
                    value = it.next().getValue();
                    it.remove();
                } else {
                    value = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return value;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public Bitmap get(String str) {
        this.f93098g.get(str);
        return super.get(str);
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b, com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public Bitmap remove(String str) {
        this.f93098g.remove(str);
        return super.remove(str);
    }
}