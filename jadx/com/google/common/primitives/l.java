package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Ints.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b(emulated = true)
public final class l extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f84628a = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f84629b = 1073741824;

    /* JADX INFO: compiled from: Ints.java */
    @com.google.common.annotations.b
    private static class a extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f84630d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f84631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f84632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f84633c;

        a(int[] array) {
            this(array, 0, array.length);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer get(int index) {
            j0.C(index, size());
            return Integer.valueOf(this.f84631a[this.f84632b + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer set(int index, Integer element) {
            j0.C(index, size());
            int[] iArr = this.f84631a;
            int i10 = this.f84632b + index;
            int i11 = iArr[i10];
            element.getClass();
            iArr[i10] = element.intValue();
            return Integer.valueOf(i11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tb.a Object target) {
            return (target instanceof Integer) && l.o(this.f84631a, ((Integer) target).intValue(), this.f84632b, this.f84633c) != -1;
        }

        int[] e() {
            return Arrays.copyOfRange(this.f84631a, this.f84632b, this.f84633c);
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
                    if (this.f84631a[this.f84632b + i10] == aVar.f84631a[aVar.f84632b + i10]) {
                    }
                }
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i10 = 1;
            for (int i11 = this.f84632b; i11 < this.f84633c; i11++) {
                i10 = (i10 * 31) + this.f84631a[i11];
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tb.a Object target) {
            int iO;
            if (!(target instanceof Integer) || (iO = l.o(this.f84631a, ((Integer) target).intValue(), this.f84632b, this.f84633c)) < 0) {
                return -1;
            }
            return iO - this.f84632b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tb.a Object target) {
            int iS;
            if (!(target instanceof Integer) || (iS = l.s(this.f84631a, ((Integer) target).intValue(), this.f84632b, this.f84633c)) < 0) {
                return -1;
            }
            return iS - this.f84632b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f84633c - this.f84632b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int fromIndex, int toIndex) {
            j0.f0(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.EMPTY_LIST;
            }
            int[] iArr = this.f84631a;
            int i10 = this.f84632b;
            return new a(iArr, fromIndex + i10, i10 + toIndex);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 5);
            sb2.append('[');
            sb2.append(this.f84631a[this.f84632b]);
            int i10 = this.f84632b;
            while (true) {
                i10++;
                if (i10 >= this.f84633c) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(", ");
                sb2.append(this.f84631a[i10]);
            }
        }

        a(int[] array, int start, int end) {
            this.f84631a = array;
            this.f84632b = start;
            this.f84633c = end;
        }
    }

    /* JADX INFO: compiled from: Ints.java */
    private static final class b extends com.google.common.base.i<String, Integer> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final com.google.common.base.i<String, Integer> f84634c = new b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f84635d = 1;

        private b() {
        }

        private Object q() {
            return f84634c;
        }

        @Override // com.google.common.base.i
        protected String h(Integer value) {
            return value.toString();
        }

        @Override // com.google.common.base.i
        protected Integer i(String value) {
            return Integer.decode(value);
        }

        protected String o(Integer value) {
            return value.toString();
        }

        protected Integer p(String value) {
            return Integer.decode(value);
        }

        public String toString() {
            return "Ints.stringConverter()";
        }
    }

    /* JADX INFO: compiled from: Ints.java */
    private enum c implements Comparator<int[]> {
        INSTANCE;

        private static /* synthetic */ c[] a() {
            return new c[]{INSTANCE};
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compare(int[] left, int[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i10 = 0; i10 < iMin; i10++) {
                int iCompare = Integer.compare(left[i10], right[i10]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return left.length - right.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Ints.lexicographicalComparator()";
        }
    }

    private l() {
    }

    public static int A(long value) {
        if (value > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (value < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) value;
    }

    public static void B(int[] array) {
        array.getClass();
        C(array, 0, array.length);
    }

    public static void C(int[] array, int fromIndex, int toIndex) {
        array.getClass();
        j0.f0(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        x(array, fromIndex, toIndex);
    }

    public static com.google.common.base.i<String, Integer> D() {
        return b.f84634c;
    }

    public static int[] E(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).e();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            obj.getClass();
            iArr[i10] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static byte[] F(int value) {
        return new byte[]{(byte) (value >> 24), (byte) (value >> 16), (byte) (value >> 8), (byte) value};
    }

    @tb.a
    public static Integer G(String string) {
        return H(string, 10);
    }

    @tb.a
    public static Integer H(String string, int radix) {
        Long lF = n.F(string, radix);
        if (lF == null || lF.longValue() != lF.intValue()) {
            return null;
        }
        return Integer.valueOf(lF.intValue());
    }

    public static List<Integer> c(int... backingArray) {
        return backingArray.length == 0 ? Collections.EMPTY_LIST : new a(backingArray, 0, backingArray.length);
    }

    private static int d(long result) {
        int i10 = (int) result;
        j0.p(result == ((long) i10), "the total number of elements (%s) in the arrays must fit in an int", result);
        return i10;
    }

    public static int e(long value) {
        int i10 = (int) value;
        j0.p(((long) i10) == value, "Out of range: %s", value);
        return i10;
    }

    @y5.l(replacement = "Integer.compare(a, b)")
    public static int f(int a10, int b10) {
        return Integer.compare(a10, b10);
    }

    public static int[] g(int[]... arrays) {
        long length = 0;
        for (int[] iArr : arrays) {
            length += (long) iArr.length;
        }
        int[] iArr2 = new int[d(length)];
        int length2 = 0;
        for (int[] iArr3 : arrays) {
            System.arraycopy(iArr3, 0, iArr2, length2, iArr3.length);
            length2 += iArr3.length;
        }
        return iArr2;
    }

    public static int h(int value, int min, int max) {
        j0.m(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return Math.min(Math.max(value, min), max);
    }

    public static boolean i(int[] array, int target) {
        for (int i10 : array) {
            if (i10 == target) {
                return true;
            }
        }
        return false;
    }

    public static int[] j(int[] array, int minLength, int padding) {
        j0.k(minLength >= 0, "Invalid minLength: %s", minLength);
        j0.k(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? Arrays.copyOf(array, minLength + padding) : array;
    }

    public static int k(byte[] bytes) {
        j0.m(bytes.length >= 4, "array too small: %s < %s", bytes.length, 4);
        return l(bytes[0], bytes[1], bytes[2], bytes[3]);
    }

    public static int l(byte b12, byte b22, byte b32, byte b42) {
        return (b12 << com.google.common.base.c.B) | ((b22 & 255) << 16) | ((b32 & 255) << 8) | (b42 & 255);
    }

    public static int m(int value) {
        return value;
    }

    public static int n(int[] array, int target) {
        return o(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int o(int[] array, int target, int start, int end) {
        while (start < end) {
            if (array[start] == target) {
                return start;
            }
            start++;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
    
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int p(int[] array, int[] target) {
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

    public static String q(String separator, int... array) {
        separator.getClass();
        if (array.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(array.length * 5);
        sb2.append(array[0]);
        for (int i10 = 1; i10 < array.length; i10++) {
            sb2.append(separator);
            sb2.append(array[i10]);
        }
        return sb2.toString();
    }

    public static int r(int[] array, int target) {
        return s(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s(int[] array, int target, int start, int end) {
        for (int i10 = end - 1; i10 >= start; i10--) {
            if (array[i10] == target) {
                return i10;
            }
        }
        return -1;
    }

    public static Comparator<int[]> t() {
        return c.INSTANCE;
    }

    @com.google.common.annotations.c("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
    public static int u(int... array) {
        j0.d(array.length > 0);
        int i10 = array[0];
        for (int i11 = 1; i11 < array.length; i11++) {
            int i12 = array[i11];
            if (i12 > i10) {
                i10 = i12;
            }
        }
        return i10;
    }

    @com.google.common.annotations.c("Available in GWT! Annotation is to avoid conflict with GWT specialization of base class.")
    public static int v(int... array) {
        j0.d(array.length > 0);
        int i10 = array[0];
        for (int i11 = 1; i11 < array.length; i11++) {
            int i12 = array[i11];
            if (i12 < i10) {
                i10 = i12;
            }
        }
        return i10;
    }

    public static void w(int[] array) {
        array.getClass();
        x(array, 0, array.length);
    }

    public static void x(int[] array, int fromIndex, int toIndex) {
        array.getClass();
        j0.f0(fromIndex, toIndex, array.length);
        for (int i10 = toIndex - 1; fromIndex < i10; i10--) {
            int i11 = array[fromIndex];
            array[fromIndex] = array[i10];
            array[i10] = i11;
            fromIndex++;
        }
    }

    public static void y(int[] array, int distance) {
        z(array, distance, 0, array.length);
    }

    public static void z(int[] array, int distance, int fromIndex, int toIndex) {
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
        x(array, fromIndex, i12);
        x(array, i12, toIndex);
        x(array, fromIndex, toIndex);
    }
}