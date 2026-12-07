package com.google.zxing.oned.rss;

import com.google.zxing.NotFoundException;
import com.google.zxing.n;
import com.google.zxing.oned.r;
import com.google.zxing.p;
import com.google.zxing.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: RSS14Reader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f90922m = {1, 10, 34, 70, 126};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f90923n = {4, 20, 48, 81};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f90924o = {0, w.V2, 961, 2015, 2715};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f90925p = {0, 336, 1036, 1516};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f90926q = {8, 6, 4, 3, 1};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f90927r = {2, 4, 6, 8};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[][] f90928s = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<d> f90929k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<d> f90930l = new ArrayList();

    private static void s(Collection<d> collection, d dVar) {
        if (dVar == null) {
            return;
        }
        for (d dVar2 : collection) {
            if (dVar2.b() == dVar.b()) {
                dVar2.e();
                return;
            }
        }
        collection.add(dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[PHI: r6 r7
      0x002a: PHI (r6v5 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x002a: PHI (r7v5 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[PHI: r6 r7
      0x002d: PHI (r6v4 boolean) = (r6v2 boolean), (r6v10 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r7v4 boolean) = (r7v2 boolean), (r7v14 boolean) binds: [B:25:0x0044, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void t(boolean z10, int i10) throws NotFoundException {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int iD = h7.a.d(n());
        int iD2 = h7.a.d(l());
        boolean z15 = true;
        if (z10) {
            if (iD > 12) {
                z12 = true;
                z11 = false;
            } else if (iD < 4) {
                z11 = true;
                z12 = false;
            } else {
                z11 = false;
                z12 = false;
            }
            if (iD2 <= 12) {
                if (iD2 < 4) {
                    z13 = true;
                    z14 = false;
                } else {
                    z13 = false;
                    z14 = false;
                }
            }
            z14 = true;
            z13 = false;
        } else {
            if (iD > 11) {
                z12 = true;
                z11 = false;
            } else if (iD < 5) {
                z11 = true;
                z12 = false;
            } else {
                z11 = false;
                z12 = false;
            }
            if (iD2 <= 10) {
                if (iD2 < 4) {
                }
            }
            z14 = true;
            z13 = false;
        }
        int i11 = (iD + iD2) - i10;
        boolean z16 = (iD & 1) == z10;
        boolean z17 = (iD2 & 1) == 1;
        if (i11 != -1) {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw NotFoundException.a();
                }
                if (z16) {
                    if (z17) {
                        throw NotFoundException.a();
                    }
                    z12 = true;
                } else {
                    if (!z17) {
                        throw NotFoundException.a();
                    }
                    z14 = true;
                }
            } else if (z16) {
                if (!z17) {
                    throw NotFoundException.a();
                }
                if (iD < iD2) {
                    z14 = true;
                } else {
                    z13 = true;
                    z12 = true;
                }
            } else if (z17) {
                throw NotFoundException.a();
            }
            z15 = z11;
        } else if (z16) {
            if (z17) {
                throw NotFoundException.a();
            }
        } else {
            if (!z17) {
                throw NotFoundException.a();
            }
            z13 = true;
            z15 = z11;
        }
        if (z15) {
            if (z12) {
                throw NotFoundException.a();
            }
            a.p(n(), o());
        }
        if (z12) {
            a.i(n(), o());
        }
        if (z13) {
            if (z14) {
                throw NotFoundException.a();
            }
            a.p(l(), o());
        }
        if (z14) {
            a.i(l(), m());
        }
    }

    private static boolean u(d dVar, d dVar2) {
        int iA = ((dVar2.a() * 16) + dVar.a()) % 79;
        int iC = dVar2.d().c() + (dVar.d().c() * 9);
        if (iC > 72) {
            iC--;
        }
        if (iC > 8) {
            iC--;
        }
        return iA == iC;
    }

    private static n v(d dVar, d dVar2) {
        String strValueOf = String.valueOf((((long) dVar.b()) * 4537077) + ((long) dVar2.b()));
        StringBuilder sb2 = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(strValueOf);
        int i10 = 0;
        for (int i11 = 0; i11 < 13; i11++) {
            int iCharAt = sb2.charAt(i11) - '0';
            if ((i11 & 1) == 0) {
                iCharAt *= 3;
            }
            i10 += iCharAt;
        }
        int i12 = 10 - (i10 % 10);
        if (i12 == 10) {
            i12 = 0;
        }
        sb2.append(i12);
        p[] pVarArrA = dVar.d().a();
        p[] pVarArrA2 = dVar2.d().a();
        return new n(sb2.toString(), null, new p[]{pVarArrA[0], pVarArrA[1], pVarArrA2[0], pVarArrA2[1]}, com.google.zxing.a.RSS_14);
    }

    private b w(com.google.zxing.common.a aVar, c cVar, boolean z10) throws NotFoundException {
        int[] iArrJ = j();
        Arrays.fill(iArrJ, 0);
        if (z10) {
            r.g(aVar, cVar.b()[0], iArrJ);
        } else {
            r.f(aVar, cVar.b()[1], iArrJ);
            int i10 = 0;
            for (int length = iArrJ.length - 1; i10 < length; length--) {
                int i11 = iArrJ[i10];
                iArrJ[i10] = iArrJ[length];
                iArrJ[length] = i11;
                i10++;
            }
        }
        int i12 = z10 ? 16 : 15;
        float fD = h7.a.d(iArrJ) / i12;
        int[] iArrN = n();
        int[] iArrL = l();
        float[] fArrO = o();
        float[] fArrM = m();
        for (int i13 = 0; i13 < iArrJ.length; i13++) {
            float f10 = iArrJ[i13] / fD;
            int i14 = (int) (0.5f + f10);
            if (i14 <= 0) {
                i14 = 1;
            } else if (i14 > 8) {
                i14 = 8;
            }
            int i15 = i13 / 2;
            if ((i13 & 1) == 0) {
                iArrN[i15] = i14;
                fArrO[i15] = f10 - i14;
            } else {
                iArrL[i15] = i14;
                fArrM[i15] = f10 - i14;
            }
        }
        t(z10, i12);
        int i16 = 0;
        int i17 = 0;
        for (int length2 = iArrN.length - 1; length2 >= 0; length2--) {
            int i18 = iArrN[length2];
            i16 = (i16 * 9) + i18;
            i17 += i18;
        }
        int i19 = 0;
        int i20 = 0;
        for (int length3 = iArrL.length - 1; length3 >= 0; length3--) {
            int i21 = iArrL[length3];
            i19 = (i19 * 9) + i21;
            i20 += i21;
        }
        int i22 = (i19 * 3) + i16;
        if (z10) {
            if ((i17 & 1) != 0 || i17 > 12 || i17 < 4) {
                throw NotFoundException.a();
            }
            int i23 = (12 - i17) / 2;
            int i24 = f90926q[i23];
            return new b(androidx.compose.runtime.composer.gapbuffer.b.a(f.b(iArrN, i24, false), f90922m[i23], f.b(iArrL, 9 - i24, true), f90924o[i23]), i22);
        }
        if ((i20 & 1) != 0 || i20 > 10 || i20 < 4) {
            throw NotFoundException.a();
        }
        int i25 = (10 - i20) / 2;
        int i26 = f90927r[i25];
        return new b(androidx.compose.runtime.composer.gapbuffer.b.a(f.b(iArrL, 9 - i26, false), f90923n[i25], f.b(iArrN, i26, true), f90925p[i25]), i22);
    }

    private d x(com.google.zxing.common.a aVar, boolean z10, int i10, Map<com.google.zxing.d, ?> map) {
        try {
            c cVarZ = z(aVar, i10, z10, y(aVar, z10));
            q qVar = map == null ? null : (q) map.get(com.google.zxing.d.NEED_RESULT_POINT_CALLBACK);
            if (qVar != null) {
                int[] iArrB = cVarZ.b();
                float fL = ((iArrB[0] + iArrB[1]) - 1) / 2.0f;
                if (z10) {
                    fL = (aVar.l() - 1) - fL;
                }
                qVar.a(new p(fL, i10));
            }
            b bVarW = w(aVar, cVarZ, true);
            b bVarW2 = w(aVar, cVarZ, false);
            return new d((bVarW.b() * 1597) + bVarW2.b(), (bVarW2.a() * 4) + bVarW.a(), cVarZ);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    private int[] y(com.google.zxing.common.a aVar, boolean z10) throws NotFoundException {
        int[] iArrK = k();
        iArrK[0] = 0;
        iArrK[1] = 0;
        iArrK[2] = 0;
        iArrK[3] = 0;
        int iL = aVar.l();
        int i10 = 0;
        boolean z11 = false;
        while (i10 < iL) {
            z11 = !aVar.h(i10);
            if (z10 == z11) {
                break;
            }
            i10++;
        }
        int i11 = 0;
        int i12 = i10;
        while (i10 < iL) {
            if (aVar.h(i10) != z11) {
                iArrK[i11] = iArrK[i11] + 1;
            } else {
                if (i11 != 3) {
                    i11++;
                } else {
                    if (a.q(iArrK)) {
                        return new int[]{i12, i10};
                    }
                    i12 += iArrK[0] + iArrK[1];
                    iArrK[0] = iArrK[2];
                    iArrK[1] = iArrK[3];
                    iArrK[2] = 0;
                    iArrK[3] = 0;
                    i11--;
                }
                iArrK[i11] = 1;
                z11 = !z11;
            }
            i10++;
        }
        throw NotFoundException.a();
    }

    private c z(com.google.zxing.common.a aVar, int i10, boolean z10, int[] iArr) throws NotFoundException {
        int i11;
        boolean zH = aVar.h(iArr[0]);
        int i12 = iArr[0] - 1;
        while (i12 >= 0 && zH != aVar.h(i12)) {
            i12--;
        }
        int i13 = i12 + 1;
        int i14 = iArr[0] - i13;
        int[] iArrK = k();
        System.arraycopy(iArrK, 0, iArrK, 1, iArrK.length - 1);
        iArrK[0] = i14;
        int iR = a.r(iArrK, f90928s);
        int iL = iArr[1];
        if (z10) {
            int iL2 = (aVar.l() - 1) - i13;
            iL = (aVar.l() - 1) - iL;
            i11 = iL2;
        } else {
            i11 = i13;
        }
        return new c(iR, new int[]{i13, iArr[1]}, i11, iL, i10);
    }

    @Override // com.google.zxing.oned.r
    public n b(int i10, com.google.zxing.common.a aVar, Map<com.google.zxing.d, ?> map) throws NotFoundException {
        s(this.f90929k, x(aVar, false, i10, map));
        aVar.p();
        s(this.f90930l, x(aVar, true, i10, map));
        aVar.p();
        for (d dVar : this.f90929k) {
            if (dVar.c() > 1) {
                for (d dVar2 : this.f90930l) {
                    if (dVar2.c() > 1 && u(dVar, dVar2)) {
                        return v(dVar, dVar2);
                    }
                }
            }
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.oned.r, com.google.zxing.m
    public void reset() {
        this.f90929k.clear();
        this.f90930l.clear();
    }
}