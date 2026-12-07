package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Bytes.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@com.google.common.annotations.b
public final class b {

    /* JADX INFO: compiled from: Bytes.java */
    @com.google.common.annotations.b
    private static class a extends AbstractList<Byte> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f84583d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final byte[] f84584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f84585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f84586c;

        a(byte[] array) {
            this(array, 0, array.length);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Byte get(int index) {
            j0.C(index, size());
            return Byte.valueOf(this.f84584a[this.f84585b + index]);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Byte set(int index, Byte element) {
            j0.C(index, size());
            byte[] bArr = this.f84584a;
            int i10 = this.f84585b + index;
            byte b10 = bArr[i10];
            element.getClass();
            bArr[i10] = element.byteValue();
            return Byte.valueOf(b10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tb.a Object target) {
            return (target instanceof Byte) && b.j(this.f84584a, ((Byte) target).byteValue(), this.f84585b, this.f84586c) != -1;
        }

        byte[] e() {
            return Arrays.copyOfRange(this.f84584a, this.f84585b, this.f84586c);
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
                    if (this.f84584a[this.f84585b + i10] == aVar.f84584a[aVar.f84585b + i10]) {
                    }
                }
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i10 = 1;
            for (int i11 = this.f84585b; i11 < this.f84586c; i11++) {
                i10 = (i10 * 31) + this.f84584a[i11];
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tb.a Object target) {
            int iJ;
            if (!(target instanceof Byte) || (iJ = b.j(this.f84584a, ((Byte) target).byteValue(), this.f84585b, this.f84586c)) < 0) {
                return -1;
            }
            return iJ - this.f84585b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tb.a Object target) {
            int iM;
            if (!(target instanceof Byte) || (iM = b.m(this.f84584a, ((Byte) target).byteValue(), this.f84585b, this.f84586c)) < 0) {
                return -1;
            }
            return iM - this.f84585b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f84586c - this.f84585b;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Byte> subList(int fromIndex, int toIndex) {
            j0.f0(fromIndex, toIndex, size());
            if (fromIndex == toIndex) {
                return Collections.EMPTY_LIST;
            }
            byte[] bArr = this.f84584a;
            int i10 = this.f84585b;
            return new a(bArr, fromIndex + i10, i10 + toIndex);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 5);
            sb2.append('[');
            sb2.append((int) this.f84584a[this.f84585b]);
            int i10 = this.f84585b;
            while (true) {
                i10++;
                if (i10 >= this.f84586c) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(", ");
                sb2.append((int) this.f84584a[i10]);
            }
        }

        a(byte[] array, int start, int end) {
            this.f84584a = array;
            this.f84585b = start;
            this.f84586c = end;
        }
    }

    private b() {
    }

    public static List<Byte> c(byte... backingArray) {
        return backingArray.length == 0 ? Collections.EMPTY_LIST : new a(backingArray, 0, backingArray.length);
    }

    private static int d(long result) {
        int i10 = (int) result;
        j0.p(result == ((long) i10), "the total number of elements (%s) in the arrays must fit in an int", result);
        return i10;
    }

    public static byte[] e(byte[]... arrays) {
        long length = 0;
        for (byte[] bArr : arrays) {
            length += (long) bArr.length;
        }
        byte[] bArr2 = new byte[d(length)];
        int length2 = 0;
        for (byte[] bArr3 : arrays) {
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr3.length;
        }
        return bArr2;
    }

    public static boolean f(byte[] array, byte target) {
        for (byte b10 : array) {
            if (b10 == target) {
                return true;
            }
        }
        return false;
    }

    public static byte[] g(byte[] array, int minLength, int padding) {
        j0.k(minLength >= 0, "Invalid minLength: %s", minLength);
        j0.k(padding >= 0, "Invalid padding: %s", padding);
        return array.length < minLength ? Arrays.copyOf(array, minLength + padding) : array;
    }

    public static int h(byte value) {
        return value;
    }

    public static int i(byte[] array, byte target) {
        return j(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int j(byte[] array, byte target, int start, int end) {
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
    public static int k(byte[] array, byte[] target) {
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

    public static int l(byte[] array, byte target) {
        return m(array, target, 0, array.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(byte[] array, byte target, int start, int end) {
        for (int i10 = end - 1; i10 >= start; i10--) {
            if (array[i10] == target) {
                return i10;
            }
        }
        return -1;
    }

    public static void n(byte[] array) {
        array.getClass();
        o(array, 0, array.length);
    }

    public static void o(byte[] array, int fromIndex, int toIndex) {
        array.getClass();
        j0.f0(fromIndex, toIndex, array.length);
        for (int i10 = toIndex - 1; fromIndex < i10; i10--) {
            byte b10 = array[fromIndex];
            array[fromIndex] = array[i10];
            array[i10] = b10;
            fromIndex++;
        }
    }

    public static void p(byte[] array, int distance) {
        q(array, distance, 0, array.length);
    }

    public static void q(byte[] array, int distance, int fromIndex, int toIndex) {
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
        o(array, fromIndex, i12);
        o(array, i12, toIndex);
        o(array, fromIndex, toIndex);
    }

    public static byte[] r(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            return ((a) collection).e();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            obj.getClass();
            bArr[i10] = ((Number) obj).byteValue();
        }
        return bArr;
    }
}