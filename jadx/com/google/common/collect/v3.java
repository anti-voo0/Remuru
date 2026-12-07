package com.google.common.collect;

import com.google.common.collect.h7;
import com.google.common.collect.p8;

/* JADX INFO: compiled from: DescendingImmutableSortedMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
final class v3<E> extends h7<E> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient h7<E> f83425i;

    v3(h7<E> forward) {
        this.f83425i = forward;
    }

    @Override // com.google.common.collect.s6
    p8.a<E> G(int index) {
        return this.f83425i.entrySet().b().f0().get(index);
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.fa
    public fa K1() {
        return this.f83425i;
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.fa
    /* JADX INFO: renamed from: S0 */
    public h7<E> t4(E lowerBound, x boundType) {
        return this.f83425i.a2(lowerBound, boundType).K1();
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> firstEntry() {
        return this.f83425i.lastEntry();
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return this.f83425i.j();
    }

    @Override // com.google.common.collect.fa
    @tb.a
    public p8.a<E> lastEntry() {
        return this.f83425i.firstEntry();
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.s6, com.google.common.collect.g6
    @com.google.common.annotations.d
    Object n() {
        return new h7.b(this);
    }

    @Override // com.google.common.collect.p8
    public int o4(@tb.a Object element) {
        return this.f83425i.o4(element);
    }

    @Override // com.google.common.collect.h7
    /* JADX INFO: renamed from: s0 */
    public h7<E> K1() {
        return this.f83425i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public int size() {
        return this.f83425i.size();
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.s6, com.google.common.collect.p8
    /* JADX INFO: renamed from: u0 */
    public i7<E> d() {
        return this.f83425i.d().descendingSet();
    }

    @Override // com.google.common.collect.h7, com.google.common.collect.fa
    /* JADX INFO: renamed from: x0 */
    public h7<E> a2(E upperBound, x boundType) {
        return this.f83425i.t4(upperBound, boundType).K1();
    }
}