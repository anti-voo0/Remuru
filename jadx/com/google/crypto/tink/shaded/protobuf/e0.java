package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: classes5.dex */
final class e0 extends c<Double> implements r1.b, RandomAccess, g3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e0 f86809e = new e0(new double[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double[] f86810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86811d;

    e0() {
        this(new double[10], 0, true);
    }

    private void f(int index, double element) {
        int i10;
        b();
        if (index < 0 || index > (i10 = this.f86811d)) {
            throw new IndexOutOfBoundsException(m(index));
        }
        double[] dArr = this.f86810c;
        if (i10 < dArr.length) {
            System.arraycopy(dArr, index, dArr, index + 1, i10 - index);
        } else {
            double[] dArr2 = new double[androidx.datastore.preferences.protobuf.r.a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, index);
            System.arraycopy(this.f86810c, index, dArr2, index + 1, this.f86811d - index);
            this.f86810c = dArr2;
        }
        this.f86810c[index] = element;
        this.f86811d++;
        ((AbstractList) this).modCount++;
    }

    public static e0 i() {
        return f86809e;
    }

    private void j(int index) {
        if (index < 0 || index >= this.f86811d) {
            throw new IndexOutOfBoundsException(m(index));
        }
    }

    private String m(int index) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", index, ", Size:");
        sbA.append(this.f86811d);
        return sbA.toString();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.b
    public void L(double element) {
        b();
        int i10 = this.f86811d;
        double[] dArr = this.f86810c;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[androidx.datastore.preferences.protobuf.r.a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f86810c = dArr2;
        }
        double[] dArr3 = this.f86810c;
        int i11 = this.f86811d;
        this.f86811d = i11 + 1;
        dArr3[i11] = element;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        b();
        r1.d(collection);
        if (!(collection instanceof e0)) {
            return super.addAll(collection);
        }
        e0 e0Var = (e0) collection;
        int i10 = e0Var.f86811d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f86811d;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f86810c;
        if (i12 > dArr.length) {
            this.f86810c = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(e0Var.f86810c, 0, this.f86810c, this.f86811d, e0Var.f86811d);
        this.f86811d = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int index, Double element) {
        f(index, element.doubleValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    public boolean e(Double element) {
        L(element.doubleValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o10) {
        if (this == o10) {
            return true;
        }
        if (!(o10 instanceof e0)) {
            return super.equals(o10);
        }
        e0 e0Var = (e0) o10;
        if (this.f86811d != e0Var.f86811d) {
            return false;
        }
        double[] dArr = e0Var.f86810c;
        for (int i10 = 0; i10 < this.f86811d; i10++) {
            if (Double.doubleToLongBits(this.f86810c[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.b
    public double getDouble(int index) {
        j(index);
        return this.f86810c[index];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iS = 1;
        for (int i10 = 0; i10 < this.f86811d; i10++) {
            iS = (iS * 31) + r1.s(Double.doubleToLongBits(this.f86810c[i10]));
        }
        return iS;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (!(element instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) element).doubleValue();
        int i10 = this.f86811d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f86810c[i11] == dDoubleValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Double get(int index) {
        return Double.valueOf(getDouble(index));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Double remove(int index) {
        b();
        j(index);
        double[] dArr = this.f86810c;
        double d10 = dArr[index];
        if (index < this.f86811d - 1) {
            System.arraycopy(dArr, index + 1, dArr, index, (r3 - index) - 1);
        }
        this.f86811d--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Double set(int index, Double element) {
        return Double.valueOf(u(index, element.doubleValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        b();
        if (toIndex < fromIndex) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f86810c;
        System.arraycopy(dArr, toIndex, dArr, fromIndex, this.f86811d - toIndex);
        this.f86811d -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f86811d;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.b
    public double u(int index, double element) {
        b();
        j(index);
        double[] dArr = this.f86810c;
        double d10 = dArr[index];
        dArr[index] = element;
        return d10;
    }

    private e0(double[] other, int size, boolean isMutable) {
        super(isMutable);
        this.f86810c = other;
        this.f86811d = size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
    /* JADX INFO: renamed from: a */
    public r1.l<Double> a2(int capacity) {
        if (capacity >= this.f86811d) {
            return new e0(Arrays.copyOf(this.f86810c, capacity), this.f86811d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object element) {
        e((Double) element);
        return true;
    }
}