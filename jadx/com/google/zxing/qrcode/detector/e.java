package com.google.zxing.qrcode.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.p;
import com.google.zxing.q;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FinderPatternFinder.java */
/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f91173f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f91174g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final int f91175h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final int f91176i = 97;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.zxing.common.b f91177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f91178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f91179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f91180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f91181e;

    /* JADX INFO: compiled from: FinderPatternFinder.java */
    private static final class b implements Serializable, Comparator<d> {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return Float.compare(dVar.i(), dVar2.i());
        }

        b(a aVar) {
        }
    }

    public e(com.google.zxing.common.b bVar) {
        this(bVar, null);
    }

    private static float a(int[] iArr, int i10) {
        return ((i10 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    private boolean c(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int[] iArrL = l();
        int i15 = 0;
        while (i10 >= i15 && i11 >= i15 && this.f91177a.e(i11 - i15, i10 - i15)) {
            iArrL[2] = iArrL[2] + 1;
            i15++;
        }
        if (iArrL[2] == 0) {
            return false;
        }
        while (i10 >= i15 && i11 >= i15 && !this.f91177a.e(i11 - i15, i10 - i15)) {
            iArrL[1] = iArrL[1] + 1;
            i15++;
        }
        if (iArrL[1] == 0) {
            return false;
        }
        while (i10 >= i15 && i11 >= i15 && this.f91177a.e(i11 - i15, i10 - i15)) {
            iArrL[0] = iArrL[0] + 1;
            i15++;
        }
        if (iArrL[0] == 0) {
            return false;
        }
        int iH = this.f91177a.h();
        int iL = this.f91177a.l();
        int i16 = 1;
        while (true) {
            int i17 = i10 + i16;
            if (i17 >= iH || (i14 = i11 + i16) >= iL || !this.f91177a.e(i14, i17)) {
                break;
            }
            iArrL[2] = iArrL[2] + 1;
            i16++;
        }
        while (true) {
            int i18 = i10 + i16;
            if (i18 >= iH || (i13 = i11 + i16) >= iL || this.f91177a.e(i13, i18)) {
                break;
            }
            iArrL[3] = iArrL[3] + 1;
            i16++;
        }
        if (iArrL[3] == 0) {
            return false;
        }
        while (true) {
            int i19 = i10 + i16;
            if (i19 >= iH || (i12 = i11 + i16) >= iL || !this.f91177a.e(i12, i19)) {
                break;
            }
            iArrL[4] = iArrL[4] + 1;
            i16++;
        }
        if (iArrL[4] == 0) {
            return false;
        }
        return k(iArrL);
    }

    private float d(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        com.google.zxing.common.b bVar = this.f91177a;
        int iL = bVar.l();
        int[] iArrL = l();
        int i17 = i10;
        while (i17 >= 0 && bVar.e(i17, i11)) {
            iArrL[2] = iArrL[2] + 1;
            i17--;
        }
        if (i17 < 0) {
            return Float.NaN;
        }
        while (i17 >= 0 && !bVar.e(i17, i11)) {
            int i18 = iArrL[1];
            if (i18 > i12) {
                break;
            }
            iArrL[1] = i18 + 1;
            i17--;
        }
        if (i17 >= 0 && iArrL[1] <= i12) {
            while (i17 >= 0 && bVar.e(i17, i11) && (i16 = iArrL[0]) <= i12) {
                iArrL[0] = i16 + 1;
                i17--;
            }
            if (iArrL[0] > i12) {
                return Float.NaN;
            }
            int i19 = i10 + 1;
            while (i19 < iL && bVar.e(i19, i11)) {
                iArrL[2] = iArrL[2] + 1;
                i19++;
            }
            if (i19 == iL) {
                return Float.NaN;
            }
            while (i19 < iL && !bVar.e(i19, i11) && (i15 = iArrL[3]) < i12) {
                iArrL[3] = i15 + 1;
                i19++;
            }
            if (i19 != iL && iArrL[3] < i12) {
                while (i19 < iL && bVar.e(i19, i11) && (i14 = iArrL[4]) < i12) {
                    iArrL[4] = i14 + 1;
                    i19++;
                }
                int i20 = iArrL[4];
                if (i20 < i12 && Math.abs(((((iArrL[0] + iArrL[1]) + iArrL[2]) + iArrL[3]) + i20) - i13) * 5 < i13 && j(iArrL)) {
                    return a(iArrL, i19);
                }
            }
        }
        return Float.NaN;
    }

    private float e(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        com.google.zxing.common.b bVar = this.f91177a;
        int iH = bVar.h();
        int[] iArrL = l();
        int i17 = i10;
        while (i17 >= 0 && bVar.e(i11, i17)) {
            iArrL[2] = iArrL[2] + 1;
            i17--;
        }
        if (i17 < 0) {
            return Float.NaN;
        }
        while (i17 >= 0 && !bVar.e(i11, i17)) {
            int i18 = iArrL[1];
            if (i18 > i12) {
                break;
            }
            iArrL[1] = i18 + 1;
            i17--;
        }
        if (i17 >= 0 && iArrL[1] <= i12) {
            while (i17 >= 0 && bVar.e(i11, i17) && (i16 = iArrL[0]) <= i12) {
                iArrL[0] = i16 + 1;
                i17--;
            }
            if (iArrL[0] > i12) {
                return Float.NaN;
            }
            int i19 = i10 + 1;
            while (i19 < iH && bVar.e(i11, i19)) {
                iArrL[2] = iArrL[2] + 1;
                i19++;
            }
            if (i19 == iH) {
                return Float.NaN;
            }
            while (i19 < iH && !bVar.e(i11, i19) && (i15 = iArrL[3]) < i12) {
                iArrL[3] = i15 + 1;
                i19++;
            }
            if (i19 != iH && iArrL[3] < i12) {
                while (i19 < iH && bVar.e(i11, i19) && (i14 = iArrL[4]) < i12) {
                    iArrL[4] = i14 + 1;
                    i19++;
                }
                int i20 = iArrL[4];
                if (i20 < i12 && Math.abs(((((iArrL[0] + iArrL[1]) + iArrL[2]) + iArrL[3]) + i20) - i13) * 5 < i13 * 2 && j(iArrL)) {
                    return a(iArrL, i19);
                }
            }
        }
        return Float.NaN;
    }

    protected static void f(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    protected static void g(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }

    private int i() {
        if (this.f91178b.size() <= 1) {
            return 0;
        }
        d dVar = null;
        for (d dVar2 : this.f91178b) {
            if (dVar2.h() >= 2) {
                if (dVar != null) {
                    this.f91179c = true;
                    return ((int) (Math.abs(dVar.c() - dVar2.c()) - Math.abs(dVar.d() - dVar2.d()))) / 2;
                }
                dVar = dVar2;
            }
        }
        return 0;
    }

    protected static boolean j(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = iArr[i11];
            if (i12 == 0) {
                return false;
            }
            i10 += i12;
        }
        if (i10 < 7) {
            return false;
        }
        float f10 = i10 / 7.0f;
        float f11 = f10 / 2.0f;
        return Math.abs(f10 - ((float) iArr[0])) < f11 && Math.abs(f10 - ((float) iArr[1])) < f11 && Math.abs((f10 * 3.0f) - ((float) iArr[2])) < 3.0f * f11 && Math.abs(f10 - ((float) iArr[3])) < f11 && Math.abs(f10 - ((float) iArr[4])) < f11;
    }

    protected static boolean k(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = iArr[i11];
            if (i12 == 0) {
                return false;
            }
            i10 += i12;
        }
        if (i10 < 7) {
            return false;
        }
        float f10 = i10 / 7.0f;
        float f11 = f10 / 1.333f;
        return Math.abs(f10 - ((float) iArr[0])) < f11 && Math.abs(f10 - ((float) iArr[1])) < f11 && Math.abs((f10 * 3.0f) - ((float) iArr[2])) < 3.0f * f11 && Math.abs(f10 - ((float) iArr[3])) < f11 && Math.abs(f10 - ((float) iArr[4])) < f11;
    }

    private int[] l() {
        Arrays.fill(this.f91180d, 0);
        return this.f91180d;
    }

    private boolean q() {
        int size = this.f91178b.size();
        float fAbs = 0.0f;
        int i10 = 0;
        float fI = 0.0f;
        for (d dVar : this.f91178b) {
            if (dVar.h() >= 2) {
                i10++;
                fI += dVar.i();
            }
        }
        if (i10 < 3) {
            return false;
        }
        float f10 = fI / size;
        Iterator<d> it = this.f91178b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(it.next().i() - f10);
        }
        return fAbs <= fI * 0.05f;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private d[] r() throws NotFoundException {
        double d10;
        double dAbs;
        if (this.f91178b.size() < 3) {
            throw NotFoundException.a();
        }
        this.f91178b.sort(f91174g);
        d[] dVarArr = new d[3];
        int i10 = 0;
        double d11 = Double.MAX_VALUE;
        while (i10 < this.f91178b.size() - 2) {
            d dVar = this.f91178b.get(i10);
            float fI = dVar.i();
            i10++;
            int i11 = i10;
            while (i11 < this.f91178b.size() - 1) {
                d dVar2 = this.f91178b.get(i11);
                double dT = t(dVar, dVar2);
                i11++;
                for (int i12 = i11; i12 < this.f91178b.size(); i12++) {
                    d dVar3 = this.f91178b.get(i12);
                    if (dVar3.i() <= 1.4f * fI) {
                        double dT2 = t(dVar2, dVar3);
                        double dT3 = t(dVar, dVar3);
                        if (dT < dT2) {
                            if (dT2 <= dT3) {
                                dT3 = dT2;
                                dT2 = dT3;
                            } else if (dT >= dT3) {
                                d10 = dT3;
                                dT3 = dT;
                                dAbs = Math.abs(dT2 - (d10 * 2.0d)) + Math.abs(dT2 - (dT3 * 2.0d));
                                if (dAbs >= d11) {
                                    dVarArr[0] = dVar;
                                    dVarArr[1] = dVar2;
                                    dVarArr[2] = dVar3;
                                    d11 = dAbs;
                                }
                            }
                            d10 = dT;
                            dAbs = Math.abs(dT2 - (d10 * 2.0d)) + Math.abs(dT2 - (dT3 * 2.0d));
                            if (dAbs >= d11) {
                            }
                        } else {
                            if (dT2 >= dT3) {
                                d10 = dT3;
                                dT3 = dT2;
                            } else if (dT < dT3) {
                                d10 = dT2;
                                dT2 = dT3;
                                dT3 = dT;
                                dAbs = Math.abs(dT2 - (d10 * 2.0d)) + Math.abs(dT2 - (dT3 * 2.0d));
                                if (dAbs >= d11) {
                                }
                            } else {
                                d10 = dT2;
                            }
                            dT2 = dT;
                            dAbs = Math.abs(dT2 - (d10 * 2.0d)) + Math.abs(dT2 - (dT3 * 2.0d));
                            if (dAbs >= d11) {
                            }
                        }
                    }
                }
            }
        }
        if (d11 != Double.MAX_VALUE) {
            return dVarArr;
        }
        throw NotFoundException.a();
    }

    private static double t(d dVar, d dVar2) {
        double dC = dVar.c() - dVar2.c();
        double d10 = dVar.d() - dVar2.d();
        return (d10 * d10) + (dC * dC);
    }

    @Deprecated
    protected final void b(int[] iArr) {
        Arrays.fill(iArr, 0);
    }

    final f h(Map<com.google.zxing.d, ?> map) throws NotFoundException {
        boolean z10 = map != null && map.containsKey(com.google.zxing.d.TRY_HARDER);
        int iH = this.f91177a.h();
        int iL = this.f91177a.l();
        int i10 = (iH * 3) / 388;
        if (i10 < 3 || z10) {
            i10 = 3;
        }
        int[] iArr = new int[5];
        int i11 = i10 - 1;
        boolean zQ = false;
        while (i11 < iH && !zQ) {
            Arrays.fill(iArr, 0);
            int i12 = 0;
            int i13 = 0;
            while (i12 < iL) {
                if (this.f91177a.e(i12, i11)) {
                    if ((i13 & 1) == 1) {
                        i13++;
                    }
                    iArr[i13] = iArr[i13] + 1;
                } else if ((i13 & 1) != 0) {
                    iArr[i13] = iArr[i13] + 1;
                } else if (i13 != 4) {
                    i13++;
                    iArr[i13] = iArr[i13] + 1;
                } else if (j(iArr) && o(iArr, i11, i12)) {
                    if (this.f91179c) {
                        zQ = q();
                    } else {
                        int i14 = i();
                        int i15 = iArr[2];
                        if (i14 > i15) {
                            i11 += (i14 - i15) - 2;
                            i12 = iL - 1;
                        }
                    }
                    Arrays.fill(iArr, 0);
                    i10 = 2;
                    i13 = 0;
                } else {
                    g(iArr);
                    i13 = 3;
                }
                i12++;
            }
            if (j(iArr) && o(iArr, i11, iL)) {
                i10 = iArr[0];
                if (this.f91179c) {
                    zQ = q();
                }
            }
            i11 += i10;
        }
        d[] dVarArrR = r();
        p.e(dVarArrR);
        return new f(dVarArrR);
    }

    protected final com.google.zxing.common.b m() {
        return this.f91177a;
    }

    protected final List<d> n() {
        return this.f91178b;
    }

    protected final boolean o(int[] iArr, int i10, int i11) {
        int i12 = 0;
        int i13 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i11);
        float fE = e(i10, iA, iArr[2], i13);
        if (!Float.isNaN(fE)) {
            int i14 = (int) fE;
            float fD = d(iA, i14, iArr[2], i13);
            if (!Float.isNaN(fD) && c(i14, (int) fD)) {
                float f10 = i13 / 7.0f;
                while (true) {
                    if (i12 < this.f91178b.size()) {
                        d dVar = this.f91178b.get(i12);
                        if (dVar.f(f10, fE, fD)) {
                            this.f91178b.set(i12, dVar.g(fE, fD, f10));
                            break;
                        }
                        i12++;
                    } else {
                        d dVar2 = new d(fD, fE, f10);
                        this.f91178b.add(dVar2);
                        q qVar = this.f91181e;
                        if (qVar != null) {
                            qVar.a(dVar2);
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Deprecated
    protected final boolean p(int[] iArr, int i10, int i11, boolean z10) {
        return o(iArr, i10, i11);
    }

    @Deprecated
    protected final void s(int[] iArr) {
        g(iArr);
    }

    public e(com.google.zxing.common.b bVar, q qVar) {
        this.f91177a = bVar;
        this.f91178b = new ArrayList();
        this.f91180d = new int[5];
        this.f91181e = qVar;
    }
}