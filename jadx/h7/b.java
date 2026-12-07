package h7;

import com.google.zxing.NotFoundException;
import com.google.zxing.p;

/* JADX INFO: compiled from: MonochromeRectangleDetector.java */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f98348b = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.zxing.common.b f98349a;

    public b(com.google.zxing.common.b bVar) {
        this.f98349a = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0031 A[EDGE_INSN: B:70:0x0031->B:22:0x0031 BREAK  A[LOOP:1: B:13:0x001c->B:73:0x001c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0068 A[EDGE_INSN: B:86:0x0068->B:47:0x0068 BREAK  A[LOOP:3: B:38:0x0053->B:91:0x0053], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int[] a(int i10, int i11, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int i16 = (i12 + i13) / 2;
        int i17 = i16;
        while (i17 >= i12) {
            com.google.zxing.common.b bVar = this.f98349a;
            if (!z10) {
                if (!bVar.e(i10, i17)) {
                    i15 = i17;
                    while (true) {
                        i15--;
                        if (i15 >= i12) {
                        }
                    }
                    int i18 = i17 - i15;
                    if (i15 < i12) {
                        break;
                    }
                    break;
                    break;
                }
                i17--;
            } else if (bVar.e(i17, i10)) {
                i17--;
            } else {
                i15 = i17;
                while (true) {
                    i15--;
                    if (i15 >= i12) {
                        break;
                    }
                    com.google.zxing.common.b bVar2 = this.f98349a;
                    if (z10) {
                        if (bVar2.e(i15, i10)) {
                            break;
                        }
                    } else if (bVar2.e(i10, i15)) {
                        break;
                    }
                }
                int i182 = i17 - i15;
                if (i15 < i12 || i182 > i11) {
                    break;
                }
                i17 = i15;
            }
        }
        int i19 = i17 + 1;
        while (i16 < i13) {
            com.google.zxing.common.b bVar3 = this.f98349a;
            if (!z10) {
                if (!bVar3.e(i10, i16)) {
                    i14 = i16;
                    while (true) {
                        i14++;
                        if (i14 < i13) {
                        }
                    }
                    int i20 = i14 - i16;
                    if (i14 >= i13) {
                        break;
                    }
                    break;
                    break;
                }
                i16++;
            } else if (bVar3.e(i16, i10)) {
                i16++;
            } else {
                i14 = i16;
                while (true) {
                    i14++;
                    if (i14 < i13) {
                        break;
                    }
                    com.google.zxing.common.b bVar4 = this.f98349a;
                    if (z10) {
                        if (bVar4.e(i14, i10)) {
                            break;
                        }
                    } else if (bVar4.e(i10, i14)) {
                        break;
                    }
                }
                int i202 = i14 - i16;
                if (i14 >= i13 || i202 > i11) {
                    break;
                }
                i16 = i14;
            }
        }
        int i21 = i16 - 1;
        if (i21 > i19) {
            return new int[]{i19, i21};
        }
        return null;
    }

    private p c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) throws NotFoundException {
        int[] iArr = null;
        int i19 = i10;
        int i20 = i14;
        while (i20 < i17 && i20 >= i16 && i19 < i13 && i19 >= i12) {
            int[] iArrA = i11 == 0 ? a(i20, i18, i12, i13, true) : a(i19, i18, i16, i17, false);
            if (iArrA == null) {
                if (iArr == null) {
                    throw NotFoundException.a();
                }
                if (i11 == 0) {
                    int i21 = i20 - i15;
                    int i22 = iArr[0];
                    if (i22 >= i10) {
                        return new p(iArr[1], i21);
                    }
                    if (iArr[1] > i10) {
                        return new p(iArr[i15 <= 0 ? (char) 1 : (char) 0], i21);
                    }
                    return new p(i22, i21);
                }
                int i23 = i19 - i11;
                int i24 = iArr[0];
                if (i24 >= i14) {
                    return new p(i23, iArr[1]);
                }
                if (iArr[1] > i14) {
                    return new p(i23, iArr[i11 >= 0 ? (char) 1 : (char) 0]);
                }
                return new p(i23, i24);
            }
            i20 += i15;
            i19 += i11;
            iArr = iArrA;
        }
        throw NotFoundException.a();
    }

    public p[] b() throws NotFoundException {
        int iH = this.f98349a.h();
        int iL = this.f98349a.l();
        int i10 = iH / 2;
        int i11 = iL / 2;
        int iMax = Math.max(1, iH / 256);
        int iMax2 = Math.max(1, iL / 256);
        int i12 = -iMax;
        int i13 = i11 / 2;
        int iD = ((int) c(i11, 0, 0, iL, i10, i12, 0, iH, i13).d()) - 1;
        int i14 = i10 / 2;
        p pVarC = c(i11, -iMax2, 0, iL, i10, 0, iD, iH, i14);
        int iC = ((int) pVarC.c()) - 1;
        p pVarC2 = c(i11, iMax2, iC, iL, i10, 0, iD, iH, i14);
        int iC2 = ((int) pVarC2.c()) + 1;
        p pVarC3 = c(i11, 0, iC, iC2, i10, iMax, iD, iH, i13);
        return new p[]{c(i11, 0, iC, iC2, i10, i12, iD, ((int) pVarC3.d()) + 1, i11 / 4), pVarC, pVarC2, pVarC3};
    }
}