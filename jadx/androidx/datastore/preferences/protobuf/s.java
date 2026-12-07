package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.p1;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: BooleanArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
final class s extends c<Boolean> implements p1.a, RandomAccess, e3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final s f45111e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean[] f45112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f45113d;

    static {
        s sVar = new s(new boolean[0], 0);
        f45111e = sVar;
        sVar.R();
    }

    s() {
        this(new boolean[10], 0);
    }

    private void f(int i10, boolean z10) {
        int i11;
        b();
        if (i10 < 0 || i10 > (i11 = this.f45113d)) {
            throw new IndexOutOfBoundsException(m(i10));
        }
        boolean[] zArr = this.f45112c;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[r.a(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f45112c, i10, zArr2, i10 + 1, this.f45113d - i10);
            this.f45112c = zArr2;
        }
        this.f45112c[i10] = z10;
        this.f45113d++;
        ((AbstractList) this).modCount++;
    }

    public static s i() {
        return f45111e;
    }

    private void j(int i10) {
        if (i10 < 0 || i10 >= this.f45113d) {
            throw new IndexOutOfBoundsException(m(i10));
        }
    }

    private String m(int i10) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", i10, ", Size:");
        sbA.append(this.f45113d);
        return sbA.toString();
    }

    @Override // androidx.datastore.preferences.protobuf.p1.a
    public void C(boolean z10) {
        b();
        int i10 = this.f45113d;
        boolean[] zArr = this.f45112c;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[r.a(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f45112c = zArr2;
        }
        boolean[] zArr3 = this.f45112c;
        int i11 = this.f45113d;
        this.f45113d = i11 + 1;
        zArr3[i11] = z10;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        b();
        p1.d(collection);
        if (!(collection instanceof s)) {
            return super.addAll(collection);
        }
        s sVar = (s) collection;
        int i10 = sVar.f45113d;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f45113d;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f45112c;
        if (i12 > zArr.length) {
            this.f45112c = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(sVar.f45112c, 0, this.f45112c, this.f45113d, sVar.f45113d);
        this.f45113d = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Boolean bool) {
        f(i10, bool.booleanValue());
    }

    public boolean e(Boolean bool) {
        C(bool.booleanValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return super.equals(obj);
        }
        s sVar = (s) obj;
        if (this.f45113d != sVar.f45113d) {
            return false;
        }
        boolean[] zArr = sVar.f45112c;
        for (int i10 = 0; i10 < this.f45113d; i10++) {
            if (this.f45112c[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.a
    public boolean getBoolean(int i10) {
        j(i10);
        return this.f45112c[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.p1.a
    public boolean h(int i10, boolean z10) {
        b();
        j(i10);
        boolean[] zArr = this.f45112c;
        boolean z11 = zArr[i10];
        zArr[i10] = z10;
        return z11;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iK = 1;
        for (int i10 = 0; i10 < this.f45113d; i10++) {
            iK = (iK * 31) + p1.k(this.f45112c[i10]);
        }
        return iK;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i10) {
        return Boolean.valueOf(getBoolean(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i10) {
        b();
        j(i10);
        boolean[] zArr = this.f45112c;
        boolean z10 = zArr[i10];
        if (i10 < this.f45113d - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (r2 - i10) - 1);
        }
        this.f45113d--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z10);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i10, Boolean bool) {
        return Boolean.valueOf(h(i10, bool.booleanValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        b();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f45112c;
        System.arraycopy(zArr, i11, zArr, i10, this.f45113d - i11);
        this.f45113d -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f45113d;
    }

    private s(boolean[] zArr, int i10) {
        this.f45112c = zArr;
        this.f45113d = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
    /* JADX INFO: renamed from: a */
    public p1.k<Boolean> a2(int i10) {
        if (i10 >= this.f45113d) {
            return new s(Arrays.copyOf(this.f45112c, i10), this.f45113d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        e((Boolean) obj);
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        b();
        for (int i10 = 0; i10 < this.f45113d; i10++) {
            if (obj.equals(Boolean.valueOf(this.f45112c[i10]))) {
                boolean[] zArr = this.f45112c;
                System.arraycopy(zArr, i10 + 1, zArr, i10, (this.f45113d - i10) - 1);
                this.f45113d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}