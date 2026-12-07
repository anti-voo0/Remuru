package h7;

import com.google.zxing.NotFoundException;
import com.google.zxing.p;

/* JADX INFO: compiled from: WhiteRectangleDetector.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f98350h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f98351i = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.zxing.common.b f98352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f98353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f98354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f98355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f98356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f98357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f98358g;

    public c(com.google.zxing.common.b bVar) throws NotFoundException {
        this(bVar, 10, bVar.l() / 2, bVar.h() / 2);
    }

    private p[] a(p pVar, p pVar2, p pVar3, p pVar4) {
        float fC = pVar.c();
        float fD = pVar.d();
        float fC2 = pVar2.c();
        float fD2 = pVar2.d();
        float fC3 = pVar3.c();
        float fD3 = pVar3.d();
        float fC4 = pVar4.c();
        float fD4 = pVar4.d();
        return fC < ((float) this.f98354c) / 2.0f ? new p[]{new p(fC4 - 1.0f, fD4 + 1.0f), new p(fC2 + 1.0f, fD2 + 1.0f), new p(fC3 - 1.0f, fD3 - 1.0f), new p(fC + 1.0f, fD - 1.0f)} : new p[]{new p(fC4 + 1.0f, fD4 + 1.0f), new p(fC2 + 1.0f, fD2 - 1.0f), new p(fC3 - 1.0f, fD3 + 1.0f), new p(fC - 1.0f, fD - 1.0f)};
    }

    private boolean b(int i10, int i11, int i12, boolean z10) {
        if (z10) {
            while (i10 <= i11) {
                if (this.f98352a.e(i10, i12)) {
                    return true;
                }
                i10++;
            }
            return false;
        }
        while (i10 <= i11) {
            if (this.f98352a.e(i12, i10)) {
                return true;
            }
            i10++;
        }
        return false;
    }

    private p d(float f10, float f11, float f12, float f13) {
        int iC = a.c(a.a(f10, f11, f12, f13));
        float f14 = iC;
        float f15 = (f12 - f10) / f14;
        float f16 = (f13 - f11) / f14;
        for (int i10 = 0; i10 < iC; i10++) {
            float f17 = i10;
            int iC2 = a.c((f17 * f15) + f10);
            int iC3 = a.c((f17 * f16) + f11);
            if (this.f98352a.e(iC2, iC3)) {
                return new p(iC2, iC3);
            }
        }
        return null;
    }

    public p[] c() throws NotFoundException {
        int i10 = this.f98355d;
        int i11 = this.f98356e;
        int i12 = this.f98358g;
        int i13 = this.f98357f;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = true;
        while (z15) {
            boolean z16 = false;
            boolean zB = true;
            while (true) {
                if ((!zB && z11) || i11 >= this.f98354c) {
                    break;
                }
                zB = b(i12, i13, i11, false);
                if (zB) {
                    i11++;
                    z11 = true;
                    z16 = true;
                } else if (!z11) {
                    i11++;
                }
            }
            if (i11 < this.f98354c) {
                boolean zB2 = true;
                while (true) {
                    if ((!zB2 && z12) || i13 >= this.f98353b) {
                        break;
                    }
                    zB2 = b(i10, i11, i13, true);
                    if (zB2) {
                        i13++;
                        z12 = true;
                        z16 = true;
                    } else if (!z12) {
                        i13++;
                    }
                }
                if (i13 < this.f98353b) {
                    boolean zB3 = true;
                    while (true) {
                        if ((!zB3 && z13) || i10 < 0) {
                            break;
                        }
                        zB3 = b(i12, i13, i10, false);
                        if (zB3) {
                            i10--;
                            z13 = true;
                            z16 = true;
                        } else if (!z13) {
                            i10--;
                        }
                    }
                    if (i10 >= 0) {
                        z15 = z16;
                        boolean zB4 = true;
                        while (true) {
                            if ((!zB4 && z14) || i12 < 0) {
                                break;
                            }
                            zB4 = b(i10, i11, i12, true);
                            if (zB4) {
                                i12--;
                                z15 = true;
                                z14 = true;
                            } else if (!z14) {
                                i12--;
                            }
                        }
                        if (i12 < 0) {
                        }
                    }
                }
            }
            z10 = true;
            break;
        }
        if (z10) {
            throw NotFoundException.a();
        }
        int i14 = i11 - i10;
        p pVarD = null;
        p pVarD2 = null;
        for (int i15 = 1; pVarD2 == null && i15 < i14; i15++) {
            pVarD2 = d(i10, i13 - i15, i10 + i15, i13);
        }
        if (pVarD2 == null) {
            throw NotFoundException.a();
        }
        p pVarD3 = null;
        for (int i16 = 1; pVarD3 == null && i16 < i14; i16++) {
            pVarD3 = d(i10, i12 + i16, i10 + i16, i12);
        }
        if (pVarD3 == null) {
            throw NotFoundException.a();
        }
        p pVarD4 = null;
        for (int i17 = 1; pVarD4 == null && i17 < i14; i17++) {
            pVarD4 = d(i11, i12 + i17, i11 - i17, i12);
        }
        if (pVarD4 == null) {
            throw NotFoundException.a();
        }
        for (int i18 = 1; pVarD == null && i18 < i14; i18++) {
            pVarD = d(i11, i13 - i18, i11 - i18, i13);
        }
        if (pVarD != null) {
            return a(pVarD, pVarD2, pVarD4, pVarD3);
        }
        throw NotFoundException.a();
    }

    public c(com.google.zxing.common.b bVar, int i10, int i11, int i12) throws NotFoundException {
        this.f98352a = bVar;
        int iH = bVar.h();
        this.f98353b = iH;
        int iL = bVar.l();
        this.f98354c = iL;
        int i13 = i10 / 2;
        int i14 = i11 - i13;
        this.f98355d = i14;
        int i15 = i11 + i13;
        this.f98356e = i15;
        int i16 = i12 - i13;
        this.f98358g = i16;
        int i17 = i12 + i13;
        this.f98357f = i17;
        if (i16 < 0 || i14 < 0 || i17 >= iH || i15 >= iL) {
            throw NotFoundException.a();
        }
    }
}