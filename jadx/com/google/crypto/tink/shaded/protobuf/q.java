package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: BooleanArrayList.java */
/* JADX INFO: loaded from: classes5.dex */
final class q extends c<Boolean> implements r1.a, RandomAccess, g3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final q f86976e = new q(new boolean[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean[] f86977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86978d;

    q() {
        this(new boolean[10], 0, true);
    }

    private void f(int index, boolean element) {
        int i10;
        b();
        if (index < 0 || index > (i10 = this.f86978d)) {
            throw new IndexOutOfBoundsException(m(index));
        }
        boolean[] zArr = this.f86977c;
        if (i10 < zArr.length) {
            System.arraycopy(zArr, index, zArr, index + 1, i10 - index);
        } else {
            boolean[] zArr2 = new boolean[androidx.datastore.preferences.protobuf.r.a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, index);
            System.arraycopy(this.f86977c, index, zArr2, index + 1, this.f86978d - index);
            this.f86977c = zArr2;
        }
        this.f86977c[index] = element;
        this.f86978d++;
        ((AbstractList) this).modCount++;
    }

    public static q i() {
        return f86976e;
    }

    private void j(int index) {
        if (index < 0 || index >= this.f86978d) {
            throw new IndexOutOfBoundsException(m(index));
        }
    }

    private String m(int index) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", index, ", Size:");
        sbA.append(this.f86978d);
        return sbA.toString();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.a
    public void C(boolean element) {
        b();
        int i10 = this.f86978d;
        boolean[] zArr = this.f86977c;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[androidx.datastore.preferences.protobuf.r.a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f86977c = zArr2;
        }
        boolean[] zArr3 = this.f86977c;
        int i11 = this.f86978d;
        this.f86978d = i11 + 1;
        zArr3[i11] = element;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        b();
        r1.d(collection);
        if (!(collection instanceof q)) {
            return super.addAll(collection);
        }
        q qVar = (q) collection;
        int i10 = qVar.f86978d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f86978d;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f86977c;
        if (i12 > zArr.length) {
            this.f86977c = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(qVar.f86977c, 0, this.f86977c, this.f86978d, qVar.f86978d);
        this.f86978d = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int index, Boolean element) {
        f(index, element.booleanValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    public boolean e(Boolean element) {
        C(element.booleanValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o10) {
        if (this == o10) {
            return true;
        }
        if (!(o10 instanceof q)) {
            return super.equals(o10);
        }
        q qVar = (q) o10;
        if (this.f86978d != qVar.f86978d) {
            return false;
        }
        boolean[] zArr = qVar.f86977c;
        for (int i10 = 0; i10 < this.f86978d; i10++) {
            if (this.f86977c[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.a
    public boolean getBoolean(int index) {
        j(index);
        return this.f86977c[index];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.a
    public boolean h(int index, boolean element) {
        b();
        j(index);
        boolean[] zArr = this.f86977c;
        boolean z10 = zArr[index];
        zArr[index] = element;
        return z10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iK = 1;
        for (int i10 = 0; i10 < this.f86978d; i10++) {
            iK = (iK * 31) + r1.k(this.f86977c[i10]);
        }
        return iK;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (!(element instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) element).booleanValue();
        int i10 = this.f86978d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f86977c[i11] == zBooleanValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Boolean get(int index) {
        return Boolean.valueOf(getBoolean(index));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int index) {
        b();
        j(index);
        boolean[] zArr = this.f86977c;
        boolean z10 = zArr[index];
        if (index < this.f86978d - 1) {
            System.arraycopy(zArr, index + 1, zArr, index, (r2 - index) - 1);
        }
        this.f86978d--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Boolean set(int index, Boolean element) {
        return Boolean.valueOf(h(index, element.booleanValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        b();
        if (toIndex < fromIndex) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f86977c;
        System.arraycopy(zArr, toIndex, zArr, fromIndex, this.f86978d - toIndex);
        this.f86978d -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f86978d;
    }

    private q(boolean[] other, int size, boolean isMutable) {
        super(isMutable);
        this.f86977c = other;
        this.f86978d = size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
    /* JADX INFO: renamed from: a */
    public r1.l<Boolean> a2(int capacity) {
        if (capacity >= this.f86978d) {
            return new q(Arrays.copyOf(this.f86977c, capacity), this.f86978d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object element) {
        e((Boolean) element);
        return true;
    }
}