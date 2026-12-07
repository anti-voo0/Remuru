package com.annimon.stream.operator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: ObjDistinctBy.java */
/* JADX INFO: loaded from: classes3.dex */
public class v1<T, K> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.q<? super T, ? extends K> f73455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<K> f73456f = new HashSet();

    public v1(Iterator<? extends T> it, com.annimon.stream.function.q<? super T, ? extends K> qVar) {
        this.f73454d = it;
        this.f73455e = qVar;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        T next;
        do {
            boolean zHasNext = this.f73454d.hasNext();
            this.f73183b = zHasNext;
            if (!zHasNext) {
                return;
            }
            next = this.f73454d.next();
            this.f73182a = next;
        } while (!this.f73456f.add((K) this.f73455e.apply(next)));
    }
}