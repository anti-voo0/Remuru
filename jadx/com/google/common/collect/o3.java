package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: CompoundOrdering.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(serializable = true)
final class o3<T> extends z8<T> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f83090d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Comparator<? super T>[] f83091c;

    o3(Comparator<? super T> primary, Comparator<? super T> secondary) {
        this.f83091c = new Comparator[]{primary, secondary};
    }

    @Override // com.google.common.collect.z8, java.util.Comparator
    public int compare(@a9 T left, @a9 T right) {
        int i10 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.f83091c;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i10].compare(left, right);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof o3) {
            return Arrays.equals(this.f83091c, ((o3) object).f83091c);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f83091c);
    }

    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("Ordering.compound("), Arrays.toString(this.f83091c), ")");
    }

    o3(Iterable<? extends Comparator<? super T>> comparators) {
        this.f83091c = (Comparator[]) n7.R(comparators, new Comparator[0]);
    }
}