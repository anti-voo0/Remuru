package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LongFlatMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class z0 extends g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.q0<? extends com.annimon.stream.h> f73497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g.c f73498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.annimon.stream.h f73499d;

    public z0(g.c cVar, com.annimon.stream.function.q0<? extends com.annimon.stream.h> q0Var) {
        this.f73496a = cVar;
        this.f73497b = q0Var;
    }

    @Override // com.annimon.stream.iterator.g.c
    public long b() {
        g.c cVar = this.f73498c;
        if (cVar != null) {
            return cVar.b();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        g.c cVar = this.f73498c;
        if (cVar != null && cVar.hasNext()) {
            return true;
        }
        while (this.f73496a.hasNext()) {
            com.annimon.stream.h hVar = this.f73499d;
            if (hVar != null) {
                hVar.close();
                this.f73499d = null;
            }
            com.annimon.stream.h hVar2 = (com.annimon.stream.h) this.f73497b.a(this.f73496a.b());
            if (hVar2 != null) {
                this.f73499d = hVar2;
                if (hVar2.L().hasNext()) {
                    this.f73498c = hVar2.L();
                    return true;
                }
            }
        }
        com.annimon.stream.h hVar3 = this.f73499d;
        if (hVar3 == null) {
            return false;
        }
        hVar3.close();
        this.f73499d = null;
        return false;
    }
}