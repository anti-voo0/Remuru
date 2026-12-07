package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ArrayListMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public final class s<K, V> extends t<K, V> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f83286k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f83287l = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @com.google.common.annotations.e
    transient int f83288j;

    private s(int expectedKeys, int expectedValuesPerKey) {
        super(c3.x(expectedKeys));
        a3.b(expectedValuesPerKey, "expectedValuesPerKey");
        this.f83288j = expectedValuesPerKey;
    }

    public static <K, V> s<K, V> I() {
        return new s<>();
    }

    public static <K, V> s<K, V> J(int expectedKeys, int expectedValuesPerKey) {
        return new s<>(expectedKeys, expectedValuesPerKey);
    }

    public static <K, V> s<K, V> K(j8<? extends K, ? extends V> multimap) {
        return new s<>(multimap);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void L(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.f83288j = 3;
        int i10 = stream.readInt();
        C(c3.s());
        w9.e(this, stream, i10);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void N(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        w9.j(this, stream);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean F4(@tb.a Object key, @tb.a Object value) {
        return super.F4(key, value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d, com.google.common.collect.e
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public List<V> t() {
        return new ArrayList(this.f83288j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean G3(@a9 Object key, Iterable values) {
        return super.G3(key, values);
    }

    @Deprecated
    public void M() {
        Iterator<Collection<V>> it = s().values().iterator();
        while (it.hasNext()) {
            ((ArrayList) it.next()).trimToSize();
        }
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean S0(j8 multimap) {
        return super.S0(multimap);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public /* bridge */ /* synthetic */ List b(@tb.a Object key) {
        return super.b(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.d, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public /* bridge */ /* synthetic */ List c(@a9 Object key, Iterable values) {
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

    @Override // com.google.common.collect.d, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public /* bridge */ /* synthetic */ Map e() {
        return super.e();
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ Collection entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public boolean equals(@tb.a Object object) {
        return m8.g(this, object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.d, com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: get */
    public /* bridge */ /* synthetic */ List v(@a9 Object key) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.d, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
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

    private s() {
        this(12, 3);
    }

    private s(j8<? extends K, ? extends V> multimap) {
        this(multimap.keySet().size(), multimap instanceof s ? ((s) multimap).f83288j : 3);
        super.S0(multimap);
    }
}