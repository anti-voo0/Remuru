package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes2.dex */
public class p4 extends AbstractList<String> implements v1, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v1 f45037a;

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ListIterator<String> f45038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f45039b;

        a(int i10) {
            this.f45039b = i10;
            this.f45038a = p4.this.f45037a.listIterator(i10);
        }

        public void a(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(String str) {
            a(str);
            throw null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f45038a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f45038a.previous();
        }

        public void d(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f45038a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f45038a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f45038a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f45038a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(String str) {
            d(str);
            throw null;
        }
    }

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator<String> f45041a;

        b() {
            this.f45041a = p4.this.f45037a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f45041a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f45041a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public p4(v1 v1Var) {
        this.f45037a = v1Var;
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public boolean A(Collection<byte[]> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public List<byte[]> D() {
        return Collections.unmodifiableList(this.f45037a.D());
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public boolean K(Collection<? extends w> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public v1 N() {
        return this;
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public void T1(w wVar) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public List<?> V() {
        return this.f45037a.V();
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public w W(int i10) {
        return this.f45037a.W(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.j3
    public List<w> Z() {
        return Collections.unmodifiableList(this.f45037a.Z());
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public void Z2(int i10, w wVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        return this.f45037a.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public void g(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public void g0(int i10, byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public Object k0(int i10) {
        return this.f45037a.k0(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i10) {
        return new a(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public void s3(v1 v1Var) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f45037a.size();
    }

    @Override // androidx.datastore.preferences.protobuf.v1
    public byte[] y(int i10) {
        return this.f45037a.y(i10);
    }
}