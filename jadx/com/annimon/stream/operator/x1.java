package com.annimon.stream.operator;

/* JADX INFO: compiled from: ObjDropWhileIndexed.java */
/* JADX INFO: loaded from: classes3.dex */
public class x1<T> extends com.annimon.stream.iterator.c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.annimon.stream.iterator.a<? extends T> f73476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.f0<? super T> f73477e;

    public x1(com.annimon.stream.iterator.a<? extends T> aVar, com.annimon.stream.function.f0<? super T> f0Var) {
        this.f73476d = aVar;
        this.f73477e = f0Var;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        int iA;
        Object next;
        if (!this.f73184c) {
            do {
                boolean zHasNext = this.f73476d.hasNext();
                this.f73183b = zHasNext;
                if (zHasNext) {
                    iA = this.f73476d.a();
                    next = this.f73476d.next();
                    this.f73182a = next;
                }
            } while (this.f73477e.a(iA, next));
            return;
        }
        boolean z10 = this.f73183b && this.f73476d.hasNext();
        this.f73183b = z10;
        if (z10) {
            this.f73182a = this.f73476d.next();
        }
    }
}