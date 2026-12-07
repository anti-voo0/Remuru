package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ImmutableDoubleArray.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@y5.j
@com.google.common.annotations.b
public final class i implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final i f84607d = new i(new double[0], 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f84608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f84609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f84610c;

    /* JADX INFO: compiled from: ImmutableDoubleArray.java */
    static class b extends AbstractList<Double> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i f84611a;

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double get(int index) {
            return Double.valueOf(this.f84611a.m(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tb.a Object target) {
            return indexOf(target) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@tb.a Object object) {
            if (object instanceof b) {
                return this.f84611a.equals(((b) object).f84611a);
            }
            if (!(object instanceof List)) {
                return false;
            }
            List list = (List) object;
            if (size() != list.size()) {
                return false;
            }
            int i10 = this.f84611a.f84609b;
            for (Object obj : list) {
                if (obj instanceof Double) {
                    int i11 = i10 + 1;
                    if (i.e(this.f84611a.f84608a[i10], ((Double) obj).doubleValue())) {
                        i10 = i11;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f84611a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tb.a Object target) {
            if (target instanceof Double) {
                return this.f84611a.n(((Double) target).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tb.a Object target) {
            if (target instanceof Double) {
                return this.f84611a.q(((Double) target).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f84611a.r();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int fromIndex, int toIndex) {
            return this.f84611a.B(fromIndex, toIndex).f();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f84611a.toString();
        }

        private b(i parent) {
            this.f84611a = parent;
        }
    }

    /* JADX INFO: compiled from: ImmutableDoubleArray.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double[] f84612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84613b = 0;

        c(int initialCapacity) {
            this.f84612a = new double[initialCapacity];
        }

        private void g(int numberToAdd) {
            int i10 = this.f84613b + numberToAdd;
            double[] dArr = this.f84612a;
            if (i10 > dArr.length) {
                this.f84612a = Arrays.copyOf(dArr, h(dArr.length, i10));
            }
        }

        private static int h(int oldCapacity, int minCapacity) {
            if (minCapacity < 0) {
                throw new AssertionError("cannot store more than MAX_VALUE elements");
            }
            int iHighestOneBit = oldCapacity + (oldCapacity >> 1) + 1;
            if (iHighestOneBit < minCapacity) {
                iHighestOneBit = Integer.highestOneBit(minCapacity - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        @y5.a
        public c a(double value) {
            g(1);
            double[] dArr = this.f84612a;
            int i10 = this.f84613b;
            dArr[i10] = value;
            this.f84613b = i10 + 1;
            return this;
        }

        @y5.a
        public c b(i values) {
            g(values.r());
            System.arraycopy(values.f84608a, values.f84609b, this.f84612a, this.f84613b, values.r());
            this.f84613b = values.r() + this.f84613b;
            return this;
        }

        @y5.a
        public c c(Iterable<Double> values) {
            if (values instanceof Collection) {
                d((Collection) values);
                return this;
            }
            Iterator<Double> it = values.iterator();
            while (it.hasNext()) {
                a(it.next().doubleValue());
            }
            return this;
        }

        @y5.a
        public c d(Collection<Double> values) {
            g(values.size());
            for (Double d10 : values) {
                double[] dArr = this.f84612a;
                int i10 = this.f84613b;
                this.f84613b = i10 + 1;
                dArr[i10] = d10.doubleValue();
            }
            return this;
        }

        @y5.a
        public c e(double[] values) {
            g(values.length);
            System.arraycopy(values, 0, this.f84612a, this.f84613b, values.length);
            this.f84613b += values.length;
            return this;
        }

        public i f() {
            int i10 = this.f84613b;
            return i10 == 0 ? i.f84607d : new i(this.f84612a, 0, i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(double a10, double b10) {
        return Double.doubleToLongBits(a10) == Double.doubleToLongBits(b10);
    }

    public static c g() {
        return new c(10);
    }

    public static c h(int initialCapacity) {
        j0.k(initialCapacity >= 0, "Invalid initialCapacity: %s", initialCapacity);
        return new c(initialCapacity);
    }

    public static i j(Iterable<Double> values) {
        if (values instanceof Collection) {
            return k((Collection) values);
        }
        c cVarG = g();
        cVarG.c(values);
        return cVarG.f();
    }

    public static i k(Collection<Double> values) {
        return values.isEmpty() ? f84607d : new i(d.C(values));
    }

    public static i l(double[] values) {
        return values.length == 0 ? f84607d : new i(Arrays.copyOf(values, values.length));
    }

    private boolean p() {
        return this.f84609b > 0 || this.f84610c < this.f84608a.length;
    }

    public static i s() {
        return f84607d;
    }

    public static i t(double e02) {
        return new i(new double[]{e02}, 0, 1);
    }

    public static i u(double e02, double e12) {
        return new i(new double[]{e02, e12}, 0, 2);
    }

    public static i v(double e02, double e12, double e22) {
        return new i(new double[]{e02, e12, e22}, 0, 3);
    }

    public static i w(double e02, double e12, double e22, double e32) {
        return new i(new double[]{e02, e12, e22, e32}, 0, 4);
    }

    public static i x(double e02, double e12, double e22, double e32, double e42) {
        return new i(new double[]{e02, e12, e22, e32, e42}, 0, 5);
    }

    public static i y(double e02, double e12, double e22, double e32, double e42, double e52) {
        return new i(new double[]{e02, e12, e22, e32, e42, e52}, 0, 6);
    }

    public static i z(double first, double... rest) {
        j0.e(rest.length <= 2147483646, "the total number of elements must fit in an int");
        int length = rest.length + 1;
        double[] dArr = new double[length];
        dArr[0] = first;
        System.arraycopy(rest, 0, dArr, 1, rest.length);
        return new i(dArr, 0, length);
    }

    Object A() {
        return o() ? f84607d : this;
    }

    public i B(int startIndex, int endIndex) {
        j0.f0(startIndex, endIndex, r());
        if (startIndex == endIndex) {
            return f84607d;
        }
        double[] dArr = this.f84608a;
        int i10 = this.f84609b;
        return new i(dArr, startIndex + i10, i10 + endIndex);
    }

    public double[] C() {
        return Arrays.copyOfRange(this.f84608a, this.f84609b, this.f84610c);
    }

    public i D() {
        return p() ? new i(C()) : this;
    }

    Object E() {
        return D();
    }

    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof i)) {
            return false;
        }
        i iVar = (i) object;
        if (r() != iVar.r()) {
            return false;
        }
        for (int i10 = 0; i10 < r(); i10++) {
            if (!e(m(i10), iVar.m(i10))) {
                return false;
            }
        }
        return true;
    }

    public List<Double> f() {
        return new b();
    }

    public int hashCode() {
        int iK = 1;
        for (int i10 = this.f84609b; i10 < this.f84610c; i10++) {
            iK = (iK * 31) + d.k(this.f84608a[i10]);
        }
        return iK;
    }

    public boolean i(double target) {
        return n(target) >= 0;
    }

    public double m(int index) {
        j0.C(index, r());
        return this.f84608a[this.f84609b + index];
    }

    public int n(double target) {
        for (int i10 = this.f84609b; i10 < this.f84610c; i10++) {
            if (e(this.f84608a[i10], target)) {
                return i10 - this.f84609b;
            }
        }
        return -1;
    }

    public boolean o() {
        return this.f84610c == this.f84609b;
    }

    public int q(double target) {
        int i10 = this.f84610c;
        do {
            i10--;
            if (i10 < this.f84609b) {
                return -1;
            }
        } while (!e(this.f84608a[i10], target));
        return i10 - this.f84609b;
    }

    public int r() {
        return this.f84610c - this.f84609b;
    }

    public String toString() {
        if (o()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(r() * 5);
        sb2.append('[');
        sb2.append(this.f84608a[this.f84609b]);
        int i10 = this.f84609b;
        while (true) {
            i10++;
            if (i10 >= this.f84610c) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.f84608a[i10]);
        }
    }

    private i(double[] array) {
        this(array, 0, array.length);
    }

    private i(double[] array, int start, int end) {
        this.f84608a = array;
        this.f84609b = start;
        this.f84610c = end;
    }
}