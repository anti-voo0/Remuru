package com.google.common.collect;

import com.google.common.collect.p8;
import com.google.common.collect.q8;
import java.util.Arrays;

/* JADX INFO: compiled from: ObjectCountHashMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
class x8<K> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f83541i = 1073741824;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final float f83542j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f83543k = 4294967295L;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f83544l = -4294967296L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f83545m = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f83546n = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient Object[] f83547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f83548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f83549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient int f83550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int[] f83551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @com.google.common.annotations.e
    transient long[] f83552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient float f83553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int f83554h;

    /* JADX INFO: compiled from: ObjectCountHashMap.java */
    class a extends q8.f<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @a9
        final K f83555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f83556b;

        a(int i10) {
            this.f83555a = (K) x8.this.f83547a[i10];
            this.f83556b = i10;
        }

        @Override // com.google.common.collect.p8.a
        @a9
        public K a() {
            return this.f83555a;
        }

        @y5.a
        public int b(int count) {
            c();
            int i10 = this.f83556b;
            if (i10 == -1) {
                x8.this.v(this.f83555a, count);
                return 0;
            }
            int[] iArr = x8.this.f83548b;
            int i11 = iArr[i10];
            iArr[i10] = count;
            return i11;
        }

        void c() {
            int i10 = this.f83556b;
            if (i10 == -1 || i10 >= x8.this.D() || !com.google.common.base.d0.a(this.f83555a, x8.this.f83547a[this.f83556b])) {
                this.f83556b = x8.this.n(this.f83555a);
            }
        }

        @Override // com.google.common.collect.p8.a
        public int getCount() {
            c();
            int i10 = this.f83556b;
            if (i10 == -1) {
                return 0;
            }
            return x8.this.f83548b[i10];
        }
    }

    x8() {
        o(3, 1.0f);
    }

    private void A(int newSize) {
        int length = this.f83552f.length;
        if (newSize > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                z(iMax);
            }
        }
    }

    private void B(int newCapacity) {
        if (this.f83551e.length >= 1073741824) {
            this.f83554h = Integer.MAX_VALUE;
            return;
        }
        int i10 = ((int) (newCapacity * this.f83553g)) + 1;
        int[] iArrS = s(newCapacity);
        long[] jArr = this.f83552f;
        int length = iArrS.length - 1;
        for (int i11 = 0; i11 < this.f83549c; i11++) {
            int i12 = (int) (jArr[i11] >>> 32);
            int i13 = i12 & length;
            int i14 = iArrS[i13];
            iArrS[i13] = i11;
            jArr[i11] = (((long) i12) << 32) | (((long) i14) & 4294967295L);
        }
        this.f83554h = i10;
        this.f83551e = iArrS;
    }

    private static long E(long entry, int newNext) {
        return (entry & f83544l) | (4294967295L & ((long) newNext));
    }

    static <K> x8<K> c() {
        return new x8<>();
    }

    static <K> x8<K> d(int expectedSize) {
        return new x8<>(expectedSize);
    }

    private static int i(long entry) {
        return (int) (entry >>> 32);
    }

    private static int k(long entry) {
        return (int) entry;
    }

    private int m() {
        return this.f83551e.length - 1;
    }

    private static long[] r(int size) {
        long[] jArr = new long[size];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    private static int[] s(int size) {
        int[] iArr = new int[size];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private int x(@tb.a Object key, int hash) {
        int iM = m() & hash;
        int i10 = this.f83551e[iM];
        if (i10 == -1) {
            return 0;
        }
        int i11 = -1;
        while (true) {
            if (((int) (this.f83552f[i10] >>> 32)) == hash && com.google.common.base.d0.a(key, this.f83547a[i10])) {
                int i12 = this.f83548b[i10];
                if (i11 == -1) {
                    this.f83551e[iM] = (int) this.f83552f[i10];
                } else {
                    long[] jArr = this.f83552f;
                    jArr[i11] = E(jArr[i11], (int) jArr[i10]);
                }
                q(i10);
                this.f83549c--;
                this.f83550d++;
                return i12;
            }
            int i13 = (int) this.f83552f[i10];
            if (i13 == -1) {
                return 0;
            }
            i11 = i10;
            i10 = i13;
        }
    }

    void C(int index, int newValue) {
        com.google.common.base.j0.C(index, this.f83549c);
        this.f83548b[index] = newValue;
    }

    int D() {
        return this.f83549c;
    }

    public void a() {
        this.f83550d++;
        Arrays.fill(this.f83547a, 0, this.f83549c, (Object) null);
        Arrays.fill(this.f83548b, 0, this.f83549c, 0);
        Arrays.fill(this.f83551e, -1);
        Arrays.fill(this.f83552f, -1L);
        this.f83549c = 0;
    }

    public boolean b(@tb.a Object key) {
        return n(key) != -1;
    }

    void e(int minCapacity) {
        if (minCapacity > this.f83552f.length) {
            z(minCapacity);
        }
        if (minCapacity >= this.f83554h) {
            B(Math.max(2, Integer.highestOneBit(minCapacity - 1) << 1));
        }
    }

    int f() {
        return this.f83549c == 0 ? -1 : 0;
    }

    public int g(@tb.a Object key) {
        int iN = n(key);
        if (iN == -1) {
            return 0;
        }
        return this.f83548b[iN];
    }

    p8.a<K> h(int index) {
        com.google.common.base.j0.C(index, this.f83549c);
        return new a(index);
    }

    @a9
    K j(int i10) {
        com.google.common.base.j0.C(i10, this.f83549c);
        return (K) this.f83547a[i10];
    }

    int l(int index) {
        com.google.common.base.j0.C(index, this.f83549c);
        return this.f83548b[index];
    }

    int n(@tb.a Object key) {
        int iD = b6.d(key);
        int i10 = this.f83551e[m() & iD];
        while (i10 != -1) {
            long j10 = this.f83552f[i10];
            if (((int) (j10 >>> 32)) == iD && com.google.common.base.d0.a(key, this.f83547a[i10])) {
                return i10;
            }
            i10 = (int) j10;
        }
        return -1;
    }

    void o(int expectedSize, float loadFactor) {
        com.google.common.base.j0.e(expectedSize >= 0, "Initial capacity must be non-negative");
        com.google.common.base.j0.e(loadFactor > 0.0f, "Illegal load factor");
        int iA = b6.a(expectedSize, loadFactor);
        this.f83551e = s(iA);
        this.f83553g = loadFactor;
        this.f83547a = new Object[expectedSize];
        this.f83548b = new int[expectedSize];
        this.f83552f = r(expectedSize);
        this.f83554h = Math.max(1, (int) (iA * loadFactor));
    }

    void p(int entryIndex, @a9 K key, int value, int hash) {
        this.f83552f[entryIndex] = (((long) hash) << 32) | 4294967295L;
        this.f83547a[entryIndex] = key;
        this.f83548b[entryIndex] = value;
    }

    void q(int dstIndex) {
        int iD = D() - 1;
        if (dstIndex >= iD) {
            this.f83547a[dstIndex] = null;
            this.f83548b[dstIndex] = 0;
            this.f83552f[dstIndex] = -1;
            return;
        }
        Object[] objArr = this.f83547a;
        objArr[dstIndex] = objArr[iD];
        int[] iArr = this.f83548b;
        iArr[dstIndex] = iArr[iD];
        objArr[iD] = null;
        iArr[iD] = 0;
        long[] jArr = this.f83552f;
        long j10 = jArr[iD];
        jArr[dstIndex] = j10;
        jArr[iD] = -1;
        int iM = ((int) (j10 >>> 32)) & m();
        int[] iArr2 = this.f83551e;
        int i10 = iArr2[iM];
        if (i10 == iD) {
            iArr2[iM] = dstIndex;
            return;
        }
        while (true) {
            long[] jArr2 = this.f83552f;
            long j11 = jArr2[i10];
            int i11 = (int) j11;
            if (i11 == iD) {
                jArr2[i10] = E(j11, dstIndex);
                return;
            }
            i10 = i11;
        }
    }

    int t(int index) {
        int i10 = index + 1;
        if (i10 < this.f83549c) {
            return i10;
        }
        return -1;
    }

    int u(int oldNextIndex, int removedIndex) {
        return oldNextIndex - 1;
    }

    @y5.a
    public int v(@a9 K key, int value) {
        a3.d(value, "count");
        long[] jArr = this.f83552f;
        Object[] objArr = this.f83547a;
        int[] iArr = this.f83548b;
        int iD = b6.d(key);
        int iM = m() & iD;
        int i10 = this.f83549c;
        int[] iArr2 = this.f83551e;
        int i11 = iArr2[iM];
        if (i11 == -1) {
            iArr2[iM] = i10;
        } else {
            while (true) {
                long j10 = jArr[i11];
                if (((int) (j10 >>> 32)) == iD && com.google.common.base.d0.a(key, objArr[i11])) {
                    int i12 = iArr[i11];
                    iArr[i11] = value;
                    return i12;
                }
                int i13 = (int) j10;
                if (i13 == -1) {
                    jArr[i11] = E(j10, i10);
                    break;
                }
                i11 = i13;
            }
        }
        if (i10 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i14 = i10 + 1;
        A(i14);
        p(i10, key, value, iD);
        this.f83549c = i14;
        if (i10 >= this.f83554h) {
            B(this.f83551e.length * 2);
        }
        this.f83550d++;
        return 0;
    }

    @y5.a
    public int w(@tb.a Object key) {
        return x(key, b6.d(key));
    }

    @y5.a
    int y(int entryIndex) {
        return x(this.f83547a[entryIndex], (int) (this.f83552f[entryIndex] >>> 32));
    }

    void z(int newCapacity) {
        this.f83547a = Arrays.copyOf(this.f83547a, newCapacity);
        this.f83548b = Arrays.copyOf(this.f83548b, newCapacity);
        long[] jArr = this.f83552f;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, newCapacity);
        if (newCapacity > length) {
            Arrays.fill(jArrCopyOf, length, newCapacity, -1L);
        }
        this.f83552f = jArrCopyOf;
    }

    x8(x8<? extends K> map) {
        o(map.D(), 1.0f);
        int iF = map.f();
        while (iF != -1) {
            v(map.j(iF), map.l(iF));
            iF = map.t(iF);
        }
    }

    x8(int capacity) {
        this(capacity, 1.0f);
    }

    x8(int expectedSize, float loadFactor) {
        o(expectedSize, loadFactor);
    }
}