package com.nostra13.universalimageloader.cache.memory.impl;

import android.graphics.Bitmap;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: LimitedAgeMemoryCache.java */
/* JADX INFO: loaded from: classes5.dex */
public class e implements com.nostra13.universalimageloader.cache.memory.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.nostra13.universalimageloader.cache.memory.c f93100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f93101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Long> f93102c = Collections.synchronizedMap(new HashMap());

    public e(com.nostra13.universalimageloader.cache.memory.c cVar, long j10) {
        this.f93100a = cVar;
        this.f93101b = j10 * 1000;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public boolean a(String str, Bitmap bitmap) {
        boolean zA = this.f93100a.a(str, bitmap);
        if (zA) {
            this.f93102c.put(str, Long.valueOf(System.currentTimeMillis()));
        }
        return zA;
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public void clear() {
        this.f93100a.clear();
        this.f93102c.clear();
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public Bitmap get(String str) {
        Long l10 = this.f93102c.get(str);
        if (l10 != null && System.currentTimeMillis() - l10.longValue() > this.f93101b) {
            this.f93100a.remove(str);
            this.f93102c.remove(str);
        }
        return this.f93100a.get(str);
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public Bitmap remove(String str) {
        this.f93102c.remove(str);
        return this.f93100a.remove(str);
    }

    @Override // com.nostra13.universalimageloader.cache.memory.c
    public Collection<String> z() {
        return this.f93100a.z();
    }
}