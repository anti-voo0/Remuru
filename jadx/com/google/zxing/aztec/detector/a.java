package com.google.zxing.aztec.detector;

import androidx.collection.j0;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.common.i;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.common.reedsolomon.c;
import com.google.zxing.p;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f90452g = {3808, 476, 2107, 1799};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f90453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f90454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f90455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f90457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f90458f;

    /* JADX INFO: renamed from: com.google.zxing.aztec.detector.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Detector.java */
    static final class C0979a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f90459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f90460b;

        C0979a(int i10, int i11) {
            this.f90459a = i10;
            this.f90460b = i11;
        }

        int a() {
            return this.f90459a;
        }

        int b() {
            return this.f90460b;
        }

        p c() {
            return new p(this.f90459a, this.f90460b);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("<");
            sb2.append(this.f90459a);
            sb2.append(StringUtil.SPACE);
            return j0.a(sb2, this.f90460b, Typography.f108791f);
        }
    }

    public a(b bVar) {
        this.f90453a = bVar;
    }

    private static float c(p pVar, p pVar2) {
        return h7.a.a(pVar.c(), pVar.d(), pVar2.c(), pVar2.d());
    }

    private static float d(C0979a c0979a, C0979a c0979a2) {
        return h7.a.b(c0979a.a(), c0979a.b(), c0979a2.a(), c0979a2.b());
    }

    private static p[] e(p[] pVarArr, int i10, int i11) {
        float f10 = i11 / (i10 * 2.0f);
        float fC = pVarArr[0].c() - pVarArr[2].c();
        float fD = pVarArr[0].d() - pVarArr[2].d();
        float fC2 = (pVarArr[2].c() + pVarArr[0].c()) / 2.0f;
        float fD2 = (pVarArr[2].d() + pVarArr[0].d()) / 2.0f;
        float f11 = fC * f10;
        float f12 = fD * f10;
        p pVar = new p(fC2 + f11, fD2 + f12);
        p pVar2 = new p(fC2 - f11, fD2 - f12);
        float fC3 = pVarArr[1].c() - pVarArr[3].c();
        float fD3 = pVarArr[1].d() - pVarArr[3].d();
        float fC4 = (pVarArr[3].c() + pVarArr[1].c()) / 2.0f;
        float fD4 = (pVarArr[3].d() + pVarArr[1].d()) / 2.0f;
        float f13 = fC3 * f10;
        float f14 = f10 * fD3;
        return new p[]{pVar, new p(fC4 + f13, fD4 + f14), pVar2, new p(fC4 - f13, fD4 - f14)};
    }

    private void f(p[] pVarArr) throws NotFoundException {
        long j10;
        long j11;
        if (!p(pVarArr[0]) || !p(pVarArr[1]) || !p(pVarArr[2]) || !p(pVarArr[3])) {
            throw NotFoundException.a();
        }
        int i10 = this.f90457e * 2;
        int[] iArr = {s(pVarArr[0], pVarArr[1], i10), s(pVarArr[1], pVarArr[2], i10), s(pVarArr[2], pVarArr[3], i10), s(pVarArr[3], pVarArr[0], i10)};
        this.f90458f = n(iArr, i10);
        long j12 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = iArr[(this.f90458f + i11) % 4];
            if (this.f90454b) {
                j10 = j12 << 7;
                j11 = (i12 >> 1) & 127;
            } else {
                j10 = j12 << 10;
                j11 = ((i12 >> 2) & 992) + ((i12 >> 1) & 31);
            }
            j12 = j10 + j11;
        }
        int i13 = i(j12, this.f90454b);
        if (this.f90454b) {
            this.f90455c = (i13 >> 6) + 1;
            this.f90456d = (i13 & 63) + 1;
        } else {
            this.f90455c = (i13 >> 11) + 1;
            this.f90456d = (i13 & 2047) + 1;
        }
    }

    private p[] g(C0979a c0979a) throws NotFoundException {
        this.f90457e = 1;
        C0979a c0979a2 = c0979a;
        C0979a c0979a3 = c0979a2;
        C0979a c0979a4 = c0979a3;
        boolean z10 = true;
        while (this.f90457e < 9) {
            C0979a c0979aK = k(c0979a, z10, 1, -1);
            C0979a c0979aK2 = k(c0979a2, z10, 1, 1);
            C0979a c0979aK3 = k(c0979a3, z10, -1, 1);
            C0979a c0979aK4 = k(c0979a4, z10, -1, -1);
            if (this.f90457e > 2) {
                double d10 = (d(c0979aK4, c0979aK) * this.f90457e) / (d(c0979a4, c0979a) * (this.f90457e + 2));
                if (d10 < 0.75d || d10 > 1.25d || !q(c0979aK, c0979aK2, c0979aK3, c0979aK4)) {
                    break;
                }
            }
            z10 = !z10;
            this.f90457e++;
            c0979a4 = c0979aK4;
            c0979a = c0979aK;
            c0979a2 = c0979aK2;
            c0979a3 = c0979aK3;
        }
        int i10 = this.f90457e;
        if (i10 != 5 && i10 != 7) {
            throw NotFoundException.a();
        }
        this.f90454b = i10 == 5;
        return e(new p[]{new p(c0979a.a() + 0.5f, c0979a.b() - 0.5f), new p(c0979a2.a() + 0.5f, c0979a2.b() + 0.5f), new p(c0979a3.a() - 0.5f, c0979a3.b() + 0.5f), new p(c0979a4.a() - 0.5f, c0979a4.b() - 0.5f)}, (r0 * 2) - 3, this.f90457e * 2);
    }

    private int h(C0979a c0979a, C0979a c0979a2) {
        float fD = d(c0979a, c0979a2);
        float fA = (c0979a2.a() - c0979a.a()) / fD;
        float fB = (c0979a2.b() - c0979a.b()) / fD;
        float fA2 = c0979a.a();
        float fB2 = c0979a.b();
        boolean zE = this.f90453a.e(c0979a.a(), c0979a.b());
        int iCeil = (int) Math.ceil(fD);
        int i10 = 0;
        for (int i11 = 0; i11 < iCeil; i11++) {
            fA2 += fA;
            fB2 += fB;
            if (this.f90453a.e(h7.a.c(fA2), h7.a.c(fB2)) != zE) {
                i10++;
            }
        }
        float f10 = i10 / fD;
        if (f10 <= 0.1f || f10 >= 0.9f) {
            return (f10 <= 0.1f) == zE ? 1 : -1;
        }
        return 0;
    }

    private static int i(long j10, boolean z10) throws NotFoundException {
        int i10;
        int i11;
        if (z10) {
            i10 = 7;
            i11 = 2;
        } else {
            i10 = 10;
            i11 = 4;
        }
        int i12 = i10 - i11;
        int[] iArr = new int[i10];
        for (int i13 = i10 - 1; i13 >= 0; i13--) {
            iArr[i13] = ((int) j10) & 15;
            j10 >>= 4;
        }
        try {
            new c(com.google.zxing.common.reedsolomon.a.f90662k).a(iArr, i12);
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                i14 = (i14 << 4) + iArr[i15];
            }
            return i14;
        } catch (ReedSolomonException unused) {
            throw NotFoundException.a();
        }
    }

    private int j() {
        if (this.f90454b) {
            return (this.f90455c * 4) + 11;
        }
        int i10 = this.f90455c;
        if (i10 <= 4) {
            return (i10 * 4) + 15;
        }
        return ((((i10 - 4) / 8) + 1) * 2) + (i10 * 4) + 15;
    }

    private C0979a k(C0979a c0979a, boolean z10, int i10, int i11) {
        int iA = c0979a.a() + i10;
        int iB = c0979a.b();
        while (true) {
            iB += i11;
            if (!o(iA, iB) || this.f90453a.e(iA, iB) != z10) {
                break;
            }
            iA += i10;
        }
        int i12 = iA - i10;
        int i13 = iB - i11;
        while (o(i12, i13) && this.f90453a.e(i12, i13) == z10) {
            i12 += i10;
        }
        int i14 = i12 - i10;
        while (o(i14, i13) && this.f90453a.e(i14, i13) == z10) {
            i13 += i11;
        }
        return new C0979a(i14, i13 - i11);
    }

    private C0979a l() {
        p pVarC;
        p pVar;
        p pVar2;
        p pVar3;
        p pVarC2;
        p pVarC3;
        p pVarC4;
        p pVarC5;
        try {
            p[] pVarArrC = new h7.c(this.f90453a).c();
            pVar2 = pVarArrC[0];
            pVar3 = pVarArrC[1];
            pVar = pVarArrC[2];
            pVarC = pVarArrC[3];
        } catch (NotFoundException unused) {
            int iL = this.f90453a.l() / 2;
            int iH = this.f90453a.h() / 2;
            int i10 = iL + 7;
            int i11 = iH - 7;
            p pVarC6 = k(new C0979a(i10, i11), false, 1, -1).c();
            int i12 = iH + 7;
            p pVarC7 = k(new C0979a(i10, i12), false, 1, 1).c();
            int i13 = iL - 7;
            p pVarC8 = k(new C0979a(i13, i12), false, -1, 1).c();
            pVarC = k(new C0979a(i13, i11), false, -1, -1).c();
            pVar = pVarC8;
            pVar2 = pVarC6;
            pVar3 = pVarC7;
        }
        int iC = h7.a.c((pVar.c() + (pVar3.c() + (pVarC.c() + pVar2.c()))) / 4.0f);
        int iC2 = h7.a.c((pVar.d() + (pVar3.d() + (pVarC.d() + pVar2.d()))) / 4.0f);
        try {
            p[] pVarArrC2 = new h7.c(this.f90453a, 15, iC, iC2).c();
            pVarC2 = pVarArrC2[0];
            pVarC3 = pVarArrC2[1];
            pVarC4 = pVarArrC2[2];
            pVarC5 = pVarArrC2[3];
        } catch (NotFoundException unused2) {
            int i14 = iC + 7;
            int i15 = iC2 - 7;
            pVarC2 = k(new C0979a(i14, i15), false, 1, -1).c();
            int i16 = iC2 + 7;
            pVarC3 = k(new C0979a(i14, i16), false, 1, 1).c();
            int i17 = iC - 7;
            pVarC4 = k(new C0979a(i17, i16), false, -1, 1).c();
            pVarC5 = k(new C0979a(i17, i15), false, -1, -1).c();
        }
        return new C0979a(h7.a.c((pVarC4.c() + (pVarC3.c() + (pVarC5.c() + pVarC2.c()))) / 4.0f), h7.a.c((pVarC4.d() + (pVarC3.d() + (pVarC5.d() + pVarC2.d()))) / 4.0f));
    }

    private p[] m(p[] pVarArr) {
        return e(pVarArr, this.f90457e * 2, j());
    }

    private static int n(int[] iArr, int i10) throws NotFoundException {
        int i11 = 0;
        for (int i12 : iArr) {
            i11 = (i11 << 3) + ((i12 >> (i10 - 2)) << 1) + (i12 & 1);
        }
        int i13 = ((i11 & 1) << 11) + (i11 >> 1);
        for (int i14 = 0; i14 < 4; i14++) {
            if (Integer.bitCount(f90452g[i14] ^ i13) <= 2) {
                return i14;
            }
        }
        throw NotFoundException.a();
    }

    private boolean o(int i10, int i11) {
        return i10 >= 0 && i10 < this.f90453a.l() && i11 > 0 && i11 < this.f90453a.h();
    }

    private boolean p(p pVar) {
        return o(h7.a.c(pVar.c()), h7.a.c(pVar.d()));
    }

    private boolean q(C0979a c0979a, C0979a c0979a2, C0979a c0979a3, C0979a c0979a4) {
        C0979a c0979a5 = new C0979a(c0979a.a() - 3, c0979a.b() + 3);
        C0979a c0979a6 = new C0979a(c0979a2.a() - 3, c0979a2.b() - 3);
        C0979a c0979a7 = new C0979a(c0979a3.a() + 3, c0979a3.b() - 3);
        C0979a c0979a8 = new C0979a(c0979a4.a() + 3, c0979a4.b() + 3);
        int iH = h(c0979a8, c0979a5);
        return iH != 0 && h(c0979a5, c0979a6) == iH && h(c0979a6, c0979a7) == iH && h(c0979a7, c0979a8) == iH;
    }

    private b r(b bVar, p pVar, p pVar2, p pVar3, p pVar4) throws NotFoundException {
        i iVarB = i.b();
        int iJ = j();
        float f10 = iJ / 2.0f;
        float f11 = this.f90457e;
        float f12 = f10 - f11;
        float f13 = f10 + f11;
        return iVarB.c(bVar, iJ, iJ, f12, f12, f13, f12, f13, f13, f12, f13, pVar.c(), pVar.d(), pVar2.c(), pVar2.d(), pVar3.c(), pVar3.d(), pVar4.c(), pVar4.d());
    }

    private int s(p pVar, p pVar2, int i10) {
        float fC = c(pVar, pVar2);
        float f10 = fC / i10;
        float fC2 = pVar.c();
        float fD = pVar.d();
        float fC3 = ((pVar2.c() - pVar.c()) * f10) / fC;
        float fD2 = ((pVar2.d() - pVar.d()) * f10) / fC;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            float f11 = i12;
            if (this.f90453a.e(h7.a.c((f11 * fC3) + fC2), h7.a.c((f11 * fD2) + fD))) {
                i11 |= 1 << ((i10 - i12) - 1);
            }
        }
        return i11;
    }

    public g7.a a() throws NotFoundException {
        return b(false);
    }

    public g7.a b(boolean z10) throws NotFoundException {
        p[] pVarArrG = g(l());
        if (z10) {
            p pVar = pVarArrG[0];
            pVarArrG[0] = pVarArrG[2];
            pVarArrG[2] = pVar;
        }
        f(pVarArrG);
        b bVar = this.f90453a;
        int i10 = this.f90458f;
        return new g7.a(r(bVar, pVarArrG[i10 % 4], pVarArrG[(i10 + 1) % 4], pVarArrG[(i10 + 2) % 4], pVarArrG[(i10 + 3) % 4]), m(pVarArrG), this.f90454b, this.f90456d, this.f90455c);
    }
}