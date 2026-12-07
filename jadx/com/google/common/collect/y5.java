package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: HashMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public final class y5<K, V> extends z5<K, V> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f83581k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f83582l = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @com.google.common.annotations.e
    transient int f83583j;

    private y5(int expectedKeys, int expectedValuesPerKey) {
        super(c3.x(expectedKeys));
        this.f83583j = 2;
        com.google.common.base.j0.d(expectedValuesPerKey >= 0);
        this.f83583j = expectedValuesPerKey;
    }

    public static <K, V> y5<K, V> I() {
        return new y5<>();
    }

    public static <K, V> y5<K, V> J(int expectedKeys, int expectedValuesPerKey) {
        return new y5<>(expectedKeys, expectedValuesPerKey);
    }

    public static <K, V> y5<K, V> K(j8<? extends K, ? extends V> multimap) {
        return new y5<>(multimap);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void L(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.f83583j = 2;
        int i10 = stream.readInt();
        C(c3.x(12));
        w9.e(this, stream, i10);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void M(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        w9.j(this, stream);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean F4(@tb.a Object key, @tb.a Object value) {
        return super.F4(key, value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.m
    /* JADX INFO: renamed from: G */
    public Set<V> t() {
        return d3.o(this.f83583j);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean G3(@a9 Object key, Iterable values) {
        return super.G3(key, values);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean S0(j8 multimap) {
        return super.S0(multimap);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public /* bridge */ /* synthetic */ Set b(@tb.a Object key) {
        return super.b(key);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public /* bridge */ /* synthetic */ Set c(@a9 Object key, Iterable values) {
        return super.c(key, values);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.e, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean containsKey(@tb.a Object key) {
        return super.containsKey(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean containsValue(@tb.a Object value) {
        return super.containsValue(value);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public /* bridge */ /* synthetic */ Map e() {
        return super.e();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ Set entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public boolean equals(@tb.a Object object) {
        return m8.g(this, object);
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public /* bridge */ /* synthetic */ Set v(@a9 Object key) {
        return super.v(key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean put(@a9 Object key, @a9 Object value) {
        return super.put(key, value);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean remove(@tb.a Object key, @tb.a Object value) {
        return super.remove(key, value);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.e
    Collection t() {
        return d3.o(this.f83583j);
    }

    @Override // com.google.common.collect.h
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ p8 z() {
        return super.z();
    }

    private y5() {
        this(12, 2);
    }

    private y5(j8<? extends K, ? extends V> multimap) {
        super(c3.x(multimap.keySet().size()));
        this.f83583j = 2;
        super.S0(multimap);
    }
}