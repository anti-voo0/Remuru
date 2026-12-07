package com.google.zxing.datamatrix.encoder;

import androidx.media3.extractor.ts.c0;
import org.apache.http.HttpStatus;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: ErrorCorrection.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f90718c = 301;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f90716a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f90717b = {new int[]{228, 48, 15, w.X1, 62}, new int[]{23, 68, 144, 134, c0.A, 92, 254}, new int[]{28, 24, w.f117736t3, w.f117641a3, 223, 248, 116, 255, w.W1, 61}, new int[]{w.f117686j3, 138, HttpStatus.SC_RESET_CONTENT, 12, w.C3, 168, 39, 245, 60, 97, 120}, new int[]{41, 153, w.S2, 91, 61, 42, w.C2, 213, 97, w.f117701m3, 100, 242}, new int[]{w.Q2, 97, 192, 252, 95, 9, w.R2, w.f117665f2, 138, 45, 18, w.f117741u3, 83, w.f117736t3}, new int[]{83, w.D3, 100, 39, 188, 75, 66, 61, 241, 213, 109, 129, 94, 254, 225, 48, 90, 188}, new int[]{15, w.D3, 244, 9, 233, 71, 168, 2, 188, 160, 153, w.F2, 253, 79, 108, 82, 27, w.f117681i3, w.f117741u3, 172}, new int[]{52, w.f117761y3, 88, HttpStatus.SC_RESET_CONTENT, 109, 39, 176, 21, w.P2, w.E3, 251, 223, w.P2, 21, 5, 172, 254, w.f117690k2, 12, w.f117716p3, 184, 96, 50, w.B3}, new int[]{211, 231, 43, 97, 71, 96, w.P1, w.f117681i3, 37, w.L2, w.f117661e3, 53, 75, 34, 249, w.f117675h2, 17, 138, w.W1, 213, w.B2, 136, 120, w.L2, 233, 168, 93, 255}, new int[]{245, 127, 242, 218, 130, 250, w.W2, w.f117716p3, 102, 120, 84, w.f117706n3, 220, 251, 80, w.f117721q3, 229, 18, 2, 4, 68, 33, 101, w.f117755x2, 95, w.f117665f2, w.f117645b2, 44, w.f117686j3, 184, 59, 25, 225, 98, 81, w.Y1}, new int[]{77, w.B3, w.f117755x2, 31, 19, 38, 22, 153, 247, 105, 122, 2, 245, 133, 242, 8, w.f117686j3, 95, 100, 9, w.f117646b3, 105, 214, w.X1, 57, w.f117675h2, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, w.f117696l3, 226, 5, 9, 5}, new int[]{245, 132, 172, 223, 96, 32, w.f117655d2, 22, 238, 133, 238, 231, HttpStatus.SC_RESET_CONTENT, 188, 237, 87, w.f117766z3, w.S1, 16, w.H2, w.f117660e2, 23, 37, 90, w.f117661e3, HttpStatus.SC_RESET_CONTENT, 131, 88, 120, 100, 66, 138, w.f117741u3, c0.A, 82, 44, 176, 87, w.f117746v3, w.H2, 160, w.f117686j3, 69, 213, 92, 253, 225, 19}, new int[]{w.f117686j3, 9, 223, 238, 12, 17, 220, 208, 100, 29, w.f117686j3, w.f117661e3, 230, 192, 215, 235, 150, w.T2, 36, 223, 38, 200, 132, 54, 228, w.G2, 218, 234, w.f117655d2, 203, 29, 232, 144, 238, 22, 150, 201, w.f117655d2, 62, 207, w.Y2, 13, w.f117755x2, 245, 127, 67, 247, 28, w.P2, 43, 203, w.T1, 233, 53, w.D2, 46}, new int[]{242, 93, w.f117656d3, 50, 144, 210, 39, w.f117660e2, 202, 188, 201, 189, w.D2, 108, 196, 37, w.f117736t3, w.Y1, 134, 230, 245, 63, w.E3, w.f117761y3, 250, w.S1, w.f117736t3, 221, w.f117686j3, 64, w.f117640a2, 71, w.V2, 44, w.H2, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, w.X2, 31, 176, w.f117661e3, 4, w.T1, 232, 7, 94, w.f117641a3, 224, w.f117690k2, 86, 47, 11, 204}, new int[]{220, 228, w.f117676h3, 89, 251, w.J2, w.T2, 56, 89, 33, w.H2, 244, w.O2, 36, 73, 127, 213, 136, 248, w.f117711o3, 234, w.E3, w.S2, w.f117696l3, 68, 122, 93, 213, 15, 160, 227, 236, 66, 139, 153, w.f117736t3, 202, w.f117646b3, w.f117706n3, 25, 220, 232, 96, 210, 231, 136, 223, 239, w.f117716p3, 241, 59, 52, 172, 25, 49, 232, 211, 189, 64, 54, 108, 153, 132, 63, 96, w.P1, 82, w.f117741u3}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f90719d = new int[256];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f90720e = new int[255];

    static {
        int i10 = 1;
        for (int i11 = 0; i11 < 255; i11++) {
            f90720e[i11] = i10;
            f90719d[i10] = i11;
            i10 <<= 1;
            if (i10 >= 256) {
                i10 ^= 301;
            }
        }
    }

    private i() {
    }

    private static String a(CharSequence charSequence, int i10) {
        int i11;
        int i12;
        int i13 = 0;
        while (true) {
            int[] iArr = f90716a;
            if (i13 >= iArr.length) {
                i13 = -1;
                break;
            }
            if (iArr[i13] == i10) {
                break;
            }
            i13++;
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("Illegal number of error correction codewords specified: ".concat(String.valueOf(i10)));
        }
        int[] iArr2 = f90717b[i13];
        char[] cArr = new char[i10];
        for (int i14 = 0; i14 < i10; i14++) {
            cArr[i14] = 0;
        }
        for (int i15 = 0; i15 < charSequence.length(); i15++) {
            int i16 = i10 - 1;
            int iCharAt = cArr[i16] ^ charSequence.charAt(i15);
            while (i16 > 0) {
                if (iCharAt == 0 || (i12 = iArr2[i16]) == 0) {
                    cArr[i16] = cArr[i16 - 1];
                } else {
                    char c10 = cArr[i16 - 1];
                    int[] iArr3 = f90720e;
                    int[] iArr4 = f90719d;
                    cArr[i16] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i12]) % 255] ^ c10);
                }
                i16--;
            }
            if (iCharAt == 0 || (i11 = iArr2[0]) == 0) {
                cArr[0] = 0;
            } else {
                int[] iArr5 = f90720e;
                int[] iArr6 = f90719d;
                cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i11]) % 255];
            }
        }
        char[] cArr2 = new char[i10];
        for (int i17 = 0; i17 < i10; i17++) {
            cArr2[i17] = cArr[(i10 - i17) - 1];
        }
        return String.valueOf(cArr2);
    }

    public static String b(String str, k kVar) {
        if (str.length() != kVar.b()) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb2 = new StringBuilder(kVar.d() + kVar.b());
        sb2.append(str);
        int iG = kVar.g();
        if (iG == 1) {
            sb2.append(a(str, kVar.d()));
        } else {
            sb2.setLength(sb2.capacity());
            int[] iArr = new int[iG];
            int[] iArr2 = new int[iG];
            int i10 = 0;
            while (i10 < iG) {
                int i11 = i10 + 1;
                iArr[i10] = kVar.c(i11);
                iArr2[i10] = kVar.e(i11);
                i10 = i11;
            }
            for (int i12 = 0; i12 < iG; i12++) {
                StringBuilder sb3 = new StringBuilder(iArr[i12]);
                for (int i13 = i12; i13 < kVar.b(); i13 += iG) {
                    sb3.append(str.charAt(i13));
                }
                String strA = a(sb3.toString(), iArr2[i12]);
                int i14 = 0;
                int i15 = i12;
                while (i15 < iArr2[i12] * iG) {
                    sb2.setCharAt(kVar.b() + i15, strA.charAt(i14));
                    i15 += iG;
                    i14++;
                }
            }
        }
        return sb2.toString();
    }
}