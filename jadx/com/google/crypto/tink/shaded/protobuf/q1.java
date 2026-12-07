package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: IntArrayList.java */
/* JADX INFO: loaded from: classes5.dex */
final class q1 extends c<Integer> implements r1.g, RandomAccess, g3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final q1 f86979e = new q1(new int[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f86980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86981d;

    q1() {
        this(new int[10], 0, true);
    }

    private void f(int index, int element) {
        int i10;
        b();
        if (index < 0 || index > (i10 = this.f86981d)) {
            throw new IndexOutOfBoundsException(m(index));
        }
        int[] iArr = this.f86980c;
        if (i10 < iArr.length) {
            System.arraycopy(iArr, index, iArr, index + 1, i10 - index);
        } else {
            int[] iArr2 = new int[androidx.datastore.preferences.protobuf.r.a(i10, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, index);
            System.arraycopy(this.f86980c, index, iArr2, index + 1, this.f86981d - index);
            this.f86980c = iArr2;
        }
        this.f86980c[index] = element;
        this.f86981d++;
        ((AbstractList) this).modCount++;
    }

    public static q1 i() {
        return f86979e;
    }

    private void j(int index) {
        if (index < 0 || index >= this.f86981d) {
            throw new IndexOutOfBoundsException(m(index));
        }
    }

    private String m(int index) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", index, ", Size:");
        sbA.append(this.f86981d);
        return sbA.toString();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        b();
        r1.d(collection);
        if (!(collection instanceof q1)) {
            return super.addAll(collection);
        }
        q1 q1Var = (q1) collection;
        int i10 = q1Var.f86981d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f86981d;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f86980c;
        if (i12 > iArr.length) {
            this.f86980c = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(q1Var.f86980c, 0, this.f86980c, this.f86981d, q1Var.f86981d);
        this.f86981d = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int index, Integer element) {
        f(index, element.intValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.g
    public void d0(int element) {
        b();
        int i10 = this.f86981d;
        int[] iArr = this.f86980c;
        if (i10 == iArr.length) {
            int[] iArr2 = new int[androidx.datastore.preferences.protobuf.r.a(i10, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            this.f86980c = iArr2;
        }
        int[] iArr3 = this.f86980c;
        int i11 = this.f86981d;
        this.f86981d = i11 + 1;
        iArr3[i11] = element;
    }

    public boolean e(Integer element) {
        d0(element.intValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o10) {
        if (this == o10) {
            return true;
        }
        if (!(o10 instanceof q1)) {
            return super.equals(o10);
        }
        q1 q1Var = (q1) o10;
        if (this.f86981d != q1Var.f86981d) {
            return false;
        }
        int[] iArr = q1Var.f86980c;
        for (int i10 = 0; i10 < this.f86981d; i10++) {
            if (this.f86980c[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.g
    public int getInt(int index) {
        j(index);
        return this.f86980c[index];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f86981d; i11++) {
            i10 = (i10 * 31) + this.f86980c[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (!(element instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) element).intValue();
        int i10 = this.f86981d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f86980c[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Integer get(int index) {
        return Integer.valueOf(getInt(index));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Integer remove(int index) {
        b();
        j(index);
        int[] iArr = this.f86980c;
        int i10 = iArr[index];
        if (index < this.f86981d - 1) {
            System.arraycopy(iArr, index + 1, iArr, index, (r2 - index) - 1);
        }
        this.f86981d--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Integer set(int index, Integer element) {
        return Integer.valueOf(p(index, element.intValue()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.g
    public int p(int index, int element) {
        b();
        j(index);
        int[] iArr = this.f86980c;
        int i10 = iArr[index];
        iArr[index] = element;
        return i10;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        b();
        if (toIndex < fromIndex) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f86980c;
        System.arraycopy(iArr, toIndex, iArr, fromIndex, this.f86981d - toIndex);
        this.f86981d -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f86981d;
    }

    private q1(int[] other, int size, boolean isMutable) {
        super(isMutable);
        this.f86980c = other;
        this.f86981d = size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
    /* JADX INFO: renamed from: a */
    public r1.l<Integer> a2(int capacity) {
        if (capacity >= this.f86981d) {
            return new q1(Arrays.copyOf(this.f86980c, capacity), this.f86981d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object element) {
        e((Integer) element);
        return true;
    }
}