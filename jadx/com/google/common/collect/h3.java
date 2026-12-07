package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: ComparatorOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class h3<T> extends z8<T> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f82633d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Comparator<T> f82634c;

    h3(Comparator<T> comparator) {
        comparator.getClass();
        this.f82634c = comparator;
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    public int compare(@a9 T a10, @a9 T b10) {
        return this.f82634c.compare(a10, b10);
    }

    @Override // java.util.Comparator
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof h3) {
            return this.f82634c.equals(((h3) object).f82634c);
        }
        return false;
    }

    public int hashCode() {
        return this.f82634c.hashCode();
    }

    public String toString() {
        return this.f82634c.toString();
    }
}