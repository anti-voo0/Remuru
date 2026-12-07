package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.p1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LongArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
final class z1 extends c<Long> implements p1.i, RandomAccess, e3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final z1 f45291e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f45292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45293d;

    static {
        z1 z1Var = new z1(new long[0], 0);
        f45291e = z1Var;
        z1Var.R();
    }

    z1() {
        this(new long[10], 0);
    }

    private void f(int i10, long j10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f45293d)) {
            throw new IndexOutOfBoundsException(m(i10));
        }
        long[] jArr = this.f45292c;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[r.a(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f45292c, i10, jArr2, i10 + 1, this.f45293d - i10);
            this.f45292c = jArr2;
        }
        this.f45292c[i10] = j10;
        this.f45293d++;
        ((AbstractList) this).modCount++;
    }

    public static z1 i() {
        return f45291e;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f45293d) {
            throw new IndexOutOfBoundsException(m(i10));
        }
    }

    private String m(int i10) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", i10, ", Size:");
        sbA.append(this.f45293d);
        return sbA.toString();
    }

    @Override // androidx.datastore.preferences.protobuf.p1.i
    public void H(long j10) {
        b();
        int i10 = this.f45293d;
        long[] jArr = this.f45292c;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[r.a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f45292c = jArr2;
        }
        long[] jArr3 = this.f45292c;
        int i11 = this.f45293d;
        this.f45293d = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        b();
        p1.d(collection);
        if (!(collection instanceof z1)) {
            return super.addAll(collection);
        }
        z1 z1Var = (z1) collection;
        int i10 = z1Var.f45293d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f45293d;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f45292c;
        if (i12 > jArr.length) {
            this.f45292c = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(z1Var.f45292c, 0, this.f45292c, this.f45293d, z1Var.f45293d);
        this.f45293d = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Long l10) {
        f(i10, l10.longValue());
    }

    public boolean e(Long l10) {
        H(l10.longValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return super.equals(obj);
        }
        z1 z1Var = (z1) obj;
        if (this.f45293d != z1Var.f45293d) {
            return false;
        }
        long[] jArr = z1Var.f45292c;
        for (int i10 = 0; i10 < this.f45293d; i10++) {
            if (this.f45292c[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.i
    public long getLong(int i10) {
        j(i10);
        return this.f45292c[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iS = 1;
        for (int i10 = 0; i10 < this.f45293d; i10++) {
            iS = (iS * 31) + p1.s(this.f45292c[i10]);
        }
        return iS;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Long get(int i10) {
        return Long.valueOf(getLong(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long remove(int i10) {
        b();
        j(i10);
        long[] jArr = this.f45292c;
        long j10 = jArr[i10];
        if (i10 < this.f45293d - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (r3 - i10) - 1);
        }
        this.f45293d--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long set(int i10, Long l10) {
        return Long.valueOf(v(i10, l10.longValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f45292c;
        System.arraycopy(jArr, i11, jArr, i10, this.f45293d - i11);
        this.f45293d -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f45293d;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.i
    public long v(int i10, long j10) {
        b();
        j(i10);
        long[] jArr = this.f45292c;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    private z1(long[] jArr, int i10) {
        this.f45292c = jArr;
        this.f45293d = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
    /* JADX INFO: renamed from: a */
    public p1.k<Long> a2(int i10) {
        if (i10 >= this.f45293d) {
            return new z1(Arrays.copyOf(this.f45292c, i10), this.f45293d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        e((Long) obj);
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f45293d; i10++) {
            if (obj.equals(Long.valueOf(this.f45292c[i10]))) {
                long[] jArr = this.f45292c;
                System.arraycopy(jArr, i10 + 1, jArr, i10, (this.f45293d - i10) - 1);
                this.f45293d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}