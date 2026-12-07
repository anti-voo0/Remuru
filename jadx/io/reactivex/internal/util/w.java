package io.reactivex.internal.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: SorterFunction.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w<T> implements qb.o<List<T>, List<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Comparator<? super T> f103374a;

    public w(Comparator<? super T> comparator) {
        this.f103374a = comparator;
    }

    public List<T> a(List<T> list) throws Exception {
        Collections.sort(list, this.f103374a);
        return list;
    }

    @Override // qb.o
    public Object apply(Object obj) throws Exception {
        List list = (List) obj;
        Collections.sort(list, this.f103374a);
        return list;
    }
}