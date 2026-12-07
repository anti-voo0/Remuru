package com.google.android.material.color.utilities;

import androidx.annotation.c1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: QuantizerWu.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class c6 implements x5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f78806g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f78807h = 33;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f78808i = 35937;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int[] f78809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f78810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[] f78811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f78812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double[] f78813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    b[] f78814f;

    /* JADX INFO: compiled from: QuantizerWu.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f78816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f78817c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f78818d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f78819e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f78820f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f78821g;

        private b() {
            this.f78815a = 0;
            this.f78816b = 0;
            this.f78817c = 0;
            this.f78818d = 0;
            this.f78819e = 0;
            this.f78820f = 0;
            this.f78821g = 0;
        }
    }

    /* JADX INFO: compiled from: QuantizerWu.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78822a;

        c(int i10, int i11) {
            this.f78822a = i11;
        }
    }

    /* JADX INFO: compiled from: QuantizerWu.java */
    private enum d {
        RED,
        GREEN,
        BLUE
    }

    /* JADX INFO: compiled from: QuantizerWu.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f78824b;

        e(int i10, double d10) {
            this.f78823a = i10;
            this.f78824b = d10;
        }
    }

    static int b(b bVar, d dVar, int[] iArr) {
        int i10;
        int i11;
        int iOrdinal = dVar.ordinal();
        if (iOrdinal == 0) {
            i10 = (-iArr[h(bVar.f78815a, bVar.f78818d, bVar.f78820f)]) + iArr[h(bVar.f78815a, bVar.f78818d, bVar.f78819e)] + iArr[h(bVar.f78815a, bVar.f78817c, bVar.f78820f)];
            i11 = iArr[h(bVar.f78815a, bVar.f78817c, bVar.f78819e)];
        } else if (iOrdinal == 1) {
            i10 = (-iArr[h(bVar.f78816b, bVar.f78817c, bVar.f78820f)]) + iArr[h(bVar.f78816b, bVar.f78817c, bVar.f78819e)] + iArr[h(bVar.f78815a, bVar.f78817c, bVar.f78820f)];
            i11 = iArr[h(bVar.f78815a, bVar.f78817c, bVar.f78819e)];
        } else {
            if (iOrdinal != 2) {
                throw new IllegalArgumentException("unexpected direction " + dVar);
            }
            i10 = (-iArr[h(bVar.f78816b, bVar.f78818d, bVar.f78819e)]) + iArr[h(bVar.f78816b, bVar.f78817c, bVar.f78819e)] + iArr[h(bVar.f78815a, bVar.f78818d, bVar.f78819e)];
            i11 = iArr[h(bVar.f78815a, bVar.f78817c, bVar.f78819e)];
        }
        return i10 - i11;
    }

    static int h(int i10, int i11, int i12) {
        return (i10 << 10) + (i10 << 6) + i10 + (i11 << 5) + i11 + i12;
    }

    static int j(b bVar, d dVar, int i10, int[] iArr) {
        int i11;
        int i12;
        int iOrdinal = dVar.ordinal();
        if (iOrdinal == 0) {
            i11 = (iArr[h(i10, bVar.f78818d, bVar.f78820f)] - iArr[h(i10, bVar.f78818d, bVar.f78819e)]) - iArr[h(i10, bVar.f78817c, bVar.f78820f)];
            i12 = iArr[h(i10, bVar.f78817c, bVar.f78819e)];
        } else if (iOrdinal == 1) {
            i11 = (iArr[h(bVar.f78816b, i10, bVar.f78820f)] - iArr[h(bVar.f78816b, i10, bVar.f78819e)]) - iArr[h(bVar.f78815a, i10, bVar.f78820f)];
            i12 = iArr[h(bVar.f78815a, i10, bVar.f78819e)];
        } else {
            if (iOrdinal != 2) {
                throw new IllegalArgumentException("unexpected direction " + dVar);
            }
            i11 = (iArr[h(bVar.f78816b, bVar.f78818d, i10)] - iArr[h(bVar.f78816b, bVar.f78817c, i10)]) - iArr[h(bVar.f78815a, bVar.f78818d, i10)];
            i12 = iArr[h(bVar.f78815a, bVar.f78817c, i10)];
        }
        return i11 + i12;
    }

    static int l(b bVar, int[] iArr) {
        return ((((((iArr[h(bVar.f78816b, bVar.f78818d, bVar.f78820f)] - iArr[h(bVar.f78816b, bVar.f78818d, bVar.f78819e)]) - iArr[h(bVar.f78816b, bVar.f78817c, bVar.f78820f)]) + iArr[h(bVar.f78816b, bVar.f78817c, bVar.f78819e)]) - iArr[h(bVar.f78815a, bVar.f78818d, bVar.f78820f)]) + iArr[h(bVar.f78815a, bVar.f78818d, bVar.f78819e)]) + iArr[h(bVar.f78815a, bVar.f78817c, bVar.f78820f)]) - iArr[h(bVar.f78815a, bVar.f78817c, bVar.f78819e)];
    }

    @Override // com.google.android.material.color.utilities.x5
    public a6 a(int[] iArr, int i10) {
        c(new z5().a(iArr, i10).f78786a);
        e();
        List<Integer> listF = f(d(i10).f78822a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = (ArrayList) listF;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            Integer num = (Integer) obj;
            num.intValue();
            linkedHashMap.put(num, 0);
        }
        return new a6(linkedHashMap);
    }

    void c(Map<Integer, Integer> map) {
        this.f78809a = new int[f78808i];
        this.f78810b = new int[f78808i];
        this.f78811c = new int[f78808i];
        this.f78812d = new int[f78808i];
        this.f78813e = new double[f78808i];
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int iQ = com.google.android.material.color.utilities.c.q(iIntValue);
            int i10 = com.google.android.material.color.utilities.c.i(iIntValue);
            int i11 = iIntValue & 255;
            int iH = h((iQ >> 3) + 1, (i10 >> 3) + 1, (i11 >> 3) + 1);
            int[] iArr = this.f78809a;
            iArr[iH] = iArr[iH] + iIntValue2;
            int[] iArr2 = this.f78810b;
            iArr2[iH] = (iQ * iIntValue2) + iArr2[iH];
            int[] iArr3 = this.f78811c;
            iArr3[iH] = (i10 * iIntValue2) + iArr3[iH];
            int[] iArr4 = this.f78812d;
            iArr4[iH] = (i11 * iIntValue2) + iArr4[iH];
            double[] dArr = this.f78813e;
            int i12 = i11 * i11;
            dArr[iH] = dArr[iH] + ((double) ((i12 + (i10 * i10) + (iQ * iQ)) * iIntValue2));
        }
    }

    c d(int i10) {
        int i11;
        this.f78814f = new b[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            this.f78814f[i12] = new b();
        }
        double[] dArr = new double[i10];
        b bVar = this.f78814f[0];
        bVar.f78816b = 32;
        bVar.f78818d = 32;
        bVar.f78820f = 32;
        int i13 = 0;
        int i14 = 1;
        while (true) {
            if (i14 >= i10) {
                i11 = i10;
                break;
            }
            b[] bVarArr = this.f78814f;
            if (g(bVarArr[i13], bVarArr[i14]).booleanValue()) {
                b bVar2 = this.f78814f[i13];
                dArr[i13] = bVar2.f78821g > 1 ? k(bVar2) : 0.0d;
                b bVar3 = this.f78814f[i14];
                dArr[i14] = bVar3.f78821g > 1 ? k(bVar3) : 0.0d;
            } else {
                dArr[i13] = 0.0d;
                i14--;
            }
            double d10 = dArr[0];
            int i15 = 0;
            for (int i16 = 1; i16 <= i14; i16++) {
                double d11 = dArr[i16];
                if (d11 > d10) {
                    i15 = i16;
                    d10 = d11;
                }
            }
            if (d10 <= 0.0d) {
                i11 = i14 + 1;
                break;
            }
            i14++;
            i13 = i15;
        }
        return new c(i10, i11);
    }

    void e() {
        int i10 = 1;
        while (true) {
            int i11 = 33;
            if (i10 >= 33) {
                return;
            }
            int[] iArr = new int[33];
            int[] iArr2 = new int[33];
            int[] iArr3 = new int[33];
            int[] iArr4 = new int[33];
            double[] dArr = new double[33];
            int i12 = 1;
            while (i12 < i11) {
                int i13 = 0;
                int i14 = 0;
                double d10 = 0.0d;
                int i15 = 1;
                int i16 = 0;
                int i17 = 0;
                while (i15 < i11) {
                    int iH = h(i10, i12, i15);
                    i13 += this.f78809a[iH];
                    i16 += this.f78810b[iH];
                    i17 += this.f78811c[iH];
                    i14 += this.f78812d[iH];
                    d10 += this.f78813e[iH];
                    iArr[i15] = iArr[i15] + i13;
                    iArr2[i15] = iArr2[i15] + i16;
                    iArr3[i15] = iArr3[i15] + i17;
                    iArr4[i15] = iArr4[i15] + i14;
                    dArr[i15] = dArr[i15] + d10;
                    int iH2 = h(i10 - 1, i12, i15);
                    int i18 = i15;
                    int[] iArr5 = this.f78809a;
                    iArr5[iH] = iArr5[iH2] + iArr[i18];
                    int[] iArr6 = this.f78810b;
                    iArr6[iH] = iArr6[iH2] + iArr2[i18];
                    int[] iArr7 = this.f78811c;
                    iArr7[iH] = iArr7[iH2] + iArr3[i18];
                    int[] iArr8 = this.f78812d;
                    iArr8[iH] = iArr8[iH2] + iArr4[i18];
                    double[] dArr2 = this.f78813e;
                    dArr2[iH] = dArr2[iH2] + dArr[i18];
                    i15 = i18 + 1;
                    i11 = 33;
                }
                i12++;
                i11 = 33;
            }
            i10++;
        }
    }

    List<Integer> f(int i10) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            b bVar = this.f78814f[i11];
            int iL = l(bVar, this.f78809a);
            if (iL > 0) {
                int iL2 = l(bVar, this.f78810b) / iL;
                int iL3 = l(bVar, this.f78811c) / iL;
                arrayList.add(Integer.valueOf(((l(bVar, this.f78812d) / iL) & 255) | ((iL2 & 255) << 16) | (-16777216) | ((iL3 & 255) << 8)));
            }
        }
        return arrayList;
    }

    Boolean g(b bVar, b bVar2) {
        int iL = l(bVar, this.f78810b);
        int iL2 = l(bVar, this.f78811c);
        int iL3 = l(bVar, this.f78812d);
        int iL4 = l(bVar, this.f78809a);
        d dVar = d.RED;
        e eVarI = i(bVar, dVar, bVar.f78815a + 1, bVar.f78816b, iL, iL2, iL3, iL4);
        d dVar2 = d.GREEN;
        e eVarI2 = i(bVar, dVar2, bVar.f78817c + 1, bVar.f78818d, iL, iL2, iL3, iL4);
        d dVar3 = d.BLUE;
        e eVarI3 = i(bVar, dVar3, bVar.f78819e + 1, bVar.f78820f, iL, iL2, iL3, iL4);
        double d10 = eVarI.f78824b;
        double d11 = eVarI2.f78824b;
        double d12 = eVarI3.f78824b;
        if (d10 < d11 || d10 < d12) {
            if (d11 >= d10 && d11 >= d12) {
                dVar3 = dVar2;
            }
        } else {
            if (eVarI.f78823a < 0) {
                return Boolean.FALSE;
            }
            dVar3 = dVar;
        }
        bVar2.f78816b = bVar.f78816b;
        bVar2.f78818d = bVar.f78818d;
        bVar2.f78820f = bVar.f78820f;
        int iOrdinal = dVar3.ordinal();
        if (iOrdinal == 0) {
            int i10 = eVarI.f78823a;
            bVar.f78816b = i10;
            bVar2.f78815a = i10;
            bVar2.f78817c = bVar.f78817c;
            bVar2.f78819e = bVar.f78819e;
        } else if (iOrdinal == 1) {
            int i11 = eVarI2.f78823a;
            bVar.f78818d = i11;
            bVar2.f78815a = bVar.f78815a;
            bVar2.f78817c = i11;
            bVar2.f78819e = bVar.f78819e;
        } else if (iOrdinal == 2) {
            int i12 = eVarI3.f78823a;
            bVar.f78820f = i12;
            bVar2.f78815a = bVar.f78815a;
            bVar2.f78817c = bVar.f78817c;
            bVar2.f78819e = i12;
        }
        bVar.f78821g = (bVar.f78820f - bVar.f78819e) * (bVar.f78818d - bVar.f78817c) * (bVar.f78816b - bVar.f78815a);
        bVar2.f78821g = (bVar2.f78820f - bVar2.f78819e) * (bVar2.f78818d - bVar2.f78817c) * (bVar2.f78816b - bVar2.f78815a);
        return Boolean.TRUE;
    }

    e i(b bVar, d dVar, int i10, int i11, int i12, int i13, int i14, int i15) {
        c6 c6Var = this;
        b bVar2 = bVar;
        int iB = b(bVar2, dVar, c6Var.f78810b);
        int iB2 = b(bVar2, dVar, c6Var.f78811c);
        int iB3 = b(bVar2, dVar, c6Var.f78812d);
        int iB4 = b(bVar2, dVar, c6Var.f78809a);
        int i16 = -1;
        double d10 = 0.0d;
        int i17 = i10;
        while (i17 < i11) {
            int iJ = j(bVar2, dVar, i17, c6Var.f78810b) + iB;
            int iJ2 = j(bVar2, dVar, i17, c6Var.f78811c) + iB2;
            int iJ3 = j(bVar2, dVar, i17, c6Var.f78812d) + iB3;
            int iJ4 = j(bVar2, dVar, i17, c6Var.f78809a) + iB4;
            if (iJ4 != 0) {
                double d11 = ((double) ((iJ3 * iJ3) + ((iJ2 * iJ2) + (iJ * iJ)))) / ((double) iJ4);
                int i18 = i12 - iJ;
                int i19 = i13 - iJ2;
                int i20 = i14 - iJ3;
                int i21 = i15 - iJ4;
                if (i21 != 0) {
                    double d12 = (((double) ((i20 * i20) + ((i19 * i19) + (i18 * i18)))) / ((double) i21)) + d11;
                    if (d12 > d10) {
                        i16 = i17;
                        d10 = d12;
                    }
                }
            }
            i17++;
            c6Var = this;
            bVar2 = bVar;
        }
        return new e(i16, d10);
    }

    double k(b bVar) {
        int iL = l(bVar, this.f78810b);
        int iL2 = l(bVar, this.f78811c);
        int iL3 = l(bVar, this.f78812d);
        int i10 = iL3 * iL3;
        return (((((((this.f78813e[h(bVar.f78816b, bVar.f78818d, bVar.f78820f)] - this.f78813e[h(bVar.f78816b, bVar.f78818d, bVar.f78819e)]) - this.f78813e[h(bVar.f78816b, bVar.f78817c, bVar.f78820f)]) + this.f78813e[h(bVar.f78816b, bVar.f78817c, bVar.f78819e)]) - this.f78813e[h(bVar.f78815a, bVar.f78818d, bVar.f78820f)]) + this.f78813e[h(bVar.f78815a, bVar.f78818d, bVar.f78819e)]) + this.f78813e[h(bVar.f78815a, bVar.f78817c, bVar.f78820f)]) - this.f78813e[h(bVar.f78815a, bVar.f78817c, bVar.f78819e)]) - (((double) (i10 + ((iL2 * iL2) + (iL * iL)))) / ((double) l(bVar, this.f78809a)));
    }
}