package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MapFieldLite.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i2<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i2<?, ?> f86851b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f86852a;

    static {
        i2<?, ?> i2Var = new i2<>();
        f86851b = i2Var;
        ((i2) i2Var).f86852a = false;
    }

    private i2() {
        this.f86852a = true;
    }

    static <K, V> int a(Map<K, V> a10) {
        int iB = 0;
        for (Map.Entry<K, V> entry : a10.entrySet()) {
            iB += b(entry.getValue()) ^ b(entry.getKey());
        }
        return iB;
    }

    private static int b(Object a10) {
        if (a10 instanceof byte[]) {
            return r1.m((byte[]) a10);
        }
        if (a10 instanceof r1.c) {
            throw new UnsupportedOperationException();
        }
        return a10.hashCode();
    }

    private static void c(Map<?, ?> m10) {
        for (Object obj : m10.keySet()) {
            r1.d(obj);
            m10.get(obj).getClass();
        }
    }

    private static Object d(Object object) {
        if (!(object instanceof byte[])) {
            return object;
        }
        byte[] bArr = (byte[]) object;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <K, V> Map<K, V> e(Map<K, V> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(((map.size() * 4) / 3) + 1);
        for (Map.Entry<K, V> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), d(entry.getValue()));
        }
        return linkedHashMap;
    }

    public static <K, V> i2<K, V> g() {
        return (i2<K, V>) f86851b;
    }

    private void h() {
        if (!this.f86852a) {
            throw new UnsupportedOperationException();
        }
    }

    private static boolean i(Object a10, Object b10) {
        return ((a10 instanceof byte[]) && (b10 instanceof byte[])) ? Arrays.equals((byte[]) a10, (byte[]) b10) : a10.equals(b10);
    }

    static <K, V> boolean j(Map<K, V> a10, Map<K, V> b10) {
        if (a10 == b10) {
            return true;
        }
        if (a10.size() != b10.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : a10.entrySet()) {
            if (!b10.containsKey(entry.getKey()) || !i(entry.getValue(), b10.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object object) {
        return (object instanceof Map) && j(this, (Map) object);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return a(this);
    }

    public boolean k() {
        return this.f86852a;
    }

    public void l() {
        this.f86852a = false;
    }

    public void m(i2<K, V> other) {
        h();
        if (other.isEmpty()) {
            return;
        }
        putAll(other);
    }

    public i2<K, V> n() {
        return isEmpty() ? new i2<>() : new i2<>(this);
    }

    public V o(Map.Entry<K, V> entry) {
        return put(entry.getKey(), entry.getValue());
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        h();
        r1.d(k10);
        v10.getClass();
        return (V) super.put(k10, v10);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> m10) {
        h();
        c(m10);
        super.putAll(m10);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        h();
        return (V) super.remove(obj);
    }

    private i2(Map<K, V> mapData) {
        super(mapData);
        this.f86852a = true;
    }
}