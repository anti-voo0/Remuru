package io.reactivex.observables;

import io.reactivex.b0;
import pb.g;

/* JADX INFO: compiled from: GroupedObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b<K, T> extends b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final K f103392a;

    protected b(@g K k10) {
        this.f103392a = k10;
    }

    @g
    public K h8() {
        return this.f103392a;
    }
}