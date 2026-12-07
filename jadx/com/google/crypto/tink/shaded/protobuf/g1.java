package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: FloatArrayList.java */
/* JADX INFO: loaded from: classes5.dex */
final class g1 extends c<Float> implements r1.f, RandomAccess, g3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final g1 f86830e = new g1(new float[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f86831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86832d;

    g1() {
        this(new float[10], 0, true);
    }

    private void f(int index, float element) {
        int i10;
        b();
        if (index < 0 || index > (i10 = this.f86832d)) {
            throw new IndexOutOfBoundsException(m(index));
        }
        float[] fArr = this.f86831c;
        if (i10 < fArr.length) {
            System.arraycopy(fArr, index, fArr, index + 1, i10 - index);
        } else {
            float[] fArr2 = new float[androidx.datastore.preferences.protobuf.r.a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, index);
            System.arraycopy(this.f86831c, index, fArr2, index + 1, this.f86832d - index);
            this.f86831c = fArr2;
        }
        this.f86831c[index] = element;
        this.f86832d++;
        ((AbstractList) this).modCount++;
    }

    public static g1 i() {
        return f86830e;
    }

    private void j(int index) {
        if (index < 0 || index >= this.f86832d) {
            throw new IndexOutOfBoundsException(m(index));
        }
    }

    private String m(int index) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", index, ", Size:");
        sbA.append(this.f86832d);
        return sbA.toString();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.f
    public void P(float element) {
        b();
        int i10 = this.f86832d;
        float[] fArr = this.f86831c;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[androidx.datastore.preferences.protobuf.r.a(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f86831c = fArr2;
        }
        float[] fArr3 = this.f86831c;
        int i11 = this.f86832d;
        this.f86832d = i11 + 1;
        fArr3[i11] = element;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        b();
        r1.d(collection);
        if (!(collection instanceof g1)) {
            return super.addAll(collection);
        }
        g1 g1Var = (g1) collection;
        int i10 = g1Var.f86832d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f86832d;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f86831c;
        if (i12 > fArr.length) {
            this.f86831c = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(g1Var.f86831c, 0, this.f86831c, this.f86832d, g1Var.f86832d);
        this.f86832d = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int index, Float element) {
        f(index, element.floatValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    public boolean e(Float element) {
        P(element.floatValue());
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o10) {
        if (this == o10) {
            return true;
        }
        if (!(o10 instanceof g1)) {
            return super.equals(o10);
        }
        g1 g1Var = (g1) o10;
        if (this.f86832d != g1Var.f86832d) {
            return false;
        }
        float[] fArr = g1Var.f86831c;
        for (int i10 = 0; i10 < this.f86832d; i10++) {
            if (Float.floatToIntBits(this.f86831c[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.f
    public float getFloat(int index) {
        j(index);
        return this.f86831c[index];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f86832d; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f86831c[i10]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (!(element instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) element).floatValue();
        int i10 = this.f86832d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f86831c[i11] == fFloatValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Float get(int index) {
        return Float.valueOf(getFloat(index));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Float remove(int index) {
        b();
        j(index);
        float[] fArr = this.f86831c;
        float f10 = fArr[index];
        if (index < this.f86832d - 1) {
            System.arraycopy(fArr, index + 1, fArr, index, (r2 - index) - 1);
        }
        this.f86832d--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Float set(int index, Float element) {
        return Float.valueOf(r(index, element.floatValue()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.f
    public float r(int index, float element) {
        b();
        j(index);
        float[] fArr = this.f86831c;
        float f10 = fArr[index];
        fArr[index] = element;
        return f10;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        b();
        if (toIndex < fromIndex) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f86831c;
        System.arraycopy(fArr, toIndex, fArr, fromIndex, this.f86832d - toIndex);
        this.f86832d -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f86832d;
    }

    private g1(float[] other, int size, boolean isMutable) {
        super(isMutable);
        this.f86831c = other;
        this.f86832d = size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
    /* JADX INFO: renamed from: a */
    public r1.l<Float> a2(int capacity) {
        if (capacity >= this.f86832d) {
            return new g1(Arrays.copyOf(this.f86831c, capacity), this.f86832d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object element) {
        e((Float) element);
        return true;
    }
}