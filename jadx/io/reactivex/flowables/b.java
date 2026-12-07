package io.reactivex.flowables;

import io.reactivex.l;
import pb.g;

/* JADX INFO: compiled from: GroupedFlowable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b<K, T> extends l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final K f98607a;

    protected b(@g K k10) {
        this.f98607a = k10;
    }

    @g
    public K d() {
        return this.f98607a;
    }
}