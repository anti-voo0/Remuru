package com.google.common.collect;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: AllEqualOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class r extends z8<Object> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final r f83242c = new r();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f83243d = 0;

    r() {
    }

    private Object o0() {
        return f83242c;
    }

    @Override // com.google.common.collect.z8
    public <E> k6<E> C(Iterable<E> iterable) {
        return k6.x(iterable);
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    public int compare(@tb.a Object left, @tb.a Object right) {
        return 0;
    }

    @Override // com.google.common.collect.z8
    public <S> z8<S> l0() {
        return this;
    }

    @Override // com.google.common.collect.z8
    public <E> List<E> m0(Iterable<E> iterable) {
        return w7.r(iterable);
    }

    public String toString() {
        return "Ordering.allEqual()";
    }
}