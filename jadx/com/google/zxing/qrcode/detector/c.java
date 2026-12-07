package com.google.zxing.qrcode.detector;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.g;
import com.google.zxing.common.i;
import com.google.zxing.common.k;
import com.google.zxing.p;
import com.google.zxing.q;
import com.google.zxing.qrcode.decoder.j;
import java.util.Map;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.zxing.common.b f91169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private q f91170b;

    public c(com.google.zxing.common.b bVar) {
        this.f91169a = bVar;
    }

    private float b(p pVar, p pVar2) {
        float fM = m((int) pVar.c(), (int) pVar.d(), (int) pVar2.c(), (int) pVar2.d());
        float fM2 = m((int) pVar2.c(), (int) pVar2.d(), (int) pVar.c(), (int) pVar.d());
        return Float.isNaN(fM) ? fM2 / 7.0f : Float.isNaN(fM2) ? fM / 7.0f : (fM + fM2) / 14.0f;
    }

    private static int c(p pVar, p pVar2, p pVar3, float f10) throws NotFoundException {
        int iC = (h7.a.c(p.b(pVar, pVar3) / f10) + h7.a.c(p.b(pVar, pVar2) / f10)) / 2;
        int i10 = iC + 7;
        int i11 = i10 & 3;
        if (i11 == 0) {
            return iC + 8;
        }
        if (i11 == 2) {
            return iC + 6;
        }
        if (i11 != 3) {
            return i10;
        }
        throw NotFoundException.a();
    }

    private static k d(p pVar, p pVar2, p pVar3, p pVar4, int i10) {
        float fC;
        float fD;
        float f10;
        float f11 = i10 - 3.5f;
        if (pVar4 != null) {
            fC = pVar4.c();
            fD = pVar4.d();
            f10 = f11 - 3.0f;
        } else {
            fC = (pVar2.c() - pVar.c()) + pVar3.c();
            fD = (pVar2.d() - pVar.d()) + pVar3.d();
            f10 = f11;
        }
        return k.b(3.5f, 3.5f, f11, 3.5f, f10, f10, 3.5f, f11, pVar.c(), pVar.d(), pVar2.c(), pVar2.d(), fC, fD, pVar3.c(), pVar3.d());
    }

    private static com.google.zxing.common.b k(com.google.zxing.common.b bVar, k kVar, int i10) throws NotFoundException {
        return i.b().d(bVar, i10, i10, kVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
    
        if (r15 != r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008a, code lost:
    
        return h7.a.b(r5, r6, r1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008b, code lost:
    
        return Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float l(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        c cVar;
        int i20;
        int i21 = 1;
        boolean z10 = Math.abs(i13 - i11) > Math.abs(i12 - i10);
        if (z10) {
            i15 = i10;
            i14 = i11;
            i17 = i12;
            i16 = i13;
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        int iAbs = Math.abs(i16 - i14);
        int iAbs2 = Math.abs(i17 - i15);
        int i22 = 2;
        int i23 = (-iAbs) / 2;
        int i24 = i14 < i16 ? 1 : -1;
        int i25 = i15 < i17 ? 1 : -1;
        int i26 = i16 + i24;
        int i27 = i14;
        int i28 = i15;
        int i29 = 0;
        while (true) {
            if (i27 == i26) {
                i18 = i22;
                break;
            }
            int i30 = z10 ? i28 : i27;
            int i31 = z10 ? i27 : i28;
            boolean z11 = z10;
            if (i29 == i21) {
                i19 = i21;
                i20 = iAbs;
                cVar = this;
            } else {
                i19 = 0;
                cVar = this;
                i20 = iAbs;
            }
            if (i19 == cVar.f91169a.e(i30, i31)) {
                if (i29 == 2) {
                    return h7.a.b(i27, i28, i14, i15);
                }
                i29++;
            }
            i23 += iAbs2;
            if (i23 > 0) {
                if (i28 == i17) {
                    i18 = 2;
                    break;
                }
                i28 += i25;
                i23 -= i20;
            }
            i27 += i24;
            iAbs = i20;
            z10 = z11;
            i21 = 1;
            i22 = 2;
        }
    }

    private float m(int i10, int i11, int i12, int i13) {
        float fL;
        float fH;
        float fL2 = l(i10, i11, i12, i13);
        int iL = i10 - (i12 - i10);
        int iH = 0;
        if (iL < 0) {
            fL = i10 / (i10 - iL);
            iL = 0;
        } else if (iL >= this.f91169a.l()) {
            fL = ((this.f91169a.l() - 1) - i10) / (iL - i10);
            iL = this.f91169a.l() - 1;
        } else {
            fL = 1.0f;
        }
        float f10 = i11;
        int i14 = (int) (f10 - ((i13 - i11) * fL));
        if (i14 < 0) {
            fH = f10 / (i11 - i14);
        } else if (i14 >= this.f91169a.h()) {
            fH = ((this.f91169a.h() - 1) - i11) / (i14 - i11);
            iH = this.f91169a.h() - 1;
        } else {
            iH = i14;
            fH = 1.0f;
        }
        return (fL2 + l(i10, i11, (int) (((iL - i10) * fH) + i10), iH)) - 1.0f;
    }

    protected final float a(p pVar, p pVar2, p pVar3) {
        return (b(pVar, pVar2) + b(pVar, pVar3)) / 2.0f;
    }

    public g e() throws NotFoundException, FormatException {
        return f(null);
    }

    public final g f(Map<com.google.zxing.d, ?> map) throws NotFoundException, FormatException {
        q qVar = map == null ? null : (q) map.get(com.google.zxing.d.NEED_RESULT_POINT_CALLBACK);
        this.f91170b = qVar;
        return j(new e(this.f91169a, qVar).h(map));
    }

    protected final a g(float f10, int i10, int i11, float f11) throws NotFoundException {
        int i12 = (int) (f11 * f10);
        int iMax = Math.max(0, i10 - i12);
        int iMin = Math.min(this.f91169a.l() - 1, i10 + i12) - iMax;
        float f12 = 3.0f * f10;
        if (iMin < f12) {
            throw NotFoundException.a();
        }
        int iMax2 = Math.max(0, i11 - i12);
        int iMin2 = Math.min(this.f91169a.h() - 1, i11 + i12) - iMax2;
        if (iMin2 >= f12) {
            return new b(this.f91169a, iMax, iMax2, iMin, iMin2, f10, this.f91170b).c();
        }
        throw NotFoundException.a();
    }

    protected final com.google.zxing.common.b h() {
        return this.f91169a;
    }

    protected final q i() {
        return this.f91170b;
    }

    protected final g j(f fVar) throws NotFoundException, FormatException {
        a aVarG;
        d dVarB = fVar.b();
        d dVarC = fVar.c();
        d dVarA = fVar.a();
        float fA = a(dVarB, dVarC, dVarA);
        if (fA < 1.0f) {
            throw NotFoundException.a();
        }
        int iC = c(dVarB, dVarC, dVarA, fA);
        j jVarG = j.g(iC);
        int iE = jVarG.e() - 7;
        if (jVarG.d().length > 0) {
            float fC = dVarA.c() + (dVarC.c() - dVarB.c());
            float fD = dVarA.d() + (dVarC.d() - dVarB.d());
            float f10 = 1.0f - (3.0f / iE);
            int iC2 = (int) (((fC - dVarB.c()) * f10) + dVarB.c());
            int iD = (int) (((fD - dVarB.d()) * f10) + dVarB.d());
            for (int i10 = 4; i10 <= 16; i10 <<= 1) {
                try {
                    aVarG = g(fA, iC2, iD, i10);
                    break;
                } catch (NotFoundException unused) {
                }
            }
            aVarG = null;
        } else {
            aVarG = null;
        }
        return new g(k(this.f91169a, d(dVarB, dVarC, dVarA, aVarG, iC), iC), aVarG == null ? new p[]{dVarA, dVarB, dVarC} : new p[]{dVarA, dVarB, dVarC, aVarG});
    }
}