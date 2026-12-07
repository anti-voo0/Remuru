package com.google.common.collect;

import com.google.common.collect.o7;

/* JADX INFO: compiled from: SingletonImmutableSet.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
final class z9<E> extends y6<E> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final transient E f83739i;

    z9(E element) {
        element.getClass();
        this.f83739i = element;
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6
    public k6<E> b() {
        return k6.J(this.f83739i);
    }

    @Override // com.google.common.collect.g6
    int c(Object[] dst, int offset) {
        dst[offset] = this.f83739i;
        return offset + 1;
    }

    @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object target) {
        return this.f83739i.equals(target);
    }

    @Override // com.google.common.collect.y6, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f83739i.hashCode();
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return false;
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
    /* JADX INFO: renamed from: l */
    public mb<E> iterator() {
        return new o7.p(this.f83739i);
    }

    @Override // com.google.common.collect.y6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return super.n();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return "[" + this.f83739i.toString() + ']';
    }
}