package com.google.common.collect;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TopKSelector.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class cb<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f82472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparator<? super T> f82473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T[] f82474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @tb.a
    private T f82476e;

    private cb(Comparator<? super T> comparator, int i10) {
        com.google.common.base.j0.F(comparator, "comparator");
        this.f82473b = comparator;
        this.f82472a = i10;
        com.google.common.base.j0.k(i10 >= 0, "k (%s) must be >= 0", i10);
        com.google.common.base.j0.k(i10 <= 1073741823, "k (%s) must be <= Integer.MAX_VALUE / 2", i10);
        this.f82474c = (T[]) new Object[com.google.common.math.f.d(i10, 2)];
        this.f82475d = 0;
        this.f82476e = null;
    }

    public static <T extends Comparable<? super T>> cb<T> b(int k10) {
        return c(k10, s8.f83305e);
    }

    public static <T> cb<T> c(int k10, Comparator<? super T> comparator) {
        return new cb<>(z8.v(comparator).l0(), k10);
    }

    public static <T extends Comparable<? super T>> cb<T> d(int k10) {
        return new cb<>(s8.f83305e, k10);
    }

    public static <T> cb<T> e(int k10, Comparator<? super T> comparator) {
        return new cb<>(comparator, k10);
    }

    private int i(int i10, int i11, int i12) {
        T[] tArr = this.f82474c;
        T t10 = tArr[i12];
        tArr[i12] = tArr[i11];
        int i13 = i10;
        while (i10 < i11) {
            if (this.f82473b.compare(this.f82474c[i10], t10) < 0) {
                j(i13, i10);
                i13++;
            }
            i10++;
        }
        T[] tArr2 = this.f82474c;
        tArr2[i11] = tArr2[i13];
        tArr2[i13] = t10;
        return i13;
    }

    private void j(int i10, int j10) {
        T[] tArr = this.f82474c;
        T t10 = tArr[i10];
        tArr[i10] = tArr[j10];
        tArr[j10] = t10;
    }

    private void l() {
        int i10 = (this.f82472a * 2) - 1;
        int iP = com.google.common.math.f.p(i10, RoundingMode.CEILING) * 3;
        int iMax = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (iMax >= i10) {
                break;
            }
            int i13 = i(iMax, i10, ((iMax + i10) + 1) >>> 1);
            int i14 = this.f82472a;
            if (i13 <= i14) {
                if (i13 >= i14) {
                    break;
                }
                iMax = Math.max(i13, iMax + 1);
                i12 = i13;
            } else {
                i10 = i13 - 1;
            }
            i11++;
            if (i11 >= iP) {
                Arrays.sort(this.f82474c, iMax, i10 + 1, this.f82473b);
                break;
            }
        }
        this.f82475d = this.f82472a;
        this.f82476e = this.f82474c[i12];
        while (true) {
            i12++;
            if (i12 >= this.f82472a) {
                return;
            }
            if (this.f82473b.compare(this.f82474c[i12], this.f82476e) > 0) {
                this.f82476e = this.f82474c[i12];
            }
        }
    }

    cb<T> a(cb<T> other) {
        for (int i10 = 0; i10 < other.f82475d; i10++) {
            f(other.f82474c[i10]);
        }
        return this;
    }

    public void f(@a9 T t10) {
        int i10 = this.f82472a;
        if (i10 == 0) {
            return;
        }
        int i11 = this.f82475d;
        if (i11 == 0) {
            this.f82474c[0] = t10;
            this.f82476e = t10;
            this.f82475d = 1;
            return;
        }
        if (i11 < i10) {
            T[] tArr = this.f82474c;
            this.f82475d = i11 + 1;
            tArr[i11] = t10;
            if (this.f82473b.compare(t10, this.f82476e) > 0) {
                this.f82476e = t10;
                return;
            }
            return;
        }
        if (this.f82473b.compare(t10, this.f82476e) < 0) {
            T[] tArr2 = this.f82474c;
            int i12 = this.f82475d;
            int i13 = i12 + 1;
            this.f82475d = i13;
            tArr2[i12] = t10;
            if (i13 == this.f82472a * 2) {
                l();
            }
        }
    }

    public void g(Iterable<? extends T> elements) {
        h(elements.iterator());
    }

    public void h(Iterator<? extends T> elements) {
        while (elements.hasNext()) {
            f(elements.next());
        }
    }

    public List<T> k() {
        T[] tArr = this.f82474c;
        Arrays.sort(tArr, 0, this.f82475d, this.f82473b);
        int i10 = this.f82475d;
        int i11 = this.f82472a;
        if (i10 > i11) {
            T[] tArr2 = this.f82474c;
            Arrays.fill(tArr2, i11, tArr2.length, (Object) null);
            int i12 = this.f82472a;
            this.f82475d = i12;
            this.f82476e = this.f82474c[i12 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(tArr, this.f82475d)));
    }
}