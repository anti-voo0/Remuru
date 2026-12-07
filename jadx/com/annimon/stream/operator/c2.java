package com.annimon.stream.operator;

import com.annimon.stream.iterator.e;
import com.annimon.stream.iterator.g;
import java.util.Iterator;

/* JADX INFO: compiled from: ObjFlatMapToInt.java */
/* JADX INFO: loaded from: classes3.dex */
public class c2<T> extends e.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator<? extends T> f73270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.annimon.stream.function.q<? super T, ? extends com.annimon.stream.g> f73271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g.b f73272f;

    public c2(Iterator<? extends T> it, com.annimon.stream.function.q<? super T, ? extends com.annimon.stream.g> qVar) {
        this.f73270d = it;
        this.f73271e = qVar;
    }

    @Override // com.annimon.stream.iterator.e.b
    protected void c() {
        g.b bVar = this.f73272f;
        if (bVar != null && bVar.hasNext()) {
            this.f73188a = this.f73272f.next().intValue();
            this.f73189b = true;
            return;
        }
        while (this.f73270d.hasNext()) {
            g.b bVar2 = this.f73272f;
            if (bVar2 == null || !bVar2.hasNext()) {
                com.annimon.stream.g gVar = (com.annimon.stream.g) this.f73271e.apply(this.f73270d.next());
                if (gVar != null) {
                    this.f73272f = gVar.L();
                }
            }
            g.b bVar3 = this.f73272f;
            if (bVar3 != null && bVar3.hasNext()) {
                this.f73188a = this.f73272f.next().intValue();
                this.f73189b = true;
                return;
            }
        }
        this.f73189b = false;
    }
}