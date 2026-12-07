package com.annimon.stream.operator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ObjSorted.java */
/* JADX INFO: loaded from: classes3.dex */
public class s2<T> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Comparator<? super T> f73429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Iterator<T> f73430f;

    public s2(Iterator<? extends T> it, Comparator<? super T> comparator) {
        this.f73428d = it;
        this.f73429e = comparator;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        if (!this.f73184c) {
            List listD = com.annimon.stream.internal.c.d(this.f73428d);
            Collections.sort(listD, this.f73429e);
            this.f73430f = ((ArrayList) listD).iterator();
        }
        boolean zHasNext = this.f73430f.hasNext();
        this.f73183b = zHasNext;
        if (zHasNext) {
            this.f73182a = this.f73430f.next();
        }
    }
}