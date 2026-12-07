package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ImmutableIntArray.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@y5.j
@com.google.common.annotations.b
public final class j implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final j f84614d = new j(new int[0], 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f84615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f84616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f84617c;

    /* JADX INFO: compiled from: ImmutableIntArray.java */
    static class b extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f84618a;

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer get(int index) {
            return Integer.valueOf(this.f84618a.k(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tb.a Object target) {
            return indexOf(target) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@tb.a Object object) {
            if (object instanceof b) {
                return this.f84618a.equals(((b) object).f84618a);
            }
            if (!(object instanceof List)) {
                return false;
            }
            List list = (List) object;
            if (size() != list.size()) {
                return false;
            }
            int i10 = this.f84618a.f84616b;
            for (Object obj : list) {
                if (obj instanceof Integer) {
                    int i11 = i10 + 1;
                    if (this.f84618a.f84615a[i10] == ((Integer) obj).intValue()) {
                        i10 = i11;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f84618a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tb.a Object target) {
            if (target instanceof Integer) {
                return this.f84618a.l(((Integer) target).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tb.a Object target) {
            if (target instanceof Integer) {
                return this.f84618a.o(((Integer) target).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f84618a.p();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Integer> subList(int fromIndex, int toIndex) {
            return this.f84618a.z(fromIndex, toIndex).d();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f84618a.toString();
        }

        private b(j parent) {
            this.f84618a = parent;
        }
    }

    /* JADX INFO: compiled from: ImmutableIntArray.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f84619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84620b = 0;

        c(int initialCapacity) {
            this.f84619a = new int[initialCapacity];
        }

        private void g(int numberToAdd) {
            int i10 = this.f84620b + numberToAdd;
            int[] iArr = this.f84619a;
            if (i10 > iArr.length) {
                this.f84619a = Arrays.copyOf(iArr, h(iArr.length, i10));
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
        public c a(int value) {
            g(1);
            int[] iArr = this.f84619a;
            int i10 = this.f84620b;
            iArr[i10] = value;
            this.f84620b = i10 + 1;
            return this;
        }

        @y5.a
        public c b(j values) {
            g(values.p());
            System.arraycopy(values.f84615a, values.f84616b, this.f84619a, this.f84620b, values.p());
            this.f84620b = values.p() + this.f84620b;
            return this;
        }

        @y5.a
        public c c(Iterable<Integer> values) {
            if (values instanceof Collection) {
                d((Collection) values);
                return this;
            }
            Iterator<Integer> it = values.iterator();
            while (it.hasNext()) {
                a(it.next().intValue());
            }
            return this;
        }

        @y5.a
        public c d(Collection<Integer> values) {
            g(values.size());
            for (Integer num : values) {
                int[] iArr = this.f84619a;
                int i10 = this.f84620b;
                this.f84620b = i10 + 1;
                iArr[i10] = num.intValue();
            }
            return this;
        }

        @y5.a
        public c e(int[] values) {
            g(values.length);
            System.arraycopy(values, 0, this.f84619a, this.f84620b, values.length);
            this.f84620b += values.length;
            return this;
        }

        public j f() {
            int i10 = this.f84620b;
            return i10 == 0 ? j.f84614d : new j(this.f84619a, 0, i10);
        }
    }

    public static c e() {
        return new c(10);
    }

    public static c f(int initialCapacity) {
        j0.k(initialCapacity >= 0, "Invalid initialCapacity: %s", initialCapacity);
        return new c(initialCapacity);
    }

    public static j h(Iterable<Integer> values) {
        if (values instanceof Collection) {
            return i((Collection) values);
        }
        c cVarE = e();
        cVarE.c(values);
        return cVarE.f();
    }

    public static j i(Collection<Integer> values) {
        return values.isEmpty() ? f84614d : new j(l.E(values));
    }

    public static j j(int[] values) {
        return values.length == 0 ? f84614d : new j(Arrays.copyOf(values, values.length));
    }

    private boolean n() {
        return this.f84616b > 0 || this.f84617c < this.f84615a.length;
    }

    public static j q() {
        return f84614d;
    }

    public static j r(int e02) {
        return new j(new int[]{e02}, 0, 1);
    }

    public static j s(int e02, int e12) {
        return new j(new int[]{e02, e12}, 0, 2);
    }

    public static j t(int e02, int e12, int e22) {
        return new j(new int[]{e02, e12, e22}, 0, 3);
    }

    public static j u(int e02, int e12, int e22, int e32) {
        return new j(new int[]{e02, e12, e22, e32}, 0, 4);
    }

    public static j v(int e02, int e12, int e22, int e32, int e42) {
        return new j(new int[]{e02, e12, e22, e32, e42}, 0, 5);
    }

    public static j w(int e02, int e12, int e22, int e32, int e42, int e52) {
        return new j(new int[]{e02, e12, e22, e32, e42, e52}, 0, 6);
    }

    public static j x(int first, int... rest) {
        j0.e(rest.length <= 2147483646, "the total number of elements must fit in an int");
        int length = rest.length + 1;
        int[] iArr = new int[length];
        iArr[0] = first;
        System.arraycopy(rest, 0, iArr, 1, rest.length);
        return new j(iArr, 0, length);
    }

    public int[] A() {
        return Arrays.copyOfRange(this.f84615a, this.f84616b, this.f84617c);
    }

    public j B() {
        return n() ? new j(A()) : this;
    }

    Object C() {
        return B();
    }

    public List<Integer> d() {
        return new b();
    }

    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof j)) {
            return false;
        }
        j jVar = (j) object;
        if (p() != jVar.p()) {
            return false;
        }
        for (int i10 = 0; i10 < p(); i10++) {
            if (k(i10) != jVar.k(i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean g(int target) {
        return l(target) >= 0;
    }

    public int hashCode() {
        int i10 = 1;
        for (int i11 = this.f84616b; i11 < this.f84617c; i11++) {
            i10 = (i10 * 31) + this.f84615a[i11];
        }
        return i10;
    }

    public int k(int index) {
        j0.C(index, p());
        return this.f84615a[this.f84616b + index];
    }

    public int l(int target) {
        for (int i10 = this.f84616b; i10 < this.f84617c; i10++) {
            if (this.f84615a[i10] == target) {
                return i10 - this.f84616b;
            }
        }
        return -1;
    }

    public boolean m() {
        return this.f84617c == this.f84616b;
    }

    public int o(int target) {
        int i10;
        int i11 = this.f84617c;
        do {
            i11--;
            i10 = this.f84616b;
            if (i11 < i10) {
                return -1;
            }
        } while (this.f84615a[i11] != target);
        return i11 - i10;
    }

    public int p() {
        return this.f84617c - this.f84616b;
    }

    public String toString() {
        if (m()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(p() * 5);
        sb2.append('[');
        sb2.append(this.f84615a[this.f84616b]);
        int i10 = this.f84616b;
        while (true) {
            i10++;
            if (i10 >= this.f84617c) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.f84615a[i10]);
        }
    }

    Object y() {
        return m() ? f84614d : this;
    }

    public j z(int startIndex, int endIndex) {
        j0.f0(startIndex, endIndex, p());
        if (startIndex == endIndex) {
            return f84614d;
        }
        int[] iArr = this.f84615a;
        int i10 = this.f84616b;
        return new j(iArr, startIndex + i10, i10 + endIndex);
    }

    private j(int[] array) {
        this(array, 0, array.length);
    }

    private j(int[] array, int start, int end) {
        this.f84615a = array;
        this.f84616b = start;
        this.f84617c = end;
    }
}