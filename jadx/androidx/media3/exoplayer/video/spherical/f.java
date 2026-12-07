package androidx.media3.exoplayer.video.spherical;

import androidx.annotation.q0;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.exoplayer.video.spherical.e;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: ProjectionDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f54913a = 2037673328;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f54914b = 1836279920;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f54915c = 1918990112;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f54916d = 1684433976;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f54917e = 1835365224;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f54918f = 1886547818;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f54919g = 10000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f54920h = 32000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f54921i = 128000;

    private f() {
    }

    @q0
    public static e a(byte[] bArr, int i10) {
        ArrayList<e.b> arrayListF;
        s0 s0Var = new s0(bArr);
        try {
            arrayListF = c(s0Var) ? f(s0Var) : e(s0Var);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListF = null;
        }
        if (arrayListF == null) {
            return null;
        }
        int size = arrayListF.size();
        if (size == 1) {
            e.b bVar = arrayListF.get(0);
            return new e(bVar, bVar, i10);
        }
        if (size != 2) {
            return null;
        }
        return new e(arrayListF.get(0), arrayListF.get(1), i10);
    }

    private static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >> 1);
    }

    private static boolean c(s0 s0Var) {
        s0Var.l0(4);
        int iB = s0Var.B();
        s0Var.j0(0);
        return iB == f54918f;
    }

    @q0
    private static e.b d(s0 s0Var) {
        int iB = s0Var.B();
        e.b bVar = null;
        if (iB > 10000) {
            return null;
        }
        float[] fArr = new float[iB];
        for (int i10 = 0; i10 < iB; i10++) {
            fArr[i10] = s0Var.A();
        }
        int iB2 = s0Var.B();
        if (iB2 > f54920h) {
            return null;
        }
        double d10 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iB) * 2.0d) / dLog);
        byte[] bArrF = s0Var.f();
        r0 r0Var = new r0(bArrF, bArrF.length);
        int i11 = 8;
        r0Var.q(s0Var.g() * 8);
        float[] fArr2 = new float[iB2 * 5];
        int[] iArr = new int[5];
        int i12 = 0;
        int i13 = 0;
        while (i12 < iB2) {
            e.b bVar2 = bVar;
            int i14 = 0;
            while (i14 < 5) {
                int iB3 = iArr[i14] + b(r0Var.h(iCeil));
                if (iB3 >= iB || iB3 < 0) {
                    return bVar2;
                }
                fArr2[i13] = fArr[iB3];
                iArr[i14] = iB3;
                i14++;
                i13++;
            }
            i12++;
            bVar = bVar2;
        }
        e.b bVar3 = bVar;
        r0Var.q((r0Var.e() + 7) & (-8));
        int i15 = 32;
        int iH = r0Var.h(32);
        e.c[] cVarArr = new e.c[iH];
        int i16 = 0;
        while (i16 < iH) {
            int iH2 = r0Var.h(i11);
            int iH3 = r0Var.h(i11);
            int iH4 = r0Var.h(i15);
            if (iH4 > f54921i) {
                return bVar3;
            }
            int i17 = iH;
            int iCeil2 = (int) Math.ceil(Math.log(((double) iB2) * d10) / dLog);
            float[] fArr3 = new float[iH4 * 3];
            float[] fArr4 = new float[iH4 * 2];
            int i18 = 0;
            int i19 = 0;
            while (i18 < iH4) {
                int iB4 = i19 + b(r0Var.h(iCeil2));
                if (iB4 < 0 || iB4 >= iB2) {
                    return bVar3;
                }
                int i20 = i18 * 3;
                int i21 = iB4 * 5;
                fArr3[i20] = fArr2[i21];
                fArr3[i20 + 1] = fArr2[i21 + 1];
                fArr3[i20 + 2] = fArr2[i21 + 2];
                int i22 = i18 * 2;
                fArr4[i22] = fArr2[i21 + 3];
                fArr4[i22 + 1] = fArr2[i21 + 4];
                i18++;
                i19 = iB4;
            }
            cVarArr[i16] = new e.c(iH2, fArr3, fArr4, iH3);
            i16++;
            iH = i17;
            i15 = 32;
            d10 = 2.0d;
            i11 = 8;
        }
        return new e.b(cVarArr);
    }

    @q0
    private static ArrayList<e.b> e(s0 s0Var) {
        if (s0Var.U() != 0) {
            return null;
        }
        s0Var.l0(7);
        int iB = s0Var.B();
        if (iB == f54916d) {
            s0 s0Var2 = new s0();
            Inflater inflater = new Inflater(true);
            try {
                if (!r1.j1(s0Var, s0Var2, inflater)) {
                    return null;
                }
                inflater.end();
                s0Var = s0Var2;
            } finally {
                inflater.end();
            }
        } else if (iB != f54915c) {
            return null;
        }
        return g(s0Var);
    }

    @q0
    private static ArrayList<e.b> f(s0 s0Var) {
        int iB;
        s0Var.l0(8);
        int iG = s0Var.g();
        int iJ = s0Var.j();
        while (iG < iJ && (iB = s0Var.B() + iG) > iG && iB <= iJ) {
            int iB2 = s0Var.B();
            if (iB2 == f54913a || iB2 == f54914b) {
                s0Var.i0(iB);
                return e(s0Var);
            }
            s0Var.j0(iB);
            iG = iB;
        }
        return null;
    }

    @q0
    private static ArrayList<e.b> g(s0 s0Var) {
        ArrayList<e.b> arrayList = new ArrayList<>();
        int iG = s0Var.g();
        int iJ = s0Var.j();
        while (iG < iJ) {
            int iB = s0Var.B() + iG;
            if (iB <= iG || iB > iJ) {
                return null;
            }
            if (s0Var.B() == f54917e) {
                e.b bVarD = d(s0Var);
                if (bVarD == null) {
                    return null;
                }
                arrayList.add(bVarD);
            }
            s0Var.j0(iB);
            iG = iB;
        }
        return arrayList;
    }
}