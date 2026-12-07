package com.google.common.cache;

import java.util.AbstractMap;

/* JADX INFO: compiled from: RemovalNotification.java */
/* JADX INFO: loaded from: classes4.dex */
@h
@com.google.common.annotations.b
public final class z<K, V> extends AbstractMap.SimpleImmutableEntry<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f82273b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f82274a;

    private z(@tb.a K key, @tb.a V value, u cause) {
        super(key, value);
        cause.getClass();
        this.f82274a = cause;
    }

    public static <K, V> z<K, V> a(@tb.a K key, @tb.a V value, u cause) {
        return new z<>(key, value, cause);
    }

    public u b() {
        return this.f82274a;
    }

    public boolean c() {
        return this.f82274a.b();
    }
}