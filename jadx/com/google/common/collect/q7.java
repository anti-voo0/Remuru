package com.google.common.collect;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: LexicographicalOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class q7<T> extends z8<Iterable<T>> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f83197d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Comparator<? super T> f83198c;

    q7(Comparator<? super T> elementOrder) {
        this.f83198c = elementOrder;
    }

    @Override // java.util.Comparator
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof q7) {
            return this.f83198c.equals(((q7) object).f83198c);
        }
        return false;
    }

    public int hashCode() {
        return this.f83198c.hashCode() ^ 2075626741;
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public int compare(Iterable<T> leftIterable, Iterable<T> rightIterable) {
        Iterator<T> it = leftIterable.iterator();
        Iterator<T> it2 = rightIterable.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext()) {
                return 1;
            }
            int iCompare = this.f83198c.compare(it.next(), it2.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return it2.hasNext() ? -1 : 0;
    }

    public String toString() {
        return this.f83198c + ".lexicographical()";
    }
}