package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Multiset.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public interface p8<E> extends Collection<E> {

    /* JADX INFO: compiled from: Multiset.java */
    public interface a<E> {
        @a9
        E a();

        boolean equals(@tb.a Object o10);

        int getCount();

        int hashCode();

        String toString();
    }

    @y5.a
    int F1(@a9 E element, int occurrences);

    @y5.a
    int P2(@a9 E element, int count);

    @y5.a
    int P3(@y5.c("E") @tb.a Object element, int occurrences);

    @y5.a
    boolean U1(@a9 E element, int oldCount, int newCount);

    @y5.a
    boolean add(@a9 E element);

    boolean contains(@tb.a Object element);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> elements);

    Set<E> d();

    Set<a<E>> entrySet();

    boolean equals(@tb.a Object object);

    int hashCode();

    Iterator<E> iterator();

    int o4(@y5.c("E") @tb.a Object element);

    @y5.a
    boolean remove(@tb.a Object element);

    @y5.a
    boolean removeAll(Collection<?> c10);

    @y5.a
    boolean retainAll(Collection<?> c10);

    int size();

    String toString();
}