package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: EnumBiMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.d
@com.google.common.annotations.b(emulated = true)
public final class d4<K extends Enum<K>, V extends Enum<V>> extends a<K, V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @com.google.common.annotations.c
    private static final long f82491i = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    transient Class<K> f82492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    transient Class<V> f82493h;

    private d4(Class<K> keyTypeOrObjectUnderJ2cl, Class<V> valueTypeOrObjectUnderJ2cl) {
        super(new EnumMap(keyTypeOrObjectUnderJ2cl), new EnumMap(valueTypeOrObjectUnderJ2cl));
        this.f82492g = keyTypeOrObjectUnderJ2cl;
        this.f82493h = valueTypeOrObjectUnderJ2cl;
    }

    public static <K extends Enum<K>, V extends Enum<V>> d4<K, V> p5(Class<K> keyType, Class<V> valueType) {
        return new d4<>(keyType, valueType);
    }

    public static <K extends Enum<K>, V extends Enum<V>> d4<K, V> q5(Map<K, V> map) {
        d4<K, V> d4Var = new d4<>(r5(map), s5(map));
        super.putAll(map);
        return d4Var;
    }

    static <K extends Enum<K>> Class<K> r5(Map<K, ?> map) {
        if (map instanceof d4) {
            return ((d4) map).f82492g;
        }
        if (map instanceof e4) {
            return ((e4) map).f82553g;
        }
        com.google.common.base.j0.d(!map.isEmpty());
        return map.keySet().iterator().next().getDeclaringClass();
    }

    private static <V extends Enum<V>> Class<V> s5(Map<?, V> map) {
        if (map instanceof d4) {
            return ((d4) map).f82493h;
        }
        com.google.common.base.j0.d(!map.isEmpty());
        return map.values().iterator().next().getDeclaringClass();
    }

    @com.google.common.annotations.c
    private void u5(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        Objects.requireNonNull(object);
        this.f82492g = (Class) object;
        Object object2 = stream.readObject();
        Objects.requireNonNull(object2);
        this.f82493h = (Class) object2;
        k5(new EnumMap(this.f82492g), new EnumMap(this.f82493h));
        w9.c(this, stream, stream.readInt());
    }

    @com.google.common.annotations.c
    private void w5(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.f82492g);
        stream.writeObject(this.f82493h);
        w9.i(this, stream);
    }

    @Override // com.google.common.collect.a, com.google.common.collect.w
    @tb.a
    @y5.a
    public /* bridge */ /* synthetic */ Object N1(@a9 Object key, @a9 Object value) {
        return super.N1(key, value);
    }

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map
    public boolean containsValue(@tb.a Object value) {
        return this.f82278b.containsKey(value);
    }

    @Override // com.google.common.collect.a
    Object d5(Object key) {
        Enum r12 = (Enum) key;
        r12.getClass();
        return r12;
    }

    @Override // com.google.common.collect.a
    Object e5(Object value) {
        Enum r12 = (Enum) value;
        r12.getClass();
        return r12;
    }

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    K n5(K key) {
        key.getClass();
        return key;
    }

    V o5(V value) {
        value.getClass();
        return value;
    }

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    @tb.a
    @y5.a
    public /* bridge */ /* synthetic */ Object put(@a9 Object key, @a9 Object value) {
        return super.put(key, value);
    }

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    public /* bridge */ /* synthetic */ void putAll(Map map) {
        super.putAll(map);
    }

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map
    @tb.a
    @y5.a
    public /* bridge */ /* synthetic */ Object remove(@tb.a Object key) {
        return super.remove(key);
    }

    @com.google.common.annotations.c
    public Class<K> t5() {
        return this.f82492g;
    }

    @com.google.common.annotations.c
    public Class<V> v5() {
        return this.f82493h;
    }

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    public /* bridge */ /* synthetic */ Set values() {
        return super.values();
    }

    @Override // com.google.common.collect.a, com.google.common.collect.w
    public w w2() {
        return this.f82278b;
    }
}