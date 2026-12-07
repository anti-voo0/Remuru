package com.nostra13.universalimageloader.cache.memory.impl;

import android.graphics.Bitmap;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: LargestLimitedMemoryCache.java */
/* JADX INFO: loaded from: classes5.dex */
public class d extends com.nostra13.universalimageloader.cache.memory.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Bitmap, Integer> f93099g;

    public d(int i10) {
        super(i10);
        this.f93099g = Collections.synchronizedMap(new HashMap());
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b, com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public boolean a(String str, Bitmap bitmap) {
        if (!super.a(str, bitmap)) {
            return false;
        }
        this.f93099g.put(bitmap, Integer.valueOf(c(bitmap)));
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
        this.f93099g.clear();
        super.clear();
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b
    protected Bitmap e() {
        Bitmap key;
        Set<Map.Entry<Bitmap, Integer>> setEntrySet = this.f93099g.entrySet();
        synchronized (this.f93099g) {
            try {
                key = null;
                Integer value = null;
                for (Map.Entry<Bitmap, Integer> entry : setEntrySet) {
                    if (key == null) {
                        key = entry.getKey();
                        value = entry.getValue();
                    } else {
                        Integer value2 = entry.getValue();
                        if (value2.intValue() > value.intValue()) {
                            key = entry.getKey();
                            value = value2;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f93099g.remove(key);
        return key;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b, com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public Bitmap remove(String str) {
        Bitmap bitmap = super.get(str);
        if (bitmap != null) {
            this.f93099g.remove(bitmap);
        }
        return super.remove(str);
    }
}