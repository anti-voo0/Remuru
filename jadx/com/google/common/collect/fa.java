package com.google.common.collect;

import com.google.common.collect.p8;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: compiled from: SortedMultiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true)
public interface fa<E> extends ga<E>, ba<E> {
    fa<E> K1();

    fa<E> N3(@a9 E lowerBound, x lowerBoundType, @a9 E upperBound, x upperBoundType);

    fa<E> a2(@a9 E upperBound, x boundType);

    @Override // com.google.common.collect.ba
    Comparator<? super E> comparator();

    @Override // com.google.common.collect.ga, com.google.common.collect.p8
    NavigableSet<E> d();

    @Override // com.google.common.collect.p8
    Set<p8.a<E>> entrySet();

    @tb.a
    p8.a<E> firstEntry();

    @Override // com.google.common.collect.p8, java.util.Collection, java.lang.Iterable
    Iterator<E> iterator();

    @tb.a
    p8.a<E> lastEntry();

    @tb.a
    p8.a<E> pollFirstEntry();

    @tb.a
    p8.a<E> pollLastEntry();

    fa<E> t4(@a9 E lowerBound, x boundType);
}