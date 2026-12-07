package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.p1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
final class c0 extends c<Double> implements p1.b, RandomAccess, e3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c0 f44824e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double[] f44825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44826d;

    static {
        c0 c0Var = new c0(new double[0], 0);
        f44824e = c0Var;
        c0Var.R();
    }

    c0() {
        this(new double[10], 0);
    }

    private void f(int i10, double d10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f44826d)) {
            throw new IndexOutOfBoundsException(m(i10));
        }
        double[] dArr = this.f44825c;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[r.a(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f44825c, i10, dArr2, i10 + 1, this.f44826d - i10);
            this.f44825c = dArr2;
        }
        this.f44825c[i10] = d10;
        this.f44826d++;
        ((AbstractList) this).modCount++;
    }

    public static c0 i() {
        return f44824e;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f44826d) {
            throw new IndexOutOfBoundsException(m(i10));
        }
    }

    private String m(int i10) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", i10, ", Size:");
        sbA.append(this.f44826d);
        return sbA.toString();
    }

    @Override // androidx.datastore.preferences.protobuf.p1.b
    public void L(double d10) {
        b();
        int i10 = this.f44826d;
        double[] dArr = this.f44825c;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[r.a(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f44825c = dArr2;
        }
        double[] dArr3 = this.f44825c;
        int i11 = this.f44826d;
        this.f44826d = i11 + 1;
        dArr3[i11] = d10;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        b();
        p1.d(collection);
        if (!(collection instanceof c0)) {
            return super.addAll(collection);
        }
        c0 c0Var = (c0) collection;
        int i10 = c0Var.f44826d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f44826d;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f44825c;
        if (i12 > dArr.length) {
            this.f44825c = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c0Var.f44825c, 0, this.f44825c, this.f44826d, c0Var.f44826d);
        this.f44826d = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Double d10) {
        f(i10, d10.doubleValue());
    }

    public boolean e(Double d10) {
        L(d10.doubleValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return super.equals(obj);
        }
        c0 c0Var = (c0) obj;
        if (this.f44826d != c0Var.f44826d) {
            return false;
        }
        double[] dArr = c0Var.f44825c;
        for (int i10 = 0; i10 < this.f44826d; i10++) {
            if (Double.doubleToLongBits(this.f44825c[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.b
    public double getDouble(int i10) {
        j(i10);
        return this.f44825c[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iS = 1;
        for (int i10 = 0; i10 < this.f44826d; i10++) {
            iS = (iS * 31) + p1.s(Double.doubleToLongBits(this.f44825c[i10]));
        }
        return iS;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Double get(int i10) {
        return Double.valueOf(getDouble(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Double remove(int i10) {
        b();
        j(i10);
        double[] dArr = this.f44825c;
        double d10 = dArr[i10];
        if (i10 < this.f44826d - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (r3 - i10) - 1);
        }
        this.f44826d--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Double set(int i10, Double d10) {
        return Double.valueOf(u(i10, d10.doubleValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f44825c;
        System.arraycopy(dArr, i11, dArr, i10, this.f44826d - i11);
        this.f44826d -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f44826d;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.b
    public double u(int i10, double d10) {
        b();
        j(i10);
        double[] dArr = this.f44825c;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    private c0(double[] dArr, int i10) {
        this.f44825c = dArr;
        this.f44826d = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p1.k<Double> a2(int i10) {
        if (i10 >= this.f44826d) {
            return new c0(Arrays.copyOf(this.f44825c, i10), this.f44826d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        e((Double) obj);
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f44826d; i10++) {
            if (obj.equals(Double.valueOf(this.f44825c[i10]))) {
                double[] dArr = this.f44825c;
                System.arraycopy(dArr, i10 + 1, dArr, i10, (this.f44826d - i10) - 1);
                this.f44826d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}