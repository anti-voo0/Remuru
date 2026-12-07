package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.p;
import com.google.zxing.q;
import com.google.zxing.qrcode.detector.d;
import com.google.zxing.qrcode.detector.e;
import com.google.zxing.qrcode.detector.f;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MultiFinderPatternFinder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final f[] f90802j = new f[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final d[] f90803k = new d[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final d[][] f90804l = new d[0][];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f90805m = 180.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f90806n = 9.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f90807o = 0.05f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f90808p = 0.5f;

    /* JADX INFO: renamed from: com.google.zxing.multi.qrcode.detector.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MultiFinderPatternFinder.java */
    private static final class C0981b implements Serializable, Comparator<d> {
        private C0981b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            double dI = dVar2.i() - dVar.i();
            if (dI < 0.0d) {
                return -1;
            }
            return dI > 0.0d ? 1 : 0;
        }

        C0981b(a aVar) {
        }
    }

    public b(com.google.zxing.common.b bVar, q qVar) {
        super(bVar, qVar);
    }

    private d[][] v() throws NotFoundException {
        List<d> listN = n();
        int size = listN.size();
        if (size < 3) {
            throw NotFoundException.a();
        }
        if (size == 3) {
            return new d[][]{(d[]) listN.toArray(f90803k)};
        }
        Collections.sort(listN, new C0981b());
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size - 2; i10++) {
            d dVar = listN.get(i10);
            if (dVar != null) {
                for (int i11 = i10 + 1; i11 < size - 1; i11++) {
                    d dVar2 = listN.get(i11);
                    if (dVar2 != null) {
                        float fI = (dVar.i() - dVar2.i()) / Math.min(dVar.i(), dVar2.i());
                        float fAbs = Math.abs(dVar.i() - dVar2.i());
                        float f10 = 0.5f;
                        float f11 = f90807o;
                        if (fAbs <= 0.5f || fI < f90807o) {
                            int i12 = i11 + 1;
                            while (i12 < size) {
                                d dVar3 = listN.get(i12);
                                if (dVar3 != null) {
                                    float fI2 = (dVar2.i() - dVar3.i()) / Math.min(dVar2.i(), dVar3.i());
                                    if (Math.abs(dVar2.i() - dVar3.i()) <= f10 || fI2 < f11) {
                                        d[] dVarArr = {dVar, dVar2, dVar3};
                                        p.e(dVarArr);
                                        f fVar = new f(dVarArr);
                                        float fB = p.b(fVar.b(), fVar.a());
                                        float fB2 = p.b(fVar.c(), fVar.a());
                                        float fB3 = p.b(fVar.b(), fVar.c());
                                        float fI3 = (fB + fB3) / (dVar.i() * 2.0f);
                                        if (fI3 <= 180.0f && fI3 >= f90806n && Math.abs((fB - fB3) / Math.min(fB, fB3)) < 0.1f) {
                                            double d10 = fB;
                                            double d11 = fB3;
                                            float fSqrt = (float) Math.sqrt((d11 * d11) + (d10 * d10));
                                            if (Math.abs((fB2 - fSqrt) / Math.min(fB2, fSqrt)) < 0.1f) {
                                                arrayList.add(dVarArr);
                                            }
                                        }
                                    }
                                }
                                i12++;
                                f10 = 0.5f;
                                f11 = f90807o;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            throw NotFoundException.a();
        }
        return (d[][]) arrayList.toArray(f90804l);
    }

    public f[] u(Map<com.google.zxing.d, ?> map) throws NotFoundException {
        boolean z10 = map != null && map.containsKey(com.google.zxing.d.TRY_HARDER);
        com.google.zxing.common.b bVarM = m();
        int iH = bVarM.h();
        int iL = bVarM.l();
        int i10 = (iH * 3) / 388;
        if (i10 < 3 || z10) {
            i10 = 3;
        }
        int[] iArr = new int[5];
        for (int i11 = i10 - 1; i11 < iH; i11 += i10) {
            Arrays.fill(iArr, 0);
            int i12 = 0;
            for (int i13 = 0; i13 < iL; i13++) {
                if (bVarM.e(i13, i11)) {
                    if ((i12 & 1) == 1) {
                        i12++;
                    }
                    iArr[i12] = iArr[i12] + 1;
                } else if ((i12 & 1) != 0) {
                    iArr[i12] = iArr[i12] + 1;
                } else if (i12 != 4) {
                    i12++;
                    iArr[i12] = iArr[i12] + 1;
                } else if (e.j(iArr) && o(iArr, i11, i13)) {
                    Arrays.fill(iArr, 0);
                    i12 = 0;
                } else {
                    e.g(iArr);
                    i12 = 3;
                }
            }
            if (e.j(iArr)) {
                o(iArr, i11, iL);
            }
        }
        d[][] dVarArrV = v();
        ArrayList arrayList = new ArrayList();
        for (d[] dVarArr : dVarArrV) {
            p.e(dVarArr);
            arrayList.add(new f(dVarArr));
        }
        return arrayList.isEmpty() ? f90802j : (f[]) arrayList.toArray(f90802j);
    }
}