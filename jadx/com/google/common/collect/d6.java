package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: ImmutableAsList.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
abstract class d6<E> extends k6<E> {

    /* JADX INFO: compiled from: ImmutableAsList.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    static class a implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f82494b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g6<?> f82495a;

        a(g6<?> collection) {
            this.f82495a = collection;
        }

        Object a() {
            return this.f82495a.b();
        }
    }

    d6() {
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private void m(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.k6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object target) {
        return n0().contains(target);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return n0().isEmpty();
    }

    @Override // com.google.common.collect.g6
    boolean j() {
        return n0().j();
    }

    @Override // com.google.common.collect.k6, com.google.common.collect.g6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object n() {
        return new a(n0());
    }

    abstract g6<E> n0();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return n0().size();
    }
}