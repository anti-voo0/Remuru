package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: NaturalOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class s8 extends z8<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final s8 f83305e = new s8();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f83306f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient z8<Comparable<?>> f83307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient z8<Comparable<?>> f83308d;

    private s8() {
    }

    private Object p0() {
        return f83305e;
    }

    @Override // com.google.common.collect.z8
    public <S extends Comparable<?>> z8<S> d0() {
        z8<S> z8Var = (z8<S>) this.f83307c;
        if (z8Var != null) {
            return z8Var;
        }
        u8 u8Var = new u8(this);
        this.f83307c = u8Var;
        return u8Var;
    }

    @Override // com.google.common.collect.z8
    public <S extends Comparable<?>> z8<S> e0() {
        z8<S> z8Var = (z8<S>) this.f83308d;
        if (z8Var != null) {
            return z8Var;
        }
        v8 v8Var = new v8(this);
        this.f83308d = v8Var;
        return v8Var;
    }

    @Override // com.google.common.collect.z8
    public <S extends Comparable<?>> z8<S> l0() {
        return t9.f83322c;
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable<?> left, Comparable<?> right) {
        left.getClass();
        right.getClass();
        return left.compareTo(right);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}