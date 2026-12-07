package com.qiniu.android.dns.util;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f93668a;

    public a() {
        this(256);
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return size() > this.f93668a;
    }

    public a(int i10) {
        super(i10, 1.0f, true);
        this.f93668a = i10;
    }
}