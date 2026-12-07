package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: compiled from: ObjectCountLinkedHashMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
class y8<K> extends x8<K> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f83602r = -2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @com.google.common.annotations.e
    transient long[] f83603o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private transient int f83604p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient int f83605q;

    y8() {
        this(3);
    }

    static <K> y8<K> F() {
        return new y8<>(3);
    }

    static <K> y8<K> G(int expectedSize) {
        return new y8<>(expectedSize);
    }

    private int H(int entry) {
        return (int) (this.f83603o[entry] >>> 32);
    }

    private int I(int entry) {
        return (int) this.f83603o[entry];
    }

    private void J(int entry, int pred) {
        long[] jArr = this.f83603o;
        jArr[entry] = (jArr[entry] & 4294967295L) | (((long) pred) << 32);
    }

    private void K(int pred, int succ) {
        if (pred == -2) {
            this.f83604p = succ;
        } else {
            L(pred, succ);
        }
        if (succ == -2) {
            this.f83605q = pred;
        } else {
            J(succ, pred);
        }
    }

    private void L(int entry, int succ) {
        long[] jArr = this.f83603o;
        jArr[entry] = (jArr[entry] & (-4294967296L)) | (((long) succ) & 4294967295L);
    }

    @Override // com.google.common.collect.x8
    public void a() {
        super.a();
        this.f83604p = -2;
        this.f83605q = -2;
    }

    @Override // com.google.common.collect.x8
    int f() {
        int i10 = this.f83604p;
        if (i10 == -2) {
            return -1;
        }
        return i10;
    }

    @Override // com.google.common.collect.x8
    void o(int expectedSize, float loadFactor) {
        super.o(expectedSize, loadFactor);
        this.f83604p = -2;
        this.f83605q = -2;
        long[] jArr = new long[expectedSize];
        this.f83603o = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.x8
    void p(int entryIndex, @a9 K key, int value, int hash) {
        super.p(entryIndex, key, value, hash);
        K(this.f83605q, entryIndex);
        K(entryIndex, -2);
    }

    @Override // com.google.common.collect.x8
    void q(int dstIndex) {
        int iD = D() - 1;
        K(H(dstIndex), (int) this.f83603o[dstIndex]);
        if (dstIndex < iD) {
            K(H(iD), dstIndex);
            K(dstIndex, (int) this.f83603o[iD]);
        }
        super.q(dstIndex);
    }

    @Override // com.google.common.collect.x8
    int t(int index) {
        int i10 = (int) this.f83603o[index];
        if (i10 == -2) {
            return -1;
        }
        return i10;
    }

    @Override // com.google.common.collect.x8
    int u(int oldNextIndex, int removedIndex) {
        return oldNextIndex == D() ? removedIndex : oldNextIndex;
    }

    @Override // com.google.common.collect.x8
    void z(int newCapacity) {
        super.z(newCapacity);
        long[] jArr = this.f83603o;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, newCapacity);
        this.f83603o = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, newCapacity, -1L);
    }

    y8(int expectedSize) {
        super(expectedSize, 1.0f);
    }

    y8(int expectedSize, float loadFactor) {
        super(expectedSize, loadFactor);
    }

    y8(x8<K> map) {
        o(map.D(), 1.0f);
        int iF = map.f();
        while (iF != -1) {
            v(map.j(iF), map.l(iF));
            iF = map.t(iF);
        }
    }
}