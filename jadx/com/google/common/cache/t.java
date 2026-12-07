package com.google.common.cache;

import com.google.common.cache.m;

/* JADX INFO: compiled from: ReferenceEntry.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@h
interface t<K, V> {
    @tb.a
    t<K, V> F();

    int G();

    @tb.a
    m.a0<K, V> H();

    void I(t<K, V> previous);

    t<K, V> J();

    void K(m.a0<K, V> valueReference);

    long L();

    void M(long time);

    void N(long time);

    t<K, V> O();

    t<K, V> P();

    t<K, V> Q();

    long R();

    void S(t<K, V> next);

    void T(t<K, V> next);

    void U(t<K, V> previous);

    @tb.a
    K getKey();
}