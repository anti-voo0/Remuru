package com.google.common.collect;

import com.google.common.collect.h7;
import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: RegularImmutableSortedMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
final class p9<E> extends h7<E> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long[] f83157m = {0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final h7<?> f83158n = new p9(s8.f83305e);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @com.google.common.annotations.e
    final transient q9<E> f83159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final transient long[] f83160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final transient int f83161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final transient int f83162l;

    p9(Comparator<? super E> comparator) {
        this.f83159i = i7.u0(comparator);
        this.f83160j = f83157m;
        this.f83161k = 0;
        this.f83162l = 0;
    }

    private int V0(int index) {
        long[] jArr = this.f83160j;
        int i10 = this.f83161k;
        return (int) (jArr[(i10 + index) + 1] - jArr[i10 + index]);
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.s6
    /* JADX INFO: renamed from: E */
    public y6 d() {
        return this.f83159i;
    }

    @Override // com.google.common.collect.s6
    p8.a<E> G(int index) {
        return new q8.k(this.f83159i.f83237l.get(index), V0(index));
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.fa
    /* JADX INFO: renamed from: S0 */
    public h7<E> t4(E lowerBound, x boundType) {
        q9<E> q9Var = this.f83159i;
        boundType.getClass();
        return W0(q9Var.b1(lowerBound, boundType == x.CLOSED), this.f83162l);
    }

    h7<E> W0(int from, int to) {
        com.google.common.base.j0.f0(from, to, this.f83162l);
        return from == to ? h7.v0(comparator()) : (from == 0 && to == this.f83162l) ? this : new p9(this.f83159i.Z0(from, to), this.f83160j, this.f83161k + from, to - from);
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.s6, com.google.common.collect.p8
    public NavigableSet d() {
        return this.f83159i;
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return G(0);
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return this.f83161k > 0 || this.f83162l < this.f83160j.length - 1;
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return G(this.f83162l - 1);
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.s6, com.google.common.collect.g6
    @com.google.common.annotations.d
    Object n() {
        return new h7.b(this);
    }

    @Override // com.google.common.collect.p8
    public int o4(@tb.a Object element) {
        int iIndexOf = this.f83159i.indexOf(element);
        if (iIndexOf >= 0) {
            return V0(iIndexOf);
        }
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public int size() {
        long[] jArr = this.f83160j;
        int i10 = this.f83161k;
        return com.google.common.primitives.l.A(jArr[this.f83162l + i10] - jArr[i10]);
    }

    @Override // com.google.common.collect.h7
    /* JADX INFO: renamed from: u0 */
    public i7<E> d() {
        return this.f83159i;
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.fa
    /* JADX INFO: renamed from: x0 */
    public h7<E> a2(E upperBound, x boundType) {
        q9<E> q9Var = this.f83159i;
        boundType.getClass();
        return W0(0, q9Var.a1(upperBound, boundType == x.CLOSED));
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.s6, com.google.common.collect.p8
    public Set d() {
        return this.f83159i;
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.s6, com.google.common.collect.p8
    public SortedSet d() {
        return this.f83159i;
    }

    p9(q9<E> elementSet, long[] cumulativeCounts, int offset, int length) {
        this.f83159i = elementSet;
        this.f83160j = cumulativeCounts;
        this.f83161k = offset;
        this.f83162l = length;
    }
}