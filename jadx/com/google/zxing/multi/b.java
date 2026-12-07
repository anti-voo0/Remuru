package com.google.zxing.multi;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.d;
import com.google.zxing.m;
import com.google.zxing.n;
import com.google.zxing.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GenericMultipleBarcodeReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f90795b = 100;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f90796c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final n[] f90797d = new n[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f90798a;

    public b(m mVar) {
        this.f90798a = mVar;
    }

    private void a(com.google.zxing.c cVar, Map<d, ?> map, List<n> list, int i10, int i11, int i12) {
        int i13;
        if (i12 > 4) {
            return;
        }
        try {
            n nVarA = this.f90798a.a(cVar, map);
            Iterator<n> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().g().equals(nVarA.g())) {
                        break;
                    }
                } else {
                    list.add(c(nVarA, i10, i11));
                    break;
                }
            }
            p[] pVarArrF = nVarA.f();
            if (pVarArrF == null || pVarArrF.length == 0) {
                return;
            }
            int iE = cVar.e();
            int iD = cVar.d();
            float f10 = iE;
            float f11 = iD;
            float f12 = 0.0f;
            float f13 = 0.0f;
            for (p pVar : pVarArrF) {
                if (pVar != null) {
                    float fC = pVar.c();
                    float fD = pVar.d();
                    if (fC < f10) {
                        f10 = fC;
                    }
                    if (fD < f11) {
                        f11 = fD;
                    }
                    if (fC > f12) {
                        f12 = fC;
                    }
                    if (fD > f13) {
                        f13 = fD;
                    }
                }
            }
            if (f10 > 100.0f) {
                i13 = 0;
                a(cVar.a(0, 0, (int) f10, iD), map, list, i10, i11, i12 + 1);
            } else {
                i13 = 0;
            }
            if (f11 > 100.0f) {
                a(cVar.a(i13, i13, iE, (int) f11), map, list, i10, i11, i12 + 1);
            }
            if (f12 < iE - 100) {
                int i14 = (int) f12;
                a(cVar.a(i14, 0, iE - i14, iD), map, list, i10 + i14, i11, i12 + 1);
            }
            if (f13 < iD - 100) {
                int i15 = (int) f13;
                a(cVar.a(0, i15, iE, iD - i15), map, list, i10, i11 + i15, i12 + 1);
            }
        } catch (ReaderException unused) {
        }
    }

    private static n c(n nVar, int i10, int i11) {
        p[] pVarArrF = nVar.f();
        if (pVarArrF == null) {
            return nVar;
        }
        p[] pVarArr = new p[pVarArrF.length];
        for (int i12 = 0; i12 < pVarArrF.length; i12++) {
            p pVar = pVarArrF[i12];
            if (pVar != null) {
                pVarArr[i12] = new p(pVar.c() + i10, pVar.d() + i11);
            }
        }
        n nVar2 = new n(nVar.g(), nVar.d(), nVar.c(), pVarArr, nVar.b(), nVar.h());
        nVar2.i(nVar.e());
        return nVar2;
    }

    @Override // com.google.zxing.multi.c
    public n[] b(com.google.zxing.c cVar) throws NotFoundException {
        return d(cVar, null);
    }

    @Override // com.google.zxing.multi.c
    public n[] d(com.google.zxing.c cVar, Map<d, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        a(cVar, map, arrayList, 0, 0, 0);
        if (arrayList.isEmpty()) {
            throw NotFoundException.a();
        }
        return (n[]) arrayList.toArray(f90797d);
    }
}