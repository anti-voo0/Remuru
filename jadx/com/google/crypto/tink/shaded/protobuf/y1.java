package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes5.dex */
public class y1 extends c<String> implements z1, RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final y1 f87203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final z1 f87204e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Object> f87205c;

    /* JADX INFO: compiled from: LazyStringArrayList.java */
    private static class a extends AbstractList<byte[]> implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y1 f87206a;

        a(y1 list) {
            this.f87206a = list;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void add(int index, byte[] s10) {
            this.f87206a.o(index, s10);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] get(int index) {
            return this.f87206a.y(index);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public byte[] remove(int index) {
            String strRemove = this.f87206a.remove(index);
            ((AbstractList) this).modCount++;
            return y1.s(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public byte[] set(int index, byte[] s10) {
            Object objI = this.f87206a.I(index, s10);
            ((AbstractList) this).modCount++;
            return y1.s(objI);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f87206a.size();
        }
    }

    /* JADX INFO: compiled from: LazyStringArrayList.java */
    private static class b extends AbstractList<u> implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y1 f87207a;

        b(y1 list) {
            this.f87207a = list;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void add(int index, u s10) {
            this.f87207a.m(index, s10);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public u get(int index) {
            return this.f87207a.W(index);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public u remove(int index) {
            String strRemove = this.f87207a.remove(index);
            ((AbstractList) this).modCount++;
            return y1.t(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public u set(int index, u s10) {
            Object objG = this.f87207a.G(index, s10);
            ((AbstractList) this).modCount++;
            return y1.t(objG);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f87207a.size();
        }
    }

    static {
        y1 y1Var = new y1(false);
        f87203d = y1Var;
        f87204e = y1Var;
    }

    public y1(z1 from) {
        super(true);
        this.f87205c = new ArrayList(from.size());
        addAll(from);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object G(int index, u s10) {
        b();
        return this.f87205c.set(index, s10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object I(int index, byte[] s10) {
        b();
        return this.f87205c.set(index, s10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int index, u element) {
        b();
        this.f87205c.add(index, element);
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int index, byte[] element) {
        b();
        this.f87205c.add(index, element);
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] s(Object o10) {
        return o10 instanceof byte[] ? (byte[]) o10 : o10 instanceof String ? r1.y((String) o10) : ((u) o10).v0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static u t(Object o10) {
        return o10 instanceof u ? (u) o10 : o10 instanceof String ? u.z((String) o10) : u.w((byte[]) o10);
    }

    private static String w(Object o10) {
        if (o10 instanceof String) {
            return (String) o10;
        }
        if (!(o10 instanceof u)) {
            return r1.z((byte[]) o10);
        }
        u uVar = (u) o10;
        uVar.getClass();
        return uVar.z0(r1.f86999b);
    }

    public static y1 x() {
        return f87203d;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public boolean A(Collection<byte[]> c10) {
        b();
        boolean zAddAll = this.f87205c.addAll(c10);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public y1 a2(int capacity) {
        if (capacity < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(capacity);
        arrayList.addAll(this.f87205c);
        return new y1((ArrayList<Object>) arrayList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public List<byte[]> D() {
        return new a(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public void D3(z1 other) {
        b();
        for (Object obj : other.V()) {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                this.f87205c.add(Arrays.copyOf(bArr, bArr.length));
            } else {
                this.f87205c.add(obj);
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public String remove(int index) {
        b();
        Object objRemove = this.f87205c.remove(index);
        ((AbstractList) this).modCount++;
        return w(objRemove);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public String set(int index, String s10) {
        b();
        return w(this.f87205c.set(index, s10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public boolean K(Collection<? extends u> values) {
        b();
        boolean zAddAll = this.f87205c.addAll(values);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public z1 N() {
        return b0() ? new q4(this) : this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public List<?> V() {
        return Collections.unmodifiableList(this.f87205c);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public u W(int index) {
        Object obj = this.f87205c.get(index);
        u uVarT = t(obj);
        if (uVarT != obj) {
            this.f87205c.set(index, uVarT);
        }
        return uVarT;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k3
    public List<u> Z() {
        return new b(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> c10) {
        return addAll(size(), c10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, com.google.crypto.tink.shaded.protobuf.r1.l
    public /* bridge */ /* synthetic */ boolean b0() {
        return super.b0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        b();
        this.f87205c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object o10) {
        return super.equals(o10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public void g(byte[] element) {
        b();
        this.f87205c.add(element);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public void g0(int index, byte[] s10) {
        I(index, s10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public void h1(int index, u s10) {
        G(index, s10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public Object k0(int index) {
        return this.f87205c.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void add(int index, String element) {
        b();
        this.f87205c.add(index, element);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public void p2(u element) {
        b();
        this.f87205c.add(element);
        ((AbstractList) this).modCount++;
    }

    @x
    public boolean q(String element) {
        b();
        this.f87205c.add(element);
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection c10) {
        return super.removeAll(c10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection c10) {
        return super.retainAll(c10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f87205c.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public byte[] y(int i10) {
        Object obj = this.f87205c.get(i10);
        byte[] bArrS = s(obj);
        if (bArrS != obj) {
            this.f87205c.set(i10, bArrS);
        }
        return bArrS;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public String get(int index) {
        Object obj = this.f87205c.get(index);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof u)) {
            byte[] bArr = (byte[]) obj;
            String strZ = r1.z(bArr);
            if (t4.t(bArr)) {
                this.f87205c.set(index, strZ);
            }
            return strZ;
        }
        u uVar = (u) obj;
        uVar.getClass();
        String strZ0 = uVar.z0(r1.f86999b);
        if (uVar.X()) {
            this.f87205c.set(index, strZ0);
        }
        return strZ0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    @x
    public /* bridge */ /* synthetic */ boolean add(Object element) {
        q((String) element);
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends String> c10) {
        b();
        if (c10 instanceof z1) {
            c10 = ((z1) c10).V();
        }
        boolean zAddAll = this.f87205c.addAll(index, c10);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object o10) {
        return super.remove(o10);
    }

    private y1(ArrayList<Object> list) {
        super(true);
        this.f87205c = list;
    }

    public y1() {
        this(10);
    }

    private y1(boolean isMutable) {
        super(isMutable);
        this.f87205c = Collections.EMPTY_LIST;
    }

    public y1(int initialCapacity) {
        this((ArrayList<Object>) new ArrayList(initialCapacity));
    }

    public y1(List<String> from) {
        this((ArrayList<Object>) new ArrayList(from));
    }
}