package com.google.common.collect;

import java.util.Set;

/* JADX INFO: compiled from: LinkedHashMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public final class t7<E> extends f<E> {
    t7(int distinctElements) {
        super(distinctElements);
    }

    public static <E> t7<E> o() {
        return new t7<>(3);
    }

    public static <E> t7<E> q(int distinctElements) {
        return new t7<>(distinctElements);
    }

    public static <E> t7<E> s(Iterable<? extends E> elements) {
        t7<E> t7Var = new t7<>(q8.l(elements));
        n7.a(t7Var, elements);
        return t7Var;
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.p8
    public /* bridge */ /* synthetic */ boolean contains(@tb.a Object element) {
        return super.contains(element);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    public /* bridge */ /* synthetic */ Set d() {
        return super.d();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.p8
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.f
    x8<E> l(int distinctElements) {
        return new y8(distinctElements);
    }
}