package m7;

import com.google.zxing.NotFoundException;
import com.google.zxing.c;
import com.google.zxing.d;
import com.google.zxing.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Detector.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f111279c = 0.42f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f111280d = 0.8f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f111283g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f111284h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f111285i = 25;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f111286j = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f111287k = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f111277a = {0, 4, 1, 5};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f111278b = {6, 2, 7, 3};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f111281e = {8, 1, 1, 1, 1, 1, 1, 3};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f111282f = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    private a() {
    }

    private static void a(p[] pVarArr, p[] pVarArr2, int[] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            pVarArr[iArr[i10]] = pVarArr2[i10];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r4 == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        r3 = r0.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if (r4 >= r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        r7 = r0.get(r4);
        r4 = r4 + 1;
        r7 = (com.google.zxing.p[]) r7;
        r8 = r7[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if (r8 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        r2 = (int) java.lang.Math.max(r2, r8.d());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        r7 = r7[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        if (r7 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        r2 = java.lang.Math.max(r2, (int) r7.d());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<p[]> b(boolean z10, com.google.zxing.common.b bVar) {
        int iC;
        float fD;
        ArrayList arrayList = new ArrayList();
        int iMax = 0;
        int i10 = 0;
        loop0: while (true) {
            int i11 = i10;
            while (true) {
                if (iMax >= bVar.h()) {
                    break loop0;
                }
                p[] pVarArrF = f(bVar, iMax, i10);
                if (pVarArrF[0] != null || pVarArrF[3] != null) {
                    arrayList.add(pVarArrF);
                    if (!z10) {
                        break loop0;
                    }
                    p pVar = pVarArrF[2];
                    if (pVar != null) {
                        iC = (int) pVar.c();
                        fD = pVarArrF[2].d();
                    } else {
                        iC = (int) pVarArrF[4].c();
                        fD = pVarArrF[4].d();
                    }
                    iMax = (int) fD;
                    i10 = iC;
                    i11 = 1;
                } else {
                    break;
                }
            }
            iMax += 5;
            i10 = 0;
        }
        return arrayList;
    }

    public static b c(c cVar, Map<d, ?> map, boolean z10) throws NotFoundException {
        com.google.zxing.common.b bVarB = cVar.b();
        List<p[]> listB = b(z10, bVarB);
        if (((ArrayList) listB).isEmpty()) {
            bVarB = bVarB.clone();
            bVarB.o();
            listB = b(z10, bVarB);
        }
        return new b(bVarB, listB);
    }

    private static int[] d(com.google.zxing.common.b bVar, int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i13 = 0;
        while (bVar.e(i10, i11) && i10 > 0) {
            int i14 = i13 + 1;
            if (i13 >= 3) {
                break;
            }
            i10--;
            i13 = i14;
        }
        int length = iArr.length;
        int i15 = i10;
        int i16 = 0;
        boolean z10 = false;
        while (i10 < i12) {
            if (bVar.e(i10, i11) != z10) {
                iArr2[i16] = iArr2[i16] + 1;
            } else {
                if (i16 != length - 1) {
                    i16++;
                } else {
                    if (g(iArr2, iArr) < 0.42f) {
                        return new int[]{i15, i10};
                    }
                    i15 += iArr2[0] + iArr2[1];
                    int i17 = i16 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i17);
                    iArr2[i17] = 0;
                    iArr2[i16] = 0;
                    i16--;
                }
                iArr2[i16] = 1;
                z10 = !z10;
            }
            i10++;
        }
        if (i16 != length - 1 || g(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i15, i10 - 1};
    }

    private static p[] e(com.google.zxing.common.b bVar, int i10, int i11, int i12, int i13, int[] iArr) {
        int i14;
        boolean z10;
        int[] iArrD;
        p[] pVarArr = new p[4];
        int[] iArr2 = iArr;
        int[] iArr3 = new int[iArr2.length];
        int i15 = i12;
        while (true) {
            if (i15 >= i10) {
                i14 = i15;
                z10 = false;
                break;
            }
            int[] iArrD2 = d(bVar, i13, i15, i11, iArr2, iArr3);
            if (iArrD2 != null) {
                int[] iArr4 = iArrD2;
                while (true) {
                    i14 = i15;
                    if (i14 <= 0 || (iArrD = d(bVar, i13, i14 - 1, i11, iArr, iArr3)) == null) {
                        break;
                    }
                    iArr4 = iArrD;
                }
                float f10 = i14;
                pVarArr[0] = new p(iArr4[0], f10);
                pVarArr[1] = new p(iArr4[1], f10);
                z10 = true;
            } else {
                i15 += 5;
                iArr2 = iArr;
            }
        }
        int i16 = i14 + 1;
        if (z10) {
            int[] iArr5 = {(int) pVarArr[0].c(), (int) pVarArr[1].c()};
            int i17 = i16;
            int i18 = 0;
            while (i17 < i10) {
                int[] iArrD3 = d(bVar, iArr5[0], i17, i11, iArr, iArr3);
                if (iArrD3 != null && Math.abs(iArr5[0] - iArrD3[0]) < 5 && Math.abs(iArr5[1] - iArrD3[1]) < 5) {
                    iArr5 = iArrD3;
                    i18 = 0;
                } else {
                    if (i18 > 25) {
                        break;
                    }
                    i18++;
                }
                i17++;
            }
            i16 = i17 - (i18 + 1);
            float f11 = i16;
            pVarArr[2] = new p(iArr5[0], f11);
            pVarArr[3] = new p(iArr5[1], f11);
        }
        if (i16 - i14 < 10) {
            Arrays.fill(pVarArr, (Object) null);
        }
        return pVarArr;
    }

    private static p[] f(com.google.zxing.common.b bVar, int i10, int i11) {
        int iH = bVar.h();
        int iL = bVar.l();
        p[] pVarArr = new p[8];
        int iD = i10;
        int i12 = i11;
        a(pVarArr, e(bVar, iH, iL, iD, i12, f111281e), f111277a);
        p pVar = pVarArr[4];
        if (pVar != null) {
            int iC = (int) pVar.c();
            iD = (int) pVarArr[4].d();
            i12 = iC;
        }
        a(pVarArr, e(bVar, iH, iL, iD, i12, f111282f), f111278b);
        return pVarArr;
    }

    private static float g(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f10 = i10;
        float f11 = f10 / i11;
        float f12 = 0.8f * f11;
        float f13 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            float f14 = iArr2[i13] * f11;
            float f15 = iArr[i13];
            float f16 = f15 > f14 ? f15 - f14 : f14 - f15;
            if (f16 > f12) {
                return Float.POSITIVE_INFINITY;
            }
            f13 += f16;
        }
        return f13 / f10;
    }
}