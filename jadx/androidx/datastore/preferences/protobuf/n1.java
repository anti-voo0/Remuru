package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.p1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: IntArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
final class n1 extends c<Integer> implements p1.g, RandomAccess, e3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final n1 f44943e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f44944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44945d;

    static {
        n1 n1Var = new n1(new int[0], 0);
        f44943e = n1Var;
        n1Var.R();
    }

    n1() {
        this(new int[10], 0);
    }

    private void f(int i10, int i11) {
        int i12;
        b();
        if (i10 < 0 || i10 > (i12 = this.f44945d)) {
            throw new IndexOutOfBoundsException(m(i10));
        }
        int[] iArr = this.f44944c;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[r.a(i12, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f44944c, i10, iArr2, i10 + 1, this.f44945d - i10);
            this.f44944c = iArr2;
        }
        this.f44944c[i10] = i11;
        this.f44945d++;
        ((AbstractList) this).modCount++;
    }

    public static n1 i() {
        return f44943e;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f44945d) {
            throw new IndexOutOfBoundsException(m(i10));
        }
    }

    private String m(int i10) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", i10, ", Size:");
        sbA.append(this.f44945d);
        return sbA.toString();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        b();
        p1.d(collection);
        if (!(collection instanceof n1)) {
            return super.addAll(collection);
        }
        n1 n1Var = (n1) collection;
        int i10 = n1Var.f44945d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f44945d;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f44944c;
        if (i12 > iArr.length) {
            this.f44944c = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(n1Var.f44944c, 0, this.f44944c, this.f44945d, n1Var.f44945d);
        this.f44945d = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Integer num) {
        f(i10, num.intValue());
    }

    @Override // androidx.datastore.preferences.protobuf.p1.g
    public void d0(int i10) {
        b();
        int i11 = this.f44945d;
        int[] iArr = this.f44944c;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[r.a(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f44944c = iArr2;
        }
        int[] iArr3 = this.f44944c;
        int i12 = this.f44945d;
        this.f44945d = i12 + 1;
        iArr3[i12] = i10;
    }

    public boolean e(Integer num) {
        d0(num.intValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return super.equals(obj);
        }
        n1 n1Var = (n1) obj;
        if (this.f44945d != n1Var.f44945d) {
            return false;
        }
        int[] iArr = n1Var.f44944c;
        for (int i10 = 0; i10 < this.f44945d; i10++) {
            if (this.f44944c[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.g
    public int getInt(int i10) {
        j(i10);
        return this.f44944c[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f44945d; i11++) {
            i10 = (i10 * 31) + this.f44944c[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Integer get(int i10) {
        return Integer.valueOf(getInt(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i10) {
        b();
        j(i10);
        int[] iArr = this.f44944c;
        int i11 = iArr[i10];
        if (i10 < this.f44945d - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (r2 - i10) - 1);
        }
        this.f44945d--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(p(i10, num.intValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.p1.g
    public int p(int i10, int i11) {
        b();
        j(i10);
        int[] iArr = this.f44944c;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f44944c;
        System.arraycopy(iArr, i11, iArr, i10, this.f44945d - i11);
        this.f44945d -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f44945d;
    }

    private n1(int[] iArr, int i10) {
        this.f44944c = iArr;
        this.f44945d = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
    /* JADX INFO: renamed from: a */
    public p1.k<Integer> a2(int i10) {
        if (i10 >= this.f44945d) {
            return new n1(Arrays.copyOf(this.f44944c, i10), this.f44945d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        e((Integer) obj);
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f44945d; i10++) {
            if (obj.equals(Integer.valueOf(this.f44944c[i10]))) {
                int[] iArr = this.f44944c;
                System.arraycopy(iArr, i10 + 1, iArr, i10, (this.f44945d - i10) - 1);
                this.f44945d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}