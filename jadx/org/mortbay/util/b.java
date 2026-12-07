package org.mortbay.util;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: SingletonList.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends AbstractList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f117259a;

    /* JADX INFO: compiled from: SingletonList.java */
    private class a implements ListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f117260a;

        a() {
            this.f117260a = 0;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("SingletonList.add()");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f117260a == 0;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f117260a == 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            int i10 = this.f117260a;
            if (i10 != 0) {
                throw new NoSuchElementException();
            }
            this.f117260a = i10 + 1;
            return b.this.f117259a;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f117260a;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i10 = this.f117260a;
            if (i10 != 1) {
                throw new NoSuchElementException();
            }
            this.f117260a = i10 - 1;
            return b.this.f117259a;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f117260a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("SingletonList.remove()");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("SingletonList.add()");
        }

        a(int i10) {
            if (i10 < 0 || i10 > 1) {
                throw new IndexOutOfBoundsException(android.support.v4.media.a.a("index ", i10));
            }
            this.f117260a = i10;
        }
    }

    private b(Object obj) {
        this.f117259a = obj;
    }

    public static b c(Object obj) {
        return new b(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        if (i10 == 0) {
            return this.f117259a;
        }
        throw new IndexOutOfBoundsException(android.support.v4.media.a.a("index ", i10));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new a();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return new a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }
}