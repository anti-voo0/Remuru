package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
public class u1 extends c<String> implements v1, RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u1 f45141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v1 f45142e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Object> f45143c;

    /* JADX INFO: compiled from: LazyStringArrayList.java */
    private static class a extends AbstractList<byte[]> implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u1 f45144a;

        a(u1 u1Var) {
            this.f45144a = u1Var;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void add(int i10, byte[] bArr) {
            this.f45144a.o(i10, bArr);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public byte[] get(int i10) {
            return this.f45144a.y(i10);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public byte[] remove(int i10) {
            String strRemove = this.f45144a.remove(i10);
            ((AbstractList) this).modCount++;
            return u1.q(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public byte[] set(int i10, byte[] bArr) {
            Object objG = this.f45144a.G(i10, bArr);
            ((AbstractList) this).modCount++;
            return u1.q(objG);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f45144a.size();
        }
    }

    /* JADX INFO: compiled from: LazyStringArrayList.java */
    private static class b extends AbstractList<w> implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u1 f45145a;

        b(u1 u1Var) {
            this.f45145a = u1Var;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void add(int i10, w wVar) {
            this.f45145a.m(i10, wVar);
            ((AbstractList) this).modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public w get(int i10) {
            return this.f45145a.W(i10);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public w remove(int i10) {
            String strRemove = this.f45145a.remove(i10);
            ((AbstractList) this).modCount++;
            return u1.s(strRemove);
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public w set(int i10, w wVar) {
            Object objF = this.f45145a.F(i10, wVar);
            ((AbstractList) this).modCount++;
            return u1.s(objF);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f45145a.size();
        }
    }

    static {
        u1 u1Var = new u1();
        f45141d = u1Var;
        u1Var.R();
        f45142e = u1Var;
    }

    public u1() {
        this(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object F(int i10, w wVar) {
        b();
        return this.f45143c.set(i10, wVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object G(int i10, byte[] bArr) {
        b();
        return this.f45143c.set(i10, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i10, w wVar) {
        b();
        this.f45143c.add(i10, wVar);
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(int i10, byte[] bArr) {
        b();
        this.f45143c.add(i10, bArr);
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] q(Object obj) {
        return obj instanceof byte[] ? (byte[]) obj : obj instanceof String ? p1.y((String) obj) : ((w) obj).p0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static w s(Object obj) {
        return obj instanceof w ? (w) obj : obj instanceof String ? w.z((String) obj) : w.w((byte[]) obj);
    }

    private static String t(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof w)) {
            return p1.z((byte[]) obj);
        }
        w wVar = (w) obj;
        wVar.getClass();
        return wVar.s0(p1.f45010a);
    }

    static u1 w() {
        return f45141d;
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public boolean A(Collection<byte[]> collection) {
        b();
        boolean zAddAll = this.f45143c.addAll(collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        b();
        Object objRemove = this.f45143c.remove(i10);
        ((AbstractList) this).modCount++;
        return t(objRemove);
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public List<byte[]> D() {
        return new a(this);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        b();
        return t(this.f45143c.set(i10, str));
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public boolean K(Collection<? extends w> collection) {
        b();
        boolean zAddAll = this.f45143c.addAll(collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public v1 N() {
        return b0() ? new p4(this) : this;
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public void T1(w wVar) {
        b();
        this.f45143c.add(wVar);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public List<?> V() {
        return Collections.unmodifiableList(this.f45143c);
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public w W(int i10) {
        Object obj = this.f45143c.get(i10);
        w wVarS = s(obj);
        if (wVarS != obj) {
            this.f45143c.set(i10, wVarS);
        }
        return wVarS;
    }

    @Override // androidx.datastore.preferences.protobuf.j3
    public List<w> Z() {
        return new b(this);
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public void Z2(int i10, w wVar) {
        F(i10, wVar);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // androidx.datastore.preferences.protobuf.c, androidx.datastore.preferences.protobuf.p1.k
    public /* bridge */ /* synthetic */ boolean b0() {
        return super.b0();
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        b();
        this.f45143c.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public void g(byte[] bArr) {
        b();
        this.f45143c.add(bArr);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public void g0(int i10, byte[] bArr) {
        G(i10, bArr);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public Object k0(int i10) {
        return this.f45143c.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        b();
        this.f45143c.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public void s3(v1 v1Var) {
        b();
        for (Object obj : v1Var.V()) {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                this.f45143c.add(Arrays.copyOf(bArr, bArr.length));
            } else {
                this.f45143c.add(obj);
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f45143c.size();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f45143c.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (!(obj instanceof w)) {
            byte[] bArr = (byte[]) obj;
            String strZ = p1.z(bArr);
            if (r4.t(bArr)) {
                this.f45143c.set(i10, strZ);
            }
            return strZ;
        }
        w wVar = (w) obj;
        wVar.getClass();
        String strS0 = wVar.s0(p1.f45010a);
        if (wVar.Q()) {
            this.f45143c.set(i10, strS0);
        }
        return strS0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.datastore.preferences.protobuf.v1
    public byte[] y(int i10) {
        Object obj = this.f45143c.get(i10);
        byte[] bArrQ = q(obj);
        if (bArrQ != obj) {
            this.f45143c.set(i10, bArrQ);
        }
        return bArrQ;
    }

    @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public u1 a2(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.f45143c);
        return new u1((ArrayList<Object>) arrayList);
    }

    public u1(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends String> collection) {
        b();
        if (collection instanceof v1) {
            collection = ((v1) collection).V();
        }
        boolean zAddAll = this.f45143c.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public u1(v1 v1Var) {
        this.f45143c = new ArrayList(v1Var.size());
        addAll(v1Var);
    }

    public u1(List<String> list) {
        this((ArrayList<Object>) new ArrayList(list));
    }

    private u1(ArrayList<Object> arrayList) {
        this.f45143c = arrayList;
    }
}