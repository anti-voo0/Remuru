package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;
import java.util.Iterator;

/* JADX INFO: compiled from: ObjFlatMapToDouble.java */
/* JADX INFO: loaded from: classes3.dex */
public class b2<T> extends e.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.q<? super T, ? extends com.annimon.stream.d> f73259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g.a f73260f;

    public b2(Iterator<? extends T> it, com.annimon.stream.function.q<? super T, ? extends com.annimon.stream.d> qVar) {
        this.f73258d = it;
        this.f73259e = qVar;
    }

    @Override // com.annimon.stream.iterator.e.a
    protected void c() {
        g.a aVar = this.f73260f;
        if (aVar != null && aVar.hasNext()) {
            this.f73185a = this.f73260f.next().doubleValue();
            this.f73186b = true;
            return;
        }
        while (this.f73258d.hasNext()) {
            g.a aVar2 = this.f73260f;
            if (aVar2 == null || !aVar2.hasNext()) {
                com.annimon.stream.d dVar = (com.annimon.stream.d) this.f73259e.apply(this.f73258d.next());
                if (dVar != null) {
                    this.f73260f = dVar.N();
                }
            }
            g.a aVar3 = this.f73260f;
            if (aVar3 != null && aVar3.hasNext()) {
                this.f73185a = this.f73260f.next().doubleValue();
                this.f73186b = true;
                return;
            }
        }
        this.f73186b = false;
    }
}