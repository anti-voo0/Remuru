package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ProtobufArrayList.java */
/* JADX INFO: loaded from: classes5.dex */
final class j3<E> extends c<E> implements RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final j3<Object> f86858e = new j3<>(new Object[0], 0, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private E[] f86859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f86860d;

    j3() {
        this(new Object[10], 0, true);
    }

    private static <E> E[] c(int i10) {
        return (E[]) new Object[i10];
    }

    public static <E> j3<E> e() {
        return (j3<E>) f86858e;
    }

    private void f(int index) {
        if (index < 0 || index >= this.f86860d) {
            throw new IndexOutOfBoundsException(i(index));
        }
    }

    private String i(int index) {
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Index:", index, ", Size:");
        sbA.append(this.f86860d);
        return sbA.toString();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        b();
        int i10 = this.f86860d;
        E[] eArr = this.f86859c;
        if (i10 == eArr.length) {
            this.f86859c = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f86859c;
        int i11 = this.f86860d;
        this.f86860d = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        f(index);
        return this.f86859c[index];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public j3<E> a2(int capacity) {
        if (capacity >= this.f86860d) {
            return new j3<>(Arrays.copyOf(this.f86859c, capacity), this.f86860d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    public E remove(int index) {
        b();
        f(index);
        E[] eArr = this.f86859c;
        E e10 = eArr[index];
        if (index < this.f86860d - 1) {
            System.arraycopy(eArr, index + 1, eArr, index, (r2 - index) - 1);
        }
        this.f86860d--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        b();
        f(index);
        E[] eArr = this.f86859c;
        E e10 = eArr[index];
        eArr[index] = element;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f86860d;
    }

    private j3(E[] array, int size, boolean isMutable) {
        super(isMutable);
        this.f86859c = array;
        this.f86860d = size;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        int i11;
        b();
        if (i10 >= 0 && i10 <= (i11 = this.f86860d)) {
            E[] eArr = this.f86859c;
            if (i11 < eArr.length) {
                System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
            } else {
                E[] eArr2 = (E[]) new Object[androidx.datastore.preferences.protobuf.r.a(i11, 3, 2, 1)];
                System.arraycopy(eArr, 0, eArr2, 0, i10);
                System.arraycopy(this.f86859c, i10, eArr2, i10 + 1, this.f86860d - i10);
                this.f86859c = eArr2;
            }
            this.f86859c[i10] = e10;
            this.f86860d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(i(i10));
    }
}