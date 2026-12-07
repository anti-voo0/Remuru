package com.annimon.stream.operator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ObjChunkBy.java */
/* JADX INFO: loaded from: classes3.dex */
public class s1<T, K> extends com.annimon.stream.iterator.d<List<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.q<? super T, ? extends K> f73425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f73426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73427d;

    public s1(Iterator<? extends T> it, com.annimon.stream.function.q<? super T, ? extends K> qVar) {
        this.f73424a = it;
        this.f73425b = qVar;
    }

    private T c() {
        T tPeek = peek();
        this.f73427d = false;
        return tPeek;
    }

    private T peek() {
        if (!this.f73427d) {
            this.f73426c = this.f73424a.next();
            this.f73427d = true;
        }
        return this.f73426c;
    }

    @Override // com.annimon.stream.iterator.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<T> a() {
        Object objApply = this.f73425b.apply(peek());
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(c());
            if (!this.f73424a.hasNext()) {
                break;
            }
        } while (objApply.equals(this.f73425b.apply(peek())));
        return arrayList;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f73427d || this.f73424a.hasNext();
    }
}