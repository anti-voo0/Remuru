package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: compiled from: RegularImmutableList.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
class l9<E> extends k6<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final k6<Object> f82850h = new l9(new Object[0], 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @com.google.common.annotations.e
    final transient Object[] f82851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int f82852g;

    l9(Object[] array, int size) {
        this.f82851f = array;
        this.f82852g = size;
    }

    @Override // com.google.common.collect.k6, com.google.common.collect.g6
    int c(Object[] dst, int dstOff) {
        System.arraycopy(this.f82851f, 0, dst, dstOff, this.f82852g);
        return dstOff + this.f82852g;
    }

    @Override // com.google.common.collect.g6
    Object[] e() {
        return this.f82851f;
    }

    @Override // com.google.common.collect.g6
    int f() {
        return this.f82852g;
    }

    @Override // java.util.List
    public E get(int i10) {
        com.google.common.base.j0.C(i10, this.f82852g);
        E e10 = (E) this.f82851f[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // com.google.common.collect.g6
    int i() {
        return 0;
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return false;
    }

    @Override // com.google.common.collect.k6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return super.n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f82852g;
    }
}