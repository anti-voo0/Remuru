package com.annimon.stream.operator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: ObjSlidingWindow.java */
/* JADX INFO: loaded from: classes3.dex */
public class r2<T> extends com.annimon.stream.iterator.d<List<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<T> f73415a = com.annimon.stream.internal.a.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Iterator<? extends T> f73416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f73417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f73418d;

    public r2(Iterator<? extends T> it, int i10, int i11) {
        this.f73416b = it;
        this.f73417c = i10;
        this.f73418d = i11;
    }

    @Override // com.annimon.stream.iterator.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<T> a() {
        for (int size = this.f73415a.size(); size < this.f73417c && this.f73416b.hasNext(); size++) {
            this.f73415a.offer(this.f73416b.next());
        }
        ArrayList arrayList = new ArrayList(this.f73415a);
        int iMin = Math.min(this.f73415a.size(), this.f73418d);
        for (int i10 = 0; i10 < iMin; i10++) {
            this.f73415a.poll();
        }
        for (int i11 = this.f73417c; i11 < this.f73418d && this.f73416b.hasNext(); i11++) {
            this.f73416b.next();
        }
        return arrayList;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73416b.hasNext();
    }
}