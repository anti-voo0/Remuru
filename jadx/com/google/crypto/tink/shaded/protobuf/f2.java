package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LongArrayList.java */
/* JADX INFO: loaded from: classes5.dex */
final class f2 extends c<Long> implements r1.j, RandomAccess, g3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f2 f86827e = new f2(new long[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f86828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86829d;

    f2() {
        this(new long[10], 0, true);
    }

    private void f(int index, long element) {
        int i10;
        b();
        if (index < 0 || index > (i10 = this.f86829d)) {
            throw new IndexOutOfBoundsException(m(index));
        }
        long[] jArr = this.f86828c;
        if (i10 < jArr.length) {
            System.arraycopy(jArr, index, jArr, index + 1, i10 - index);
        } else {
            long[] jArr2 = new long[androidx.datastore.preferences.protobuf.r.a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, index);
            System.arraycopy(this.f86828c, index, jArr2, index + 1, this.f86829d - index);
            this.f86828c = jArr2;
        }
        this.f86828c[index] = element;
        this.f86829d++;
        ((AbstractList) this).modCount++;
    }

    public static f2 i() {
        return f86827e;
    }

    private void j(int index) {
        if (index < 0 || index >= this.f86829d) {
            throw new IndexOutOfBoundsException(m(index));
        }
    }

    private String m(int index) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", index, ", Size:");
        sbA.append(this.f86829d);
        return sbA.toString();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.j
    public void H(long element) {
        b();
        int i10 = this.f86829d;
        long[] jArr = this.f86828c;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[androidx.datastore.preferences.protobuf.r.a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f86828c = jArr2;
        }
        long[] jArr3 = this.f86828c;
        int i11 = this.f86829d;
        this.f86829d = i11 + 1;
        jArr3[i11] = element;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        b();
        r1.d(collection);
        if (!(collection instanceof f2)) {
            return super.addAll(collection);
        }
        f2 f2Var = (f2) collection;
        int i10 = f2Var.f86829d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f86829d;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f86828c;
        if (i12 > jArr.length) {
            this.f86828c = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(f2Var.f86828c, 0, this.f86828c, this.f86829d, f2Var.f86829d);
        this.f86829d = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int index, Long element) {
        f(index, element.longValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    public boolean e(Long element) {
        H(element.longValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o10) {
        if (this == o10) {
            return true;
        }
        if (!(o10 instanceof f2)) {
            return super.equals(o10);
        }
        f2 f2Var = (f2) o10;
        if (this.f86829d != f2Var.f86829d) {
            return false;
        }
        long[] jArr = f2Var.f86828c;
        for (int i10 = 0; i10 < this.f86829d; i10++) {
            if (this.f86828c[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.j
    public long getLong(int index) {
        j(index);
        return this.f86828c[index];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iS = 1;
        for (int i10 = 0; i10 < this.f86829d; i10++) {
            iS = (iS * 31) + r1.s(this.f86828c[i10]);
        }
        return iS;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (!(element instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) element).longValue();
        int i10 = this.f86829d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f86828c[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Long get(int index) {
        return Long.valueOf(getLong(index));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long remove(int index) {
        b();
        j(index);
        long[] jArr = this.f86828c;
        long j10 = jArr[index];
        if (index < this.f86829d - 1) {
            System.arraycopy(jArr, index + 1, jArr, index, (r3 - index) - 1);
        }
        this.f86829d--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long set(int index, Long element) {
        return Long.valueOf(v(index, element.longValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        b();
        if (toIndex < fromIndex) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f86828c;
        System.arraycopy(jArr, toIndex, jArr, fromIndex, this.f86829d - toIndex);
        this.f86829d -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f86829d;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.j
    public long v(int index, long element) {
        b();
        j(index);
        long[] jArr = this.f86828c;
        long j10 = jArr[index];
        jArr[index] = element;
        return j10;
    }

    private f2(long[] other, int size, boolean isMutable) {
        super(isMutable);
        this.f86828c = other;
        this.f86829d = size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
    /* JADX INFO: renamed from: a */
    public r1.l<Long> a2(int capacity) {
        if (capacity >= this.f86829d) {
            return new f2(Arrays.copyOf(this.f86828c, capacity), this.f86829d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object element) {
        e((Long) element);
        return true;
    }
}