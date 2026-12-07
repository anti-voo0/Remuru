package com.annimon.stream.operator;

import java.util.Iterator;

/* JADX INFO: compiled from: ObjFlatMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class a2<T, R> extends com.annimon.stream.iterator.c<R> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.q<? super T, ? extends com.annimon.stream.p<? extends R>> f73245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Iterator<? extends R> f73246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.annimon.stream.p<? extends R> f73247g;

    public a2(Iterator<? extends T> it, com.annimon.stream.function.q<? super T, ? extends com.annimon.stream.p<? extends R>> qVar) {
        this.f73244d = it;
        this.f73245e = qVar;
    }

    @Override // com.annimon.stream.iterator.c
    protected void a() {
        Iterator<? extends R> it = this.f73246f;
        if (it != null && it.hasNext()) {
            this.f73182a = this.f73246f.next();
            this.f73183b = true;
            return;
        }
        while (this.f73244d.hasNext()) {
            Iterator<? extends R> it2 = this.f73246f;
            if (it2 == null || !it2.hasNext()) {
                com.annimon.stream.p<? extends R> pVar = this.f73247g;
                if (pVar != null) {
                    pVar.close();
                    this.f73247g = null;
                }
                com.annimon.stream.p<? extends R> pVar2 = (com.annimon.stream.p) this.f73245e.apply(this.f73244d.next());
                if (pVar2 != null) {
                    this.f73246f = pVar2.iterator();
                    this.f73247g = pVar2;
                }
            }
            Iterator<? extends R> it3 = this.f73246f;
            if (it3 != null && it3.hasNext()) {
                this.f73182a = this.f73246f.next();
                this.f73183b = true;
                return;
            }
        }
        this.f73183b = false;
        com.annimon.stream.p<? extends R> pVar3 = this.f73247g;
        if (pVar3 != null) {
            pVar3.close();
            this.f73247g = null;
        }
    }
}