package com.google.common.primitives;

import com.google.common.base.j0;
import com.google.common.base.r0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Doubles.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b(emulated = true)
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f84592a = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.common.annotations.c
    static final Pattern f84593b = j();

    /* JADX INFO: compiled from: Doubles.java */
    @com.google.common.annotations.b
    private static class a extends AbstractList<Double> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f84594d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final double[] f84595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f84596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f84597c;

        a(double[] array) {
            this(array, 0, array.length);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double get(int index) {
            j0.C(index, size());
            return Double.valueOf(this.f84595a[this.f84596b + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Double set(int index, Double element) {
            j0.C(index, size());
            double[] dArr = this.f84595a;
            int i10 = this.f84596b + index;
            double d10 = dArr[i10];
            element.getClass();
            dArr[i10] = element.doubleValue();
            return Double.valueOf(d10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tb.a Object target) {
            return (target instanceof Double) && d.m(this.f84595a, ((Double) target).doubleValue(), this.f84596b, this.f84597c) != -1;
        }

        double[] e() {
            return Arrays.copyOfRange(this.f84595a, this.f84596b, this.f84597c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@tb.a Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof a)) {
                return super.equals(object);
            }
            a aVar = (a) object;
            int size = size();
            if (aVar.size() == size) {
                for (int i10 = 0; i10 < size; i10++) {
                    if (this.f84595a[this.f84596b + i10] == aVar.f84595a[aVar.f84596b + i10]) {
                    }
                }
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iK = 1;
            for (int i10 = this.f84596b; i10 < this.f84597c; i10++) {
                iK = (iK * 31) + d.k(this.f84595a[i10]);
            }
            return iK;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tb.a Object target) {
            int iM;
            if (!(target instanceof Double) || (iM = d.m(this.f84595a, ((Double) target).doubleValue(), this.f84596b, this.f84597c)) < 0) {
                return -1;
            }
            return iM - this.f84596b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tb.a Object target) {
            int iR;
            if (!(target instanceof Double) || (iR = d.r(this.f84595a, ((Double) target).doubleValue(), this.f84596b, this.f84597c)) < 0) {
                return -1;
            }
            return iR - this.f84596b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f84597c - this.f84596b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Double> subList(int fromIndex, int toIndex) {
            j0.f0(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.EMPTY_LIST;
            }
            double[] dArr = this.f84595a;
            int i10 = this.f84596b;
            return new a(dArr, fromIndex + i10, i10 + toIndex);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 12);
            sb2.append('[');
            sb2.append(this.f84595a[this.f84596b]);
            int i10 = this.f84596b;
            while (true) {
                i10++;
                if (i10 >= this.f84597c) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(", ");
                sb2.append(this.f84595a[i10]);
            }
        }

        a(double[] array, int start, int end) {
            this.f84595a = array;
            this.f84596b = start;
            this.f84597c = end;
        }
    }

    /* JADX INFO: compiled from: Doubles.java */
    private static final class b extends com.google.common.base.i<String, Double> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final com.google.common.base.i<String, Double> f84598c = new b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f84599d = 1;

        private b() {
        }

        private Object q() {
            return f84598c;
        }

        @Override // com.google.common.base.i
        protected String h(Double value) {
            return value.toString();
        }

        @Override // com.google.common.base.i
        protected Double i(String value) {
            return Double.valueOf(value);
        }

        protected String o(Double value) {
            return value.toString();
        }

        protected Double p(String value) {
            return Double.valueOf(value);
        }

        public String toString() {
            return "Doubles.stringConverter()";
        }
    }

    /* JADX INFO: compiled from: Doubles.java */
    private enum c implements Comparator<double[]> {
        INSTANCE;

        private static /* synthetic */ c[] a() {
            return new c[]{INSTANCE};
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compare(double[] left, double[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i10 = 0; i10 < iMin; i10++) {
                int iCompare = Double.compare(left[i10], right[i10]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return left.length - right.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Doubles.lexicographicalComparator()";
        }
    }

    private d() {
    }

    public static void A(double[] array, int fromIndex, int toIndex) {
        array.getClass();
        j0.f0(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        w(array, fromIndex, toIndex);
    }

    public static com.google.common.base.i<String, Double> B() {
        return b.f84598c;
    }

    public static double[] C(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).e();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        double[] dArr = new double[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            obj.getClass();
            dArr[i10] = ((Number) obj).doubleValue();
        }
        return dArr;
    }

    @com.google.common.annotations.c
    @tb.a
    public static Double D(String string) {
        if (!f84593b.matcher(string).matches()) {
            return null;
        }
        try {
            return Double.valueOf(Double.parseDouble(string));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static List<Double> c(double... backingArray) {
        return backingArray.length == 0 ? Collections.EMPTY_LIST : new a(backingArray, 0, backingArray.length);
    }

    private static int d(long result) {
        int i10 = (int) result;
        j0.p(result == ((long) i10), "the total number of elements (%s) in the arrays must fit in an int", result);
        return i10;
    }

    @y5.l(replacement = "Double.compare(a, b)")
    public static int e(double a10, double b10) {
        return Double.compare(a10, b10);
    }

    public static double[] f(double[]... arrays) {
        long length = 0;
        for (double[] dArr : arrays) {
            length += (long) dArr.length;
        }
        double[] dArr2 = new double[d(length)];
        int length2 = 0;
        for (double[] dArr3 : arrays) {
            System.arraycopy(dArr3, 0, dArr2, length2, dArr3.length);
            length2 += dArr3.length;
        }
        return dArr2;
    }

    public static double g(double value, double min, double max) {
        if (min <= max) {
            return Math.min(Math.max(value, min), max);
        }
        throw new IllegalArgumentException(r0.e("min (%s) must be less than or equal to max (%s)", Double.valueOf(min), Double.valueOf(max)));
    }

    public static boolean h(double[] array, double target) {
        for (double d10 : array) {
            if (d10 == target) {
                return true;
            }
        }
        return false;
    }

    public static double[] i(double[] array, int minLength, int padding) {
        j0.k(minLength >= 0, "Invalid minLength: %s", minLength);
        j0.k(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? Arrays.copyOf(array, minLength + padding) : array;
    }

    @com.google.common.annotations.c
    private static Pattern j() {
        return Pattern.compile("[+-]?(?:NaN|Infinity|(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)(?:[eE][+-]?\\d+#)?[fFdD]?|0[xX](?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)[pP][+-]?\\d+#[fFdD]?)".replace("#", "+"));
    }

    public static int k(double value) {
        return Double.valueOf(value).hashCode();
    }

    public static int l(double[] array, double target) {
        return m(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(double[] array, double target, int start, int end) {
        while (start < end) {
            if (array[start] == target) {
                return start;
            }
            start++;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int n(double[] array, double[] target) {
        j0.F(array, "array");
        j0.F(target, "target");
        if (target.length == 0) {
            return 0;
        }
        int i10 = 0;
        while (i10 < (array.length - target.length) + 1) {
            for (int i11 = 0; i11 < target.length; i11++) {
                if (array[i10 + i11] != target[i11]) {
                    break;
                }
            }
            return i10;
        }
        return -1;
    }

    public static boolean o(double value) {
        return Double.NEGATIVE_INFINITY < value && value < Double.POSITIVE_INFINITY;
    }

    public static String p(String separator, double... array) {
        separator.getClass();
        if (array.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(array.length * 12);
        sb2.append(array[0]);
        for (int i10 = 1; i10 < array.length; i10++) {
            sb2.append(separator);
            sb2.append(array[i10]);
        }
        return sb2.toString();
    }

    public static int q(double[] array, double target) {
        return r(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r(double[] array, double target, int start, int end) {
        for (int i10 = end - 1; i10 >= start; i10--) {
            if (array[i10] == target) {
                return i10;
            }
        }
        return -1;
    }

    public static Comparator<double[]> s() {
        return c.INSTANCE;
    }

    @com.google.common.annotations.c("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
    public static double t(double... array) {
        j0.d(array.length > 0);
        double dMax = array[0];
        for (int i10 = 1; i10 < array.length; i10++) {
            dMax = Math.max(dMax, array[i10]);
        }
        return dMax;
    }

    @com.google.common.annotations.c("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
    public static double u(double... array) {
        j0.d(array.length > 0);
        double dMin = array[0];
        for (int i10 = 1; i10 < array.length; i10++) {
            dMin = Math.min(dMin, array[i10]);
        }
        return dMin;
    }

    public static void v(double[] array) {
        array.getClass();
        w(array, 0, array.length);
    }

    public static void w(double[] array, int fromIndex, int toIndex) {
        array.getClass();
        j0.f0(fromIndex, toIndex, array.length);
        for (int i10 = toIndex - 1; fromIndex < i10; i10--) {
            double d10 = array[fromIndex];
            array[fromIndex] = array[i10];
            array[i10] = d10;
            fromIndex++;
        }
    }

    public static void x(double[] array, int distance) {
        y(array, distance, 0, array.length);
    }

    public static void y(double[] array, int distance, int fromIndex, int toIndex) {
        array.getClass();
        j0.f0(fromIndex, toIndex, array.length);
        if (array.length <= 1) {
            return;
        }
        int i10 = toIndex - fromIndex;
        int i11 = (-distance) % i10;
        if (i11 < 0) {
            i11 += i10;
        }
        int i12 = i11 + fromIndex;
        if (i12 == fromIndex) {
            return;
        }
        w(array, fromIndex, i12);
        w(array, i12, toIndex);
        w(array, fromIndex, toIndex);
    }

    public static void z(double[] array) {
        array.getClass();
        A(array, 0, array.length);
    }
}