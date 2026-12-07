package com.nostra13.universalimageloader.cache.memory;

import android.graphics.Bitmap;
import java.lang.ref.Reference;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: BaseMemoryCache.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Reference<Bitmap>> f93087a = Collections.synchronizedMap(new HashMap());

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public boolean a(String str, Bitmap bitmap) {
        this.f93087a.put(str, b(bitmap));
        return true;
    }

    protected abstract Reference<Bitmap> b(Bitmap bitmap);

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public void clear() {
        this.f93087a.clear();
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public Bitmap get(String str) {
        Reference<Bitmap> reference = this.f93087a.get(str);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public Bitmap remove(String str) {
        Reference<Bitmap> referenceRemove = this.f93087a.remove(str);
        if (referenceRemove == null) {
            return null;
        }
        return referenceRemove.get();
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public Collection<String> z() {
        HashSet hashSet;
        synchronized (this.f93087a) {
            hashSet = new HashSet(this.f93087a.keySet());
        }
        return hashSet;
    }
}