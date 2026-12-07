package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: ReverseNaturalOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class t9 extends z8<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final t9 f83322c = new t9();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f83323d = 0;

    private t9() {
    }

    private Object c1() {
        return f83322c;
    }

    @Override // com.google.common.collect.z8
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E V(Iterator<E> iterator) {
        return (E) s8.f83305e.b0(iterator);
    }

    @Override // com.google.common.collect.z8
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E Z(E a10, E b10) {
        return (E) s8.f83305e.Q(a10, b10);
    }

    @Override // com.google.common.collect.z8
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E a0(E a10, E b10, E c10, E... rest) {
        return (E) s8.f83305e.R(a10, b10, c10, rest);
    }

    @Override // com.google.common.collect.z8
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E W(Iterable<E> iterable) {
        return (E) s8.f83305e.P(iterable);
    }

    @Override // com.google.common.collect.z8
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E b0(Iterator<E> iterator) {
        return (E) s8.f83305e.V(iterator);
    }

    @Override // com.google.common.collect.z8
    public <S extends Comparable<?>> z8<S> l0() {
        return s8.f83305e;
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> left, Comparable<?> right) {
        left.getClass();
        if (left == right) {
            return 0;
        }
        return right.compareTo(left);
    }

    @Override // com.google.common.collect.z8
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E Q(E a10, E b10) {
        return (E) s8.f83305e.Z(a10, b10);
    }

    @Override // com.google.common.collect.z8
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E R(E a10, E b10, E c10, E... rest) {
        return (E) s8.f83305e.a0(a10, b10, c10, rest);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // com.google.common.collect.z8
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public <E extends Comparable<?>> E P(Iterable<E> iterable) {
        return (E) s8.f83305e.W(iterable);
    }
}