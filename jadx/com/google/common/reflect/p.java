package com.google.common.reflect;

import java.util.Map;

/* JADX INFO: compiled from: TypeToInstanceMap.java */
/* JADX INFO: loaded from: classes4.dex */
@y5.f("Use ImmutableTypeToInstanceMap or MutableTypeToInstanceMap")
@d
public interface p<B> extends Map<q<? extends B>, B> {
    @tb.a
    <T extends B> T B1(q<T> type);

    @tb.a
    @y5.a
    <T extends B> T Q(Class<T> type, @k T value);

    @tb.a
    <T extends B> T c0(Class<T> type);

    @tb.a
    @y5.a
    <T extends B> T g4(q<T> type, @k T value);
}