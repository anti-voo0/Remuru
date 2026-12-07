package com.google.zxing.pdf417.decoder;

import com.google.zxing.NotFoundException;
import com.google.zxing.p;

/* JADX INFO: compiled from: BoundingBox.java */
/* JADX INFO: loaded from: classes5.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.zxing.common.b f91020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f91021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f91022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f91023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f91024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f91025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f91026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f91027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f91028i;

    c(com.google.zxing.common.b bVar, p pVar, p pVar2, p pVar3, p pVar4) throws NotFoundException {
        boolean z10 = pVar == null || pVar2 == null;
        boolean z11 = pVar3 == null || pVar4 == null;
        if (z10 && z11) {
            throw NotFoundException.a();
        }
        if (z10) {
            pVar = new p(0.0f, pVar3.d());
            pVar2 = new p(0.0f, pVar4.d());
        } else if (z11) {
            pVar3 = new p(bVar.l() - 1, pVar.d());
            pVar4 = new p(bVar.l() - 1, pVar2.d());
        }
        this.f91020a = bVar;
        this.f91021b = pVar;
        this.f91022c = pVar2;
        this.f91023d = pVar3;
        this.f91024e = pVar4;
        this.f91025f = (int) Math.min(pVar.c(), pVar2.c());
        this.f91026g = (int) Math.max(pVar3.c(), pVar4.c());
        this.f91027h = (int) Math.min(pVar.d(), pVar3.d());
        this.f91028i = (int) Math.max(pVar2.d(), pVar4.d());
    }

    static c j(c cVar, c cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new c(cVar.f91020a, cVar.f91021b, cVar.f91022c, cVar2.f91023d, cVar2.f91024e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    c a(int i10, int i11, boolean z10) throws NotFoundException {
        p pVar;
        p pVar2;
        p pVar3;
        p pVar4;
        p pVar5 = this.f91021b;
        p pVar6 = this.f91022c;
        p pVar7 = this.f91023d;
        p pVar8 = this.f91024e;
        if (i10 > 0) {
            p pVar9 = z10 ? pVar5 : pVar7;
            int iD = ((int) pVar9.d()) - i10;
            if (iD < 0) {
                iD = 0;
            }
            p pVar10 = new p(pVar9.c(), iD);
            if (!z10) {
                pVar2 = pVar10;
                pVar = pVar5;
                if (i11 <= 0) {
                    p pVar11 = z10 ? this.f91022c : this.f91024e;
                    int iD2 = ((int) pVar11.d()) + i11;
                    if (iD2 >= this.f91020a.h()) {
                        iD2 = this.f91020a.h() - 1;
                    }
                    p pVar12 = new p(pVar11.c(), iD2);
                    if (!z10) {
                        pVar4 = pVar12;
                        pVar3 = pVar6;
                        return new c(this.f91020a, pVar, pVar3, pVar2, pVar4);
                    }
                    pVar3 = pVar12;
                } else {
                    pVar3 = pVar6;
                }
                pVar4 = pVar8;
                return new c(this.f91020a, pVar, pVar3, pVar2, pVar4);
            }
            pVar = pVar10;
        } else {
            pVar = pVar5;
        }
        pVar2 = pVar7;
        if (i11 <= 0) {
        }
        pVar4 = pVar8;
        return new c(this.f91020a, pVar, pVar3, pVar2, pVar4);
    }

    p b() {
        return this.f91022c;
    }

    p c() {
        return this.f91024e;
    }

    int d() {
        return this.f91026g;
    }

    int e() {
        return this.f91028i;
    }

    int f() {
        return this.f91025f;
    }

    int g() {
        return this.f91027h;
    }

    p h() {
        return this.f91021b;
    }

    p i() {
        return this.f91023d;
    }

    c(c cVar) {
        this.f91020a = cVar.f91020a;
        this.f91021b = cVar.f91021b;
        this.f91022c = cVar.f91022c;
        this.f91023d = cVar.f91023d;
        this.f91024e = cVar.f91024e;
        this.f91025f = cVar.f91025f;
        this.f91026g = cVar.f91026g;
        this.f91027h = cVar.f91027h;
        this.f91028i = cVar.f91028i;
    }
}