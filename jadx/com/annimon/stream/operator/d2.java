package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;
import java.util.Iterator;

/* JADX INFO: compiled from: ObjFlatMapToLong.java */
/* JADX INFO: loaded from: classes3.dex */
public class d2<T> extends e.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.q<? super T, ? extends com.annimon.stream.h> f73282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g.c f73283f;

    public d2(Iterator<? extends T> it, com.annimon.stream.function.q<? super T, ? extends com.annimon.stream.h> qVar) {
        this.f73281d = it;
        this.f73282e = qVar;
    }

    @Override // com.annimon.stream.iterator.e.c
    protected void c() {
        g.c cVar = this.f73283f;
        if (cVar != null && cVar.hasNext()) {
            this.f73191a = this.f73283f.next().longValue();
            this.f73192b = true;
            return;
        }
        while (this.f73281d.hasNext()) {
            g.c cVar2 = this.f73283f;
            if (cVar2 == null || !cVar2.hasNext()) {
                com.annimon.stream.h hVar = (com.annimon.stream.h) this.f73282e.apply(this.f73281d.next());
                if (hVar != null) {
                    this.f73283f = hVar.L();
                }
            }
            g.c cVar3 = this.f73283f;
            if (cVar3 != null && cVar3.hasNext()) {
                this.f73191a = this.f73283f.next().longValue();
                this.f73192b = true;
                return;
            }
        }
        this.f73192b = false;
    }
}