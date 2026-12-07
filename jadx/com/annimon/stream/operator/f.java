package com.annimon.stream.operator;

import com.annimon.stream.iterator.g;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: DoubleFlatMap.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.function.k<? extends com.annimon.stream.d> f73295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g.a f73296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.annimon.stream.d f73297d;

    public f(g.a aVar, com.annimon.stream.function.k<? extends com.annimon.stream.d> kVar) {
        this.f73294a = aVar;
        this.f73295b = kVar;
    }

    @Override // com.annimon.stream.iterator.g.a
    public double b() {
        g.a aVar = this.f73296c;
        if (aVar != null) {
            return aVar.b();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        g.a aVar = this.f73296c;
        if (aVar != null && aVar.hasNext()) {
            return true;
        }
        while (this.f73294a.hasNext()) {
            com.annimon.stream.d dVar = this.f73297d;
            if (dVar != null) {
                dVar.close();
                this.f73297d = null;
            }
            com.annimon.stream.d dVarA = this.f73295b.a(this.f73294a.b());
            if (dVarA != null) {
                this.f73297d = dVarA;
                if (dVarA.N().hasNext()) {
                    this.f73296c = dVarA.N();
                    return true;
                }
            }
        }
        com.annimon.stream.d dVar2 = this.f73297d;
        if (dVar2 == null) {
            return false;
        }
        dVar2.close();
        this.f73297d = null;
        return false;
    }
}