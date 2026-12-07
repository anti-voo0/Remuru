package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: TreeMultimap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public class hb<K, V> extends n<K, V> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f82651m = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient Comparator<? super K> f82652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private transient Comparator<? super V> f82653l;

    hb(Comparator<? super K> keyComparator, Comparator<? super V> valueComparator) {
        super((Map) new TreeMap(keyComparator));
        this.f82652k = keyComparator;
        this.f82653l = valueComparator;
    }

    public static <K extends Comparable, V extends Comparable> hb<K, V> P() {
        s8 s8Var = s8.f83305e;
        return new hb<>(s8Var, s8Var);
    }

    public static <K extends Comparable, V extends Comparable> hb<K, V> Q(j8<? extends K, ? extends V> multimap) {
        s8 s8Var = s8.f83305e;
        return new hb<>(s8Var, s8Var, multimap);
    }

    public static <K, V> hb<K, V> R(Comparator<? super K> keyComparator, Comparator<? super V> valueComparator) {
        keyComparator.getClass();
        valueComparator.getClass();
        return new hb<>(keyComparator, valueComparator);
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void V(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Comparator<? super K> comparator = (Comparator) stream.readObject();
        Objects.requireNonNull(comparator);
        this.f82652k = comparator;
        Comparator<? super V> comparator2 = (Comparator) stream.readObject();
        Objects.requireNonNull(comparator2);
        this.f82653l = comparator2;
        C(new TreeMap(this.f82652k));
        w9.e(this, stream, stream.readInt());
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void W(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(T());
        stream.writeObject(W0());
        w9.j(this, stream);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean F4(@tb.a Object key, @tb.a Object value) {
        return super.F4(key, value);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean G3(@a9 Object key, Iterable values) {
        return super.G3(key, values);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.p, com.google.common.collect.m, com.google.common.collect.e
    /* JADX INFO: renamed from: I */
    public SortedSet<V> t() {
        return new TreeSet(this.f82653l);
    }

    @Override // com.google.common.collect.n, com.google.common.collect.p, com.google.common.collect.m, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public NavigableMap<K, Collection<V>> e() {
        return (NavigableMap) super.e();
    }

    @Override // com.google.common.collect.p, com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    @com.google.common.annotations.c
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public NavigableSet<V> v(@a9 K key) {
        return (NavigableSet) super.v((Object) key);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    @y5.a
    public /* bridge */ /* synthetic */ boolean S0(j8 multimap) {
        return super.S0(multimap);
    }

    @Deprecated
    public Comparator<? super K> T() {
        return this.f82652k;
    }

    @Override // com.google.common.collect.n, com.google.common.collect.h, com.google.common.collect.j8
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public NavigableSet<K> keySet() {
        return (NavigableSet) super.keySet();
    }

    @Override // com.google.common.collect.ia
    public Comparator<? super V> W0() {
        return this.f82653l;
    }

    @Override // com.google.common.collect.e, com.google.common.collect.h
    Map<K, Collection<V>> a() {
        return v();
    }

    @Override // com.google.common.collect.p, com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public /* bridge */ /* synthetic */ SortedSet b(@tb.a Object key) {
        return super.b(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.p, com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    @y5.a
    public /* bridge */ /* synthetic */ SortedSet c(@a9 Object key, Iterable values) {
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

    @Override // com.google.common.collect.m, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ Set entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.m, com.google.common.collect.h, com.google.common.collect.j8, com.google.common.collect.v7
    public boolean equals(@tb.a Object object) {
        return m8.g(this, object);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    @Override // com.google.common.collect.h
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.e
    Collection<V> u(@a9 K key) {
        if (key == 0) {
            T().compare(key, key);
        }
        return t();
    }

    @Override // com.google.common.collect.p, com.google.common.collect.e, com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.j8
    public /* bridge */ /* synthetic */ p8 z() {
        return super.z();
    }

    private hb(Comparator<? super K> keyComparator, Comparator<? super V> valueComparator, j8<? extends K, ? extends V> multimap) {
        this(keyComparator, valueComparator);
        S0(multimap);
    }
}