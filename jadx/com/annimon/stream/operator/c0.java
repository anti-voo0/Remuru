package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: IntFlatMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class c0 extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.i0<? extends com.annimon.stream.g> f73264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g.b f73265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.annimon.stream.g f73266d;

    public c0(g.b bVar, com.annimon.stream.function.i0<? extends com.annimon.stream.g> i0Var) {
        this.f73263a = bVar;
        this.f73264b = i0Var;
    }

    @Override // com.annimon.stream.iterator.g.b
    public int b() {
        g.b bVar = this.f73265c;
        if (bVar != null) {
            return bVar.b();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        g.b bVar = this.f73265c;
        if (bVar != null && bVar.hasNext()) {
            return true;
        }
        while (this.f73263a.hasNext()) {
            com.annimon.stream.g gVar = this.f73266d;
            if (gVar != null) {
                gVar.close();
                this.f73266d = null;
            }
            com.annimon.stream.g gVar2 = (com.annimon.stream.g) this.f73264b.apply(this.f73263a.b());
            if (gVar2 != null) {
                this.f73266d = gVar2;
                if (gVar2.L().hasNext()) {
                    this.f73265c = gVar2.L();
                    return true;
                }
            }
        }
        com.annimon.stream.g gVar3 = this.f73266d;
        if (gVar3 == null) {
            return false;
        }
        gVar3.close();
        this.f73266d = null;
        return false;
    }
}