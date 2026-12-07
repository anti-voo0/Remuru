package j7;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.common.g;
import com.google.zxing.common.i;
import com.google.zxing.p;
import h7.c;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f103990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f103991b;

    public a(b bVar) throws NotFoundException {
        this.f103990a = bVar;
        this.f103991b = new c(bVar);
    }

    private p a(p[] pVarArr) {
        p pVar = pVarArr[0];
        p pVar2 = pVarArr[1];
        p pVar3 = pVarArr[2];
        p pVar4 = pVarArr[3];
        int iJ = j(pVar, pVar4);
        p pVarH = h(pVar, pVar2, (j(pVar2, pVar4) + 1) << 2);
        p pVarH2 = h(pVar3, pVar2, (iJ + 1) << 2);
        int iJ2 = j(pVarH, pVar4);
        int iJ3 = j(pVarH2, pVar4);
        float f10 = iJ2 + 1;
        p pVar5 = new p(((pVar3.c() - pVar2.c()) / f10) + pVar4.c(), ((pVar3.d() - pVar2.d()) / f10) + pVar4.d());
        float f11 = iJ3 + 1;
        p pVar6 = new p(((pVar.c() - pVar2.c()) / f11) + pVar4.c(), ((pVar.d() - pVar2.d()) / f11) + pVar4.d());
        if (e(pVar5)) {
            if (!e(pVar6) || j(pVarH, pVar5) + j(pVarH2, pVar5) > j(pVarH, pVar6) + j(pVarH2, pVar6)) {
                return pVar5;
            }
        } else if (!e(pVar6)) {
            return null;
        }
        return pVar6;
    }

    private p[] c(p[] pVarArr) {
        p pVar = pVarArr[0];
        p pVar2 = pVarArr[1];
        p pVar3 = pVarArr[3];
        p pVar4 = pVarArr[2];
        int iJ = j(pVar, pVar2);
        int iJ2 = j(pVar2, pVar3);
        int iJ3 = j(pVar3, pVar4);
        int iJ4 = j(pVar4, pVar);
        p[] pVarArr2 = {pVar4, pVar, pVar2, pVar3};
        if (iJ > iJ2) {
            pVarArr2[0] = pVar;
            pVarArr2[1] = pVar2;
            pVarArr2[2] = pVar3;
            pVarArr2[3] = pVar4;
            iJ = iJ2;
        }
        if (iJ > iJ3) {
            pVarArr2[0] = pVar2;
            pVarArr2[1] = pVar3;
            pVarArr2[2] = pVar4;
            pVarArr2[3] = pVar;
        } else {
            iJ3 = iJ;
        }
        if (iJ3 > iJ4) {
            pVarArr2[0] = pVar3;
            pVarArr2[1] = pVar4;
            pVarArr2[2] = pVar;
            pVarArr2[3] = pVar2;
        }
        return pVarArr2;
    }

    private p[] d(p[] pVarArr) {
        p pVar = pVarArr[0];
        p pVar2 = pVarArr[1];
        p pVar3 = pVarArr[2];
        p pVar4 = pVarArr[3];
        int iJ = (j(pVar, pVar4) + 1) << 2;
        if (j(h(pVar2, pVar3, iJ), pVar) < j(h(pVar3, pVar2, iJ), pVar4)) {
            pVarArr[0] = pVar;
            pVarArr[1] = pVar2;
            pVarArr[2] = pVar3;
            pVarArr[3] = pVar4;
            return pVarArr;
        }
        pVarArr[0] = pVar2;
        pVarArr[1] = pVar3;
        pVarArr[2] = pVar4;
        pVarArr[3] = pVar;
        return pVarArr;
    }

    private boolean e(p pVar) {
        return pVar.c() >= 0.0f && pVar.c() < ((float) this.f103990a.l()) && pVar.d() > 0.0f && pVar.d() < ((float) this.f103990a.h());
    }

    private static p f(p pVar, float f10, float f11) {
        float fC = pVar.c();
        float fD = pVar.d();
        return new p(fC < f10 ? fC - 1.0f : fC + 1.0f, fD < f11 ? fD - 1.0f : fD + 1.0f);
    }

    private static b g(b bVar, p pVar, p pVar2, p pVar3, p pVar4, int i10, int i11) throws NotFoundException {
        float f10 = i10 - 0.5f;
        float f11 = i11 - 0.5f;
        return i.b().c(bVar, i10, i11, 0.5f, 0.5f, f10, 0.5f, f10, f11, 0.5f, f11, pVar.c(), pVar.d(), pVar4.c(), pVar4.d(), pVar3.c(), pVar3.d(), pVar2.c(), pVar2.d());
    }

    private static p h(p pVar, p pVar2, int i10) {
        float f10 = i10 + 1;
        return new p(pVar.c() + ((pVar2.c() - pVar.c()) / f10), pVar.d() + ((pVar2.d() - pVar.d()) / f10));
    }

    private p[] i(p[] pVarArr) {
        p pVar = pVarArr[0];
        p pVar2 = pVarArr[1];
        p pVar3 = pVarArr[2];
        p pVar4 = pVarArr[3];
        int iJ = j(pVar, pVar4) + 1;
        p pVarH = h(pVar, pVar2, (j(pVar3, pVar4) + 1) << 2);
        p pVarH2 = h(pVar3, pVar2, iJ << 2);
        int iJ2 = j(pVarH, pVar4);
        int i10 = iJ2 + 1;
        int iJ3 = j(pVarH2, pVar4);
        int i11 = iJ3 + 1;
        if ((i10 & 1) == 1) {
            i10 = iJ2 + 2;
        }
        if ((i11 & 1) == 1) {
            i11 = iJ3 + 2;
        }
        float fC = (pVar4.c() + (pVar3.c() + (pVar2.c() + pVar.c()))) / 4.0f;
        float fD = (pVar4.d() + (pVar3.d() + (pVar2.d() + pVar.d()))) / 4.0f;
        p pVarF = f(pVar, fC, fD);
        p pVarF2 = f(pVar2, fC, fD);
        p pVarF3 = f(pVar3, fC, fD);
        p pVarF4 = f(pVar4, fC, fD);
        int i12 = i11 << 2;
        int i13 = i10 << 2;
        return new p[]{h(h(pVarF, pVarF2, i12), pVarF4, i13), h(h(pVarF2, pVarF, i12), pVarF3, i13), h(h(pVarF3, pVarF4, i12), pVarF2, i13), h(h(pVarF4, pVarF3, i12), pVarF, i13)};
    }

    private int j(p pVar, p pVar2) {
        int iC = (int) pVar.c();
        int iD = (int) pVar.d();
        int iC2 = (int) pVar2.c();
        int iD2 = (int) pVar2.d();
        int i10 = 0;
        boolean z10 = Math.abs(iD2 - iD) > Math.abs(iC2 - iC);
        if (z10) {
            iD = iC;
            iC = iD;
            iD2 = iC2;
            iC2 = iD2;
        }
        int iAbs = Math.abs(iC2 - iC);
        int iAbs2 = Math.abs(iD2 - iD);
        int i11 = (-iAbs) / 2;
        int i12 = iD < iD2 ? 1 : -1;
        int i13 = iC >= iC2 ? -1 : 1;
        boolean zE = this.f103990a.e(z10 ? iD : iC, z10 ? iC : iD);
        while (iC != iC2) {
            boolean zE2 = this.f103990a.e(z10 ? iD : iC, z10 ? iC : iD);
            if (zE2 != zE) {
                i10++;
                zE = zE2;
            }
            i11 += iAbs2;
            if (i11 > 0) {
                if (iD == iD2) {
                    return i10;
                }
                iD += i12;
                i11 -= iAbs;
            }
            iC += i13;
        }
        return i10;
    }

    public g b() throws NotFoundException {
        int iMax;
        p[] pVarArrC = c(this.f103991b.c());
        d(pVarArrC);
        p pVarA = a(pVarArrC);
        pVarArrC[3] = pVarA;
        if (pVarA == null) {
            throw NotFoundException.a();
        }
        p[] pVarArrI = i(pVarArrC);
        p pVar = pVarArrI[0];
        p pVar2 = pVarArrI[1];
        p pVar3 = pVarArrI[2];
        p pVar4 = pVarArrI[3];
        int iJ = j(pVar, pVar4);
        int i10 = iJ + 1;
        int iJ2 = j(pVar3, pVar4);
        int i11 = iJ2 + 1;
        if ((i10 & 1) == 1) {
            i10 = iJ + 2;
        }
        if ((i11 & 1) == 1) {
            i11 = iJ2 + 2;
        }
        if (i10 * 4 >= i11 * 7 || i11 * 4 >= i10 * 7) {
            iMax = i10;
        } else {
            iMax = Math.max(i10, i11);
            i11 = iMax;
        }
        return new g(g(this.f103990a, pVar, pVar2, pVar3, pVar4, iMax, i11), new p[]{pVar, pVar2, pVar3, pVar4});
    }
}