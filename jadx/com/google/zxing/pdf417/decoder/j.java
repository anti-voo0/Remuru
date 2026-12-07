package com.google.zxing.pdf417.decoder;

import androidx.compose.foundation.text.u4;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.p;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Formatter;

/* JADX INFO: compiled from: PDF417ScanningDecoder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f91081a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f91082b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f91083c = 512;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.zxing.pdf417.decoder.ec.a f91084d = new com.google.zxing.pdf417.decoder.ec.a();

    private j() {
    }

    private static c a(h hVar) throws NotFoundException {
        int[] iArrJ;
        if (hVar == null || (iArrJ = hVar.j()) == null) {
            return null;
        }
        int iP = p(iArrJ);
        int i10 = 0;
        int i11 = 0;
        for (int i12 : iArrJ) {
            i11 += iP - i12;
            if (i12 > 0) {
                break;
            }
        }
        d[] dVarArrD = hVar.d();
        for (int i13 = 0; i11 > 0 && dVarArrD[i13] == null; i13++) {
            i11--;
        }
        for (int length = iArrJ.length - 1; length >= 0; length--) {
            int i14 = iArrJ[length];
            i10 += iP - i14;
            if (i14 > 0) {
                break;
            }
        }
        for (int length2 = dVarArrD.length - 1; i10 > 0 && dVarArrD[length2] == null; length2--) {
            i10--;
        }
        return hVar.a().a(i11, i10, hVar.k());
    }

    private static void b(f fVar, b[][] bVarArr) throws NotFoundException {
        b bVar = bVarArr[0][1];
        int[] iArrB = bVar.b();
        int iJ = (fVar.j() * fVar.l()) - (2 << fVar.k());
        if (iArrB.length == 0) {
            if (iJ <= 0 || iJ > 928) {
                throw NotFoundException.a();
            }
            bVar.c(iJ);
            return;
        }
        if (iArrB[0] == iJ || iJ <= 0 || iJ > 928) {
            return;
        }
        bVar.c(iJ);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        r0 = -r0;
        r8 = !r8;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int c(com.google.zxing.common.b bVar, int i10, int i11, boolean z10, int i12, int i13) {
        int i14 = z10 ? -1 : 1;
        int i15 = 0;
        int i16 = i12;
        while (i15 < 2) {
            while (true) {
                if (z10) {
                    if (i16 >= i10) {
                        if (z10 == bVar.e(i16, i13)) {
                            if (Math.abs(i12 - i16) > 2) {
                                return i12;
                            }
                            i16 += i14;
                        }
                    }
                } else if (i16 < i11) {
                }
            }
        }
        return i16;
    }

    private static boolean d(int i10, int i11, int i12) {
        return i11 + (-2) <= i10 && i10 <= i12 + 2;
    }

    private static int e(int[] iArr, int[] iArr2, int i10) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i10 / 2) + 3) && i10 >= 0 && i10 <= 512) {
            return f91084d.a(iArr, i10, iArr2);
        }
        throw ChecksumException.a();
    }

    private static b[][] f(f fVar) {
        int iC;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, fVar.l(), fVar.j() + 2);
        for (b[] bVarArr2 : bVarArr) {
            int i10 = 0;
            while (true) {
                if (i10 < bVarArr2.length) {
                    bVarArr2[i10] = new b();
                    i10++;
                }
            }
        }
        int i11 = 0;
        for (g gVar : fVar.o()) {
            if (gVar != null) {
                for (d dVar : gVar.d()) {
                    if (dVar != null && (iC = dVar.c()) >= 0 && iC < bVarArr.length) {
                        bVarArr[iC][i11].c(dVar.e());
                    }
                }
            }
            i11++;
        }
        return bVarArr;
    }

    private static com.google.zxing.common.e g(f fVar) throws NotFoundException, ChecksumException, FormatException {
        b[][] bVarArrF = f(fVar);
        b(fVar, bVarArrF);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[fVar.l() * fVar.j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i10 = 0; i10 < fVar.l(); i10++) {
            int i11 = 0;
            while (i11 < fVar.j()) {
                int i12 = i11 + 1;
                int[] iArrB = bVarArrF[i10][i12].b();
                int iJ = (fVar.j() * i10) + i11;
                if (iArrB.length == 0) {
                    arrayList.add(Integer.valueOf(iJ));
                } else if (iArrB.length == 1) {
                    iArr[iJ] = iArrB[0];
                } else {
                    arrayList3.add(Integer.valueOf(iJ));
                    arrayList2.add(iArrB);
                }
                i11 = i12;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i13 = 0; i13 < size; i13++) {
            iArr2[i13] = (int[]) arrayList2.get(i13);
        }
        return h(fVar.k(), iArr, l7.a.c(arrayList), l7.a.c(arrayList3), iArr2);
    }

    private static com.google.zxing.common.e h(int i10, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws ChecksumException, FormatException {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i11 = 100;
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                throw ChecksumException.a();
            }
            for (int i13 = 0; i13 < length; i13++) {
                iArr[iArr3[i13]] = iArr4[i13][iArr5[i13]];
            }
            try {
                return j(iArr, i10, iArr2);
            } catch (ChecksumException unused) {
                if (length == 0) {
                    throw ChecksumException.a();
                }
                int i14 = 0;
                while (true) {
                    if (i14 >= length) {
                        break;
                    }
                    int i15 = iArr5[i14];
                    if (i15 < iArr4[i14].length - 1) {
                        iArr5[i14] = i15 + 1;
                        break;
                    }
                    iArr5[i14] = 0;
                    if (i14 == length - 1) {
                        throw ChecksumException.a();
                    }
                    i14++;
                }
                i11 = i12;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ef A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static com.google.zxing.common.e i(com.google.zxing.common.b bVar, p pVar, p pVar2, p pVar3, p pVar4, int i10, int i11) throws NotFoundException, ChecksumException, FormatException {
        h hVarS;
        c cVar;
        f fVarV;
        g hVar;
        g gVar;
        int i12;
        d dVarK;
        h hVar2 = null;
        boolean z10 = true;
        c cVar2 = new c(bVar, pVar, pVar2, pVar3, pVar4);
        h hVarS2 = null;
        boolean z11 = true;
        while (true) {
            hVarS = pVar != null ? s(bVar, cVar2, pVar, true, i10, i11) : hVar2;
            if (pVar3 != null) {
                hVarS2 = s(bVar, cVar2, pVar3, false, i10, i11);
            }
            cVar = cVar2;
            fVarV = v(hVarS, hVarS2);
            if (fVarV == null) {
                throw NotFoundException.a();
            }
            cVar2 = fVarV.m();
            if (!z11 || cVar2 == null || (cVar2.g() >= cVar.g() && cVar2.e() <= cVar.e())) {
                break;
            }
            hVar2 = hVarS;
            z11 = false;
        }
        fVarV.p(cVar);
        int iJ = fVarV.j() + 1;
        fVarV.q(0, hVarS);
        fVarV.q(iJ, hVarS2);
        boolean z12 = hVarS != null;
        int i13 = i10;
        int i14 = i11;
        int i15 = 1;
        while (i15 <= iJ) {
            int i16 = z12 ? i15 : iJ - i15;
            if (fVarV.n(i16) == null) {
                if (i16 == 0 || i16 == iJ) {
                    hVar = new h(cVar, i16 == 0 ? z10 : false);
                } else {
                    hVar = new g(cVar);
                }
                fVarV.q(i16, hVar);
                int i17 = -1;
                int iMin = i13;
                int iMax = i14;
                int iG = cVar.g();
                int i18 = -1;
                while (iG <= cVar.e()) {
                    int iT = t(fVarV, i16, iG, z12);
                    if (iT >= 0 && iT <= cVar.d()) {
                        gVar = hVar;
                        i12 = i17;
                        int i19 = iT;
                        dVarK = k(bVar, cVar.f(), cVar.d(), z12, i19, iG, iMin, iMax);
                        if (dVarK == null) {
                        }
                    } else if (i18 != i17) {
                        iT = i18;
                        gVar = hVar;
                        i12 = i17;
                        int i192 = iT;
                        dVarK = k(bVar, cVar.f(), cVar.d(), z12, i192, iG, iMin, iMax);
                        if (dVarK == null) {
                            gVar.f(iG, dVarK);
                            iMin = Math.min(iMin, dVarK.f());
                            iMax = Math.max(iMax, dVarK.f());
                            i18 = i192;
                        }
                    } else {
                        gVar = hVar;
                        i12 = i17;
                    }
                    iG++;
                    hVar = gVar;
                    i17 = i12;
                }
                i13 = iMin;
                i14 = iMax;
            }
            i15++;
            z10 = true;
        }
        return g(fVarV);
    }

    private static com.google.zxing.common.e j(int[] iArr, int i10, int[] iArr2) throws ChecksumException, FormatException {
        if (iArr.length == 0) {
            throw FormatException.a();
        }
        int i11 = 1 << (i10 + 1);
        int iE = e(iArr, iArr2, i11);
        x(iArr, i11);
        com.google.zxing.common.e eVarB = e.b(iArr, String.valueOf(i10));
        eVarB.m(Integer.valueOf(iE));
        eVarB.l(Integer.valueOf(iArr2.length));
        return eVarB;
    }

    private static d k(com.google.zxing.common.b bVar, int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
        int i16;
        int iD;
        int iB;
        int iC = c(bVar, i10, i11, z10, i12, i13);
        int[] iArrQ = q(bVar, i10, i11, z10, iC, i13);
        if (iArrQ == null) {
            return null;
        }
        int iD2 = h7.a.d(iArrQ);
        if (z10) {
            i16 = iC + iD2;
        } else {
            for (int i17 = 0; i17 < iArrQ.length / 2; i17++) {
                int i18 = iArrQ[i17];
                iArrQ[i17] = iArrQ[(iArrQ.length - 1) - i17];
                iArrQ[(iArrQ.length - 1) - i17] = i18;
            }
            iC -= iD2;
            i16 = iC;
        }
        if (d(iD2, i14, i15) && (iB = l7.a.b((iD = i.d(iArrQ)))) != -1) {
            return new d(iC, i16, n(iD), iB);
        }
        return null;
    }

    private static a l(h hVar, h hVar2) {
        a aVarI;
        a aVarI2;
        if (hVar == null || (aVarI = hVar.i()) == null) {
            if (hVar2 == null) {
                return null;
            }
            return hVar2.i();
        }
        if (hVar2 == null || (aVarI2 = hVar2.i()) == null || aVarI.a() == aVarI2.a() || aVarI.b() == aVarI2.b() || aVarI.c() == aVarI2.c()) {
            return aVarI;
        }
        return null;
    }

    private static int[] m(int i10) {
        int[] iArr = new int[8];
        int i11 = 0;
        int i12 = 7;
        while (true) {
            int i13 = i10 & 1;
            if (i13 != i11) {
                i12--;
                if (i12 < 0) {
                    return iArr;
                }
                i11 = i13;
            }
            iArr[i12] = iArr[i12] + 1;
            i10 >>= 1;
        }
    }

    private static int n(int i10) {
        return o(m(i10));
    }

    private static int o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    private static int p(int[] iArr) {
        int iMax = -1;
        for (int i10 : iArr) {
            iMax = Math.max(iMax, i10);
        }
        return iMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int[] q(com.google.zxing.common.b bVar, int i10, int i11, boolean z10, int i12, int i13) {
        int[] iArr = new int[8];
        int i14 = z10 ? 1 : -1;
        int i15 = 0;
        boolean z11 = z10;
        while (true) {
            if (!z10) {
                if (i12 < i10) {
                    break;
                }
            } else {
                if (i12 >= i11) {
                    break;
                }
                if (i15 >= 8) {
                    break;
                }
                if (bVar.e(i12, i13) == z11) {
                    iArr[i15] = iArr[i15] + 1;
                    i12 += i14;
                } else {
                    i15++;
                    z11 = !z11;
                }
            }
        }
        if (i15 != 8) {
            if (z10) {
                i10 = i11;
            }
            if (i12 != i10 || i15 != 7) {
                return null;
            }
        }
        return iArr;
    }

    private static int r(int i10) {
        return 2 << i10;
    }

    private static h s(com.google.zxing.common.b bVar, c cVar, p pVar, boolean z10, int i10, int i11) {
        h hVar = new h(cVar, z10);
        int i12 = 0;
        while (i12 < 2) {
            int i13 = i12 == 0 ? 1 : -1;
            int iC = (int) pVar.c();
            for (int iD = (int) pVar.d(); iD <= cVar.e() && iD >= cVar.g(); iD += i13) {
                d dVarK = k(bVar, 0, bVar.l(), z10, iC, iD, i10, i11);
                if (dVarK != null) {
                    hVar.f(iD, dVarK);
                    iC = z10 ? dVarK.d() : dVarK.b();
                }
            }
            i12++;
        }
        return hVar;
    }

    private static int t(f fVar, int i10, int i11, boolean z10) {
        int i12 = z10 ? 1 : -1;
        int i13 = i10 - i12;
        d dVarB = u(fVar, i13) ? fVar.n(i13).b(i11) : null;
        if (dVarB != null) {
            return z10 ? dVarB.b() : dVarB.d();
        }
        d dVarC = fVar.n(i10).c(i11);
        if (dVarC != null) {
            return z10 ? dVarC.d() : dVarC.b();
        }
        if (u(fVar, i13)) {
            dVarC = fVar.n(i13).c(i11);
        }
        if (dVarC != null) {
            return z10 ? dVarC.b() : dVarC.d();
        }
        int i14 = 0;
        while (true) {
            i10 -= i12;
            if (!u(fVar, i10)) {
                c cVarM = fVar.m();
                return z10 ? cVarM.f() : cVarM.d();
            }
            for (d dVar : fVar.n(i10).d()) {
                if (dVar != null) {
                    return u4.a(dVar.b(), dVar.d(), i12 * i14, z10 ? dVar.b() : dVar.d());
                }
            }
            i14++;
        }
    }

    private static boolean u(f fVar, int i10) {
        return i10 >= 0 && i10 <= fVar.j() + 1;
    }

    private static f v(h hVar, h hVar2) throws NotFoundException {
        a aVarL;
        if ((hVar == null && hVar2 == null) || (aVarL = l(hVar, hVar2)) == null) {
            return null;
        }
        return new f(aVarL, c.j(a(hVar), a(hVar2)));
    }

    public static String w(b[][] bVarArr) {
        Formatter formatter = new Formatter();
        for (int i10 = 0; i10 < bVarArr.length; i10++) {
            try {
                formatter.format("Row %2d: ", Integer.valueOf(i10));
                int i11 = 0;
                while (true) {
                    b[] bVarArr2 = bVarArr[i10];
                    if (i11 < bVarArr2.length) {
                        b bVar = bVarArr2[i11];
                        if (bVar.b().length == 0) {
                            formatter.format("        ", null);
                        } else {
                            formatter.format("%4d(%2d)", Integer.valueOf(bVar.b()[0]), bVar.a(bVar.b()[0]));
                        }
                        i11++;
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        formatter.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    private static void x(int[] iArr, int i10) throws FormatException {
        if (iArr.length < 4) {
            throw FormatException.a();
        }
        int i11 = iArr[0];
        if (i11 > iArr.length) {
            throw FormatException.a();
        }
        if (i11 == 0) {
            if (i10 >= iArr.length) {
                throw FormatException.a();
            }
            iArr[0] = iArr.length - i10;
        }
    }
}