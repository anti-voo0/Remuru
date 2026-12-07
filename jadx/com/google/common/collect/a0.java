package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: ClassToInstanceMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@y5.f("Use ImmutableClassToInstanceMap or MutableClassToInstanceMap")
@com.google.common.annotations.b
public interface a0<B> extends Map<Class<? extends B>, B> {
    @tb.a
    @y5.a
    <T extends B> T Q(Class<T> type, @a9 T value);

    @tb.a
    <T extends B> T c0(Class<T> type);
}