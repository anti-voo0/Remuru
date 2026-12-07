package com.google.common.collect;

import com.google.common.collect.a8;
import com.google.common.collect.m6;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: ImmutableEnumMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
final class i6<K extends Enum<K>, V> extends m6.c<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient EnumMap<K, V> f82675g;

    /* JADX INFO: compiled from: ImmutableEnumMap.java */
    @com.google.common.annotations.d
    private static class b<K extends Enum<K>, V> implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82676b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final EnumMap<K, V> f82677a;

        b(EnumMap<K, V> delegate) {
            this.f82677a = delegate;
        }

        Object a() {
            return new i6(this.f82677a);
        }
    }

    @com.google.common.annotations.d
    private void D(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EnumSerializedForm");
    }

    static <K extends Enum<K>, V> m6<K, V> J(EnumMap<K, V> enumMap) {
        int size = enumMap.size();
        if (size == 0) {
            return (m6<K, V>) m9.f82982o;
        }
        if (size != 1) {
            return new i6(enumMap);
        }
        Map.Entry entry = (Map.Entry) n7.z(enumMap.entrySet());
        return m6.s((Enum) entry.getKey(), entry.getValue());
    }

    @Override // com.google.common.collect.m6.c, com.google.common.collect.m6
    @com.google.common.annotations.d
    Object H() {
        return new b(this.f82675g);
    }

    @Override // com.google.common.collect.m6.c
    mb<Map.Entry<K, V>> I() {
        return new a8.l(this.f82675g.entrySet().iterator());
    }

    @Override // com.google.common.collect.m6, java.util.Map
    public boolean containsKey(@tb.a Object key) {
        return this.f82675g.containsKey(key);
    }

    @Override // com.google.common.collect.m6, java.util.Map
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof i6) {
            object = ((i6) object).f82675g;
        }
        return this.f82675g.equals(object);
    }

    @Override // com.google.common.collect.m6, java.util.Map
    @tb.a
    public V get(@tb.a Object key) {
        return this.f82675g.get(key);
    }

    @Override // com.google.common.collect.m6
    boolean o() {
        return false;
    }

    @Override // com.google.common.collect.m6
    mb<K> p() {
        return o7.e0(this.f82675g.keySet().iterator());
    }

    @Override // java.util.Map
    public int size() {
        return this.f82675g.size();
    }

    private i6(EnumMap<K, V> delegate) {
        this.f82675g = delegate;
        com.google.common.base.j0.d(!delegate.isEmpty());
    }
}