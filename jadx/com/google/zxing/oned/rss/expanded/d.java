package com.google.zxing.oned.rss.expanded;

import androidx.compose.foundation.text.u4;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.n;
import com.google.zxing.oned.r;
import com.google.zxing.oned.rss.expanded.decoders.j;
import com.google.zxing.oned.rss.f;
import com.google.zxing.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpStatus;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: RSSExpandedReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends com.google.zxing.oned.rss.a {
    private static final int A = 11;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f90942t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f90943u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f90944v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f90945w = 3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f90946x = 4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f90947y = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<b> f90949k = new ArrayList(11);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List<c> f90950l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int[] f90951m = new int[2];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f90952n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f90937o = {7, 5, 4, 3, 1};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f90938p = {4, 20, 52, 104, 204};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f90939q = {0, 348, 1388, 2948, 3988};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[][] f90940r = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[][] f90941s = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, w.f117711o3, w.f117660e2, w.D2, 7, 21, 63}, new int[]{189, w.F2, 13, 39, w.f117655d2, 140, 209, HttpStatus.SC_RESET_CONTENT}, new int[]{w.B3, w.R2, 49, w.H2, 19, 57, w.f117666f3, 91}, new int[]{62, w.f117741u3, 136, w.E3, w.f117656d3, 85, 44, 132}, new int[]{w.f117736t3, 133, 188, w.C2, 4, 12, 36, 108}, new int[]{w.Z1, 128, w.f117676h3, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, w.f117685j2, w.S2, 52, w.Q2}, new int[]{46, 138, 203, w.f117746v3, 139, 206, 196, w.f117641a3}, new int[]{76, 17, 51, 153, 37, w.X1, 122, w.P2}, new int[]{43, 129, 176, w.S1, w.T1, w.W1, w.f117665f2, w.G2}, new int[]{16, 48, 144, 10, 30, 90, 59, w.f117696l3}, new int[]{109, 116, w.f117755x2, 200, w.f117701m3, w.Y1, 125, w.Y2}, new int[]{70, 210, 208, 202, 184, 130, w.f117706n3, w.f117645b2}, new int[]{134, w.f117766z3, w.L2, 31, 93, 68, 204, w.f117761y3}, new int[]{w.I2, 22, 66, w.F3, 172, 94, 71, 2}, new int[]{6, 18, 54, w.W2, 64, 192, w.O2, 40}, new int[]{120, w.J2, 25, 75, 14, 42, 126, w.f117646b3}, new int[]{79, 26, 78, 23, 69, 207, 199, w.f117686j3}, new int[]{w.P1, 98, 83, 38, w.f117640a2, 131, w.f117721q3, w.f117690k2}, new int[]{w.V2, 61, w.f117726r3, 127, w.f117661e3, 88, 53, w.T2}, new int[]{55, w.Z2, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, w.C3, 160, 58, w.f117681i3, 100, 89}};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[][] f90948z = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    private static int A(com.google.zxing.common.a aVar, int i10) {
        return aVar.h(i10) ? aVar.j(aVar.k(i10)) : aVar.k(aVar.j(i10));
    }

    private static boolean C(com.google.zxing.oned.rss.c cVar, boolean z10, boolean z11) {
        return (cVar.c() == 0 && z10 && z11) ? false : true;
    }

    private static boolean D(Iterable<b> iterable, Iterable<c> iterable2) {
        for (c cVar : iterable2) {
            for (b bVar : iterable) {
                Iterator<b> it = cVar.a().iterator();
                while (it.hasNext()) {
                    if (bVar.equals(it.next())) {
                        break;
                    }
                }
            }
            return true;
        }
        return false;
    }

    private static boolean E(List<b> list) {
        for (int[] iArr : f90948z) {
            if (list.size() <= iArr.length) {
                for (int i10 = 0; i10 < list.size(); i10++) {
                    if (list.get(i10).a().c() != iArr[i10]) {
                        break;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private com.google.zxing.oned.rss.c F(com.google.zxing.common.a aVar, int i10, boolean z10) {
        int iK;
        int i11;
        int i12;
        if (z10) {
            int i13 = this.f90951m[0] - 1;
            while (i13 >= 0 && !aVar.h(i13)) {
                i13--;
            }
            int i14 = i13 + 1;
            int[] iArr = this.f90951m;
            i12 = iArr[0] - i14;
            iK = iArr[1];
            i11 = i14;
        } else {
            int[] iArr2 = this.f90951m;
            int i15 = iArr2[0];
            iK = aVar.k(iArr2[1] + 1);
            i11 = i15;
            i12 = iK - this.f90951m[1];
        }
        int i16 = iK;
        int[] iArrK = k();
        System.arraycopy(iArrK, 0, iArrK, 1, iArrK.length - 1);
        iArrK[0] = i12;
        try {
            return new com.google.zxing.oned.rss.c(com.google.zxing.oned.rss.a.r(iArrK, f90940r), new int[]{i11, i16}, i11, i16, i10);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    private static void G(Collection<b> collection, Collection<c> collection2) {
        Iterator<c> it = collection2.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.a().size() != collection.size()) {
                Iterator<b> it2 = next.a().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        it.remove();
                        break;
                    } else if (!collection.contains(it2.next())) {
                        break;
                    }
                }
            }
        }
    }

    private static void I(int[] iArr) {
        int length = iArr.length;
        for (int i10 = 0; i10 < length / 2; i10++) {
            int i11 = iArr[i10];
            int i12 = (length - i10) - 1;
            iArr[i10] = iArr[i12];
            iArr[i12] = i11;
        }
    }

    private void J(int i10) {
        boolean zC;
        int i11 = 0;
        boolean zC2 = false;
        while (true) {
            if (i11 >= this.f90950l.size()) {
                zC = false;
                break;
            }
            c cVar = this.f90950l.get(i11);
            if (cVar.b() > i10) {
                zC = cVar.c(this.f90949k);
                break;
            } else {
                zC2 = cVar.c(this.f90949k);
                i11++;
            }
        }
        if (zC || zC2 || D(this.f90949k, this.f90950l)) {
            return;
        }
        this.f90950l.add(i11, new c(this.f90949k, i10, false));
        G(this.f90949k, this.f90950l);
    }

    private void s(int i10) throws NotFoundException {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int iD = h7.a.d(n());
        int iD2 = h7.a.d(l());
        boolean z14 = true;
        if (iD > 13) {
            z11 = true;
            z10 = false;
        } else if (iD < 4) {
            z10 = true;
            z11 = false;
        } else {
            z10 = false;
            z11 = false;
        }
        if (iD2 > 13) {
            z13 = true;
            z12 = false;
        } else if (iD2 < 4) {
            z12 = true;
            z13 = false;
        } else {
            z12 = false;
            z13 = false;
        }
        int i11 = (iD + iD2) - i10;
        boolean z15 = (iD & 1) == 1;
        boolean z16 = (iD2 & 1) == 0;
        if (i11 != -1) {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw NotFoundException.a();
                }
                if (z15) {
                    if (z16) {
                        throw NotFoundException.a();
                    }
                    z11 = true;
                } else {
                    if (!z16) {
                        throw NotFoundException.a();
                    }
                    z13 = true;
                }
            } else if (z15) {
                if (!z16) {
                    throw NotFoundException.a();
                }
                if (iD < iD2) {
                    z13 = true;
                } else {
                    z12 = true;
                    z11 = true;
                }
            } else if (z16) {
                throw NotFoundException.a();
            }
            z14 = z10;
        } else if (z15) {
            if (z16) {
                throw NotFoundException.a();
            }
        } else {
            if (!z16) {
                throw NotFoundException.a();
            }
            z12 = true;
            z14 = z10;
        }
        if (z14) {
            if (z11) {
                throw NotFoundException.a();
            }
            com.google.zxing.oned.rss.a.p(n(), o());
        }
        if (z11) {
            com.google.zxing.oned.rss.a.i(n(), o());
        }
        if (z12) {
            if (z13) {
                throw NotFoundException.a();
            }
            com.google.zxing.oned.rss.a.p(l(), o());
        }
        if (z13) {
            com.google.zxing.oned.rss.a.i(l(), m());
        }
    }

    private boolean t() {
        b bVar = this.f90949k.get(0);
        com.google.zxing.oned.rss.b bVarB = bVar.b();
        com.google.zxing.oned.rss.b bVarC = bVar.c();
        if (bVarC == null) {
            return false;
        }
        int iA = bVarC.a();
        int i10 = 2;
        for (int i11 = 1; i11 < this.f90949k.size(); i11++) {
            b bVar2 = this.f90949k.get(i11);
            int iA2 = bVar2.b().a() + iA;
            int i12 = i10 + 1;
            com.google.zxing.oned.rss.b bVarC2 = bVar2.c();
            if (bVarC2 != null) {
                iA = bVarC2.a() + iA2;
                i10 += 2;
            } else {
                i10 = i12;
                iA = iA2;
            }
        }
        return u4.a(i10, 4, 211, iA % 211) == bVarB.b();
    }

    private List<b> u(List<c> list, int i10) throws NotFoundException {
        while (i10 < this.f90950l.size()) {
            c cVar = this.f90950l.get(i10);
            this.f90949k.clear();
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                this.f90949k.addAll(it.next().a());
            }
            this.f90949k.addAll(cVar.a());
            if (E(this.f90949k)) {
                if (t()) {
                    return this.f90949k;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(cVar);
                try {
                    return u(arrayList, i10 + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i10++;
        }
        throw NotFoundException.a();
    }

    private List<b> v(boolean z10) {
        List<b> listU = null;
        if (this.f90950l.size() > 25) {
            this.f90950l.clear();
            return null;
        }
        this.f90949k.clear();
        if (z10) {
            Collections.reverse(this.f90950l);
        }
        try {
            listU = u(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z10) {
            Collections.reverse(this.f90950l);
        }
        return listU;
    }

    static n w(List<b> list) throws NotFoundException, FormatException {
        String strD = j.a(a.a(list)).d();
        p[] pVarArrA = list.get(0).a().a();
        p[] pVarArrA2 = ((b) androidx.appcompat.view.menu.d.a(list, 1)).a().a();
        return new n(strD, null, new p[]{pVarArrA[0], pVarArrA[1], pVarArrA2[0], pVarArrA2[1]}, com.google.zxing.a.RSS_EXPANDED);
    }

    private void z(com.google.zxing.common.a aVar, List<b> list, int i10) throws NotFoundException {
        int[] iArrK = k();
        iArrK[0] = 0;
        iArrK[1] = 0;
        iArrK[2] = 0;
        iArrK[3] = 0;
        int iL = aVar.l();
        if (i10 < 0) {
            i10 = list.isEmpty() ? 0 : ((b) androidx.appcompat.view.menu.d.a(list, 1)).a().b()[1];
        }
        boolean z10 = list.size() % 2 != 0;
        if (this.f90952n) {
            z10 = !z10;
        }
        boolean z11 = false;
        while (true) {
            if (i10 >= iL) {
                break;
            }
            boolean zH = aVar.h(i10);
            boolean z12 = !zH;
            if (zH) {
                z11 = z12;
                break;
            } else {
                i10++;
                z11 = z12;
            }
        }
        int i11 = 0;
        boolean z13 = z11;
        int i12 = i10;
        while (i10 < iL) {
            if (aVar.h(i10) != z13) {
                iArrK[i11] = iArrK[i11] + 1;
            } else {
                if (i11 == 3) {
                    if (z10) {
                        I(iArrK);
                    }
                    if (com.google.zxing.oned.rss.a.q(iArrK)) {
                        int[] iArr = this.f90951m;
                        iArr[0] = i12;
                        iArr[1] = i10;
                        return;
                    }
                    if (z10) {
                        I(iArrK);
                    }
                    i12 += iArrK[0] + iArrK[1];
                    iArrK[0] = iArrK[2];
                    iArrK[1] = iArrK[3];
                    iArrK[2] = 0;
                    iArrK[3] = 0;
                    i11--;
                } else {
                    i11++;
                }
                iArrK[i11] = 1;
                z13 = !z13;
            }
            i10++;
        }
        throw NotFoundException.a();
    }

    List<c> B() {
        return this.f90950l;
    }

    b H(com.google.zxing.common.a aVar, List<b> list, int i10) throws NotFoundException {
        com.google.zxing.oned.rss.c cVarF;
        com.google.zxing.oned.rss.b bVarX;
        boolean z10 = list.size() % 2 == 0;
        if (this.f90952n) {
            z10 = !z10;
        }
        int iA = -1;
        boolean z11 = true;
        do {
            z(aVar, list, iA);
            cVarF = F(aVar, i10, z10);
            if (cVarF == null) {
                iA = A(aVar, this.f90951m[0]);
            } else {
                z11 = false;
            }
        } while (z11);
        com.google.zxing.oned.rss.b bVarX2 = x(aVar, cVarF, z10, true);
        if (!list.isEmpty() && ((b) androidx.appcompat.view.menu.d.a(list, 1)).d()) {
            throw NotFoundException.a();
        }
        try {
            bVarX = x(aVar, cVarF, z10, false);
        } catch (NotFoundException unused) {
            bVarX = null;
        }
        return new b(bVarX2, bVarX, cVarF);
    }

    @Override // com.google.zxing.oned.r
    public n b(int i10, com.google.zxing.common.a aVar, Map<com.google.zxing.d, ?> map) throws NotFoundException, FormatException {
        this.f90949k.clear();
        this.f90952n = false;
        try {
            return w(y(i10, aVar));
        } catch (NotFoundException unused) {
            this.f90949k.clear();
            this.f90952n = true;
            return w(y(i10, aVar));
        }
    }

    @Override // com.google.zxing.oned.r, com.google.zxing.m
    public void reset() {
        this.f90949k.clear();
        this.f90950l.clear();
    }

    com.google.zxing.oned.rss.b x(com.google.zxing.common.a aVar, com.google.zxing.oned.rss.c cVar, boolean z10, boolean z11) throws NotFoundException {
        int[] iArrJ = j();
        Arrays.fill(iArrJ, 0);
        if (z11) {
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
        float fD = h7.a.d(iArrJ) / 17.0f;
        float f10 = (cVar.b()[1] - cVar.b()[0]) / 15.0f;
        if (Math.abs(fD - f10) / f10 > 0.3f) {
            throw NotFoundException.a();
        }
        int[] iArrN = n();
        int[] iArrL = l();
        float[] fArrO = o();
        float[] fArrM = m();
        for (int i12 = 0; i12 < iArrJ.length; i12++) {
            float f11 = (iArrJ[i12] * 1.0f) / fD;
            int i13 = (int) (0.5f + f11);
            if (i13 <= 0) {
                if (f11 < 0.3f) {
                    throw NotFoundException.a();
                }
                i13 = 1;
            } else if (i13 > 8) {
                if (f11 > 8.7f) {
                    throw NotFoundException.a();
                }
                i13 = 8;
            }
            int i14 = i12 / 2;
            if ((i12 & 1) == 0) {
                iArrN[i14] = i13;
                fArrO[i14] = f11 - i13;
            } else {
                iArrL[i14] = i13;
                fArrM[i14] = f11 - i13;
            }
        }
        s(17);
        int iC = (((cVar.c() * 4) + (z10 ? 0 : 2)) + (!z11 ? 1 : 0)) - 1;
        int i15 = 0;
        int i16 = 0;
        for (int length2 = iArrN.length - 1; length2 >= 0; length2--) {
            if (C(cVar, z10, z11)) {
                i15 += iArrN[length2] * f90941s[iC][length2 * 2];
            }
            i16 += iArrN[length2];
        }
        int i17 = 0;
        for (int length3 = iArrL.length - 1; length3 >= 0; length3--) {
            if (C(cVar, z10, z11)) {
                i17 += iArrL[length3] * f90941s[iC][(length3 * 2) + 1];
            }
        }
        int i18 = i15 + i17;
        if ((i16 & 1) != 0 || i16 > 13 || i16 < 4) {
            throw NotFoundException.a();
        }
        int i19 = (13 - i16) / 2;
        int i20 = f90937o[i19];
        return new com.google.zxing.oned.rss.b(androidx.compose.runtime.composer.gapbuffer.b.a(f.b(iArrN, i20, true), f90938p[i19], f.b(iArrL, 9 - i20, false), f90939q[i19]), i18);
    }

    List<b> y(int i10, com.google.zxing.common.a aVar) throws NotFoundException {
        boolean z10 = false;
        while (!z10) {
            try {
                List<b> list = this.f90949k;
                list.add(H(aVar, list, i10));
            } catch (NotFoundException e10) {
                if (this.f90949k.isEmpty()) {
                    throw e10;
                }
                z10 = true;
            }
        }
        if (t()) {
            return this.f90949k;
        }
        boolean zIsEmpty = this.f90950l.isEmpty();
        J(i10);
        if (!zIsEmpty) {
            List<b> listV = v(false);
            if (listV != null) {
                return listV;
            }
            List<b> listV2 = v(true);
            if (listV2 != null) {
                return listV2;
            }
        }
        throw NotFoundException.a();
    }
}