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

/* JADX INFO: compiled from: Booleans.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b
public final class a {

    /* JADX INFO: renamed from: com.google.common.primitives.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Booleans.java */
    @com.google.common.annotations.b
    private static class C0895a extends AbstractList<Boolean> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f84579d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean[] f84580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f84581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f84582c;

        C0895a(boolean[] array) {
            this(array, 0, array.length);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean get(int index) {
            j0.C(index, size());
            return Boolean.valueOf(this.f84580a[this.f84581b + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean set(int index, Boolean element) {
            j0.C(index, size());
            boolean[] zArr = this.f84580a;
            int i10 = this.f84581b + index;
            boolean z10 = zArr[i10];
            element.getClass();
            zArr[i10] = element.booleanValue();
            return Boolean.valueOf(z10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tb.a Object target) {
            return (target instanceof Boolean) && a.m(this.f84580a, ((Boolean) target).booleanValue(), this.f84581b, this.f84582c) != -1;
        }

        boolean[] e() {
            return Arrays.copyOfRange(this.f84580a, this.f84581b, this.f84582c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@tb.a Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof C0895a)) {
                return super.equals(object);
            }
            C0895a c0895a = (C0895a) object;
            int size = size();
            if (c0895a.size() == size) {
                for (int i10 = 0; i10 < size; i10++) {
                    if (this.f84580a[this.f84581b + i10] == c0895a.f84580a[c0895a.f84581b + i10]) {
                    }
                }
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int iK = 1;
            for (int i10 = this.f84581b; i10 < this.f84582c; i10++) {
                iK = (iK * 31) + a.k(this.f84580a[i10]);
            }
            return iK;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tb.a Object target) {
            int iM;
            if (!(target instanceof Boolean) || (iM = a.m(this.f84580a, ((Boolean) target).booleanValue(), this.f84581b, this.f84582c)) < 0) {
                return -1;
            }
            return iM - this.f84581b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tb.a Object target) {
            int iQ;
            if (!(target instanceof Boolean) || (iQ = a.q(this.f84580a, ((Boolean) target).booleanValue(), this.f84581b, this.f84582c)) < 0) {
                return -1;
            }
            return iQ - this.f84581b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f84582c - this.f84581b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Boolean> subList(int fromIndex, int toIndex) {
            j0.f0(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.EMPTY_LIST;
            }
            boolean[] zArr = this.f84580a;
            int i10 = this.f84581b;
            return new C0895a(zArr, fromIndex + i10, i10 + toIndex);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 7);
            sb2.append(this.f84580a[this.f84581b] ? "[true" : "[false");
            int i10 = this.f84581b;
            while (true) {
                i10++;
                if (i10 >= this.f84582c) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(this.f84580a[i10] ? ", true" : ", false");
            }
        }

        C0895a(boolean[] array, int start, int end) {
            this.f84580a = array;
            this.f84581b = start;
            this.f84582c = end;
        }
    }

    /* JADX INFO: compiled from: Booleans.java */
    private enum b implements Comparator<Boolean> {
        TRUE_FIRST(1, "Booleans.trueFirst()"),
        FALSE_FIRST(-1, "Booleans.falseFirst()");

        private final String toString;
        private final int trueValue;

        b(int trueValue, String toString) {
            this.trueValue = trueValue;
            this.toString = toString;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compare(Boolean a10, Boolean b10) {
            return (b10.booleanValue() ? this.trueValue : 0) - (a10.booleanValue() ? this.trueValue : 0);
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.toString;
        }
    }

    /* JADX INFO: compiled from: Booleans.java */
    private enum c implements Comparator<boolean[]> {
        INSTANCE;

        private static /* synthetic */ c[] a() {
            return new c[]{INSTANCE};
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compare(boolean[] left, boolean[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i10 = 0; i10 < iMin; i10++) {
                int iCompare = Boolean.compare(left[i10], right[i10]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return left.length - right.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Booleans.lexicographicalComparator()";
        }
    }

    private a() {
    }

    public static List<Boolean> c(boolean... backingArray) {
        return backingArray.length == 0 ? Collections.EMPTY_LIST : new C0895a(backingArray, 0, backingArray.length);
    }

    private static int d(long result) {
        int i10 = (int) result;
        j0.p(result == ((long) i10), "the total number of elements (%s) in the arrays must fit in an int", result);
        return i10;
    }

    @y5.l(replacement = "Boolean.compare(a, b)")
    public static int e(boolean a10, boolean b10) {
        return Boolean.compare(a10, b10);
    }

    public static boolean[] f(boolean[]... arrays) {
        long length = 0;
        for (boolean[] zArr : arrays) {
            length += (long) zArr.length;
        }
        boolean[] zArr2 = new boolean[d(length)];
        int length2 = 0;
        for (boolean[] zArr3 : arrays) {
            System.arraycopy(zArr3, 0, zArr2, length2, zArr3.length);
            length2 += zArr3.length;
        }
        return zArr2;
    }

    public static boolean g(boolean[] array, boolean target) {
        for (boolean z10 : array) {
            if (z10 == target) {
                return true;
            }
        }
        return false;
    }

    public static int h(boolean... values) {
        int i10 = 0;
        for (boolean z10 : values) {
            if (z10) {
                i10++;
            }
        }
        return i10;
    }

    public static boolean[] i(boolean[] array, int minLength, int padding) {
        j0.k(minLength >= 0, "Invalid minLength: %s", minLength);
        j0.k(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? Arrays.copyOf(array, minLength + padding) : array;
    }

    public static Comparator<Boolean> j() {
        return b.FALSE_FIRST;
    }

    public static int k(boolean value) {
        return value ? 1231 : 1237;
    }

    public static int l(boolean[] array, boolean target) {
        return m(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(boolean[] array, boolean target, int start, int end) {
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
    public static int n(boolean[] array, boolean[] target) {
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

    public static String o(String separator, boolean... array) {
        separator.getClass();
        if (array.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(array.length * 7);
        sb2.append(array[0]);
        for (int i10 = 1; i10 < array.length; i10++) {
            sb2.append(separator);
            sb2.append(array[i10]);
        }
        return sb2.toString();
    }

    public static int p(boolean[] array, boolean target) {
        return q(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int q(boolean[] array, boolean target, int start, int end) {
        for (int i10 = end - 1; i10 >= start; i10--) {
            if (array[i10] == target) {
                return i10;
            }
        }
        return -1;
    }

    public static Comparator<boolean[]> r() {
        return c.INSTANCE;
    }

    public static void s(boolean[] array) {
        array.getClass();
        t(array, 0, array.length);
    }

    public static void t(boolean[] array, int fromIndex, int toIndex) {
        array.getClass();
        j0.f0(fromIndex, toIndex, array.length);
        for (int i10 = toIndex - 1; fromIndex < i10; i10--) {
            boolean z10 = array[fromIndex];
            array[fromIndex] = array[i10];
            array[i10] = z10;
            fromIndex++;
        }
    }

    public static void u(boolean[] array, int distance) {
        v(array, distance, 0, array.length);
    }

    public static void v(boolean[] array, int distance, int fromIndex, int toIndex) {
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
        t(array, fromIndex, i12);
        t(array, i12, toIndex);
        t(array, fromIndex, toIndex);
    }

    public static boolean[] w(Collection<Boolean> collection) {
        if (collection instanceof C0895a) {
            return ((C0895a) collection).e();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            obj.getClass();
            zArr[i10] = ((Boolean) obj).booleanValue();
        }
        return zArr;
    }

    public static Comparator<Boolean> x() {
        return b.TRUE_FIRST;
    }
}