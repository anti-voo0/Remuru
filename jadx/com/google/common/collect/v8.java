package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: NullsLastOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class v8<T> extends z8<T> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f83426d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final z8<? super T> f83427c;

    v8(z8<? super T> ordering) {
        this.f83427c = ordering;
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    public int compare(@tb.a T left, @tb.a T right) {
        if (left == right) {
            return 0;
        }
        if (left == null) {
            return 1;
        }
        if (right == null) {
            return -1;
        }
        return this.f83427c.compare(left, right);
    }

    @Override // com.google.common.collect.z8
    public <S extends T> z8<S> d0() {
        return this.f83427c.d0();
    }

    @Override // com.google.common.collect.z8
    public <S extends T> z8<S> e0() {
        return this;
    }

    @Override // java.util.Comparator
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof v8) {
            return this.f83427c.equals(((v8) object).f83427c);
        }
        return false;
    }

    public int hashCode() {
        return this.f83427c.hashCode() ^ (-921210296);
    }

    @Override // com.google.common.collect.z8
    public <S extends T> z8<S> l0() {
        return this.f83427c.l0().d0();
    }

    public String toString() {
        return this.f83427c + ".nullsLast()";
    }
}