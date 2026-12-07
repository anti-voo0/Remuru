package com.google.common.collect;

/* JADX INFO: compiled from: RegularImmutableAsList.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
class j9<E> extends d6<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g6<E> f82745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k6<? extends E> f82746g;

    j9(g6<E> delegate, k6<? extends E> delegateList) {
        this.f82745f = delegate;
        this.f82746g = delegateList;
    }

    @Override // com.google.common.collect.k6, java.util.List
    /* JADX INFO: renamed from: G */
    public nb<E> listIterator(int i10) {
        return this.f82746g.listIterator(i10);
    }

    @Override // com.google.common.collect.k6, com.google.common.collect.g6
    @com.google.common.annotations.c
    int c(Object[] dst, int offset) {
        return this.f82746g.c(dst, offset);
    }

    @Override // com.google.common.collect.g6
    @tb.a
    Object[] e() {
        return this.f82746g.e();
    }

    @Override // com.google.common.collect.g6
    int f() {
        return this.f82746g.f();
    }

    @Override // java.util.List
    public E get(int index) {
        return this.f82746g.get(index);
    }

    @Override // com.google.common.collect.g6
    int i() {
        return this.f82746g.i();
    }

    @Override // com.google.common.collect.d6, com.google.common.collect.k6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return super.n();
    }

    @Override // com.google.common.collect.d6
    g6<E> n0() {
        return this.f82745f;
    }

    k6<? extends E> o0() {
        return this.f82746g;
    }

    j9(g6<E> delegate, Object[] array, int size) {
        this(delegate, k6.q(array, size));
    }

    j9(g6<E> delegate, Object[] array) {
        this(delegate, k6.q(array, array.length));
    }
}