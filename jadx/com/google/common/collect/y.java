package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: ByFunctionOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class y<F, T> extends z8<F> implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f83561e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.common.base.t<F, ? extends T> f83562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final z8<T> f83563d;

    y(com.google.common.base.t<F, ? extends T> function, z8<T> ordering) {
        function.getClass();
        this.f83562c = function;
        ordering.getClass();
        this.f83563d = ordering;
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    public int compare(@a9 F f10, @a9 F f11) {
        return this.f83563d.compare((T) this.f83562c.apply(f10), (T) this.f83562c.apply(f11));
    }

    @Override // java.util.Comparator
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof y) {
            y yVar = (y) object;
            if (this.f83562c.equals(yVar.f83562c) && this.f83563d.equals(yVar.f83563d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f83562c, this.f83563d});
    }

    public String toString() {
        return this.f83563d + ".onResultOf(" + this.f83562c + ")";
    }
}