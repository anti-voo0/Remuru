package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.p1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: FloatArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
final class e1 extends c<Float> implements p1.f, RandomAccess, e3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e1 f44852e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f44853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44854d;

    static {
        e1 e1Var = new e1(new float[0], 0);
        f44852e = e1Var;
        e1Var.R();
    }

    e1() {
        this(new float[10], 0);
    }

    private void f(int i10, float f10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f44854d)) {
            throw new IndexOutOfBoundsException(m(i10));
        }
        float[] fArr = this.f44853c;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[r.a(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f44853c, i10, fArr2, i10 + 1, this.f44854d - i10);
            this.f44853c = fArr2;
        }
        this.f44853c[i10] = f10;
        this.f44854d++;
        ((AbstractList) this).modCount++;
    }

    public static e1 i() {
        return f44852e;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f44854d) {
            throw new IndexOutOfBoundsException(m(i10));
        }
    }

    private String m(int i10) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", i10, ", Size:");
        sbA.append(this.f44854d);
        return sbA.toString();
    }

    @Override // androidx.datastore.preferences.protobuf.p1.f
    public void P(float f10) {
        b();
        int i10 = this.f44854d;
        float[] fArr = this.f44853c;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[r.a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f44853c = fArr2;
        }
        float[] fArr3 = this.f44853c;
        int i11 = this.f44854d;
        this.f44854d = i11 + 1;
        fArr3[i11] = f10;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        b();
        p1.d(collection);
        if (!(collection instanceof e1)) {
            return super.addAll(collection);
        }
        e1 e1Var = (e1) collection;
        int i10 = e1Var.f44854d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f44854d;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f44853c;
        if (i12 > fArr.length) {
            this.f44853c = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(e1Var.f44853c, 0, this.f44853c, this.f44854d, e1Var.f44854d);
        this.f44854d = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Float f10) {
        f(i10, f10.floatValue());
    }

    public boolean e(Float f10) {
        P(f10.floatValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return super.equals(obj);
        }
        e1 e1Var = (e1) obj;
        if (this.f44854d != e1Var.f44854d) {
            return false;
        }
        float[] fArr = e1Var.f44853c;
        for (int i10 = 0; i10 < this.f44854d; i10++) {
            if (Float.floatToIntBits(this.f44853c[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.f
    public float getFloat(int i10) {
        j(i10);
        return this.f44853c[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f44854d; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f44853c[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Float get(int i10) {
        return Float.valueOf(getFloat(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Float remove(int i10) {
        b();
        j(i10);
        float[] fArr = this.f44853c;
        float f10 = fArr[i10];
        if (i10 < this.f44854d - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (r2 - i10) - 1);
        }
        this.f44854d--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Float set(int i10, Float f10) {
        return Float.valueOf(r(i10, f10.floatValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.p1.f
    public float r(int i10, float f10) {
        b();
        j(i10);
        float[] fArr = this.f44853c;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f44853c;
        System.arraycopy(fArr, i11, fArr, i10, this.f44854d - i11);
        this.f44854d -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f44854d;
    }

    private e1(float[] fArr, int i10) {
        this.f44853c = fArr;
        this.f44854d = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
    /* JADX INFO: renamed from: a */
    public p1.k<Float> a2(int i10) {
        if (i10 >= this.f44854d) {
            return new e1(Arrays.copyOf(this.f44853c, i10), this.f44854d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        e((Float) obj);
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f44854d; i10++) {
            if (obj.equals(Float.valueOf(this.f44853c[i10]))) {
                float[] fArr = this.f44853c;
                System.arraycopy(fArr, i10 + 1, fArr, i10, (this.f44854d - i10) - 1);
                this.f44854d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}