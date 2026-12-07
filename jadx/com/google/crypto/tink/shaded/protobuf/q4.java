package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class q4 extends AbstractList<String> implements z1, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z1 f86991a;

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ListIterator<String> f86992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f86993b;

        a(final int val$index) {
            this.f86993b = val$index;
            this.f86992a = q4.this.f86991a.listIterator(val$index);
        }

        public void a(String o10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(String o10) {
            a(o10);
            throw null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f86992a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f86992a.previous();
        }

        public void d(String o10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f86992a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f86992a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f86992a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f86992a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(String o10) {
            d(o10);
            throw null;
        }
    }

    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator<String> f86995a;

        b() {
            this.f86995a = q4.this.f86991a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f86995a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f86995a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public q4(z1 list) {
        this.f86991a = list;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public boolean A(Collection<byte[]> element) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public List<byte[]> D() {
        return Collections.unmodifiableList(this.f86991a.D());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public void D3(z1 other) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public boolean K(Collection<? extends u> element) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public z1 N() {
        return this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public List<?> V() {
        return this.f86991a.V();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public u W(int index) {
        return this.f86991a.W(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.k3
    public List<u> Z() {
        return Collections.unmodifiableList(this.f86991a.Z());
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get(int index) {
        return this.f86991a.get(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public void g(byte[] element) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public void g0(int index, byte[] element) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public void h1(int index, u element) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public Object k0(int index) {
        return this.f86991a.k0(index);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(final int index) {
        return new a(index);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public void p2(u element) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f86991a.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.z1
    public byte[] y(int index) {
        return this.f86991a.y(index);
    }
}