package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: SortedIterables.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class ca {
    private ca() {
    }

    public static <E> Comparator<? super E> a(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        return comparator == null ? s8.f83305e : comparator;
    }

    public static boolean b(Comparator<?> comparator, Iterable<?> elements) {
        Comparator comparator2;
        comparator.getClass();
        elements.getClass();
        if (elements instanceof SortedSet) {
            comparator2 = ((SortedSet) elements).comparator();
            if (comparator2 == null) {
                comparator2 = s8.f83305e;
            }
        } else {
            if (!(elements instanceof ba)) {
                return false;
            }
            comparator2 = ((ba) elements).comparator();
        }
        return comparator.equals(comparator2);
    }
}