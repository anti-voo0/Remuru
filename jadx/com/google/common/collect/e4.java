package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: EnumHashBiMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.d
@com.google.common.annotations.b(emulated = true)
public final class e4<K extends Enum<K>, V> extends a<K, V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @com.google.common.annotations.c
    private static final long f82552h = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    transient Class<K> f82553g;

    private e4(Class<K> keyType) {
        super(new EnumMap(keyType), new HashMap());
        this.f82553g = keyType;
    }

    public static <K extends Enum<K>, V> e4<K, V> o5(Class<K> keyType) {
        return new e4<>(keyType);
    }

    public static <K extends Enum<K>, V> e4<K, V> p5(Map<K, ? extends V> map) {
        e4<K, V> e4Var = new e4<>(d4.r5(map));
        super.putAll(map);
        return e4Var;
    }

    @com.google.common.annotations.c
    private void t5(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        Objects.requireNonNull(object);
        this.f82553g = (Class) object;
        k5(new EnumMap(this.f82553g), new HashMap());
        w9.c(this, stream, stream.readInt());
    }

    @com.google.common.annotations.c
    private void u5(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.f82553g);
        w9.i(this, stream);
    }

    @Override // com.google.common.collect.a, com.google.common.collect.w
    @tb.a
    @y5.a
    public Object N1(Object key, @a9 Object value) {
        return super.N1((Enum) key, value);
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

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    @tb.a
    @y5.a
    public Object put(Object key, @a9 Object value) {
        return super.put((Enum) key, value);
    }

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map, com.google.common.collect.w
    public /* bridge */ /* synthetic */ void putAll(Map map) {
        super.putAll(map);
    }

    @tb.a
    @y5.a
    public V q5(K k10, @a9 V v10) {
        return (V) super.N1(k10, v10);
    }

    @com.google.common.annotations.c
    public Class<K> r5() {
        return this.f82553g;
    }

    @Override // com.google.common.collect.a, com.google.common.collect.f5, java.util.Map
    @tb.a
    @y5.a
    public /* bridge */ /* synthetic */ Object remove(@tb.a Object key) {
        return super.remove(key);
    }

    @tb.a
    @y5.a
    public V s5(K k10, @a9 V v10) {
        return (V) super.put(k10, v10);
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