package com.google.common.primitives;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ImmutableLongArray.java */
/* JADX INFO: loaded from: classes4.dex */
@f
@y5.j
@com.google.common.annotations.b
public final class k implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k f84621d = new k(new long[0], 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f84622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f84623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f84624c;

    /* JADX INFO: compiled from: ImmutableLongArray.java */
    static class b extends AbstractList<Long> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k f84625a;

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long get(int index) {
            return Long.valueOf(this.f84625a.k(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(@tb.a Object target) {
            return indexOf(target) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(@tb.a Object object) {
            if (object instanceof b) {
                return this.f84625a.equals(((b) object).f84625a);
            }
            if (!(object instanceof List)) {
                return false;
            }
            List list = (List) object;
            if (size() != list.size()) {
                return false;
            }
            int i10 = this.f84625a.f84623b;
            for (Object obj : list) {
                if (obj instanceof Long) {
                    int i11 = i10 + 1;
                    if (this.f84625a.f84622a[i10] == ((Long) obj).longValue()) {
                        i10 = i11;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f84625a.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(@tb.a Object target) {
            if (target instanceof Long) {
                return this.f84625a.l(((Long) target).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(@tb.a Object target) {
            if (target instanceof Long) {
                return this.f84625a.o(((Long) target).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f84625a.p();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<Long> subList(int fromIndex, int toIndex) {
            return this.f84625a.z(fromIndex, toIndex).d();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f84625a.toString();
        }

        private b(k parent) {
            this.f84625a = parent;
        }
    }

    /* JADX INFO: compiled from: ImmutableLongArray.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long[] f84626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f84627b = 0;

        c(int initialCapacity) {
            this.f84626a = new long[initialCapacity];
        }

        private void g(int numberToAdd) {
            int i10 = this.f84627b + numberToAdd;
            long[] jArr = this.f84626a;
            if (i10 > jArr.length) {
                this.f84626a = Arrays.copyOf(jArr, h(jArr.length, i10));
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
        public c a(long value) {
            g(1);
            long[] jArr = this.f84626a;
            int i10 = this.f84627b;
            jArr[i10] = value;
            this.f84627b = i10 + 1;
            return this;
        }

        @y5.a
        public c b(k values) {
            g(values.p());
            System.arraycopy(values.f84622a, values.f84623b, this.f84626a, this.f84627b, values.p());
            this.f84627b = values.p() + this.f84627b;
            return this;
        }

        @y5.a
        public c c(Iterable<Long> values) {
            if (values instanceof Collection) {
                d((Collection) values);
                return this;
            }
            Iterator<Long> it = values.iterator();
            while (it.hasNext()) {
                a(it.next().longValue());
            }
            return this;
        }

        @y5.a
        public c d(Collection<Long> values) {
            g(values.size());
            for (Long l10 : values) {
                long[] jArr = this.f84626a;
                int i10 = this.f84627b;
                this.f84627b = i10 + 1;
                jArr[i10] = l10.longValue();
            }
            return this;
        }

        @y5.a
        public c e(long[] values) {
            g(values.length);
            System.arraycopy(values, 0, this.f84626a, this.f84627b, values.length);
            this.f84627b += values.length;
            return this;
        }

        public k f() {
            int i10 = this.f84627b;
            return i10 == 0 ? k.f84621d : new k(this.f84626a, 0, i10);
        }
    }

    public static c e() {
        return new c(10);
    }

    public static c f(int initialCapacity) {
        j0.k(initialCapacity >= 0, "Invalid initialCapacity: %s", initialCapacity);
        return new c(initialCapacity);
    }

    public static k h(Iterable<Long> values) {
        if (values instanceof Collection) {
            return i((Collection) values);
        }
        c cVarE = e();
        cVarE.c(values);
        return cVarE.f();
    }

    public static k i(Collection<Long> values) {
        return values.isEmpty() ? f84621d : new k(n.C(values));
    }

    public static k j(long[] values) {
        return values.length == 0 ? f84621d : new k(Arrays.copyOf(values, values.length));
    }

    private boolean n() {
        return this.f84623b > 0 || this.f84624c < this.f84622a.length;
    }

    public static k q() {
        return f84621d;
    }

    public static k r(long e02) {
        return new k(new long[]{e02}, 0, 1);
    }

    public static k s(long e02, long e12) {
        return new k(new long[]{e02, e12}, 0, 2);
    }

    public static k t(long e02, long e12, long e22) {
        return new k(new long[]{e02, e12, e22}, 0, 3);
    }

    public static k u(long e02, long e12, long e22, long e32) {
        return new k(new long[]{e02, e12, e22, e32}, 0, 4);
    }

    public static k v(long e02, long e12, long e22, long e32, long e42) {
        return new k(new long[]{e02, e12, e22, e32, e42}, 0, 5);
    }

    public static k w(long e02, long e12, long e22, long e32, long e42, long e52) {
        return new k(new long[]{e02, e12, e22, e32, e42, e52}, 0, 6);
    }

    public static k x(long first, long... rest) {
        j0.e(rest.length <= 2147483646, "the total number of elements must fit in an int");
        int length = rest.length + 1;
        long[] jArr = new long[length];
        jArr[0] = first;
        System.arraycopy(rest, 0, jArr, 1, rest.length);
        return new k(jArr, 0, length);
    }

    public long[] A() {
        return Arrays.copyOfRange(this.f84622a, this.f84623b, this.f84624c);
    }

    public k B() {
        return n() ? new k(A()) : this;
    }

    Object C() {
        return B();
    }

    public List<Long> d() {
        return new b();
    }

    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof k)) {
            return false;
        }
        k kVar = (k) object;
        if (p() != kVar.p()) {
            return false;
        }
        for (int i10 = 0; i10 < p(); i10++) {
            if (k(i10) != kVar.k(i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean g(long target) {
        return l(target) >= 0;
    }

    public int hashCode() {
        int iL = 1;
        for (int i10 = this.f84623b; i10 < this.f84624c; i10++) {
            iL = (iL * 31) + n.l(this.f84622a[i10]);
        }
        return iL;
    }

    public long k(int index) {
        j0.C(index, p());
        return this.f84622a[this.f84623b + index];
    }

    public int l(long target) {
        for (int i10 = this.f84623b; i10 < this.f84624c; i10++) {
            if (this.f84622a[i10] == target) {
                return i10 - this.f84623b;
            }
        }
        return -1;
    }

    public boolean m() {
        return this.f84624c == this.f84623b;
    }

    public int o(long target) {
        int i10;
        int i11 = this.f84624c;
        do {
            i11--;
            i10 = this.f84623b;
            if (i11 < i10) {
                return -1;
            }
        } while (this.f84622a[i11] != target);
        return i11 - i10;
    }

    public int p() {
        return this.f84624c - this.f84623b;
    }

    public String toString() {
        if (m()) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(p() * 5);
        sb2.append('[');
        sb2.append(this.f84622a[this.f84623b]);
        int i10 = this.f84623b;
        while (true) {
            i10++;
            if (i10 >= this.f84624c) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(this.f84622a[i10]);
        }
    }

    Object y() {
        return m() ? f84621d : this;
    }

    public k z(int startIndex, int endIndex) {
        j0.f0(startIndex, endIndex, p());
        if (startIndex == endIndex) {
            return f84621d;
        }
        long[] jArr = this.f84622a;
        int i10 = this.f84623b;
        return new k(jArr, startIndex + i10, i10 + endIndex);
    }

    private k(long[] array) {
        this(array, 0, array.length);
    }

    private k(long[] array, int start, int end) {
        this.f84622a = array;
        this.f84623b = start;
        this.f84624c = end;
    }
}