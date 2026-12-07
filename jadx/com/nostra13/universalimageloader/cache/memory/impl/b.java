package com.nostra13.universalimageloader.cache.memory.impl;

import android.graphics.Bitmap;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: FuzzyKeyMemoryCache.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements com.nostra13.universalimageloader.cache.memory.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.nostra13.universalimageloader.cache.memory.c f93094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparator<String> f93095b;

    public b(com.nostra13.universalimageloader.cache.memory.c cVar, Comparator<String> comparator) {
        this.f93094a = cVar;
        this.f93095b = comparator;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public boolean a(String str, Bitmap bitmap) {
        String str2;
        synchronized (this.f93094a) {
            try {
                Iterator it = this.f93094a.z().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str2 = null;
                        break;
                    }
                    str2 = (String) it.next();
                    if (this.f93095b.compare(str, str2) == 0) {
                        break;
                    }
                }
                if (str2 != null) {
                    this.f93094a.remove(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f93094a.a(str, bitmap);
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public void clear() {
        this.f93094a.clear();
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public Bitmap get(String str) {
        return this.f93094a.get(str);
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public Bitmap remove(String str) {
        return this.f93094a.remove(str);
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public Collection<String> z() {
        return this.f93094a.z();
    }
}