package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: MapDifference.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@y5.f("Use Maps.difference")
@com.google.common.annotations.b
public interface x7<K, V> {

    /* JADX INFO: compiled from: MapDifference.java */
    @y5.f("Use Maps.difference")
    public interface a<V> {
        @a9
        V a();

        @a9
        V b();

        boolean equals(@tb.a Object other);

        int hashCode();
    }

    Map<K, a<V>> a();

    Map<K, V> b();

    Map<K, V> c();

    Map<K, V> d();

    boolean e();

    boolean equals(@tb.a Object object);

    int hashCode();
}