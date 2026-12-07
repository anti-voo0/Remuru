package org.objectweb.asm;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okio.h1;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: ClassReader.java */
/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f117369i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f117370j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f117371k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f117372l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f117373m = 256;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f117374n = 1048576;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f117375o = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public final byte[] f117376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f117377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final byte[] f117378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f117379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f117380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h[] f117381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f117382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f117383h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(byte[] bArr) {
        this(bArr, 0, true);
        int length = bArr.length;
    }

    private int C(f fVar, j jVar, int i10) {
        int i11;
        char[] cArr;
        int i12;
        int i13;
        int i14;
        char[] cArr2;
        e eVar = this;
        char[] cArr3 = jVar.f117468c;
        jVar.f117469d = eVar.P(i10);
        jVar.f117470e = eVar.O(i10 + 2, cArr3);
        int i15 = i10 + 4;
        jVar.f117471f = eVar.O(i15, cArr3);
        int iP = eVar.P(i10 + 6);
        int i16 = i10 + 8;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        c cVar = null;
        int iP2 = 0;
        int i21 = 0;
        int i22 = 0;
        String[] strArr = null;
        boolean z10 = false;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        while (true) {
            int i27 = iP - 1;
            if (iP <= 0) {
                break;
            }
            int i28 = i17;
            String strO = eVar.O(i16, cArr3);
            int iZ = eVar.z(i16 + 2);
            int i29 = i18;
            int i30 = i16 + 6;
            int i31 = i28;
            if ("Code".equals(strO)) {
                if ((jVar.f117467b & 1) == 0) {
                    i26 = i30;
                }
            } else if ("Exceptions".equals(strO)) {
                int iP3 = eVar.P(i30);
                int i32 = i16 + 8;
                strArr = new String[iP3];
                for (int i33 = 0; i33 < iP3; i33++) {
                    strArr[i33] = eVar.s(i32, cArr3);
                    i32 += 2;
                }
                i23 = i30;
            } else if ("Signature".equals(strO)) {
                iP2 = eVar.P(i30);
            } else if ("Deprecated".equals(strO)) {
                jVar.f117469d |= 131072;
            } else if ("RuntimeVisibleAnnotations".equals(strO)) {
                i31 = i30;
            } else if ("RuntimeVisibleTypeAnnotations".equals(strO)) {
                i13 = i30;
                cArr2 = cArr3;
                i14 = iZ;
                i16 = i30 + i14;
                cArr3 = cArr2;
                iP = i27;
                i18 = i29;
                i17 = i31;
                i19 = i13;
            } else if ("AnnotationDefault".equals(strO)) {
                i22 = i30;
            } else {
                if ("Synthetic".equals(strO)) {
                    jVar.f117469d |= 4096;
                    i13 = i19;
                    cArr2 = cArr3;
                    i14 = iZ;
                    z10 = true;
                } else if ("RuntimeInvisibleAnnotations".equals(strO)) {
                    i29 = i30;
                } else if ("RuntimeInvisibleTypeAnnotations".equals(strO)) {
                    i20 = i30;
                } else if ("RuntimeVisibleParameterAnnotations".equals(strO)) {
                    i24 = i30;
                } else if ("RuntimeInvisibleParameterAnnotations".equals(strO)) {
                    i25 = i30;
                } else if ("MethodParameters".equals(strO)) {
                    i21 = i30;
                } else {
                    i13 = i19;
                    i14 = iZ;
                    c cVarP = eVar.p(jVar.f117466a, strO, i30, i14, cArr3, -1, null);
                    cArr2 = cArr3;
                    cVarP.f117334c = cVar;
                    cVar = cVarP;
                    i20 = i20;
                }
                i16 = i30 + i14;
                cArr3 = cArr2;
                iP = i27;
                i18 = i29;
                i17 = i31;
                i19 = i13;
            }
            i13 = i19;
            cArr2 = cArr3;
            i14 = iZ;
            i16 = i30 + i14;
            cArr3 = cArr2;
            iP = i27;
            i18 = i29;
            i17 = i31;
            i19 = i13;
        }
        int i34 = i17;
        int i35 = i18;
        int i36 = i19;
        char[] cArr4 = cArr3;
        int i37 = i20;
        int i38 = i22;
        int i39 = i21;
        s sVarG = fVar.g(jVar.f117469d, jVar.f117470e, jVar.f117471f, iP2 == 0 ? null : eVar.R(iP2, cArr4), strArr);
        if (sVarG == null) {
            return i16;
        }
        if (sVarG instanceof t) {
            t tVar = (t) sVarG;
            i12 = i38;
            boolean z11 = (jVar.f117469d & 131072) != 0;
            int iP4 = eVar.P(i15);
            int i40 = iP2;
            i11 = i39;
            cArr = cArr4;
            boolean zH = tVar.H(eVar, z10, z11, iP4, i40, i23);
            eVar = eVar;
            if (zH) {
                tVar.T(i10, i16 - i10);
                return i16;
            }
        } else {
            i11 = i39;
            cArr = cArr4;
            i12 = i38;
        }
        if (i11 != 0 && (jVar.f117467b & 2) == 0) {
            int iR = eVar.r(i11);
            int i41 = i11 + 1;
            while (true) {
                int i42 = iR - 1;
                if (iR <= 0) {
                    break;
                }
                sVarG.y(eVar.O(i41, cArr), eVar.P(i41 + 2));
                i41 += 4;
                iR = i42;
            }
        }
        if (i12 != 0) {
            a aVarC = sVarG.c();
            eVar.w(aVarC, i12, null, cArr);
            if (aVarC != null) {
                aVarC.d();
            }
        }
        if (i34 != 0) {
            int iP5 = eVar.P(i34);
            int iX = i34 + 2;
            while (true) {
                int i43 = iP5 - 1;
                if (iP5 <= 0) {
                    break;
                }
                iX = eVar.x(sVarG.b(eVar.O(iX, cArr), true), iX + 2, true, cArr);
                iP5 = i43;
            }
        }
        if (i35 != 0) {
            int iP6 = eVar.P(i35);
            int iX2 = i35 + 2;
            while (true) {
                int i44 = iP6 - 1;
                if (iP6 <= 0) {
                    break;
                }
                iX2 = eVar.x(sVarG.b(eVar.O(iX2, cArr), false), iX2 + 2, true, cArr);
                iP6 = i44;
            }
        }
        if (i36 != 0) {
            int iP7 = eVar.P(i36);
            int iX3 = i36 + 2;
            while (true) {
                int i45 = iP7 - 1;
                if (iP7 <= 0) {
                    break;
                }
                int iM = eVar.M(jVar, iX3);
                iX3 = eVar.x(sVarG.D(jVar.f117473h, jVar.f117474i, eVar.O(iM, cArr), true), iM + 2, true, cArr);
                iP7 = i45;
            }
        }
        if (i37 != 0) {
            int iP8 = eVar.P(i37);
            int iX4 = i37 + 2;
            while (true) {
                int i46 = iP8 - 1;
                if (iP8 <= 0) {
                    break;
                }
                int iM2 = eVar.M(jVar, iX4);
                iX4 = eVar.x(sVarG.D(jVar.f117473h, jVar.f117474i, eVar.O(iM2, cArr), false), iM2 + 2, true, cArr);
                iP8 = i46;
            }
        }
        int i47 = i24;
        if (i47 != 0) {
            eVar.G(sVarG, jVar, i47, true);
        }
        int i48 = i25;
        if (i48 != 0) {
            eVar.G(sVarG, jVar, i48, false);
        }
        while (cVar != null) {
            c cVar2 = cVar.f117334c;
            cVar.f117334c = null;
            sVarG.d(cVar);
            cVar = cVar2;
        }
        int i49 = i26;
        if (i49 != 0) {
            sVarG.e();
            eVar.t(sVarG, jVar, i49);
        }
        sVarG.f();
        return i16;
    }

    private void E(f fVar, j jVar, int i10, int i11, String str) {
        String[] strArr;
        char[] cArr = jVar.f117468c;
        int i12 = i10 + 6;
        u uVarH = fVar.h(D(i10, cArr), P(i10 + 2), O(i10 + 4, cArr));
        if (uVarH == null) {
            return;
        }
        if (str != null) {
            uVarH.c(str);
        }
        if (i11 != 0) {
            int iP = P(i11);
            int i13 = i11 + 2;
            while (true) {
                int i14 = iP - 1;
                if (iP <= 0) {
                    break;
                }
                uVarH.e(F(i13, cArr));
                i13 += 2;
                iP = i14;
            }
        }
        int iP2 = P(i12);
        int i15 = i10 + 8;
        while (true) {
            int i16 = iP2 - 1;
            if (iP2 <= 0) {
                break;
            }
            String strD = D(i15, cArr);
            int iP3 = P(i15 + 2);
            String strO = O(i15 + 4, cArr);
            i15 += 6;
            uVarH.g(strD, iP3, strO);
            iP2 = i16;
        }
        int iP4 = P(i15);
        int i17 = i15 + 2;
        while (true) {
            int i18 = iP4 - 1;
            String[] strArr2 = null;
            if (iP4 <= 0) {
                break;
            }
            String strF = F(i17, cArr);
            int iP5 = P(i17 + 2);
            int iP6 = P(i17 + 4);
            i17 += 6;
            if (iP6 != 0) {
                strArr2 = new String[iP6];
                for (int i19 = 0; i19 < iP6; i19++) {
                    strArr2[i19] = D(i17, cArr);
                    i17 += 2;
                }
            }
            uVarH.b(strF, iP5, strArr2);
            iP4 = i18;
        }
        int iP7 = P(i17);
        int i20 = i17 + 2;
        while (true) {
            int i21 = iP7 - 1;
            if (iP7 <= 0) {
                break;
            }
            String strF2 = F(i20, cArr);
            int iP8 = P(i20 + 2);
            int iP9 = P(i20 + 4);
            i20 += 6;
            if (iP9 != 0) {
                strArr = new String[iP9];
                for (int i22 = 0; i22 < iP9; i22++) {
                    strArr[i22] = D(i20, cArr);
                    i20 += 2;
                }
            } else {
                strArr = null;
            }
            uVarH.d(strF2, iP8, strArr);
            iP7 = i21;
        }
        int iP10 = P(i20);
        int i23 = i20 + 2;
        while (true) {
            int i24 = iP10 - 1;
            if (iP10 <= 0) {
                break;
            }
            uVarH.h(s(i23, cArr));
            i23 += 2;
            iP10 = i24;
        }
        int iP11 = P(i23);
        int i25 = i23 + 2;
        while (true) {
            int i26 = iP11 - 1;
            if (iP11 <= 0) {
                uVarH.a();
                return;
            }
            String strS = s(i25, cArr);
            int iP12 = P(i25 + 2);
            i25 += 4;
            String[] strArr3 = new String[iP12];
            for (int i27 = 0; i27 < iP12; i27++) {
                strArr3[i27] = s(i25, cArr);
                i25 += 2;
            }
            uVarH.f(strS, strArr3);
            iP11 = i26;
        }
    }

    private void G(s sVar, j jVar, int i10, boolean z10) {
        int iX = i10 + 1;
        int i11 = this.f117378c[i10] & 255;
        sVar.a(i11, z10);
        char[] cArr = jVar.f117468c;
        for (int i12 = 0; i12 < i11; i12++) {
            int iP = P(iX);
            iX += 2;
            while (true) {
                int i13 = iP - 1;
                if (iP > 0) {
                    iX = x(sVar.z(i12, O(iX, cArr), z10), iX + 2, true, cArr);
                    iP = i13;
                }
            }
        }
    }

    private int H(f fVar, j jVar, int i10) {
        int i11;
        int i12;
        c cVar;
        char[] cArr = jVar.f117468c;
        String strO = O(i10, cArr);
        String strO2 = O(i10 + 2, cArr);
        int iP = P(i10 + 4);
        int i13 = i10 + 6;
        int i14 = 0;
        c cVar2 = null;
        int i15 = 0;
        String strO3 = null;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            int i18 = iP - 1;
            if (iP <= 0) {
                break;
            }
            String strO4 = O(i13, cArr);
            int iZ = z(i13 + 2);
            int i19 = i13 + 6;
            if ("Signature".equals(strO4)) {
                strO3 = O(i19, cArr);
                int i20 = i14;
                i11 = i19;
                i19 = i20;
            } else {
                if ("RuntimeVisibleAnnotations".equals(strO4)) {
                    i16 = i19;
                    cVar = cVar2;
                    i12 = iZ;
                    i19 = i14;
                    i11 = i16;
                } else if ("RuntimeVisibleTypeAnnotations".equals(strO4)) {
                    i11 = i19;
                } else if ("RuntimeInvisibleAnnotations".equals(strO4)) {
                    i17 = i19;
                    cVar = cVar2;
                    i12 = iZ;
                    i19 = i14;
                    i11 = i17;
                } else if ("RuntimeInvisibleTypeAnnotations".equals(strO4)) {
                    i15 = i19;
                    cVar = cVar2;
                    i12 = iZ;
                    i19 = i14;
                    i11 = i15;
                } else {
                    int i21 = i14;
                    i11 = i19;
                    c cVar3 = cVar2;
                    i12 = iZ;
                    c cVarP = p(jVar.f117466a, strO4, i11, i12, cArr, -1, null);
                    cVarP.f117334c = cVar3;
                    cVar = cVarP;
                    i19 = i21;
                    i15 = i15;
                }
                int i22 = i11 + i12;
                i14 = i19;
                i13 = i22;
                cVar2 = cVar;
                iP = i18;
            }
            cVar = cVar2;
            i12 = iZ;
            int i222 = i11 + i12;
            i14 = i19;
            i13 = i222;
            cVar2 = cVar;
            iP = i18;
        }
        int i23 = i14;
        c cVar4 = cVar2;
        int i24 = i15;
        x xVarM = fVar.m(strO, strO2, strO3);
        if (xVarM == null) {
            return i13;
        }
        if (i16 != 0) {
            int iP2 = P(i16);
            int iX = i16 + 2;
            while (true) {
                int i25 = iP2 - 1;
                if (iP2 <= 0) {
                    break;
                }
                iX = x(xVarM.b(O(iX, cArr), true), iX + 2, true, cArr);
                iP2 = i25;
            }
        }
        if (i17 != 0) {
            int iP3 = P(i17);
            int iX2 = i17 + 2;
            while (true) {
                int i26 = iP3 - 1;
                if (iP3 <= 0) {
                    break;
                }
                iX2 = x(xVarM.b(O(iX2, cArr), false), iX2 + 2, true, cArr);
                iP3 = i26;
            }
        }
        if (i23 != 0) {
            int iP4 = P(i23);
            int iX3 = i23 + 2;
            while (true) {
                int i27 = iP4 - 1;
                if (iP4 <= 0) {
                    break;
                }
                int iM = M(jVar, iX3);
                iX3 = x(xVarM.e(jVar.f117473h, jVar.f117474i, O(iM, cArr), true), iM + 2, true, cArr);
                iP4 = i27;
            }
        }
        if (i24 != 0) {
            int iP5 = P(i24);
            int iX4 = i24 + 2;
            while (true) {
                int i28 = iP5 - 1;
                if (iP5 <= 0) {
                    break;
                }
                int iM2 = M(jVar, iX4);
                iX4 = x(xVarM.e(jVar.f117473h, jVar.f117474i, O(iM2, cArr), false), iM2 + 2, true, cArr);
                iP5 = i28;
            }
        }
        c cVar5 = cVar4;
        while (cVar5 != null) {
            c cVar6 = cVar5.f117334c;
            cVar5.f117334c = null;
            xVarM.c(cVar5);
            cVar5 = cVar6;
        }
        xVarM.d();
        return i13;
    }

    private int J(int i10, boolean z10, boolean z11, j jVar) {
        int iS;
        int i11;
        char[] cArr = jVar.f117468c;
        r[] rVarArr = jVar.f117472g;
        if (z10) {
            iS = i10 + 1;
            i11 = this.f117378c[i10] & 255;
        } else {
            jVar.f117478m = -1;
            iS = i10;
            i11 = 255;
        }
        jVar.f117481p = 0;
        if (i11 < 64) {
            jVar.f117479n = 3;
            jVar.f117483r = 0;
        } else if (i11 < 128) {
            i11 -= 64;
            iS = S(iS, jVar.f117484s, 0, cArr, rVarArr);
            jVar.f117479n = 4;
            jVar.f117483r = 1;
        } else {
            if (i11 < 247) {
                throw new IllegalArgumentException();
            }
            int iP = P(iS);
            int i12 = iS;
            iS = i12 + 2;
            if (i11 == 247) {
                iS = S(iS, jVar.f117484s, 0, cArr, rVarArr);
                jVar.f117479n = 4;
                jVar.f117483r = 1;
            } else if (i11 >= 248 && i11 < 251) {
                jVar.f117479n = 2;
                int i13 = 251 - i11;
                jVar.f117481p = i13;
                jVar.f117480o -= i13;
                jVar.f117483r = 0;
            } else if (i11 == 251) {
                jVar.f117479n = 3;
                jVar.f117483r = 0;
            } else if (i11 < 255) {
                int i14 = i11 - 251;
                int i15 = z11 ? jVar.f117480o : 0;
                int i16 = i14;
                while (i16 > 0) {
                    iS = S(iS, jVar.f117482q, i15, cArr, rVarArr);
                    i16--;
                    i15++;
                }
                jVar.f117479n = 1;
                jVar.f117481p = i14;
                jVar.f117480o += i14;
                jVar.f117483r = 0;
            } else {
                int iP2 = P(iS);
                int iS2 = i12 + 4;
                jVar.f117479n = 0;
                jVar.f117481p = iP2;
                jVar.f117480o = iP2;
                for (int i17 = 0; i17 < iP2; i17++) {
                    iS2 = S(iS2, jVar.f117482q, i17, cArr, rVarArr);
                }
                int iP3 = P(iS2);
                iS = iS2 + 2;
                jVar.f117483r = iP3;
                for (int i18 = 0; i18 < iP3; i18++) {
                    iS = S(iS, jVar.f117484s, i18, cArr, rVarArr);
                }
            }
            i11 = iP;
        }
        int i19 = i11 + 1 + jVar.f117478m;
        jVar.f117478m = i19;
        f(i19, rVarArr);
        return iS;
    }

    private static byte[] K(InputStream inputStream, boolean z10) throws IOException {
        if (inputStream == null) {
            throw new IOException("Class not found");
        }
        int iC = c(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[iC];
                int i10 = 0;
                while (true) {
                    int i11 = inputStream.read(bArr, 0, iC);
                    if (i11 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i11);
                    i10++;
                }
                byteArrayOutputStream.flush();
                if (i10 == 1) {
                    byteArrayOutputStream.close();
                    return bArr;
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                if (z10) {
                    inputStream.close();
                }
                return byteArray;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } finally {
            if (z10) {
                inputStream.close();
            }
        }
    }

    private String L(int i10, char[] cArr) {
        return O(this.f117379d[P(i10)], cArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int M(j jVar, int i10) {
        int i11;
        int i12;
        int iZ = z(i10);
        int i13 = iZ >>> 24;
        if (i13 != 0 && i13 != 1) {
            switch (i13) {
                case 16:
                case 17:
                case 18:
                case 23:
                    i11 = iZ & (-256);
                    i12 = i10 + 3;
                    break;
                case 19:
                case 20:
                case 21:
                    i11 = iZ & (-16777216);
                    i12 = i10 + 1;
                    break;
                case 22:
                    break;
                default:
                    switch (i13) {
                        case 64:
                        case 65:
                            i11 = iZ & (-16777216);
                            int iP = P(i10 + 1);
                            i12 = i10 + 3;
                            jVar.f117475j = new r[iP];
                            jVar.f117476k = new r[iP];
                            jVar.f117477l = new int[iP];
                            for (int i14 = 0; i14 < iP; i14++) {
                                int iP2 = P(i12);
                                int iP3 = P(i12 + 2);
                                int iP4 = P(i12 + 4);
                                i12 += 6;
                                jVar.f117475j[i14] = f(iP2, jVar.f117472g);
                                jVar.f117476k[i14] = f(iP2 + iP3, jVar.f117472g);
                                jVar.f117477l[i14] = iP4;
                            }
                            break;
                        case 66:
                            break;
                        case 67:
                        case d0.f117360p /* 68 */:
                        case d0.f117361q /* 69 */:
                        case d0.f117362r /* 70 */:
                            i11 = iZ & (-16777216);
                            i12 = i10 + 3;
                            break;
                        case 71:
                        case 72:
                        case d0.f117365u /* 73 */:
                        case d0.f117366v /* 74 */:
                        case 75:
                            i11 = iZ & (-16776961);
                            i12 = i10 + 4;
                            break;
                        default:
                            throw new IllegalArgumentException();
                    }
                    break;
            }
        } else {
            i11 = iZ & (-65536);
            i12 = i10 + 2;
        }
        jVar.f117473h = i11;
        int iR = r(i12);
        jVar.f117474i = iR == 0 ? null : new c0(this.f117378c, i12);
        return (iR * 2) + i12 + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int[] N(s sVar, j jVar, int i10, boolean z10) {
        int i11;
        char[] cArr = jVar.f117468c;
        int iP = P(i10);
        int[] iArr = new int[iP];
        int iX = i10 + 2;
        for (int i12 = 0; i12 < iP; i12++) {
            iArr[i12] = iX;
            int iZ = z(iX);
            int i13 = iZ >>> 24;
            if (i13 != 23) {
                switch (i13) {
                    default:
                        switch (i13) {
                            case 64:
                            case 65:
                                int iP2 = P(iX + 1);
                                i11 = iX + 3;
                                while (true) {
                                    int i14 = iP2 - 1;
                                    if (iP2 > 0) {
                                        int iP3 = P(i11);
                                        int iP4 = P(i11 + 2);
                                        i11 += 6;
                                        f(iP3, jVar.f117472g);
                                        f(iP3 + iP4, jVar.f117472g);
                                        iP2 = i14;
                                    }
                                    break;
                                }
                                break;
                            case 66:
                            case 67:
                            case d0.f117360p /* 68 */:
                            case d0.f117361q /* 69 */:
                            case d0.f117362r /* 70 */:
                                break;
                            case 71:
                            case 72:
                            case d0.f117365u /* 73 */:
                            case d0.f117366v /* 74 */:
                            case 75:
                                i11 = iX + 4;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    case 16:
                    case 17:
                    case 18:
                        i11 = iX + 3;
                        break;
                }
            }
            int iR = r(i11);
            if (i13 == 66) {
                c0 c0Var = iR != 0 ? new c0(this.f117378c, i11) : null;
                int iA = androidx.compose.runtime.composer.gapbuffer.b.a(iR, 2, 1, i11);
                iX = x(sVar.B(iZ & (-256), c0Var, O(iA, cArr), z10), iA + 2, true, cArr);
            } else {
                iX = x(null, androidx.compose.runtime.composer.gapbuffer.b.a(iR, 2, 3, i11), true, cArr);
            }
        }
        return iArr;
    }

    private String Q(int i10, int i11, char[] cArr) {
        int i12;
        int i13 = i11 + i10;
        byte[] bArr = this.f117378c;
        int i14 = 0;
        while (i10 < i13) {
            int i15 = i10 + 1;
            byte b10 = bArr[i10];
            if ((b10 & 128) == 0) {
                cArr[i14] = (char) (b10 & 127);
                i14++;
                i10 = i15;
            } else {
                if ((b10 & 224) == 192) {
                    i12 = i14 + 1;
                    i10 += 2;
                    cArr[i14] = (char) (((b10 & com.google.common.base.c.I) << 6) + (bArr[i15] & h1.f115764a));
                } else {
                    i12 = i14 + 1;
                    int i16 = i10 + 2;
                    i10 += 3;
                    cArr[i14] = (char) (((b10 & com.google.common.base.c.f81826q) << 12) + ((bArr[i15] & h1.f115764a) << 6) + (bArr[i16] & h1.f115764a));
                }
                i14 = i12;
            }
        }
        return new String(cArr, 0, i14);
    }

    private int S(int i10, Object[] objArr, int i11, char[] cArr, r[] rVarArr) {
        int i12 = i10 + 1;
        switch (this.f117378c[i10] & 255) {
            case 0:
                objArr[i11] = w.f117763z0;
                return i12;
            case 1:
                objArr[i11] = w.A0;
                return i12;
            case 2:
                objArr[i11] = w.B0;
                return i12;
            case 3:
                objArr[i11] = w.C0;
                return i12;
            case 4:
                objArr[i11] = w.D0;
                return i12;
            case 5:
                objArr[i11] = w.E0;
                return i12;
            case 6:
                objArr[i11] = w.F0;
                return i12;
            case 7:
                objArr[i11] = s(i12, cArr);
                break;
            case 8:
                objArr[i11] = f(P(i12), rVarArr);
                break;
            default:
                throw new IllegalArgumentException();
        }
        return i10 + 3;
    }

    private static int c(InputStream inputStream) throws IOException {
        int iAvailable = inputStream.available();
        if (iAvailable < 256) {
            return 4096;
        }
        return Math.min(iAvailable, 1048576);
    }

    private void d(j jVar) {
        int i10;
        String str = jVar.f117471f;
        Object[] objArr = jVar.f117482q;
        int i11 = 0;
        if ((jVar.f117469d & 8) == 0) {
            if ("<init>".equals(jVar.f117470e)) {
                objArr[0] = w.F0;
            } else {
                objArr[0] = s(this.f117377b + 2, jVar.f117468c);
            }
            i11 = 1;
        }
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt = str.charAt(i12);
            if (cCharAt == 'F') {
                i10 = i11 + 1;
                objArr[i11] = w.B0;
            } else if (cCharAt != 'L') {
                if (cCharAt != 'S' && cCharAt != 'I') {
                    if (cCharAt == 'J') {
                        i10 = i11 + 1;
                        objArr[i11] = w.D0;
                    } else if (cCharAt != 'Z') {
                        if (cCharAt != '[') {
                            switch (cCharAt) {
                                case 'B':
                                case 'C':
                                    break;
                                case d0.f117360p /* 68 */:
                                    i10 = i11 + 1;
                                    objArr[i11] = w.C0;
                                    break;
                                default:
                                    jVar.f117480o = i11;
                                    return;
                            }
                        } else {
                            while (str.charAt(i13) == '[') {
                                i13++;
                            }
                            if (str.charAt(i13) == 'L') {
                                do {
                                    i13++;
                                } while (str.charAt(i13) != ';');
                            }
                            int i14 = i13 + 1;
                            objArr[i11] = str.substring(i12, i14);
                            i12 = i14;
                            i11++;
                        }
                    }
                }
                i10 = i11 + 1;
                objArr[i11] = w.A0;
            } else {
                int i15 = i13;
                while (str.charAt(i15) != ';') {
                    i15++;
                }
                objArr[i11] = str.substring(i13, i15);
                i11++;
                i12 = i15 + 1;
            }
            i11 = i10;
            i12 = i13;
        }
    }

    private void e(int i10, r[] rVarArr) {
        if (rVarArr[i10] == null) {
            r rVarA = A(i10, rVarArr);
            rVarA.f117560b = (short) (rVarA.f117560b | 1);
        }
    }

    private r f(int i10, r[] rVarArr) {
        r rVarA = A(i10, rVarArr);
        rVarA.f117560b = (short) (rVarA.f117560b & (-2));
        return rVarA;
    }

    private int o(int[] iArr, int i10) {
        if (iArr == null || i10 >= iArr.length || r(iArr[i10]) < 67) {
            return -1;
        }
        return P(iArr[i10] + 1);
    }

    private c p(c[] cVarArr, String str, int i10, int i11, char[] cArr, int i12, r[] rVarArr) {
        for (c cVar : cVarArr) {
            if (cVar.f117332a.equals(str)) {
                return cVar.k(this, i10, i11, cArr, i12, rVarArr);
            }
        }
        return new c(str).k(this, i10, i11, null, -1, null);
    }

    private int[] q(int i10) {
        char[] cArr = new char[i10];
        int i11 = i();
        for (int iP = P(i11 - 2); iP > 0; iP--) {
            String strO = O(i11, cArr);
            int iZ = z(i11 + 2);
            int i12 = i11 + 6;
            if ("BootstrapMethods".equals(strO)) {
                int iP2 = P(i12);
                int[] iArr = new int[iP2];
                int iP3 = i11 + 8;
                for (int i13 = 0; i13 < iP2; i13++) {
                    iArr[i13] = iP3;
                    iP3 += (P(iP3 + 2) * 2) + 4;
                }
                return iArr;
            }
            i11 = i12 + iZ;
        }
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x03f0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void t(s sVar, j jVar, int i10) {
        int i11;
        char[] cArr;
        byte[] bArr;
        int i12;
        int i13;
        boolean z10;
        r[] rVarArr;
        c cVar;
        s sVar2;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        String strO;
        boolean z11;
        int i17;
        int i18;
        boolean z12;
        int i19;
        String str;
        boolean z13;
        char c10;
        int iO;
        int i20;
        boolean z14;
        int i21;
        int i22;
        int i23;
        int[] iArr2;
        int i24;
        int i25;
        int i26;
        int i27;
        int[] iArr3;
        int i28;
        boolean z15;
        int i29;
        int[] iArr4;
        int i30;
        int i31;
        boolean z16;
        byte b10;
        int iP;
        byte b11;
        e eVar;
        r[] rVarArr2;
        int[] iArrN;
        e eVar2 = this;
        s sVar3 = sVar;
        byte[] bArr2 = eVar2.f117378c;
        char[] cArr2 = jVar.f117468c;
        int iP2 = eVar2.P(i10);
        int iP3 = eVar2.P(i10 + 2);
        int iZ = eVar2.z(i10 + 4);
        int i32 = i10 + 8;
        if (iZ > eVar2.f117378c.length - i32) {
            throw new IllegalArgumentException();
        }
        int i33 = i32 + iZ;
        r[] rVarArr3 = new r[iZ + 1];
        jVar.f117472g = rVarArr3;
        int i34 = i32;
        while (i34 < i33) {
            int i35 = i34 - i32;
            switch (bArr2[i34] & 255) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case w.f117752x /* 59 */:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case d0.f117360p /* 68 */:
                case d0.f117361q /* 69 */:
                case d0.f117362r /* 70 */:
                case 71:
                case 72:
                case d0.f117365u /* 73 */:
                case d0.f117366v /* 74 */:
                case 75:
                case 76:
                case 77:
                case androidx.media3.container.b.f49507r /* 78 */:
                case w.f117724r1 /* 79 */:
                case 80:
                case w.f117734t1 /* 81 */:
                case w.f117739u1 /* 82 */:
                case w.f117744v1 /* 83 */:
                case w.f117749w1 /* 84 */:
                case w.f117754x1 /* 85 */:
                case w.f117759y1 /* 86 */:
                case w.f117764z1 /* 87 */:
                case 88:
                case 89:
                case 90:
                case w.D1 /* 91 */:
                case w.E1 /* 92 */:
                case w.F1 /* 93 */:
                case w.G1 /* 94 */:
                case w.H1 /* 95 */:
                case 96:
                case w.J1 /* 97 */:
                case w.K1 /* 98 */:
                case w.L1 /* 99 */:
                case 100:
                case 101:
                case 102:
                case w.P1 /* 103 */:
                case 104:
                case 105:
                case w.S1 /* 106 */:
                case w.T1 /* 107 */:
                case 108:
                case 109:
                case w.W1 /* 110 */:
                case w.X1 /* 111 */:
                case w.Y1 /* 112 */:
                case w.Z1 /* 113 */:
                case w.f117640a2 /* 114 */:
                case w.f117645b2 /* 115 */:
                case 116:
                case w.f117655d2 /* 117 */:
                case w.f117660e2 /* 118 */:
                case w.f117665f2 /* 119 */:
                case 120:
                case w.f117675h2 /* 121 */:
                case 122:
                case w.f117685j2 /* 123 */:
                case w.f117690k2 /* 124 */:
                case 125:
                case 126:
                case 127:
                case 128:
                case 129:
                case 130:
                case 131:
                case 133:
                case 134:
                case 135:
                case 136:
                case w.f117755x2 /* 137 */:
                case 138:
                case 139:
                case 140:
                case w.B2 /* 141 */:
                case w.C2 /* 142 */:
                case w.D2 /* 143 */:
                case 144:
                case w.F2 /* 145 */:
                case w.G2 /* 146 */:
                case w.H2 /* 147 */:
                case w.I2 /* 148 */:
                case w.J2 /* 149 */:
                case 150:
                case w.L2 /* 151 */:
                case 152:
                case 172:
                case w.f117676h3 /* 173 */:
                case w.f117681i3 /* 174 */:
                case w.f117686j3 /* 175 */:
                case 176:
                case w.f117696l3 /* 177 */:
                case w.f117761y3 /* 190 */:
                case w.f117766z3 /* 191 */:
                case w.C3 /* 194 */:
                case w.D3 /* 195 */:
                    i34++;
                    break;
                case 16:
                case 18:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case w.f117656d3 /* 169 */:
                case 188:
                    i34 += 2;
                    break;
                case 17:
                case 19:
                case 20:
                case 132:
                case w.f117701m3 /* 178 */:
                case w.f117706n3 /* 179 */:
                case w.f117711o3 /* 180 */:
                case w.f117716p3 /* 181 */:
                case w.f117721q3 /* 182 */:
                case w.f117726r3 /* 183 */:
                case 184:
                case w.f117746v3 /* 187 */:
                case 189:
                case 192:
                case w.B3 /* 193 */:
                    i34 += 3;
                    break;
                case 153:
                case w.O2 /* 154 */:
                case w.P2 /* 155 */:
                case w.Q2 /* 156 */:
                case w.R2 /* 157 */:
                case w.S2 /* 158 */:
                case w.T2 /* 159 */:
                case 160:
                case w.V2 /* 161 */:
                case w.W2 /* 162 */:
                case w.X2 /* 163 */:
                case w.Y2 /* 164 */:
                case w.Z2 /* 165 */:
                case w.f117641a3 /* 166 */:
                case w.f117646b3 /* 167 */:
                case 168:
                case w.F3 /* 198 */:
                case 199:
                    eVar2.f(eVar2.I(i34 + 1) + i35, rVarArr3);
                    i34 += 3;
                    break;
                case w.f117661e3 /* 170 */:
                    int i36 = (4 - (i35 & 3)) + i34;
                    eVar2.f(eVar2.z(i36) + i35, rVarArr3);
                    int iZ2 = (eVar2.z(i36 + 8) - eVar2.z(i36 + 4)) + 1;
                    int i37 = i36 + 12;
                    while (true) {
                        int i38 = iZ2 - 1;
                        if (iZ2 <= 0) {
                            i34 = i37;
                        } else {
                            eVar2.f(eVar2.z(i37) + i35, rVarArr3);
                            i37 += 4;
                            iZ2 = i38;
                        }
                        break;
                    }
                    break;
                case w.f117666f3 /* 171 */:
                    int i39 = (4 - (i35 & 3)) + i34;
                    eVar2.f(eVar2.z(i39) + i35, rVarArr3);
                    int iZ3 = eVar2.z(i39 + 4);
                    int i40 = i39 + 8;
                    while (true) {
                        int i41 = iZ3 - 1;
                        if (iZ3 <= 0) {
                            i34 = i40;
                        } else {
                            eVar2.f(eVar2.z(i40 + 4) + i35, rVarArr3);
                            i40 += 8;
                            iZ3 = i41;
                        }
                        break;
                    }
                    break;
                case w.f117736t3 /* 185 */:
                case w.f117741u3 /* 186 */:
                    i34 += 5;
                    break;
                case 196:
                    int i42 = bArr2[i34 + 1] & 255;
                    if (i42 != 132) {
                        if (i42 != 169) {
                            switch (i42) {
                                default:
                                    switch (i42) {
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                            break;
                                        default:
                                            throw new IllegalArgumentException();
                                    }
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                    i34 += 4;
                                    break;
                            }
                        }
                        i34 += 4;
                    } else {
                        i34 += 6;
                    }
                    break;
                case w.E3 /* 197 */:
                    i34 += 4;
                    break;
                case 200:
                case 201:
                case 220:
                    eVar2.f(eVar2.z(i34 + 1) + i35, rVarArr3);
                    i34 += 5;
                    break;
                case 202:
                case 203:
                case 204:
                case HttpStatus.SC_RESET_CONTENT /* 205 */:
                case 206:
                case 207:
                case 208:
                case 209:
                case 210:
                case 211:
                case 212:
                case 213:
                case 214:
                case 215:
                case 216:
                case 217:
                case 218:
                case 219:
                    eVar2.f(eVar2.P(i34 + 1) + i35, rVarArr3);
                    i34 += 3;
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        }
        byte b12 = 8;
        int iP4 = eVar2.P(i34);
        int i43 = i34 + 2;
        while (true) {
            int i44 = iP4 - 1;
            if (iP4 > 0) {
                r rVarF = eVar2.f(eVar2.P(i43), rVarArr3);
                r rVarF2 = eVar2.f(eVar2.P(i43 + 2), rVarArr3);
                r rVarF3 = eVar2.f(eVar2.P(i43 + 4), rVarArr3);
                String strO2 = eVar2.O(eVar2.f117379d[eVar2.P(i43 + 6)], cArr2);
                i43 += 8;
                sVar3.C(rVarF, rVarF2, rVarF3, strO2);
                iP4 = i44;
            } else {
                int iP5 = eVar2.P(i43);
                int i45 = i43 + 2;
                int[] iArr5 = null;
                int i46 = 0;
                int[] iArrN2 = null;
                int i47 = 0;
                c cVar2 = null;
                boolean z17 = true;
                int i48 = 0;
                int i49 = 0;
                while (true) {
                    int i50 = iP5 - 1;
                    if (iP5 <= 0) {
                        int[] iArr6 = iArr5;
                        byte b13 = b12;
                        boolean z18 = true;
                        e eVar3 = eVar2;
                        r[] rVarArr4 = rVarArr3;
                        c cVar3 = cVar2;
                        boolean z19 = (jVar.f117467b & b13) != 0;
                        if (i46 != 0) {
                            jVar.f117478m = -1;
                            jVar.f117479n = 0;
                            jVar.f117480o = 0;
                            jVar.f117481p = 0;
                            jVar.f117482q = new Object[iP3];
                            jVar.f117483r = 0;
                            jVar.f117484s = new Object[iP2];
                            if (z19) {
                                eVar3.d(jVar);
                            }
                            int i51 = i46;
                            while (true) {
                                i11 = i47;
                                if (i51 < i11 - 2) {
                                    if (bArr2[i51] != b13 || (iP = eVar3.P(i51 + 1)) < 0 || iP >= iZ) {
                                        z16 = z19;
                                        b10 = b13;
                                    } else {
                                        b10 = b13;
                                        z16 = z19;
                                        if ((bArr2[i32 + iP] & 255) == 187) {
                                            eVar3.f(iP, rVarArr4);
                                        }
                                    }
                                    i51++;
                                    i47 = i11;
                                    z19 = z16;
                                    b13 = b10;
                                }
                            }
                        } else {
                            i11 = i47;
                        }
                        boolean z20 = z19;
                        if (!z20 || (jVar.f117467b & 256) == 0) {
                            cArr = cArr2;
                            bArr = bArr2;
                            i12 = iP3;
                            i13 = iZ;
                            z10 = z20;
                            rVarArr = rVarArr4;
                            cVar = cVar3;
                            sVar2 = sVar;
                            i14 = i11;
                        } else {
                            cArr = cArr2;
                            bArr = bArr2;
                            i12 = iP3;
                            z10 = z20;
                            rVarArr = rVarArr4;
                            cVar = cVar3;
                            i14 = i11;
                            sVar2 = sVar;
                            i13 = iZ;
                            sVar2.h(-1, i12, null, 0, null);
                        }
                        int[] iArr7 = iArr6;
                        int iO2 = eVar3.o(iArr7, 0);
                        int[] iArr8 = iArrN2;
                        int iO3 = eVar3.o(iArr8, 0);
                        int i52 = (jVar.f117467b & 256) == 0 ? 33 : 0;
                        int i53 = i46;
                        int i54 = iO2;
                        int iJ = i53;
                        int i55 = i32;
                        int i56 = iO3;
                        boolean z21 = false;
                        int i57 = 0;
                        int i58 = 0;
                        while (i55 < i33) {
                            int i59 = i55;
                            int i60 = i59 - i32;
                            int[] iArr9 = iArr7;
                            r rVar = rVarArr[i60];
                            int i61 = i12;
                            if (rVar != null) {
                                rVar.a(sVar2, (jVar.f117467b & 2) == 0 ? z18 : false);
                            }
                            while (iJ != 0) {
                                int i62 = jVar.f117478m;
                                if (i62 == i60 || i62 == -1) {
                                    if (i62 != -1) {
                                        if (!z17 || z10) {
                                            iArr3 = iArr8;
                                            i28 = i32;
                                            z15 = z17;
                                            i29 = i33;
                                            iArr4 = iArr9;
                                            i30 = iP2;
                                            i31 = iJ;
                                            sVar.h(-1, jVar.f117480o, jVar.f117482q, jVar.f117483r, jVar.f117484s);
                                        } else {
                                            iArr3 = iArr8;
                                            i28 = i32;
                                            z15 = z17;
                                            i29 = i33;
                                            iArr4 = iArr9;
                                            i30 = iP2;
                                            i31 = iJ;
                                            sVar2.h(jVar.f117479n, jVar.f117481p, jVar.f117482q, jVar.f117483r, jVar.f117484s);
                                        }
                                        z21 = false;
                                    } else {
                                        iArr3 = iArr8;
                                        i28 = i32;
                                        z15 = z17;
                                        i29 = i33;
                                        iArr4 = iArr9;
                                        i30 = iP2;
                                        i31 = iJ;
                                    }
                                    if (i31 < i14) {
                                        iJ = eVar3.J(i31, z15, z10, jVar);
                                        sVar2 = sVar;
                                        iP2 = i30;
                                        iArr8 = iArr3;
                                    } else {
                                        sVar2 = sVar;
                                        iP2 = i30;
                                        iArr8 = iArr3;
                                        iJ = 0;
                                    }
                                    iArr9 = iArr4;
                                    i33 = i29;
                                    z17 = z15;
                                    i32 = i28;
                                } else {
                                    int[] iArr10 = iArr8;
                                    int i63 = i32;
                                    boolean z22 = z17;
                                    int i64 = i33;
                                    int[] iArr11 = iArr9;
                                    int i65 = iP2;
                                    int i66 = iJ;
                                    if (z21) {
                                        sVar2 = sVar;
                                        z11 = z21;
                                    } else {
                                        if ((jVar.f117467b & 8) != 0) {
                                            sVar2 = sVar;
                                            sVar2.h(256, 0, null, 0, null);
                                        } else {
                                            sVar2 = sVar;
                                        }
                                        z11 = false;
                                    }
                                    i17 = bArr[i59] & 255;
                                    switch (i17) {
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case 15:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case w.f117724r1 /* 79 */:
                                        case 80:
                                        case w.f117734t1 /* 81 */:
                                        case w.f117739u1 /* 82 */:
                                        case w.f117744v1 /* 83 */:
                                        case w.f117749w1 /* 84 */:
                                        case w.f117754x1 /* 85 */:
                                        case w.f117759y1 /* 86 */:
                                        case w.f117764z1 /* 87 */:
                                        case 88:
                                        case 89:
                                        case 90:
                                        case w.D1 /* 91 */:
                                        case w.E1 /* 92 */:
                                        case w.F1 /* 93 */:
                                        case w.G1 /* 94 */:
                                        case w.H1 /* 95 */:
                                        case 96:
                                        case w.J1 /* 97 */:
                                        case w.K1 /* 98 */:
                                        case w.L1 /* 99 */:
                                        case 100:
                                        case 101:
                                        case 102:
                                        case w.P1 /* 103 */:
                                        case 104:
                                        case 105:
                                        case w.S1 /* 106 */:
                                        case w.T1 /* 107 */:
                                        case 108:
                                        case 109:
                                        case w.W1 /* 110 */:
                                        case w.X1 /* 111 */:
                                        case w.Y1 /* 112 */:
                                        case w.Z1 /* 113 */:
                                        case w.f117640a2 /* 114 */:
                                        case w.f117645b2 /* 115 */:
                                        case 116:
                                        case w.f117655d2 /* 117 */:
                                        case w.f117660e2 /* 118 */:
                                        case w.f117665f2 /* 119 */:
                                        case 120:
                                        case w.f117675h2 /* 121 */:
                                        case 122:
                                        case w.f117685j2 /* 123 */:
                                        case w.f117690k2 /* 124 */:
                                        case 125:
                                        case 126:
                                        case 127:
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 133:
                                        case 134:
                                        case 135:
                                        case 136:
                                        case w.f117755x2 /* 137 */:
                                        case 138:
                                        case 139:
                                        case 140:
                                        case w.B2 /* 141 */:
                                        case w.C2 /* 142 */:
                                        case w.D2 /* 143 */:
                                        case 144:
                                        case w.F2 /* 145 */:
                                        case w.G2 /* 146 */:
                                        case w.H2 /* 147 */:
                                        case w.I2 /* 148 */:
                                        case w.J2 /* 149 */:
                                        case 150:
                                        case w.L2 /* 151 */:
                                        case 152:
                                        case 172:
                                        case w.f117676h3 /* 173 */:
                                        case w.f117681i3 /* 174 */:
                                        case w.f117686j3 /* 175 */:
                                        case 176:
                                        case w.f117696l3 /* 177 */:
                                        case w.f117761y3 /* 190 */:
                                        case w.f117766z3 /* 191 */:
                                        case w.C3 /* 194 */:
                                        case w.D3 /* 195 */:
                                            i18 = i14;
                                            z12 = z10;
                                            sVar2.j(i17);
                                            i19 = i59 + 1;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null && i20 < iArr11.length && iO <= i60) {
                                                if (iO != i60) {
                                                    int iM = eVar3.M(jVar, iArr11[i20]);
                                                    i27 = i19;
                                                    boolean z23 = z18;
                                                    eVar3.x(sVar2.k(jVar.f117473h, jVar.f117474i, eVar3.O(iM, cArr), z23), iM + 2, z23, cArr);
                                                } else {
                                                    i27 = i19;
                                                }
                                                i20++;
                                                iO = eVar3.o(iArr11, i20);
                                                i19 = i27;
                                                z18 = true;
                                            }
                                            int i67 = i19;
                                            int i68 = i58;
                                            int iO4 = i56;
                                            while (iArr10 != null) {
                                                iArr2 = iArr10;
                                                if (i68 >= iArr2.length || iO4 > i60) {
                                                    i21 = i68;
                                                    i22 = iO;
                                                    i23 = i66;
                                                    i14 = i18;
                                                    i56 = iO4;
                                                    iArr8 = iArr2;
                                                    iArr7 = iArr11;
                                                    i55 = i67;
                                                    i33 = i64;
                                                    i54 = i22;
                                                    iP2 = i65;
                                                    i12 = i61;
                                                    z10 = z12;
                                                    z18 = true;
                                                    z17 = z22;
                                                    i58 = i21;
                                                    i32 = i63;
                                                    i57 = i20;
                                                    iJ = i23;
                                                } else {
                                                    if (iO4 == i60) {
                                                        int iM2 = eVar3.M(jVar, iArr2[i68]);
                                                        i24 = i68;
                                                        i25 = iO;
                                                        i26 = i66;
                                                        eVar3.x(sVar2.k(jVar.f117473h, jVar.f117474i, eVar3.O(iM2, cArr), false), iM2 + 2, true, cArr);
                                                    } else {
                                                        i24 = i68;
                                                        i25 = iO;
                                                        i26 = i66;
                                                    }
                                                    i68 = i24 + 1;
                                                    iO4 = eVar3.o(iArr2, i68);
                                                    iArr10 = iArr2;
                                                    iO = i25;
                                                    i66 = i26;
                                                }
                                                break;
                                            }
                                            i21 = i68;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO4;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i67;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 16:
                                        case 188:
                                            i18 = i14;
                                            z12 = z10;
                                            sVar2.l(i17, bArr[i59 + 1]);
                                            i19 = i59 + 2;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                                if (iO != i60) {
                                                }
                                                i20++;
                                                iO = eVar3.o(iArr11, i20);
                                                i19 = i27;
                                                z18 = true;
                                            }
                                            int i672 = i19;
                                            int i682 = i58;
                                            int iO42 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i682;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO42;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i672;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 17:
                                            i18 = i14;
                                            z12 = z10;
                                            sVar2.l(i17, eVar3.I(i59 + 1));
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i6722 = i19;
                                            int i6822 = i58;
                                            int iO422 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i6822;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO422;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i6722;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 18:
                                            i18 = i14;
                                            z12 = z10;
                                            sVar2.p(eVar3.u(bArr[i59 + 1] & 255, cArr));
                                            i19 = i59 + 2;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i67222 = i19;
                                            int i68222 = i58;
                                            int iO4222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i68222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO4222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i67222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 19:
                                        case 20:
                                            i18 = i14;
                                            z12 = z10;
                                            sVar2.p(eVar3.u(eVar3.P(i59 + 1), cArr));
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i672222 = i19;
                                            int i682222 = i58;
                                            int iO42222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i682222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO42222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i672222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 21:
                                        case 22:
                                        case 23:
                                        case 24:
                                        case 25:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case w.f117656d3 /* 169 */:
                                            i18 = i14;
                                            z12 = z10;
                                            sVar2.F(i17, bArr[i59 + 1] & 255);
                                            i19 = i59 + 2;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i6722222 = i19;
                                            int i6822222 = i58;
                                            int iO422222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i6822222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO422222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i6722222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                            i18 = i14;
                                            z12 = z10;
                                            int i69 = i17 - 26;
                                            sVar2.F((i69 >> 2) + 21, i69 & 3);
                                            i19 = i59 + 1;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i67222222 = i19;
                                            int i68222222 = i58;
                                            int iO4222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i68222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO4222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i67222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case w.f117752x /* 59 */:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                        case d0.f117360p /* 68 */:
                                        case d0.f117361q /* 69 */:
                                        case d0.f117362r /* 70 */:
                                        case 71:
                                        case 72:
                                        case d0.f117365u /* 73 */:
                                        case d0.f117366v /* 74 */:
                                        case 75:
                                        case 76:
                                        case 77:
                                        case androidx.media3.container.b.f49507r /* 78 */:
                                            i18 = i14;
                                            z12 = z10;
                                            int i70 = i17 - 59;
                                            sVar2.F((i70 >> 2) + 54, i70 & 3);
                                            i19 = i59 + 1;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i672222222 = i19;
                                            int i682222222 = i58;
                                            int iO42222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i682222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO42222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i672222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 132:
                                            i18 = i14;
                                            z12 = z10;
                                            sVar2.i(bArr[i59 + 1] & 255, bArr[i59 + 2]);
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i6722222222 = i19;
                                            int i6822222222 = i58;
                                            int iO422222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i6822222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO422222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i6722222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 153:
                                        case w.O2 /* 154 */:
                                        case w.P2 /* 155 */:
                                        case w.Q2 /* 156 */:
                                        case w.R2 /* 157 */:
                                        case w.S2 /* 158 */:
                                        case w.T2 /* 159 */:
                                        case 160:
                                        case w.V2 /* 161 */:
                                        case w.W2 /* 162 */:
                                        case w.X2 /* 163 */:
                                        case w.Y2 /* 164 */:
                                        case w.Z2 /* 165 */:
                                        case w.f117641a3 /* 166 */:
                                        case w.f117646b3 /* 167 */:
                                        case 168:
                                        case w.F3 /* 198 */:
                                        case 199:
                                            i18 = i14;
                                            z12 = z10;
                                            sVar2.n(i17, rVarArr[eVar3.I(i59 + 1) + i60]);
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i67222222222 = i19;
                                            int i68222222222 = i58;
                                            int iO4222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i68222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO4222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i67222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case w.f117661e3 /* 170 */:
                                            i18 = i14;
                                            z12 = z10;
                                            int i71 = (4 - (i60 & 3)) + i59;
                                            r rVar2 = rVarArr[eVar3.z(i71) + i60];
                                            int iZ4 = eVar3.z(i71 + 4);
                                            int iZ5 = eVar3.z(i71 + 8);
                                            i19 = i71 + 12;
                                            int i72 = (iZ5 - iZ4) + 1;
                                            r[] rVarArr5 = new r[i72];
                                            for (int i73 = 0; i73 < i72; i73++) {
                                                rVarArr5[i73] = rVarArr[eVar3.z(i19) + i60];
                                                i19 += 4;
                                            }
                                            sVar2.A(iZ4, iZ5, rVar2, rVarArr5);
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i672222222222 = i19;
                                            int i682222222222 = i58;
                                            int iO42222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i682222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO42222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i672222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case w.f117666f3 /* 171 */:
                                            i18 = i14;
                                            z12 = z10;
                                            int i74 = (4 - (i60 & 3)) + i59;
                                            r rVar3 = rVarArr[eVar3.z(i74) + i60];
                                            int iZ6 = eVar3.z(i74 + 4);
                                            i19 = i74 + 8;
                                            int[] iArr12 = new int[iZ6];
                                            r[] rVarArr6 = new r[iZ6];
                                            for (int i75 = 0; i75 < iZ6; i75++) {
                                                iArr12[i75] = eVar3.z(i19);
                                                rVarArr6[i75] = rVarArr[eVar3.z(i19 + 4) + i60];
                                                i19 += 8;
                                            }
                                            sVar2.t(rVar3, iArr12, rVarArr6);
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i6722222222222 = i19;
                                            int i6822222222222 = i58;
                                            int iO422222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i6822222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO422222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i6722222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case w.f117701m3 /* 178 */:
                                        case w.f117706n3 /* 179 */:
                                        case w.f117711o3 /* 180 */:
                                        case w.f117716p3 /* 181 */:
                                        case w.f117721q3 /* 182 */:
                                        case w.f117726r3 /* 183 */:
                                        case 184:
                                        case w.f117736t3 /* 185 */:
                                            i18 = i14;
                                            z12 = z10;
                                            int i76 = eVar3.f117379d[eVar3.P(i59 + 1)];
                                            int i77 = eVar3.f117379d[eVar3.P(i76 + 2)];
                                            String strS = eVar3.s(i76, cArr);
                                            String strO3 = eVar3.O(i77, cArr);
                                            String strO4 = eVar3.O(i77 + 2, cArr);
                                            if (i17 < 182) {
                                                sVar2.g(i17, strS, strO3, strO4);
                                            } else {
                                                if (bArr[i76 - 1] == 11) {
                                                    str = strO4;
                                                    z13 = z18;
                                                } else {
                                                    str = strO4;
                                                    z13 = false;
                                                }
                                                sVar2.w(i17, strS, strO3, str, z13);
                                            }
                                            i19 = i17 == 185 ? i59 + 5 : i59 + 3;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i67222222222222 = i19;
                                            int i68222222222222 = i58;
                                            int iO4222222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i68222222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO4222222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i67222222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case w.f117741u3 /* 186 */:
                                            int i78 = eVar3.f117379d[eVar3.P(i59 + 1)];
                                            int i79 = eVar3.f117379d[eVar3.P(i78 + 2)];
                                            String strO5 = eVar3.O(i79, cArr);
                                            String strO6 = eVar3.O(i79 + 2, cArr);
                                            int i80 = eVar3.f117382g[eVar3.P(i78)];
                                            p pVar = (p) eVar3.u(eVar3.P(i80), cArr);
                                            int iP6 = eVar3.P(i80 + 2);
                                            Object[] objArr = new Object[iP6];
                                            z12 = z10;
                                            int i81 = i80 + 4;
                                            i18 = i14;
                                            int i82 = 0;
                                            while (i82 < iP6) {
                                                objArr[i82] = eVar3.u(eVar3.P(i81), cArr);
                                                i81 += 2;
                                                i82++;
                                                iP6 = iP6;
                                            }
                                            sVar2.m(strO5, strO6, pVar, objArr);
                                            i19 = i59 + 5;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i672222222222222 = i19;
                                            int i682222222222222 = i58;
                                            int iO42222222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i682222222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO42222222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i672222222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case w.f117746v3 /* 187 */:
                                        case 189:
                                        case 192:
                                        case w.B3 /* 193 */:
                                            c10 = 132;
                                            sVar2.E(i17, eVar3.s(i59 + 1, cArr));
                                            i19 = i59 + 3;
                                            i18 = i14;
                                            z12 = z10;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i6722222222222222 = i19;
                                            int i6822222222222222 = i58;
                                            int iO422222222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i6822222222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO422222222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i6722222222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 196:
                                            int i83 = bArr[i59 + 1] & 255;
                                            c10 = 132;
                                            if (i83 == 132) {
                                                sVar2.i(eVar3.P(i59 + 2), eVar3.I(i59 + 4));
                                                i19 = i59 + 6;
                                            } else {
                                                sVar2.F(i83, eVar3.P(i59 + 2));
                                                i19 = i59 + 4;
                                            }
                                            i18 = i14;
                                            z12 = z10;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i67222222222222222 = i19;
                                            int i68222222222222222 = i58;
                                            int iO4222222222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i68222222222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO4222222222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i67222222222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case w.E3 /* 197 */:
                                            sVar2.x(eVar3.s(i59 + 1, cArr), bArr[i59 + 3] & 255);
                                            i19 = i59 + 4;
                                            i18 = i14;
                                            z12 = z10;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i672222222222222222 = i19;
                                            int i682222222222222222 = i58;
                                            int iO42222222222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i682222222222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO42222222222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i672222222222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 200:
                                        case 201:
                                            sVar2.n(i17 - i52, rVarArr[eVar3.z(i59 + 1) + i60]);
                                            i19 = i59 + 5;
                                            i18 = i14;
                                            z12 = z10;
                                            iO = i54;
                                            i20 = i57;
                                            z21 = z11;
                                            while (iArr11 != null) {
                                            }
                                            int i6722222222222222222 = i19;
                                            int i6822222222222222222 = i58;
                                            int iO422222222222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i6822222222222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO422222222222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i6722222222222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 202:
                                        case 203:
                                        case 204:
                                        case HttpStatus.SC_RESET_CONTENT /* 205 */:
                                        case 206:
                                        case 207:
                                        case 208:
                                        case 209:
                                        case 210:
                                        case 211:
                                        case 212:
                                        case 213:
                                        case 214:
                                        case 215:
                                        case 216:
                                        case 217:
                                        case 218:
                                        case 219:
                                            int i84 = i17 < 218 ? i17 - 49 : i17 - 20;
                                            r rVar4 = rVarArr[eVar3.P(i59 + 1) + i60];
                                            if (i84 == 167 || i84 == 168) {
                                                sVar2.n(i84 + 33, rVar4);
                                                z14 = z11;
                                            } else {
                                                sVar2.n(i84 < 167 ? ((i84 + 1) ^ 1) - 1 : i84 ^ 1, eVar3.f(i60 + 3, rVarArr));
                                                sVar2.n(200, rVar4);
                                                z14 = z18;
                                            }
                                            i19 = i59 + 3;
                                            z21 = z14;
                                            i18 = i14;
                                            z12 = z10;
                                            iO = i54;
                                            i20 = i57;
                                            while (iArr11 != null) {
                                            }
                                            int i67222222222222222222 = i19;
                                            int i68222222222222222222 = i58;
                                            int iO4222222222222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i68222222222222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO4222222222222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i67222222222222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        case 220:
                                            sVar2.n(200, rVarArr[eVar3.z(i59 + 1) + i60]);
                                            i19 = i59 + 5;
                                            i18 = i14;
                                            z12 = z10;
                                            iO = i54;
                                            z21 = z18;
                                            i20 = i57;
                                            while (iArr11 != null) {
                                            }
                                            int i672222222222222222222 = i19;
                                            int i682222222222222222222 = i58;
                                            int iO42222222222222222222 = i56;
                                            while (iArr10 != null) {
                                            }
                                            i21 = i682222222222222222222;
                                            i22 = iO;
                                            i23 = i66;
                                            iArr2 = iArr10;
                                            i14 = i18;
                                            i56 = iO42222222222222222222;
                                            iArr8 = iArr2;
                                            iArr7 = iArr11;
                                            i55 = i672222222222222222222;
                                            i33 = i64;
                                            i54 = i22;
                                            iP2 = i65;
                                            i12 = i61;
                                            z10 = z12;
                                            z18 = true;
                                            z17 = z22;
                                            i58 = i21;
                                            i32 = i63;
                                            i57 = i20;
                                            iJ = i23;
                                            break;
                                        default:
                                            throw new AssertionError();
                                    }
                                }
                            }
                            int[] iArr102 = iArr8;
                            int i632 = i32;
                            boolean z222 = z17;
                            int i642 = i33;
                            int[] iArr112 = iArr9;
                            int i652 = iP2;
                            int i662 = iJ;
                            if (z21) {
                            }
                            i17 = bArr[i59] & 255;
                            switch (i17) {
                            }
                        }
                        int[] iArr13 = iArr7;
                        int i85 = i12;
                        int[] iArr14 = iArr8;
                        int i86 = iP2;
                        int i87 = 0;
                        r rVar5 = rVarArr[i13];
                        if (rVar5 != null) {
                            sVar2.o(rVar5);
                        }
                        int i88 = i48;
                        if (i88 != 0 && (jVar.f117467b & 2) == 0) {
                            int i89 = i49;
                            if (i89 != 0) {
                                int iP7 = eVar3.P(i89) * 3;
                                int[] iArr15 = new int[iP7];
                                int i90 = i89 + 2;
                                while (iP7 > 0) {
                                    iArr15[iP7 - 1] = i90 + 6;
                                    iArr15[iP7 - 2] = eVar3.P(i90 + 8);
                                    iP7 -= 3;
                                    iArr15[iP7] = eVar3.P(i90);
                                    i90 += 10;
                                }
                                iArr = iArr15;
                            } else {
                                iArr = null;
                            }
                            int iP8 = eVar3.P(i88);
                            int i91 = i88 + 2;
                            while (true) {
                                int i92 = iP8 - 1;
                                if (iP8 > 0) {
                                    int iP9 = eVar3.P(i91);
                                    int iP10 = eVar3.P(i91 + 2);
                                    String strO7 = eVar3.O(i91 + 4, cArr);
                                    String strO8 = eVar3.O(i91 + 6, cArr);
                                    int iP11 = eVar3.P(i91 + 8);
                                    int i93 = i91 + 10;
                                    if (iArr != null) {
                                        for (int i94 = i87; i94 < iArr.length; i94 += 3) {
                                            if (iArr[i94] == iP9 && iArr[i94 + 1] == iP11) {
                                                strO = eVar3.O(iArr[i94 + 2], cArr);
                                                i16 = iP10;
                                            }
                                        }
                                        i16 = iP10;
                                        strO = null;
                                    } else {
                                        i16 = iP10;
                                        strO = null;
                                    }
                                    sVar2.r(strO7, strO8, strO, rVarArr[iP9], rVarArr[i16 + iP9], iP11);
                                    sVar2 = sVar;
                                    eVar3 = eVar3;
                                    iP8 = i92;
                                    i91 = i93;
                                    i87 = 0;
                                }
                            }
                        }
                        e eVar4 = eVar3;
                        int i95 = 65;
                        int i96 = 64;
                        if (iArr13 != null) {
                            int length = iArr13.length;
                            int i97 = 0;
                            while (i97 < length) {
                                int i98 = iArr13[i97];
                                int iR = eVar4.r(i98);
                                if (iR == 64 || iR == i95) {
                                    int iM3 = eVar4.M(jVar, i98);
                                    i15 = i97;
                                    eVar4.x(sVar.s(jVar.f117473h, jVar.f117474i, jVar.f117475j, jVar.f117476k, jVar.f117477l, eVar4.O(iM3, cArr), true), iM3 + 2, true, cArr);
                                } else {
                                    i15 = i97;
                                }
                                i97 = i15 + 1;
                                i95 = 65;
                            }
                        }
                        if (iArr14 != null) {
                            int length2 = iArr14.length;
                            int i99 = 0;
                            while (i99 < length2) {
                                int i100 = iArr14[i99];
                                int iR2 = eVar4.r(i100);
                                if (iR2 == i96 || iR2 == 65) {
                                    int iM4 = eVar4.M(jVar, i100);
                                    eVar4.x(sVar.s(jVar.f117473h, jVar.f117474i, jVar.f117475j, jVar.f117476k, jVar.f117477l, eVar4.O(iM4, cArr), false), iM4 + 2, true, cArr);
                                }
                                i99++;
                                i96 = 64;
                            }
                        }
                        c cVar4 = cVar;
                        while (cVar4 != null) {
                            c cVar5 = cVar4.f117334c;
                            cVar4.f117334c = null;
                            sVar.d(cVar4);
                            cVar4 = cVar5;
                        }
                        sVar.u(i86, i85);
                        return;
                    }
                    String strO9 = eVar2.O(i45, cArr2);
                    int iZ7 = eVar2.z(i45 + 2);
                    int i101 = i45 + 6;
                    if ("LocalVariableTable".equals(strO9)) {
                        if ((jVar.f117467b & 2) == 0) {
                            int iP12 = eVar2.P(i101);
                            int i102 = i45 + 8;
                            while (true) {
                                int i103 = iP12 - 1;
                                if (iP12 > 0) {
                                    int iP13 = eVar2.P(i102);
                                    eVar2.e(iP13, rVarArr3);
                                    int i104 = i102;
                                    eVar2.e(eVar2.P(i104 + 2) + iP13, rVarArr3);
                                    i102 = i104 + 10;
                                    iP12 = i103;
                                } else {
                                    i48 = i101;
                                }
                            }
                        }
                    } else if ("LocalVariableTypeTable".equals(strO9)) {
                        i49 = i101;
                    } else if (!"LineNumberTable".equals(strO9)) {
                        if ("RuntimeVisibleTypeAnnotations".equals(strO9)) {
                            iArrN = eVar2.N(sVar3, jVar, i101, true);
                            eVar = eVar2;
                            rVarArr2 = rVarArr3;
                            b11 = b12;
                        } else if ("RuntimeInvisibleTypeAnnotations".equals(strO9)) {
                            iArrN2 = eVar2.N(sVar3, jVar, i101, false);
                        } else if ("StackMapTable".equals(strO9)) {
                            if ((jVar.f117467b & 4) == 0) {
                                i46 = i45 + 8;
                                i47 = i101 + iZ7;
                            }
                        } else if ("StackMap".equals(strO9)) {
                            if ((jVar.f117467b & 4) == 0) {
                                i46 = i45 + 8;
                                i47 = i101 + iZ7;
                                iArrN = iArr5;
                                b11 = b12;
                                z17 = false;
                            }
                            eVar = eVar2;
                            rVarArr2 = rVarArr3;
                        } else {
                            int[] iArr16 = iArr5;
                            b11 = b12;
                            c cVarP = eVar2.p(jVar.f117466a, strO9, i101, iZ7, cArr2, i10, rVarArr3);
                            eVar = eVar2;
                            rVarArr2 = rVarArr3;
                            cVarP.f117334c = cVar2;
                            cVar2 = cVarP;
                            iArrN = iArr16;
                        }
                        rVarArr3 = rVarArr2;
                        eVar2 = eVar;
                        b12 = b11;
                        sVar3 = sVar;
                        iArr5 = iArrN;
                        i45 = i101 + iZ7;
                        iP5 = i50;
                    } else if ((jVar.f117467b & 2) == 0) {
                        int iP14 = eVar2.P(i101);
                        int i105 = i45 + 8;
                        while (true) {
                            int i106 = iP14 - 1;
                            if (iP14 > 0) {
                                int iP15 = eVar2.P(i105);
                                int i107 = i105;
                                int iP16 = eVar2.P(i107 + 2);
                                eVar2.e(iP15, rVarArr3);
                                rVarArr3[iP15].c(iP16);
                                iP14 = i106;
                                i105 = i107 + 4;
                            }
                        }
                    }
                    iArrN = iArr5;
                    b11 = b12;
                    eVar = eVar2;
                    rVarArr2 = rVarArr3;
                    rVarArr3 = rVarArr2;
                    eVar2 = eVar;
                    b12 = b11;
                    sVar3 = sVar;
                    iArr5 = iArrN;
                    i45 = i101 + iZ7;
                    iP5 = i50;
                }
            }
        }
    }

    private h v(int i10, char[] cArr) {
        h hVar = this.f117381f[i10];
        if (hVar != null) {
            return hVar;
        }
        int[] iArr = this.f117379d;
        int i11 = iArr[i10];
        int i12 = iArr[P(i11 + 2)];
        String strO = O(i12, cArr);
        String strO2 = O(i12 + 2, cArr);
        int i13 = this.f117382g[P(i11)];
        p pVar = (p) u(P(i13), cArr);
        int iP = P(i13 + 2);
        Object[] objArr = new Object[iP];
        int i14 = i13 + 4;
        for (int i15 = 0; i15 < iP; i15++) {
            objArr[i15] = u(P(i14), cArr);
            i14 += 2;
        }
        h[] hVarArr = this.f117381f;
        h hVar2 = new h(strO, strO2, pVar, objArr);
        hVarArr[i10] = hVar2;
        return hVar2;
    }

    private int w(a aVar, int i10, String str, char[] cArr) {
        int i11 = 0;
        if (aVar == null) {
            int i12 = this.f117378c[i10] & 255;
            return i12 != 64 ? i12 != 91 ? i12 != 101 ? i10 + 3 : i10 + 5 : x(null, i10 + 1, false, cArr) : x(null, i10 + 3, true, cArr);
        }
        int i13 = i10 + 1;
        int i14 = this.f117378c[i10] & 255;
        if (i14 == 64) {
            return x(aVar.b(str, O(i13, cArr)), i10 + 3, true, cArr);
        }
        if (i14 != 70) {
            if (i14 == 83) {
                aVar.a(str, Short.valueOf((short) z(this.f117379d[P(i13)])));
                return i10 + 3;
            }
            if (i14 == 99) {
                aVar.a(str, b0.C(O(i13, cArr)));
                return i10 + 3;
            }
            if (i14 == 101) {
                aVar.e(str, O(i13, cArr), O(i10 + 3, cArr));
                return i10 + 5;
            }
            if (i14 == 115) {
                aVar.a(str, O(i13, cArr));
                return i10 + 3;
            }
            if (i14 != 73 && i14 != 74) {
                if (i14 == 90) {
                    aVar.a(str, z(this.f117379d[P(i13)]) == 0 ? Boolean.FALSE : Boolean.TRUE);
                    return i10 + 3;
                }
                if (i14 == 91) {
                    int iP = P(i13);
                    int i15 = i10 + 3;
                    if (iP == 0) {
                        return x(aVar.c(str), i10 + 1, false, cArr);
                    }
                    int i16 = this.f117378c[i15] & 255;
                    if (i16 == 70) {
                        float[] fArr = new float[iP];
                        while (i11 < iP) {
                            fArr[i11] = Float.intBitsToFloat(z(this.f117379d[P(i15 + 1)]));
                            i15 += 3;
                            i11++;
                        }
                        aVar.a(str, fArr);
                        return i15;
                    }
                    if (i16 == 83) {
                        short[] sArr = new short[iP];
                        while (i11 < iP) {
                            sArr[i11] = (short) z(this.f117379d[P(i15 + 1)]);
                            i15 += 3;
                            i11++;
                        }
                        aVar.a(str, sArr);
                        return i15;
                    }
                    if (i16 == 90) {
                        boolean[] zArr = new boolean[iP];
                        for (int i17 = 0; i17 < iP; i17++) {
                            zArr[i17] = z(this.f117379d[P(i15 + 1)]) != 0;
                            i15 += 3;
                        }
                        aVar.a(str, zArr);
                        return i15;
                    }
                    if (i16 == 73) {
                        int[] iArr = new int[iP];
                        while (i11 < iP) {
                            iArr[i11] = z(this.f117379d[P(i15 + 1)]);
                            i15 += 3;
                            i11++;
                        }
                        aVar.a(str, iArr);
                        return i15;
                    }
                    if (i16 == 74) {
                        long[] jArr = new long[iP];
                        while (i11 < iP) {
                            jArr[i11] = B(this.f117379d[P(i15 + 1)]);
                            i15 += 3;
                            i11++;
                        }
                        aVar.a(str, jArr);
                        return i15;
                    }
                    switch (i16) {
                        case 66:
                            byte[] bArr = new byte[iP];
                            while (i11 < iP) {
                                bArr[i11] = (byte) z(this.f117379d[P(i15 + 1)]);
                                i15 += 3;
                                i11++;
                            }
                            aVar.a(str, bArr);
                            return i15;
                        case 67:
                            char[] cArr2 = new char[iP];
                            while (i11 < iP) {
                                cArr2[i11] = (char) z(this.f117379d[P(i15 + 1)]);
                                i15 += 3;
                                i11++;
                            }
                            aVar.a(str, cArr2);
                            return i15;
                        case d0.f117360p /* 68 */:
                            double[] dArr = new double[iP];
                            while (i11 < iP) {
                                dArr[i11] = Double.longBitsToDouble(B(this.f117379d[P(i15 + 1)]));
                                i15 += 3;
                                i11++;
                            }
                            aVar.a(str, dArr);
                            return i15;
                        default:
                            return x(aVar.c(str), i10 + 1, false, cArr);
                    }
                }
                switch (i14) {
                    case 66:
                        aVar.a(str, Byte.valueOf((byte) z(this.f117379d[P(i13)])));
                        return i10 + 3;
                    case 67:
                        aVar.a(str, Character.valueOf((char) z(this.f117379d[P(i13)])));
                        return i10 + 3;
                    case d0.f117360p /* 68 */:
                        break;
                    default:
                        throw new IllegalArgumentException();
                }
            }
        }
        aVar.a(str, u(P(i13), cArr));
        return i10 + 3;
    }

    private int x(a aVar, int i10, boolean z10, char[] cArr) {
        int iP = P(i10);
        int iW = i10 + 2;
        if (!z10) {
            while (true) {
                int i11 = iP - 1;
                if (iP <= 0) {
                    break;
                }
                iW = w(aVar, iW, null, cArr);
                iP = i11;
            }
        } else {
            while (true) {
                int i12 = iP - 1;
                if (iP <= 0) {
                    break;
                }
                iW = w(aVar, iW + 2, O(iW, cArr), cArr);
                iP = i12;
            }
        }
        if (aVar != null) {
            aVar.d();
        }
        return iW;
    }

    private int y(f fVar, j jVar, int i10) {
        int i11;
        int i12;
        int i13;
        j jVar2 = jVar;
        char[] cArr = jVar2.f117468c;
        int iP = P(i10);
        String strO = O(i10 + 2, cArr);
        String strO2 = O(i10 + 4, cArr);
        int iP2 = P(i10 + 6);
        int i14 = i10 + 8;
        int i15 = iP;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        String strO3 = null;
        Object objU = null;
        c cVar = null;
        while (true) {
            int i20 = iP2 - 1;
            if (iP2 <= 0) {
                break;
            }
            int i21 = i16;
            String strO4 = O(i14, cArr);
            int iZ = z(i14 + 2);
            int i22 = i14 + 6;
            if ("ConstantValue".equals(strO4)) {
                int iP3 = P(i22);
                objU = iP3 == 0 ? null : u(iP3, cArr);
            } else if ("Signature".equals(strO4)) {
                strO3 = O(i22, cArr);
            } else {
                if ("Deprecated".equals(strO4)) {
                    i13 = 131072 | i15;
                } else if ("Synthetic".equals(strO4)) {
                    i13 = i15 | 4096;
                } else {
                    if ("RuntimeVisibleAnnotations".equals(strO4)) {
                        i16 = i22;
                        i11 = i16;
                        i22 = i17;
                        i12 = iZ;
                    } else {
                        if ("RuntimeVisibleTypeAnnotations".equals(strO4)) {
                            i11 = i22;
                            i18 = i11;
                        } else if ("RuntimeInvisibleAnnotations".equals(strO4)) {
                            i11 = i22;
                            i12 = iZ;
                            i16 = i21;
                        } else if ("RuntimeInvisibleTypeAnnotations".equals(strO4)) {
                            i11 = i22;
                            i19 = i11;
                        } else {
                            i11 = i22;
                            int i23 = i17;
                            i12 = iZ;
                            c cVarP = p(jVar2.f117466a, strO4, i11, i12, cArr, -1, null);
                            cVarP.f117334c = cVar;
                            cVar = cVarP;
                            i18 = i18;
                            i22 = i23;
                            i16 = i21;
                            i19 = i19;
                        }
                        i22 = i17;
                        i12 = iZ;
                        i16 = i21;
                    }
                    int i24 = i11 + i12;
                    jVar2 = jVar;
                    i17 = i22;
                    i14 = i24;
                    iP2 = i20;
                }
                i11 = i22;
                i15 = i13;
                i22 = i17;
                i12 = iZ;
                i16 = i21;
                int i242 = i11 + i12;
                jVar2 = jVar;
                i17 = i22;
                i14 = i242;
                iP2 = i20;
            }
            i11 = i22;
            i22 = i17;
            i12 = iZ;
            i16 = i21;
            int i2422 = i11 + i12;
            jVar2 = jVar;
            i17 = i22;
            i14 = i2422;
            iP2 = i20;
        }
        int i25 = i16;
        int i26 = i18;
        int i27 = i19;
        m mVarE = fVar.e(i15, strO, strO2, strO3, objU);
        if (mVarE == null) {
            return i14;
        }
        if (i25 != 0) {
            int iP4 = P(i25);
            int iX = i25 + 2;
            while (true) {
                int i28 = iP4 - 1;
                if (iP4 <= 0) {
                    break;
                }
                iX = x(mVarE.a(O(iX, cArr), true), iX + 2, true, cArr);
                iP4 = i28;
            }
        }
        if (i17 != 0) {
            int iP5 = P(i17);
            int iX2 = i17 + 2;
            while (true) {
                int i29 = iP5 - 1;
                if (iP5 <= 0) {
                    break;
                }
                iX2 = x(mVarE.a(O(iX2, cArr), false), iX2 + 2, true, cArr);
                iP5 = i29;
            }
        }
        if (i26 != 0) {
            int iP6 = P(i26);
            int iX3 = i26 + 2;
            while (true) {
                int i30 = iP6 - 1;
                if (iP6 <= 0) {
                    break;
                }
                int iM = M(jVar, iX3);
                iX3 = x(mVarE.d(jVar.f117473h, jVar.f117474i, O(iM, cArr), true), iM + 2, true, cArr);
                iP6 = i30;
            }
        }
        if (i27 != 0) {
            int iP7 = P(i27);
            int iX4 = i27 + 2;
            while (true) {
                int i31 = iP7 - 1;
                if (iP7 <= 0) {
                    break;
                }
                int iM2 = M(jVar, iX4);
                iX4 = x(mVarE.d(jVar.f117473h, jVar.f117474i, O(iM2, cArr), false), iM2 + 2, true, cArr);
                iP7 = i31;
            }
        }
        while (cVar != null) {
            c cVar2 = cVar.f117334c;
            cVar.f117334c = null;
            mVarE.b(cVar);
            cVar = cVar2;
        }
        mVarE.c();
        return i14;
    }

    protected r A(int i10, r[] rVarArr) {
        if (rVarArr[i10] == null) {
            rVarArr[i10] = new r();
        }
        return rVarArr[i10];
    }

    public long B(int i10) {
        return (((long) z(i10)) << 32) | (((long) z(i10 + 4)) & 4294967295L);
    }

    public String D(int i10, char[] cArr) {
        return L(i10, cArr);
    }

    public String F(int i10, char[] cArr) {
        return L(i10, cArr);
    }

    public short I(int i10) {
        byte[] bArr = this.f117378c;
        return (short) ((bArr[i10 + 1] & 255) | ((bArr[i10] & 255) << 8));
    }

    public String O(int i10, char[] cArr) {
        int iP = P(i10);
        if (i10 == 0 || iP == 0) {
            return null;
        }
        return R(iP, cArr);
    }

    public int P(int i10) {
        byte[] bArr = this.f117378c;
        return (bArr[i10 + 1] & 255) | ((bArr[i10] & 255) << 8);
    }

    final String R(int i10, char[] cArr) {
        String[] strArr = this.f117380e;
        String str = strArr[i10];
        if (str != null) {
            return str;
        }
        int i11 = this.f117379d[i10];
        String strQ = Q(i11 + 2, P(i11), cArr);
        strArr[i10] = strQ;
        return strQ;
    }

    public void a(f fVar, int i10) {
        b(fVar, new c[0], i10);
    }

    public void b(f fVar, c[] cVarArr, int i10) {
        j jVar;
        e eVar;
        j jVar2;
        String str;
        int i11;
        int i12;
        String strO;
        int i13;
        String str2;
        String str3;
        int i14;
        j jVar3 = new j();
        jVar3.f117466a = cVarArr;
        jVar3.f117467b = i10;
        char[] cArr = new char[this.f117383h];
        jVar3.f117468c = cArr;
        int i15 = this.f117377b;
        int iP = P(i15);
        String strS = s(i15 + 2, cArr);
        String strS2 = s(i15 + 4, cArr);
        int iP2 = P(i15 + 6);
        String[] strArr = new String[iP2];
        int i16 = i15 + 8;
        for (int i17 = 0; i17 < iP2; i17++) {
            strArr[i17] = s(i16, cArr);
            i16 += 2;
        }
        int i18 = i();
        int iP3 = P(i18 - 2);
        String str4 = null;
        String strQ = null;
        String strS3 = null;
        int i19 = 0;
        int i20 = 0;
        String strO2 = null;
        int i21 = 0;
        int i22 = 0;
        String strS4 = null;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        c cVar = null;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        while (iP3 > 0) {
            int i30 = i18;
            String strO3 = O(i30, cArr);
            int iZ = z(i30 + 2);
            String str5 = str4;
            int i31 = i30 + 6;
            String str6 = strQ;
            if ("SourceFile".equals(strO3)) {
                strO = O(i31, cArr);
                i14 = iP;
                i12 = i31;
                str2 = strS;
                strQ = str6;
                i13 = iZ;
                jVar2 = jVar3;
            } else {
                if ("InnerClasses".equals(strO3)) {
                    i14 = iP;
                    i12 = i31;
                    i28 = i12;
                } else if ("EnclosingMethod".equals(strO3)) {
                    i14 = iP;
                    i12 = i31;
                    i20 = i12;
                } else {
                    if ("NestHost".equals(strO3)) {
                        strS3 = s(i31, cArr);
                    } else if ("NestMembers".equals(strO3)) {
                        i14 = iP;
                        i12 = i31;
                        i26 = i12;
                    } else if ("PermittedSubclasses".equals(strO3)) {
                        i14 = iP;
                        i12 = i31;
                        i27 = i12;
                    } else if ("Signature".equals(strO3)) {
                        strO2 = O(i31, cArr);
                    } else if ("RuntimeVisibleAnnotations".equals(strO3)) {
                        i14 = iP;
                        i12 = i31;
                        i19 = i12;
                    } else if ("RuntimeVisibleTypeAnnotations".equals(strO3)) {
                        i14 = iP;
                        i12 = i31;
                        i24 = i12;
                    } else {
                        if ("Deprecated".equals(strO3)) {
                            i14 = 131072 | iP;
                        } else if ("Synthetic".equals(strO3)) {
                            i14 = iP | 4096;
                        } else if ("SourceDebugExtension".equals(strO3)) {
                            if (iZ > this.f117378c.length - i31) {
                                throw new IllegalArgumentException();
                            }
                            strQ = Q(i31, iZ, new char[iZ]);
                            i14 = iP;
                            i12 = i31;
                            jVar2 = jVar3;
                            strO = str5;
                            i13 = iZ;
                            str2 = strS;
                        } else if ("RuntimeInvisibleAnnotations".equals(strO3)) {
                            i14 = iP;
                            i12 = i31;
                            i23 = i12;
                        } else if ("RuntimeInvisibleTypeAnnotations".equals(strO3)) {
                            i14 = iP;
                            i12 = i31;
                            i25 = i12;
                        } else if ("Record".equals(strO3)) {
                            i14 = 65536 | iP;
                            i12 = i31;
                            i29 = i12;
                        } else if ("Module".equals(strO3)) {
                            i14 = iP;
                            i12 = i31;
                            i21 = i12;
                        } else if ("ModuleMainClass".equals(strO3)) {
                            strS4 = s(i31, cArr);
                        } else if ("ModulePackages".equals(strO3)) {
                            i14 = iP;
                            i12 = i31;
                            i22 = i12;
                        } else {
                            if ("BootstrapMethods".equals(strO3)) {
                                jVar2 = jVar3;
                                str = str6;
                                i11 = iP;
                                i12 = i31;
                                strO = str5;
                                i13 = iZ;
                                str2 = strS;
                                str3 = strS3;
                            } else {
                                jVar2 = jVar3;
                                str = str6;
                                strO = str5;
                                str2 = strS;
                                str3 = strS3;
                                i11 = iP;
                                i12 = i31;
                                i13 = iZ;
                                c cVarP = p(cVarArr, strO3, i12, i13, cArr, -1, null);
                                cVarP.f117334c = cVar;
                                cVar = cVarP;
                            }
                            strQ = str;
                            strS3 = str3;
                            i14 = i11;
                        }
                        i12 = i31;
                    }
                    i14 = iP;
                    i12 = i31;
                }
                strQ = str6;
                strO = str5;
                i13 = iZ;
                jVar2 = jVar3;
                str2 = strS;
            }
            int i32 = i12 + i13;
            iP3--;
            iP = i14;
            str4 = strO;
            jVar3 = jVar2;
            strS = str2;
            i18 = i32;
        }
        String str7 = str4;
        j jVar4 = jVar3;
        String str8 = strS;
        String str9 = strQ;
        String str10 = strS3;
        c cVar2 = cVar;
        fVar.a(z(this.f117379d[1] - 7), iP, str8, strO2, strS2, strArr);
        if ((i10 & 2) == 0 && (str7 != null || str9 != null)) {
            fVar.n(str7, str9);
        }
        if (i21 != 0) {
            jVar = jVar4;
            eVar = this;
            eVar.E(fVar, jVar, i21, i22, strS4);
        } else {
            jVar = jVar4;
            eVar = this;
        }
        if (str10 != null) {
            fVar.i(str10);
        }
        if (i20 != 0) {
            String strS5 = eVar.s(i20, cArr);
            int iP4 = eVar.P(i20 + 2);
            fVar.k(strS5, iP4 == 0 ? null : eVar.O(eVar.f117379d[iP4], cArr), iP4 == 0 ? null : eVar.O(eVar.f117379d[iP4] + 2, cArr));
        }
        if (i19 != 0) {
            int iP5 = eVar.P(i19);
            int iX = i19 + 2;
            while (true) {
                int i33 = iP5 - 1;
                if (iP5 <= 0) {
                    break;
                }
                iX = eVar.x(fVar.b(eVar.O(iX, cArr), true), iX + 2, true, cArr);
                iP5 = i33;
            }
        }
        int i34 = i23;
        if (i34 != 0) {
            int iP6 = eVar.P(i34);
            int iX2 = i34 + 2;
            while (true) {
                int i35 = iP6 - 1;
                if (iP6 <= 0) {
                    break;
                }
                iX2 = eVar.x(fVar.b(eVar.O(iX2, cArr), false), iX2 + 2, true, cArr);
                iP6 = i35;
            }
        }
        int i36 = i24;
        if (i36 != 0) {
            int iP7 = eVar.P(i36);
            int iX3 = i36 + 2;
            while (true) {
                int i37 = iP7 - 1;
                if (iP7 <= 0) {
                    break;
                }
                int iM = eVar.M(jVar, iX3);
                iX3 = eVar.x(fVar.o(jVar.f117473h, jVar.f117474i, eVar.O(iM, cArr), true), iM + 2, true, cArr);
                iP7 = i37;
            }
        }
        int i38 = i25;
        if (i38 != 0) {
            int iP8 = eVar.P(i38);
            int iX4 = i38 + 2;
            while (true) {
                int i39 = iP8 - 1;
                if (iP8 <= 0) {
                    break;
                }
                int iM2 = eVar.M(jVar, iX4);
                iX4 = eVar.x(fVar.o(jVar.f117473h, jVar.f117474i, eVar.O(iM2, cArr), false), iM2 + 2, true, cArr);
                iP8 = i39;
            }
        }
        while (cVar2 != null) {
            c cVar3 = cVar2.f117334c;
            cVar2.f117334c = null;
            fVar.c(cVar2);
            cVar2 = cVar3;
        }
        int i40 = i26;
        if (i40 != 0) {
            int iP9 = eVar.P(i40);
            int i41 = i40 + 2;
            while (true) {
                int i42 = iP9 - 1;
                if (iP9 <= 0) {
                    break;
                }
                fVar.j(eVar.s(i41, cArr));
                i41 += 2;
                iP9 = i42;
            }
        }
        int i43 = i27;
        if (i43 != 0) {
            int iP10 = eVar.P(i43);
            int i44 = i43 + 2;
            while (true) {
                int i45 = iP10 - 1;
                if (iP10 <= 0) {
                    break;
                }
                fVar.l(eVar.s(i44, cArr));
                i44 += 2;
                iP10 = i45;
            }
        }
        int i46 = i28;
        if (i46 != 0) {
            int iP11 = eVar.P(i46);
            int i47 = i46 + 2;
            while (true) {
                int i48 = iP11 - 1;
                if (iP11 <= 0) {
                    break;
                }
                fVar.f(eVar.s(i47, cArr), eVar.s(i47 + 2, cArr), eVar.O(i47 + 4, cArr), eVar.P(i47 + 6));
                i47 += 8;
                iP11 = i48;
            }
        }
        int i49 = i29;
        if (i49 != 0) {
            int iP12 = eVar.P(i49);
            int iH = i49 + 2;
            while (true) {
                int i50 = iP12 - 1;
                if (iP12 <= 0) {
                    break;
                }
                iH = eVar.H(fVar, jVar, iH);
                iP12 = i50;
            }
        }
        int iP13 = eVar.P(i16);
        int iY = i16 + 2;
        while (true) {
            int i51 = iP13 - 1;
            if (iP13 <= 0) {
                break;
            }
            iY = eVar.y(fVar, jVar, iY);
            iP13 = i51;
        }
        int iP14 = eVar.P(iY);
        int iC = iY + 2;
        while (true) {
            int i52 = iP14 - 1;
            if (iP14 <= 0) {
                fVar.d();
                return;
            } else {
                iC = eVar.C(fVar, jVar, iC);
                iP14 = i52;
            }
        }
    }

    public int g() {
        return P(this.f117377b);
    }

    public String h() {
        return s(this.f117377b + 2, new char[this.f117383h]);
    }

    final int i() {
        int i10 = this.f117377b;
        int iP = (P(i10 + 6) * 2) + i10 + 8;
        int iP2 = P(iP);
        int iZ = iP + 2;
        while (true) {
            int i11 = iP2 - 1;
            if (iP2 <= 0) {
                break;
            }
            int iP3 = P(iZ + 6);
            iZ += 8;
            while (true) {
                int i12 = iP3 - 1;
                if (iP3 > 0) {
                    iZ += z(iZ + 2) + 6;
                    iP3 = i12;
                }
            }
            iP2 = i11;
        }
        int iP4 = P(iZ);
        int iZ2 = iZ + 2;
        while (true) {
            int i13 = iP4 - 1;
            if (iP4 <= 0) {
                return iZ2 + 2;
            }
            int iP5 = P(iZ2 + 6);
            iZ2 += 8;
            while (true) {
                int i14 = iP5 - 1;
                if (iP5 > 0) {
                    iZ2 += z(iZ2 + 2) + 6;
                    iP5 = i14;
                }
            }
            iP4 = i13;
        }
    }

    public String[] j() {
        int i10 = this.f117377b + 6;
        int iP = P(i10);
        String[] strArr = new String[iP];
        if (iP > 0) {
            char[] cArr = new char[this.f117383h];
            for (int i11 = 0; i11 < iP; i11++) {
                i10 += 2;
                strArr[i11] = s(i10, cArr);
            }
        }
        return strArr;
    }

    public int k(int i10) {
        return this.f117379d[i10];
    }

    public int l() {
        return this.f117379d.length;
    }

    public int m() {
        return this.f117383h;
    }

    public String n() {
        return s(this.f117377b + 4, new char[this.f117383h]);
    }

    public int r(int i10) {
        return this.f117378c[i10] & 255;
    }

    public String s(int i10, char[] cArr) {
        return L(i10, cArr);
    }

    public Object u(int i10, char[] cArr) {
        int i11 = this.f117379d[i10];
        byte b10 = this.f117378c[i11 - 1];
        switch (b10) {
            case 3:
                return Integer.valueOf(z(i11));
            case 4:
                return Float.valueOf(Float.intBitsToFloat(z(i11)));
            case 5:
                return Long.valueOf(B(i11));
            case 6:
                return Double.valueOf(Double.longBitsToDouble(B(i11)));
            case 7:
                return b0.t(O(i11, cArr));
            case 8:
                return O(i11, cArr);
            default:
                switch (b10) {
                    case 15:
                        int iR = r(i11);
                        int i12 = this.f117379d[P(i11 + 1)];
                        int i13 = this.f117379d[P(i12 + 2)];
                        return new p(iR, s(i12, cArr), O(i13, cArr), O(i13 + 2, cArr), this.f117378c[i12 - 1] == 11);
                    case 16:
                        return b0.r(O(i11, cArr));
                    case 17:
                        return v(i10, cArr);
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    public int z(int i10) {
        byte[] bArr = this.f117378c;
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public e(byte[] bArr, int i10, int i11) {
        this(bArr, i10, true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060 A[PHI: r8
      0x0060: PHI (r8v3 int) = (r8v0 int), (r8v1 int), (r8v4 int) binds: [B:12:0x004f, B:22:0x006c, B:18:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    e(byte[] bArr, int i10, boolean z10) {
        this.f117378c = bArr;
        this.f117376a = bArr;
        if (z10) {
            int i11 = i10 + 6;
            if (I(i11) > 63) {
                throw new IllegalArgumentException("Unsupported class file major version " + ((int) I(i11)));
            }
        }
        int iP = P(i10 + 8);
        this.f117379d = new int[iP];
        this.f117380e = new String[iP];
        int i12 = i10 + 10;
        int i13 = 0;
        boolean z11 = false;
        boolean z12 = false;
        int i14 = 1;
        while (i14 < iP) {
            int i15 = i14 + 1;
            int i16 = i12 + 1;
            this.f117379d[i14] = i16;
            int iP2 = 3;
            switch (bArr[i12]) {
                case 1:
                    iP2 = 3 + P(i16);
                    if (iP2 > i13) {
                        i14 = i15;
                        i13 = iP2;
                    } else {
                        i14 = i15;
                    }
                    i12 += iP2;
                    break;
                case 2:
                case 13:
                case 14:
                default:
                    throw new IllegalArgumentException();
                case 3:
                case 4:
                case 9:
                case 10:
                case 11:
                case 12:
                    i14 = i15;
                    iP2 = 5;
                    i12 += iP2;
                    break;
                case 5:
                case 6:
                    i14 += 2;
                    iP2 = 9;
                    i12 += iP2;
                    break;
                case 7:
                case 8:
                case 16:
                case 19:
                case 20:
                    break;
                case 15:
                    iP2 = 4;
                    i14 = i15;
                    i12 += iP2;
                    break;
                case 17:
                    z11 = true;
                    z12 = true;
                    i14 = i15;
                    iP2 = 5;
                    i12 += iP2;
                    break;
                case 18:
                    z12 = true;
                    i14 = i15;
                    iP2 = 5;
                    i12 += iP2;
                    break;
            }
        }
        this.f117383h = i13;
        this.f117377b = i12;
        this.f117381f = z11 ? new h[iP] : null;
        this.f117382g = z12 ? q(i13) : null;
    }

    public e(InputStream inputStream) throws IOException {
        this(K(inputStream, false));
    }

    public e(String str) throws IOException {
        this(K(ClassLoader.getSystemResourceAsStream(str.replace(org.apache.commons.io.j.f116242a, '/') + ".class"), true));
    }
}