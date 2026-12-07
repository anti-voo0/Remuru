package com.google.common.collect;

/* JADX INFO: compiled from: RegularImmutableSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
final class o9<E> extends y6<E> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object[] f83124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final o9<Object> f83125o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @com.google.common.annotations.e
    final transient Object[] f83126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final transient int f83127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @com.google.common.annotations.e
    final transient Object[] f83128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final transient int f83129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final transient int f83130m;

    static {
        Object[] objArr = new Object[0];
        f83124n = objArr;
        f83125o = new o9<>(objArr, 0, objArr, 0, 0);
    }

    o9(Object[] elements, int hashCode, Object[] table, int mask, int size) {
        this.f83126i = elements;
        this.f83127j = hashCode;
        this.f83128k = table;
        this.f83129l = mask;
        this.f83130m = size;
    }

    @Override // com.google.common.collect.y6
    k6<E> G() {
        return k6.q(this.f83126i, this.f83130m);
    }

    @Override // com.google.common.collect.y6
    boolean I() {
        return true;
    }

    @Override // com.google.common.collect.g6
    int c(Object[] dst, int offset) {
        System.arraycopy(this.f83126i, 0, dst, offset, this.f83130m);
        return offset + this.f83130m;
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object target) {
        Object[] objArr = this.f83128k;
        if (target == null || objArr.length == 0) {
            return false;
        }
        int iD = b6.d(target);
        while (true) {
            int i10 = iD & this.f83129l;
            Object obj = objArr[i10];
            if (obj == null) {
                return false;
            }
            if (obj.equals(target)) {
                return true;
            }
            iD = i10 + 1;
        }
    }

    @Override // com.google.common.collect.g6
    Object[] e() {
        return this.f83126i;
    }

    @Override // com.google.common.collect.g6
    int f() {
        return this.f83130m;
    }

    @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f83127j;
    }

    @Override // com.google.common.collect.g6
    int i() {
        return 0;
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return false;
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    /* JADX INFO: renamed from: l */
    public mb<E> iterator() {
        return b().iterator();
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return super.n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f83130m;
    }
}