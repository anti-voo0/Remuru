package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: compiled from: NullsFirstOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class u8<T> extends z8<T> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f83418d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final z8<? super T> f83419c;

    u8(z8<? super T> ordering) {
        this.f83419c = ordering;
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    public int compare(@tb.a T left, @tb.a T right) {
        if (left == right) {
            return 0;
        }
        if (left == null) {
            return -1;
        }
        if (right == null) {
            return 1;
        }
        return this.f83419c.compare(left, right);
    }

    @Override // com.google.common.collect.z8
    public <S extends T> z8<S> d0() {
        return this;
    }

    @Override // com.google.common.collect.z8
    public <S extends T> z8<S> e0() {
        return this.f83419c.e0();
    }

    @Override // java.util.Comparator
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof u8) {
            return this.f83419c.equals(((u8) object).f83419c);
        }
        return false;
    }

    public int hashCode() {
        return this.f83419c.hashCode() ^ 957692532;
    }

    @Override // com.google.common.collect.z8
    public <S extends T> z8<S> l0() {
        return this.f83419c.l0().e0();
    }

    public String toString() {
        return this.f83419c + ".nullsFirst()";
    }
}