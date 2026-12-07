package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ProtobufArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
final class h3<E> extends c<E> implements RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h3<Object> f44865e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private E[] f44866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44867d;

    static {
        h3<Object> h3Var = new h3<>(new Object[0], 0);
        f44865e = h3Var;
        h3Var.R();
    }

    h3() {
        this(new Object[10], 0);
    }

    private static <E> E[] c(int i10) {
        return (E[]) new Object[i10];
    }

    public static <E> h3<E> e() {
        return (h3<E>) f44865e;
    }

    private void f(int i10) {
        if (i10 < 0 || i10 >= this.f44867d) {
            throw new IndexOutOfBoundsException(i(i10));
        }
    }

    private String i(int i10) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", i10, ", Size:");
        sbA.append(this.f44867d);
        return sbA.toString();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        b();
        int i10 = this.f44867d;
        E[] eArr = this.f44866c;
        if (i10 == eArr.length) {
            this.f44866c = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f44866c;
        int i11 = this.f44867d;
        this.f44867d = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        f(i10);
        return this.f44866c[i10];
    }

    @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public h3<E> a2(int i10) {
        if (i10 >= this.f44867d) {
            return new h3<>(Arrays.copyOf(this.f44866c, i10), this.f44867d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public E remove(int i10) {
        b();
        f(i10);
        E[] eArr = this.f44866c;
        E e10 = eArr[i10];
        if (i10 < this.f44867d - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (r2 - i10) - 1);
        }
        this.f44867d--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        b();
        f(i10);
        E[] eArr = this.f44866c;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f44867d;
    }

    private h3(E[] eArr, int i10) {
        this.f44866c = eArr;
        this.f44867d = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        int i11;
        b();
        if (i10 >= 0 && i10 <= (i11 = this.f44867d)) {
            E[] eArr = this.f44866c;
            if (i11 < eArr.length) {
                System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
            } else {
                E[] eArr2 = (E[]) new Object[r.a(i11, 3, 2, 1)];
                System.arraycopy(eArr, 0, eArr2, 0, i10);
                System.arraycopy(this.f44866c, i10, eArr2, i10 + 1, this.f44867d - i10);
                this.f44866c = eArr2;
            }
            this.f44866c[i10] = e10;
            this.f44867d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(i(i10));
    }
}