package com.google.common.collect;

import com.google.common.collect.z8;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: ExplicitOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class h4<T> extends z8<T> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f82635d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final m6<T, Integer> f82636c;

    h4(List<T> valuesInOrder) {
        this(a8.Q(valuesInOrder));
    }

    private int o0(T value) {
        Integer num = this.f82636c.get(value);
        if (num != null) {
            return num.intValue();
        }
        throw new z8.c(value);
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    public int compare(T left, T right) {
        return o0(left) - o0(right);
    }

    @Override // java.util.Comparator
    public boolean equals(@tb.a Object object) {
        if (object instanceof h4) {
            return this.f82636c.equals(((h4) object).f82636c);
        }
        return false;
    }

    public int hashCode() {
        return this.f82636c.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.f82636c.keySet() + ")";
    }

    h4(m6<T, Integer> rankMap) {
        this.f82636c = rankMap;
    }
}