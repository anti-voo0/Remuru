package com.annimon.stream.operator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: ObjDistinct.java */
/* JADX INFO: loaded from: classes3.dex */
public class u1<T> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<T> f73446e = new HashSet();

    public u1(Iterator<? extends T> it) {
        this.f73445d = it;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        T next;
        do {
            boolean zHasNext = this.f73445d.hasNext();
            this.f73183b = zHasNext;
            if (!zHasNext) {
                return;
            }
            next = this.f73445d.next();
            this.f73182a = next;
        } while (!this.f73446e.add(next));
    }
}