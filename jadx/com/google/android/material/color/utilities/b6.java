package com.google.android.material.color.utilities;

import androidx.annotation.c1;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: compiled from: QuantizerWsmeans.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f78799a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double f78800b = 3.0d;

    /* JADX INFO: compiled from: QuantizerWsmeans.java */
    private static final class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78801a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f78802b = -1.0d;

        a() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Double.valueOf(this.f78802b).compareTo(Double.valueOf(aVar.f78802b));
        }
    }

    private b6() {
    }

    public static Map<Integer, Integer> a(int[] iArr, int[] iArr2, int i10) {
        double[][] dArr;
        char c10 = 1;
        Random random = new Random(272008L);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        double[][] dArr2 = new double[iArr.length][];
        int[] iArr3 = new int[iArr.length];
        w5 w5Var = new w5();
        int i11 = 0;
        for (int i12 : iArr) {
            Integer num = (Integer) linkedHashMap.get(Integer.valueOf(i12));
            if (num == null) {
                dArr2[i11] = w5Var.c(i12);
                iArr3[i11] = i12;
                i11++;
                linkedHashMap.put(Integer.valueOf(i12), 1);
            } else {
                linkedHashMap.put(Integer.valueOf(i12), Integer.valueOf(num.intValue() + 1));
            }
        }
        int[] iArr4 = new int[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            iArr4[i13] = ((Integer) linkedHashMap.get(Integer.valueOf(iArr3[i13]))).intValue();
        }
        int iMin = Math.min(i10, i11);
        if (iArr2.length != 0) {
            iMin = Math.min(iMin, iArr2.length);
        }
        double[][] dArr3 = new double[iMin][];
        int i14 = 0;
        for (int i15 = 0; i15 < iArr2.length; i15++) {
            dArr3[i15] = w5Var.c(iArr2[i15]);
            i14++;
        }
        int i16 = iMin - i14;
        if (i16 > 0) {
            for (int i17 = 0; i17 < i16; i17++) {
            }
        }
        int[] iArr5 = new int[i11];
        for (int i18 = 0; i18 < i11; i18++) {
            iArr5[i18] = random.nextInt(iMin);
        }
        int[][] iArr6 = new int[iMin][];
        for (int i19 = 0; i19 < iMin; i19++) {
            iArr6[i19] = new int[iMin];
        }
        a[][] aVarArr = new a[iMin][];
        for (int i20 = 0; i20 < iMin; i20++) {
            aVarArr[i20] = new a[iMin];
            for (int i21 = 0; i21 < iMin; i21++) {
                aVarArr[i20][i21] = new a();
            }
        }
        int[] iArr7 = new int[iMin];
        int i22 = 0;
        while (true) {
            if (i22 >= 10) {
                dArr = dArr3;
                break;
            }
            int i23 = 0;
            while (i23 < iMin) {
                int i24 = i23 + 1;
                int i25 = i24;
                while (i25 < iMin) {
                    char c11 = c10;
                    int[] iArr8 = iArr4;
                    double dB = w5Var.b(dArr3[i23], dArr3[i25]);
                    a aVar = aVarArr[i25][i23];
                    aVar.f78802b = dB;
                    aVar.f78801a = i23;
                    a aVar2 = aVarArr[i23][i25];
                    aVar2.f78802b = dB;
                    aVar2.f78801a = i25;
                    i25++;
                    iArr4 = iArr8;
                    iArr5 = iArr5;
                    c10 = c11;
                }
                int[] iArr9 = iArr4;
                int[] iArr10 = iArr5;
                char c12 = c10;
                Arrays.sort(aVarArr[i23]);
                for (int i26 = 0; i26 < iMin; i26++) {
                    iArr6[i23][i26] = aVarArr[i23][i26].f78801a;
                }
                iArr4 = iArr9;
                iArr5 = iArr10;
                i23 = i24;
                c10 = c12;
            }
            int[] iArr11 = iArr4;
            int[] iArr12 = iArr5;
            char c13 = c10;
            int i27 = 0;
            int i28 = 0;
            while (i27 < i11) {
                double[] dArr4 = dArr2[i27];
                int i29 = iArr12[i27];
                double dB2 = w5Var.b(dArr4, dArr3[i29]);
                int i30 = i27;
                double d10 = dB2;
                int i31 = -1;
                int i32 = 0;
                while (i32 < iMin) {
                    int i33 = i28;
                    double[][] dArr5 = dArr2;
                    double[][] dArr6 = dArr3;
                    if (aVarArr[i29][i32].f78802b < 4.0d * dB2) {
                        double dB3 = w5Var.b(dArr4, dArr6[i32]);
                        if (dB3 < d10) {
                            d10 = dB3;
                            i31 = i32;
                        }
                    }
                    i32++;
                    dArr2 = dArr5;
                    i28 = i33;
                    dArr3 = dArr6;
                }
                int i34 = i28;
                double[][] dArr7 = dArr2;
                double[][] dArr8 = dArr3;
                if (i31 == -1 || Math.abs(Math.sqrt(d10) - Math.sqrt(dB2)) <= 3.0d) {
                    i28 = i34;
                } else {
                    i28 = i34 + 1;
                    iArr12[i30] = i31;
                }
                i27 = i30 + 1;
                dArr2 = dArr7;
                dArr3 = dArr8;
            }
            double[][] dArr9 = dArr2;
            dArr = dArr3;
            if (i28 == 0 && i22 != 0) {
                break;
            }
            double[] dArr10 = new double[iMin];
            double[] dArr11 = new double[iMin];
            double[] dArr12 = new double[iMin];
            char c14 = 0;
            Arrays.fill(iArr7, 0);
            int i35 = 0;
            while (i35 < i11) {
                int i36 = iArr12[i35];
                double[] dArr13 = dArr9[i35];
                int i37 = iArr11[i35];
                iArr7[i36] = iArr7[i36] + i37;
                double d11 = i37;
                dArr10[i36] = (dArr13[c14] * d11) + dArr10[i36];
                dArr11[i36] = (dArr13[c13] * d11) + dArr11[i36];
                dArr12[i36] = (dArr13[2] * d11) + dArr12[i36];
                i35++;
                aVarArr = aVarArr;
                c14 = 0;
            }
            a[][] aVarArr2 = aVarArr;
            for (int i38 = 0; i38 < iMin; i38++) {
                int i39 = iArr7[i38];
                if (i39 == 0) {
                    dArr[i38] = new double[]{0.0d, 0.0d, 0.0d};
                } else {
                    double d12 = i39;
                    double d13 = dArr10[i38] / d12;
                    double d14 = dArr11[i38] / d12;
                    double d15 = dArr12[i38] / d12;
                    double[] dArr14 = dArr[i38];
                    dArr14[0] = d13;
                    dArr14[c13] = d14;
                    dArr14[2] = d15;
                }
            }
            i22++;
            iArr4 = iArr11;
            iArr5 = iArr12;
            aVarArr = aVarArr2;
            c10 = c13;
            dArr2 = dArr9;
            dArr3 = dArr;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (int i40 = 0; i40 < iMin; i40++) {
            int i41 = iArr7[i40];
            if (i41 != 0) {
                int iA = w5Var.a(dArr[i40]);
                if (!linkedHashMap2.containsKey(Integer.valueOf(iA))) {
                    linkedHashMap2.put(Integer.valueOf(iA), Integer.valueOf(i41));
                }
            }
        }
        return linkedHashMap2;
    }
}