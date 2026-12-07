package com.google.common.collect;

import java.util.Set;

/* JADX INFO: compiled from: HashMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
public final class a6<E> extends f<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static final long f82296f = 0;

    a6(int distinctElements) {
        super(distinctElements);
    }

    public static <E> a6<E> o() {
        return new a6<>(3);
    }

    public static <E> a6<E> q(int distinctElements) {
        return new a6<>(distinctElements);
    }

    public static <E> a6<E> s(Iterable<? extends E> elements) {
        a6<E> a6Var = new a6<>(q8.l(elements));
        n7.a(a6Var, elements);
        return a6Var;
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
        return new x8<>(distinctElements);
    }
}