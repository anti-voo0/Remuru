package org.jsoup.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import org.jsoup.nodes.v;

/* JADX INFO: compiled from: Nodes.java */
/* JADX INFO: loaded from: classes7.dex */
public class q<T extends org.jsoup.nodes.v> extends ArrayList<T> {
    public q() {
    }

    public q<T> b(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            t10.i(str);
        }
        return this;
    }

    public ArrayList<T> c() {
        return new ArrayList<>(this);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        s();
        super.clear();
    }

    public q<T> e(String str) {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            t10.s(str);
        }
        return this;
    }

    @Override // java.util.ArrayList
    public q<T> f() {
        q<T> qVar = new q<>(size());
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            qVar.add(t10.clone());
        }
        return qVar;
    }

    public T i(int i10) {
        return (T) super.remove(i10);
    }

    public boolean j(Object obj) {
        return super.remove(obj);
    }

    public void l() {
        super.clear();
    }

    public T m() {
        if (isEmpty()) {
            return null;
        }
        return get(0);
    }

    public T n() {
        if (isEmpty()) {
            return null;
        }
        return get(size() - 1);
    }

    public String o() {
        return (String) stream().map(new p()).collect(org.jsoup.internal.w.t("\n"));
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: q */
    public T remove(int i10) {
        T t10 = (T) super.remove(i10);
        t10.M0();
        return t10;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.ArrayList, java.util.Collection
    public boolean removeIf(Predicate<? super T> predicate) {
        Iterator<T> it = iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (predicate.test(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.ArrayList, java.util.List
    public void replaceAll(UnaryOperator<T> unaryOperator) {
        for (int i10 = 0; i10 < size(); i10++) {
            t(i10, (org.jsoup.nodes.v) unaryOperator.apply(get(i10)));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<?> collection) {
        Iterator<T> it = iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public q<T> s() {
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            t10.M0();
        }
        return this;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T t(int i10, T t10) {
        org.jsoup.helper.k.q(t10);
        T t11 = (T) super.set(i10, t10);
        t11.R0(t10);
        return t11;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return o();
    }

    public q<T> w(String str) {
        org.jsoup.helper.k.n(str);
        int size = size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = get(i10);
            i10++;
            t10.d1(str);
        }
        return this;
    }

    public q(int i10) {
        super(i10);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = super.indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    public q(Collection<T> collection) {
        super(collection);
    }

    public q(List<T> list) {
        super(list);
    }

    @SafeVarargs
    public q(T... tArr) {
        super(Arrays.asList(tArr));
    }
}