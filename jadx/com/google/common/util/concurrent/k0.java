package com.google.common.util.concurrent;

import com.google.common.collect.g6;
import com.google.common.collect.w7;
import com.google.common.util.concurrent.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CollectionFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b(emulated = true)
abstract class k0<V, C> extends u<V, C> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @z5.b
    @tb.a
    private List<b<V>> f84971i;

    /* JADX INFO: compiled from: CollectionFuture.java */
    static final class a<V> extends k0<V, List<V>> {
        a(g6<? extends t1<? extends V>> futures, boolean allMustSucceed) {
            super(futures, allMustSucceed);
            p();
        }

        @Override // com.google.common.util.concurrent.k0
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public List<V> u(List<b<V>> values) {
            ArrayList arrayListU = w7.u(values.size());
            Iterator<b<V>> it = values.iterator();
            while (it.hasNext()) {
                b<V> next = it.next();
                arrayListU.add(next != null ? next.f84972a : null);
            }
            return Collections.unmodifiableList(arrayListU);
        }
    }

    /* JADX INFO: compiled from: CollectionFuture.java */
    private static final class b<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @d2
        final V f84972a;

        b(@d2 V value) {
            this.f84972a = value;
        }
    }

    k0(g6<? extends t1<? extends V>> futures, boolean allMustSucceed) {
        super(futures, allMustSucceed, true);
        List<b<V>> listU = futures.isEmpty() ? Collections.EMPTY_LIST : w7.u(futures.size());
        for (int i10 = 0; i10 < futures.size(); i10++) {
            listU.add(null);
        }
        this.f84971i = listU;
    }

    @Override // com.google.common.util.concurrent.u
    final void k(int index, @d2 V returnValue) {
        List<b<V>> list = this.f84971i;
        if (list != null) {
            list.set(index, new b<>(returnValue));
        }
    }

    @Override // com.google.common.util.concurrent.u
    final void n() {
        List<b<V>> list = this.f84971i;
        if (list != null) {
            set(u(list));
        }
    }

    @Override // com.google.common.util.concurrent.u
    void t(u.a reason) {
        super.t(reason);
        this.f84971i = null;
    }

    abstract C u(List<b<V>> values);
}