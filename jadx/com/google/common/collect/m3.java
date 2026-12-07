package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: compiled from: Comparators.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
public final class m3 {
    private m3() {
    }

    @c6
    public static <T> Collector<T, ?, List<T>> b(int k10, Comparator<? super T> comparator) {
        return e(k10, comparator.reversed());
    }

    public static <T> boolean c(Iterable<? extends T> iterable, Comparator<T> comparator) {
        comparator.getClass();
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public static <T> boolean d(Iterable<? extends T> iterable, Comparator<T> comparator) {
        comparator.getClass();
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    @c6
    public static <T> Collector<T, ?, List<T>> e(final int k10, final Comparator<? super T> comparator) {
        a3.b(k10, "k");
        comparator.getClass();
        return Collector.of(new Supplier() { // from class: com.google.common.collect.i3
            @Override // java.util.function.Supplier
            public final Object get() {
                return cb.e(k10, comparator);
            }
        }, new j3(), new k3(), new l3(), Collector.Characteristics.UNORDERED);
    }

    public static <T, S extends T> Comparator<Iterable<S>> f(Comparator<T> comparator) {
        comparator.getClass();
        return new q7(comparator);
    }

    public static <T extends Comparable<? super T>> T g(T a10, T b10) {
        return a10.compareTo(b10) >= 0 ? a10 : b10;
    }

    @a9
    public static <T> T h(@a9 T a10, @a9 T b10, Comparator<? super T> comparator) {
        return comparator.compare(a10, b10) >= 0 ? a10 : b10;
    }

    public static <T extends Comparable<? super T>> T i(T a10, T b10) {
        return a10.compareTo(b10) <= 0 ? a10 : b10;
    }

    @a9
    public static <T> T j(@a9 T a10, @a9 T b10, Comparator<? super T> comparator) {
        return comparator.compare(a10, b10) <= 0 ? a10 : b10;
    }
}