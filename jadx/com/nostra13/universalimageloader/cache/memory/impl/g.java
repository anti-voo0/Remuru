package com.nostra13.universalimageloader.cache.memory.impl;

import android.graphics.Bitmap;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: UsingFreqLimitedMemoryCache.java */
/* JADX INFO: loaded from: classes5.dex */
public class g extends com.nostra13.universalimageloader.cache.memory.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<Bitmap, Integer> f93106g;

    public g(int i10) {
        super(i10);
        this.f93106g = Collections.synchronizedMap(new HashMap());
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b, com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public boolean a(String str, Bitmap bitmap) {
        if (!super.a(str, bitmap)) {
            return false;
        }
        this.f93106g.put(bitmap, 0);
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
        this.f93106g.clear();
        super.clear();
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b
    protected Bitmap e() {
        Bitmap key;
        Set<Map.Entry<Bitmap, Integer>> setEntrySet = this.f93106g.entrySet();
        synchronized (this.f93106g) {
            try {
                key = null;
                Integer value = null;
                for (Map.Entry<Bitmap, Integer> entry : setEntrySet) {
                    if (key == null) {
                        key = entry.getKey();
                        value = entry.getValue();
                    } else {
                        Integer value2 = entry.getValue();
                        if (value2.intValue() < value.intValue()) {
                            key = entry.getKey();
                            value = value2;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f93106g.remove(key);
        return key;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public Bitmap get(String str) {
        Integer num;
        Bitmap bitmap = super.get(str);
        if (bitmap != null && (num = this.f93106g.get(bitmap)) != null) {
            this.f93106g.put(bitmap, Integer.valueOf(num.intValue() + 1));
        }
        return bitmap;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.b, com.nostra13.universalimageloader.cache.memory.a, com.nostra13.universalimageloader.cache.memory.c
    public Bitmap remove(String str) {
        Bitmap bitmap = super.get(str);
        if (bitmap != null) {
            this.f93106g.remove(bitmap);
        }
        return super.remove(str);
    }
}