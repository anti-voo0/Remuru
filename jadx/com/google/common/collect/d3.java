package com.google.common.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: CompactHashSet.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@z3
class d3<E> extends AbstractSet<E> implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @com.google.common.annotations.e
    static final double f82480f = 0.001d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f82481g = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @tb.a
    private transient Object f82482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.a
    private transient int[] f82483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @com.google.common.annotations.e
    @tb.a
    transient Object[] f82484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient int f82485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f82486e;

    /* JADX INFO: compiled from: CompactHashSet.java */
    class a implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f82487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f82488b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f82489c = -1;

        a() {
            this.f82487a = d3.this.f82485d;
            this.f82488b = d3.this.w();
        }

        private void a() {
            if (d3.this.f82485d != this.f82487a) {
                throw new ConcurrentModificationException();
            }
        }

        void b() {
            this.f82487a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f82488b >= 0;
        }

        @Override // java.util.Iterator
        @a9
        public E next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f82488b;
            this.f82489c = i10;
            E e10 = (E) d3.c(d3.this, i10);
            this.f82488b = d3.this.x(this.f82488b);
            return e10;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            a3.e(this.f82489c >= 0);
            b();
            d3 d3Var = d3.this;
            d3Var.remove(d3.c(d3Var, this.f82489c));
            this.f82488b = d3.this.e(this.f82488b, this.f82489c);
            this.f82489c = -1;
        }
    }

    d3() {
        E(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @com.google.common.annotations.d
    private void M(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i10 = stream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException(android.support.v4.media.a.a("Invalid size: ", i10));
        }
        E(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            add(stream.readObject());
        }
    }

    private Object[] O() {
        Object[] objArr = this.f82484c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private int[] Q() {
        int[] iArr = this.f82483b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private Object S() {
        Object obj = this.f82482a;
        Objects.requireNonNull(obj);
        return obj;
    }

    private void U(int newSize) {
        int iMin;
        int length = Q().length;
        if (newSize <= length || (iMin = Math.min(kotlinx.coroutines.internal.f0.f110419j, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        T(iMin);
    }

    @y5.a
    private int X(int oldMask, int newCapacity, int targetHash, int targetEntryIndex) {
        Object objA = e3.a(newCapacity);
        int i10 = newCapacity - 1;
        if (targetEntryIndex != 0) {
            e3.i(objA, targetHash & i10, targetEntryIndex + 1);
        }
        Object obj = this.f82482a;
        Objects.requireNonNull(obj);
        int[] iArrQ = Q();
        for (int i11 = 0; i11 <= oldMask; i11++) {
            int iH = e3.h(obj, i11);
            while (iH != 0) {
                int i12 = iH - 1;
                int i13 = iArrQ[i12];
                int i14 = ((~oldMask) & i13) | i11;
                int i15 = i14 & i10;
                int iH2 = e3.h(objA, i15);
                e3.i(objA, i15, iH);
                iArrQ[i12] = e3.d(i14, iH2, i10);
                iH = i13 & oldMask;
            }
        }
        this.f82482a = objA;
        c0(i10);
        return i10;
    }

    private void Y(int i10, E value) {
        O()[i10] = value;
    }

    private void a0(int i10, int value) {
        Q()[i10] = value;
    }

    static Object c(d3 d3Var, int i10) {
        return d3Var.O()[i10];
    }

    private void c0(int mask) {
        this.f82485d = e3.d(this.f82485d, 32 - Integer.numberOfLeadingZeros(mask), 31);
    }

    @com.google.common.annotations.d
    private void f0(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            stream.writeObject(it.next());
        }
    }

    public static <E> d3<E> j() {
        return new d3<>();
    }

    public static <E> d3<E> l(Collection<? extends E> collection) {
        d3<E> d3Var = new d3<>(collection.size());
        d3Var.addAll(collection);
        return d3Var;
    }

    @SafeVarargs
    public static <E> d3<E> m(E... elements) {
        d3<E> d3Var = new d3<>(elements.length);
        Collections.addAll(d3Var, elements);
        return d3Var;
    }

    private Set<E> n(int tableSize) {
        return new LinkedHashSet(tableSize, 1.0f);
    }

    public static <E> d3<E> o(int expectedSize) {
        return new d3<>(expectedSize);
    }

    private E s(int i10) {
        return (E) O()[i10];
    }

    private int t(int i10) {
        return Q()[i10];
    }

    private int z() {
        return (1 << (this.f82485d & 31)) - 1;
    }

    void B() {
        this.f82485d += 32;
    }

    void E(int expectedSize) {
        com.google.common.base.j0.e(expectedSize >= 0, "Expected size must be >= 0");
        this.f82485d = com.google.common.primitives.l.h(expectedSize, 1, kotlinx.coroutines.internal.f0.f110419j);
    }

    void F(int entryIndex, @a9 E object, int hash, int mask) {
        a0(entryIndex, e3.d(hash, 0, mask));
        Y(entryIndex, object);
    }

    @com.google.common.annotations.e
    boolean G() {
        return q() != null;
    }

    void I(int dstIndex, int mask) {
        Object obj = this.f82482a;
        Objects.requireNonNull(obj);
        int[] iArrQ = Q();
        Object[] objArrO = O();
        int size = size();
        int i10 = size - 1;
        if (dstIndex >= i10) {
            objArrO[dstIndex] = null;
            iArrQ[dstIndex] = 0;
            return;
        }
        Object obj2 = objArrO[i10];
        objArrO[dstIndex] = obj2;
        objArrO[i10] = null;
        iArrQ[dstIndex] = iArrQ[i10];
        iArrQ[i10] = 0;
        int iD = b6.d(obj2) & mask;
        int iH = e3.h(obj, iD);
        if (iH == size) {
            e3.i(obj, iD, dstIndex + 1);
            return;
        }
        while (true) {
            int i11 = iH - 1;
            int i12 = iArrQ[i11];
            int i13 = i12 & mask;
            if (i13 == size) {
                iArrQ[i11] = e3.d(i12, dstIndex + 1, mask);
                return;
            }
            iH = i13;
        }
    }

    boolean J() {
        return this.f82482a == null;
    }

    void T(int newCapacity) {
        this.f82483b = Arrays.copyOf(Q(), newCapacity);
        this.f82484c = Arrays.copyOf(O(), newCapacity);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @y5.a
    public boolean add(@a9 E object) {
        if (J()) {
            f();
        }
        Set<E> setQ = q();
        if (setQ != null) {
            return setQ.add(object);
        }
        int[] iArrQ = Q();
        Object[] objArrO = O();
        int i10 = this.f82486e;
        int i11 = i10 + 1;
        int iD = b6.d(object);
        int iZ = z();
        int i12 = iD & iZ;
        Object obj = this.f82482a;
        Objects.requireNonNull(obj);
        int iH = e3.h(obj, i12);
        if (iH != 0) {
            int i13 = ~iZ;
            int i14 = iD & i13;
            int i15 = 0;
            while (true) {
                int i16 = iH - 1;
                int i17 = iArrQ[i16];
                if ((i17 & i13) == i14 && com.google.common.base.d0.a(object, objArrO[i16])) {
                    return false;
                }
                int i18 = i17 & iZ;
                i15++;
                if (i18 != 0) {
                    iH = i18;
                } else {
                    if (i15 >= 9) {
                        return i().add(object);
                    }
                    if (i11 > iZ) {
                        iZ = X(iZ, e3.e(iZ), iD, i10);
                    } else {
                        iArrQ[i16] = e3.d(i17, i11, iZ);
                    }
                }
            }
        } else if (i11 > iZ) {
            iZ = X(iZ, e3.e(iZ), iD, i10);
        } else {
            Object obj2 = this.f82482a;
            Objects.requireNonNull(obj2);
            e3.i(obj2, i12, i11);
        }
        U(i11);
        F(i10, object, iD, iZ);
        this.f82486e = i11;
        B();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (J()) {
            return;
        }
        B();
        Set<E> setQ = q();
        if (setQ != null) {
            this.f82485d = com.google.common.primitives.l.h(size(), 3, kotlinx.coroutines.internal.f0.f110419j);
            setQ.clear();
            this.f82482a = null;
            this.f82486e = 0;
            return;
        }
        Arrays.fill(O(), 0, this.f82486e, (Object) null);
        Object obj = this.f82482a;
        Objects.requireNonNull(obj);
        e3.g(obj);
        Arrays.fill(Q(), 0, this.f82486e, 0);
        this.f82486e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tb.a Object object) {
        if (J()) {
            return false;
        }
        Set<E> setQ = q();
        if (setQ != null) {
            return setQ.contains(object);
        }
        int iD = b6.d(object);
        int iZ = z();
        Object obj = this.f82482a;
        Objects.requireNonNull(obj);
        int iH = e3.h(obj, iD & iZ);
        if (iH == 0) {
            return false;
        }
        int i10 = ~iZ;
        int i11 = iD & i10;
        do {
            int i12 = iH - 1;
            int i13 = Q()[i12];
            if ((i13 & i10) == i11 && com.google.common.base.d0.a(object, O()[i12])) {
                return true;
            }
            iH = i13 & iZ;
        } while (iH != 0);
        return false;
    }

    int e(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove - 1;
    }

    public void e0() {
        if (J()) {
            return;
        }
        Set<E> setQ = q();
        if (setQ != null) {
            Set<E> setN = n(size());
            setN.addAll(setQ);
            this.f82482a = setN;
            return;
        }
        int i10 = this.f82486e;
        if (i10 < Q().length) {
            T(i10);
        }
        int iJ = e3.j(i10);
        int iZ = z();
        if (iJ < iZ) {
            X(iZ, iJ, 0, 0);
        }
    }

    @y5.a
    int f() {
        com.google.common.base.j0.h0(J(), "Arrays already allocated");
        int i10 = this.f82485d;
        int iJ = e3.j(i10);
        this.f82482a = e3.a(iJ);
        c0(iJ - 1);
        this.f82483b = new int[i10];
        this.f82484c = new Object[i10];
        return i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @y5.a
    Set<E> i() {
        Set<E> setN = n(z() + 1);
        int iW = w();
        while (iW >= 0) {
            setN.add(O()[iW]);
            iW = x(iW);
        }
        this.f82482a = setN;
        this.f82483b = null;
        this.f82484c = null;
        B();
        return setN;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setQ = q();
        return setQ != null ? setQ.iterator() : new a();
    }

    @com.google.common.annotations.e
    @tb.a
    Set<E> q() {
        Object obj = this.f82482a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @y5.a
    public boolean remove(@tb.a Object object) {
        if (J()) {
            return false;
        }
        Set<E> setQ = q();
        if (setQ != null) {
            return setQ.remove(object);
        }
        int iZ = z();
        Object obj = this.f82482a;
        Objects.requireNonNull(obj);
        int iF = e3.f(object, null, iZ, obj, Q(), O(), null);
        if (iF == -1) {
            return false;
        }
        I(iF, iZ);
        this.f82486e--;
        B();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setQ = q();
        return setQ != null ? setQ.size() : this.f82486e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (J()) {
            return new Object[0];
        }
        Set<E> setQ = q();
        return setQ != null ? setQ.toArray() : Arrays.copyOf(O(), this.f82486e);
    }

    int w() {
        return isEmpty() ? -1 : 0;
    }

    int x(int entryIndex) {
        int i10 = entryIndex + 1;
        if (i10 < this.f82486e) {
            return i10;
        }
        return -1;
    }

    d3(int expectedSize) {
        E(expectedSize);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @y5.a
    public <T> T[] toArray(T[] tArr) {
        if (J()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setQ = q();
        if (setQ != null) {
            return (T[]) setQ.toArray(tArr);
        }
        return (T[]) w8.n(O(), 0, this.f82486e, tArr);
    }
}