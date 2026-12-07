package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Table.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@y5.f("Use ImmutableTable, HashBasedTable, or another implementation")
@com.google.common.annotations.b
public interface na<R, C, V> {

    /* JADX INFO: compiled from: Table.java */
    public interface a<R, C, V> {
        @a9
        C a();

        @a9
        R b();

        boolean equals(@tb.a Object obj);

        @a9
        V getValue();

        int hashCode();
    }

    void A3(na<? extends R, ? extends C, ? extends V> table);

    Map<C, V> I4(@a9 R rowKey);

    Set<a<R, C, V>> U3();

    void clear();

    boolean contains(@y5.c("R") @tb.a Object rowKey, @y5.c("C") @tb.a Object columnKey);

    boolean containsValue(@y5.c("V") @tb.a Object value);

    boolean equals(@tb.a Object obj);

    @tb.a
    V get(@y5.c("R") @tb.a Object rowKey, @y5.c("C") @tb.a Object columnKey);

    int hashCode();

    boolean isEmpty();

    Map<C, Map<R, V>> m1();

    Map<R, Map<C, V>> o();

    @tb.a
    @y5.a
    V remove(@y5.c("R") @tb.a Object rowKey, @y5.c("C") @tb.a Object columnKey);

    int size();

    Set<R> t();

    Map<R, V> u1(@a9 C columnKey);

    Set<C> u4();

    boolean v0(@y5.c("C") @tb.a Object columnKey);

    Collection<V> values();

    boolean w4(@y5.c("R") @tb.a Object rowKey);

    @tb.a
    @y5.a
    V y1(@a9 R rowKey, @a9 C columnKey, @a9 V value);
}