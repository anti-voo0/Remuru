package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: CompactLinkedHashMap.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
@com.google.common.annotations.d
class f3<K, V> extends c3<K, V> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f82572q = -2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    transient long[] f82573m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private transient int f82574n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private transient int f82575o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f82576p;

    f3() {
        this(3, false);
    }

    public static <K, V> f3<K, V> h0() {
        return new f3<>();
    }

    public static <K, V> f3<K, V> i0(int expectedSize) {
        return new f3<>(expectedSize, false);
    }

    private int j0(int entry) {
        return ((int) (l0()[entry] >>> 32)) - 1;
    }

    private long k0(int i10) {
        return l0()[i10];
    }

    private long[] l0() {
        long[] jArr = this.f82573m;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    private void m0(int i10, long value) {
        l0()[i10] = value;
    }

    private void n0(int entry, int pred) {
        m0(entry, (l0()[entry] & 4294967295L) | (((long) (pred + 1)) << 32));
    }

    private void o0(int pred, int succ) {
        if (pred == -2) {
            this.f82574n = succ;
        } else {
            p0(pred, succ);
        }
        if (succ == -2) {
            this.f82575o = pred;
        } else {
            n0(succ, pred);
        }
    }

    private void p0(int entry, int succ) {
        m0(entry, (l0()[entry] & (-4294967296L)) | (((long) (succ + 1)) & 4294967295L));
    }

    @Override // com.google.common.collect.c3
    int B() {
        return this.f82574n;
    }

    @Override // com.google.common.collect.c3
    int C(int entry) {
        return ((int) l0()[entry]) - 1;
    }

    @Override // com.google.common.collect.c3
    void G(int expectedSize) {
        super.G(expectedSize);
        this.f82574n = -2;
        this.f82575o = -2;
    }

    @Override // com.google.common.collect.c3
    void H(int entryIndex, @a9 K key, @a9 V value, int hash, int mask) {
        super.H(entryIndex, key, value, hash, mask);
        o0(this.f82575o, entryIndex);
        o0(entryIndex, -2);
    }

    @Override // com.google.common.collect.c3
    void K(int dstIndex, int mask) {
        int size = size() - 1;
        super.K(dstIndex, mask);
        o0(j0(dstIndex), C(dstIndex));
        if (dstIndex < size) {
            o0(j0(size), dstIndex);
            o0(dstIndex, C(size));
        }
        m0(size, 0L);
    }

    @Override // com.google.common.collect.c3
    void U(int newCapacity) {
        super.U(newCapacity);
        this.f82573m = Arrays.copyOf(l0(), newCapacity);
    }

    @Override // com.google.common.collect.c3, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (L()) {
            return;
        }
        this.f82574n = -2;
        this.f82575o = -2;
        long[] jArr = this.f82573m;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.c3
    void o(int index) {
        if (this.f82576p) {
            o0(j0(index), C(index));
            o0(this.f82575o, index);
            o0(index, -2);
            E();
        }
    }

    @Override // com.google.common.collect.c3
    int p(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove >= size() ? indexRemoved : indexBeforeRemove;
    }

    @Override // com.google.common.collect.c3
    int q() {
        int iQ = super.q();
        this.f82573m = new long[iQ];
        return iQ;
    }

    @Override // com.google.common.collect.c3
    @y5.a
    Map<K, V> r() {
        Map<K, V> mapR = super.r();
        this.f82573m = null;
        return mapR;
    }

    @Override // com.google.common.collect.c3
    Map<K, V> u(int tableSize) {
        return new LinkedHashMap(tableSize, 1.0f, this.f82576p);
    }

    f3(int expectedSize) {
        this(expectedSize, false);
    }

    f3(int expectedSize, boolean accessOrder) {
        super(expectedSize);
        this.f82576p = accessOrder;
    }
}