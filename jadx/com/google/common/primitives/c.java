package com.google.common.primitives;

import androidx.compose.foundation.text.u4;
import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: compiled from: Chars.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b(emulated = true)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f84587a = 2;

    /* JADX INFO: compiled from: Chars.java */
    @com.google.common.annotations.b
    private static class a extends AbstractList<Character> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f84588d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final char[] f84589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f84590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f84591c;

        a(char[] array) {
            this(array, 0, array.length);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Character get(int index) {
            j0.C(index, size());
            return Character.valueOf(this.f84589a[this.f84590b + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Character set(int index, Character element) {
            j0.C(index, size());
            char[] cArr = this.f84589a;
            int i10 = this.f84590b + index;
            char c10 = cArr[i10];
            element.getClass();
            cArr[i10] = element.charValue();
            return Character.valueOf(c10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tb.a Object target) {
            return (target instanceof Character) && c.o(this.f84589a, ((Character) target).charValue(), this.f84590b, this.f84591c) != -1;
        }

        char[] e() {
            return Arrays.copyOfRange(this.f84589a, this.f84590b, this.f84591c);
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
                    if (this.f84589a[this.f84590b + i10] == aVar.f84589a[aVar.f84590b + i10]) {
                    }
                }
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i10 = 1;
            for (int i11 = this.f84590b; i11 < this.f84591c; i11++) {
                i10 = (i10 * 31) + this.f84589a[i11];
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tb.a Object target) {
            int iO;
            if (!(target instanceof Character) || (iO = c.o(this.f84589a, ((Character) target).charValue(), this.f84590b, this.f84591c)) < 0) {
                return -1;
            }
            return iO - this.f84590b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tb.a Object target) {
            int iS;
            if (!(target instanceof Character) || (iS = c.s(this.f84589a, ((Character) target).charValue(), this.f84590b, this.f84591c)) < 0) {
                return -1;
            }
            return iS - this.f84590b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f84591c - this.f84590b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Character> subList(int fromIndex, int toIndex) {
            j0.f0(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.EMPTY_LIST;
            }
            char[] cArr = this.f84589a;
            int i10 = this.f84590b;
            return new a(cArr, fromIndex + i10, i10 + toIndex);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 3);
            sb2.append('[');
            sb2.append(this.f84589a[this.f84590b]);
            int i10 = this.f84590b;
            while (true) {
                i10++;
                if (i10 >= this.f84591c) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(", ");
                sb2.append(this.f84589a[i10]);
            }
        }

        a(char[] array, int start, int end) {
            this.f84589a = array;
            this.f84590b = start;
            this.f84591c = end;
        }
    }

    /* JADX INFO: compiled from: Chars.java */
    private enum b implements Comparator<char[]> {
        INSTANCE;

        private static /* synthetic */ b[] a() {
            return new b[]{INSTANCE};
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compare(char[] left, char[] right) {
            int iMin = Math.min(left.length, right.length);
            for (int i10 = 0; i10 < iMin; i10++) {
                int iCompare = Character.compare(left[i10], right[i10]);
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return left.length - right.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Chars.lexicographicalComparator()";
        }
    }

    private c() {
    }

    public static char A(long value) {
        if (value > okhttp3.internal.ws.g.f115525t) {
            return CharCompanionObject.f108275c;
        }
        if (value < 0) {
            return (char) 0;
        }
        return (char) value;
    }

    public static void B(char[] array) {
        array.getClass();
        C(array, 0, array.length);
    }

    public static void C(char[] array, int fromIndex, int toIndex) {
        array.getClass();
        j0.f0(fromIndex, toIndex, array.length);
        Arrays.sort(array, fromIndex, toIndex);
        x(array, fromIndex, toIndex);
    }

    public static char[] D(Collection<Character> collection) {
        if (collection instanceof a) {
            return ((a) collection).e();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        char[] cArr = new char[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            obj.getClass();
            cArr[i10] = ((Character) obj).charValue();
        }
        return cArr;
    }

    @com.google.common.annotations.c
    public static byte[] E(char value) {
        return new byte[]{(byte) (value >> '\b'), (byte) value};
    }

    public static List<Character> c(char... backingArray) {
        return backingArray.length == 0 ? Collections.EMPTY_LIST : new a(backingArray, 0, backingArray.length);
    }

    private static int d(long result) {
        int i10 = (int) result;
        j0.p(result == ((long) i10), "the total number of elements (%s) in the arrays must fit in an int", result);
        return i10;
    }

    public static char e(long value) {
        char c10 = (char) value;
        j0.p(((long) c10) == value, "Out of range: %s", value);
        return c10;
    }

    @y5.l(replacement = "Character.compare(a, b)")
    public static int f(char a10, char b10) {
        return Character.compare(a10, b10);
    }

    public static char[] g(char[]... arrays) {
        long length = 0;
        for (char[] cArr : arrays) {
            length += (long) cArr.length;
        }
        char[] cArr2 = new char[d(length)];
        int length2 = 0;
        for (char[] cArr3 : arrays) {
            System.arraycopy(cArr3, 0, cArr2, length2, cArr3.length);
            length2 += cArr3.length;
        }
        return cArr2;
    }

    public static char h(char value, char min, char max) {
        j0.g(min <= max, "min (%s) must be less than or equal to max (%s)", min, max);
        return value < min ? min : value < max ? value : max;
    }

    public static boolean i(char[] array, char target) {
        for (char c10 : array) {
            if (c10 == target) {
                return true;
            }
        }
        return false;
    }

    public static char[] j(char[] array, int minLength, int padding) {
        j0.k(minLength >= 0, "Invalid minLength: %s", minLength);
        j0.k(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? Arrays.copyOf(array, minLength + padding) : array;
    }

    @com.google.common.annotations.c
    public static char k(byte[] bytes) {
        j0.m(bytes.length >= 2, "array too small: %s < %s", bytes.length, 2);
        return l(bytes[0], bytes[1]);
    }

    @com.google.common.annotations.c
    public static char l(byte b12, byte b22) {
        return (char) ((b12 << 8) | (b22 & 255));
    }

    public static int m(char value) {
        return value;
    }

    public static int n(char[] array, char target) {
        return o(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int o(char[] array, char target, int start, int end) {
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
    public static int p(char[] array, char[] target) {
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

    public static String q(String separator, char... array) {
        separator.getClass();
        int length = array.length;
        if (length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(u4.a(length, 1, separator.length(), length));
        sb2.append(array[0]);
        for (int i10 = 1; i10 < length; i10++) {
            sb2.append(separator);
            sb2.append(array[i10]);
        }
        return sb2.toString();
    }

    public static int r(char[] array, char target) {
        return s(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s(char[] array, char target, int start, int end) {
        for (int i10 = end - 1; i10 >= start; i10--) {
            if (array[i10] == target) {
                return i10;
            }
        }
        return -1;
    }

    public static Comparator<char[]> t() {
        return b.INSTANCE;
    }

    public static char u(char... array) {
        j0.d(array.length > 0);
        char c10 = array[0];
        for (int i10 = 1; i10 < array.length; i10++) {
            char c11 = array[i10];
            if (c11 > c10) {
                c10 = c11;
            }
        }
        return c10;
    }

    public static char v(char... array) {
        j0.d(array.length > 0);
        char c10 = array[0];
        for (int i10 = 1; i10 < array.length; i10++) {
            char c11 = array[i10];
            if (c11 < c10) {
                c10 = c11;
            }
        }
        return c10;
    }

    public static void w(char[] array) {
        array.getClass();
        x(array, 0, array.length);
    }

    public static void x(char[] array, int fromIndex, int toIndex) {
        array.getClass();
        j0.f0(fromIndex, toIndex, array.length);
        for (int i10 = toIndex - 1; fromIndex < i10; i10--) {
            char c10 = array[fromIndex];
            array[fromIndex] = array[i10];
            array[i10] = c10;
            fromIndex++;
        }
    }

    public static void y(char[] array, int distance) {
        z(array, distance, 0, array.length);
    }

    public static void z(char[] array, int distance, int fromIndex, int toIndex) {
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