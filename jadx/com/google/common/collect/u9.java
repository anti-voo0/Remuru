package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: compiled from: ReverseOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class u9<T> extends z8<T> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f83420d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final z8<? super T> f83421c;

    u9(z8<? super T> forwardOrder) {
        forwardOrder.getClass();
        this.f83421c = forwardOrder;
    }

    @Override // com.google.common.collect.z8
    public <E extends T> E P(Iterable<E> iterable) {
        return (E) this.f83421c.W(iterable);
    }

    @Override // com.google.common.collect.z8
    public <E extends T> E Q(@a9 E e10, @a9 E e11) {
        return (E) this.f83421c.Z(e10, e11);
    }

    @Override // com.google.common.collect.z8
    public <E extends T> E R(@a9 E e10, @a9 E e11, @a9 E e12, E... eArr) {
        return (E) this.f83421c.a0(e10, e11, e12, eArr);
    }

    @Override // com.google.common.collect.z8
    public <E extends T> E V(Iterator<E> it) {
        return (E) this.f83421c.b0(it);
    }

    @Override // com.google.common.collect.z8
    public <E extends T> E W(Iterable<E> iterable) {
        return (E) this.f83421c.P(iterable);
    }

    @Override // com.google.common.collect.z8
    public <E extends T> E Z(@a9 E e10, @a9 E e11) {
        return (E) this.f83421c.Q(e10, e11);
    }

    @Override // com.google.common.collect.z8
    public <E extends T> E a0(@a9 E e10, @a9 E e11, @a9 E e12, E... eArr) {
        return (E) this.f83421c.R(e10, e11, e12, eArr);
    }

    @Override // com.google.common.collect.z8
    public <E extends T> E b0(Iterator<E> it) {
        return (E) this.f83421c.V(it);
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    public int compare(@a9 T a10, @a9 T b10) {
        return this.f83421c.compare(b10, a10);
    }

    @Override // java.util.Comparator
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof u9) {
            return this.f83421c.equals(((u9) object).f83421c);
        }
        return false;
    }

    public int hashCode() {
        return -this.f83421c.hashCode();
    }

    @Override // com.google.common.collect.z8
    public <S extends T> z8<S> l0() {
        return this.f83421c;
    }

    public String toString() {
        return this.f83421c + ".reverse()";
    }
}