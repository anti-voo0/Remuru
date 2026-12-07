package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: CompactLinkedHashSet.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
class g3<E> extends d3<E> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f82597l = -2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @tb.a
    private transient int[] f82598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @tb.a
    private transient int[] f82599i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient int f82600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient int f82601k;

    g3() {
    }

    public static <E> g3<E> h0() {
        return new g3<>();
    }

    public static <E> g3<E> i0(Collection<? extends E> collection) {
        g3<E> g3Var = new g3<>(collection.size());
        g3Var.addAll(collection);
        return g3Var;
    }

    @SafeVarargs
    public static <E> g3<E> j0(E... elements) {
        g3<E> g3Var = new g3<>(elements.length);
        Collections.addAll(g3Var, elements);
        return g3Var;
    }

    public static <E> g3<E> l0(int expectedSize) {
        return new g3<>(expectedSize);
    }

    private int m0(int entry) {
        return n0()[entry] - 1;
    }

    private int[] n0() {
        int[] iArr = this.f82598h;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private int[] o0() {
        int[] iArr = this.f82599i;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private void p0(int entry, int pred) {
        n0()[entry] = pred + 1;
    }

    private void q0(int pred, int succ) {
        if (pred == -2) {
            this.f82600j = succ;
        } else {
            r0(pred, succ);
        }
        if (succ == -2) {
            this.f82601k = pred;
        } else {
            p0(succ, pred);
        }
    }

    private void r0(int entry, int succ) {
        o0()[entry] = succ + 1;
    }

    @Override // com.google.common.collect.d3
    void E(int expectedSize) {
        super.E(expectedSize);
        this.f82600j = -2;
        this.f82601k = -2;
    }

    @Override // com.google.common.collect.d3
    void F(int entryIndex, @a9 E object, int hash, int mask) {
        super.F(entryIndex, object, hash, mask);
        q0(this.f82601k, entryIndex);
        q0(entryIndex, -2);
    }

    @Override // com.google.common.collect.d3
    void I(int dstIndex, int mask) {
        int size = size() - 1;
        super.I(dstIndex, mask);
        q0(m0(dstIndex), x(dstIndex));
        if (dstIndex < size) {
            q0(m0(size), dstIndex);
            q0(dstIndex, x(size));
        }
        n0()[size] = 0;
        o0()[size] = 0;
    }

    @Override // com.google.common.collect.d3
    void T(int newCapacity) {
        super.T(newCapacity);
        this.f82598h = Arrays.copyOf(n0(), newCapacity);
        this.f82599i = Arrays.copyOf(o0(), newCapacity);
    }

    @Override // com.google.common.collect.d3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (J()) {
            return;
        }
        this.f82600j = -2;
        this.f82601k = -2;
        int[] iArr = this.f82598h;
        if (iArr != null && this.f82599i != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.f82599i, 0, size(), 0);
        }
        super.clear();
    }

    @Override // com.google.common.collect.d3
    int e(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove >= size() ? indexRemoved : indexBeforeRemove;
    }

    @Override // com.google.common.collect.d3
    int f() {
        int iF = super.f();
        this.f82598h = new int[iF];
        this.f82599i = new int[iF];
        return iF;
    }

    @Override // com.google.common.collect.d3
    @y5.a
    Set<E> i() {
        Set<E> setI = super.i();
        this.f82598h = null;
        this.f82599i = null;
        return setI;
    }

    @Override // com.google.common.collect.d3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return w8.l(this);
    }

    @Override // com.google.common.collect.d3
    int w() {
        return this.f82600j;
    }

    @Override // com.google.common.collect.d3
    int x(int entry) {
        return o0()[entry] - 1;
    }

    g3(int expectedSize) {
        super(expectedSize);
    }

    @Override // com.google.common.collect.d3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) w8.m(this, tArr);
    }
}