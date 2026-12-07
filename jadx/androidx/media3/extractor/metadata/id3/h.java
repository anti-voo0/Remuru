package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import com.google.common.collect.k6;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: Id3Decoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h extends androidx.media3.extractor.metadata.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f55657d = 4801587;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f55658e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f55659f = 128;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f55660g = 64;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f55661h = 32;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f55662i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f55663j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f55664k = 64;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f55665l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f55666m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f55667n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f55668o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f55669p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f55670q = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final a f55671a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f55656c = "Id3Decoder";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f55655b = new g();

    /* JADX INFO: compiled from: Id3Decoder.java */
    public interface a {
        boolean a(int i10, int i11, int i12, int i13, int i14);
    }

    /* JADX INFO: compiled from: Id3Decoder.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f55672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f55673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f55674c;

        public b(int i10, boolean z10, int i11) {
            this.f55672a = i10;
            this.f55673b = z10;
            this.f55674c = i11;
        }
    }

    public h(@q0 a aVar) {
        this.f55671a = aVar;
    }

    private static /* synthetic */ boolean A(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    private static int B(s0 s0Var, int i10) {
        byte[] bArrF = s0Var.f();
        int iG = s0Var.g();
        int i11 = iG;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iG + i10) {
                return i10;
            }
            if ((bArrF[i11] & 255) == 255 && bArrF[i12] == 0) {
                System.arraycopy(bArrF, i11 + 2, bArrF, i12, (i10 - (i11 - iG)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[PHI: r3
      0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean C(s0 s0Var, int i10, int i11, boolean z10) {
        int iX;
        long jX;
        int iC0;
        int i12;
        int iG = s0Var.g();
        while (true) {
            try {
                boolean z11 = true;
                if (s0Var.a() < i11) {
                    s0Var.j0(iG);
                    return true;
                }
                if (i10 >= 3) {
                    iX = s0Var.B();
                    jX = s0Var.W();
                    iC0 = s0Var.c0();
                } else {
                    iX = s0Var.X();
                    jX = s0Var.X();
                    iC0 = 0;
                }
                if (iX == 0 && jX == 0 && iC0 == 0) {
                    s0Var.j0(iG);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jX) != 0) {
                        s0Var.j0(iG);
                        return false;
                    }
                    jX = (((jX >> 24) & 255) << 21) | (jX & 255) | (((jX >> 8) & 255) << 7) | (((jX >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iC0 & 64) != 0 ? 1 : 0;
                    if ((iC0 & 1) == 0) {
                        z11 = false;
                    }
                } else if (i10 == 3) {
                    i12 = (iC0 & 32) != 0 ? 1 : 0;
                    if ((iC0 & 128) == 0) {
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jX < i12) {
                    s0Var.j0(iG);
                    return false;
                }
                if (s0Var.a() < jX) {
                    s0Var.j0(iG);
                    return false;
                }
                s0Var.l0((int) jX);
            } catch (Throwable th) {
                s0Var.j0(iG);
                throw th;
            }
        }
    }

    public static /* synthetic */ boolean c(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    private static byte[] d(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? r1.f48988f : Arrays.copyOfRange(bArr, i10, i11);
    }

    private static androidx.media3.extractor.metadata.id3.a f(s0 s0Var, int i10, int i11) {
        int iZ;
        String strConcat;
        int iU = s0Var.U();
        Charset charsetW = w(iU);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        s0Var.w(bArr, 0, i12);
        if (i11 == 2) {
            strConcat = "image/" + com.google.common.base.c.g(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iZ = 2;
        } else {
            iZ = z(bArr, 0);
            String strG = com.google.common.base.c.g(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1));
            strConcat = strG.indexOf(47) == -1 ? "image/".concat(strG) : strG;
        }
        int i13 = bArr[iZ + 1] & 255;
        int i14 = iZ + 2;
        int iY = y(bArr, i14, iU);
        return new androidx.media3.extractor.metadata.id3.a(strConcat, new String(bArr, i14, iY - i14, charsetW), i13, d(bArr, iY + v(iU), i12));
    }

    private static androidx.media3.extractor.metadata.id3.b g(s0 s0Var, int i10, String str) {
        byte[] bArr = new byte[i10];
        s0Var.w(bArr, 0, i10);
        return new androidx.media3.extractor.metadata.id3.b(str, bArr);
    }

    private static c h(s0 s0Var, int i10, int i11, boolean z10, int i12, @q0 a aVar) throws Throwable {
        int iG = s0Var.g();
        int iZ = z(s0Var.f(), iG);
        String str = new String(s0Var.f(), iG, iZ - iG, StandardCharsets.ISO_8859_1);
        s0Var.j0(iZ + 1);
        int iB = s0Var.B();
        int iB2 = s0Var.B();
        long jW = s0Var.W();
        if (jW == 4294967295L) {
            jW = -1;
        }
        long jW2 = s0Var.W();
        long j10 = jW2 == 4294967295L ? -1L : jW2;
        ArrayList arrayList = new ArrayList();
        int i13 = iG + i10;
        while (s0Var.g() < i13) {
            i iVarK = k(i11, s0Var, z10, i12, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new c(str, iB, iB2, jW, j10, (i[]) arrayList.toArray(new i[0]));
    }

    private static d i(s0 s0Var, int i10, int i11, boolean z10, int i12, @q0 a aVar) throws Throwable {
        int iG = s0Var.g();
        int iZ = z(s0Var.f(), iG);
        String str = new String(s0Var.f(), iG, iZ - iG, StandardCharsets.ISO_8859_1);
        s0Var.j0(iZ + 1);
        int iU = s0Var.U();
        boolean z11 = (iU & 2) != 0;
        boolean z12 = (iU & 1) != 0;
        int iU2 = s0Var.U();
        String[] strArr = new String[iU2];
        for (int i13 = 0; i13 < iU2; i13++) {
            int iG2 = s0Var.g();
            int iZ2 = z(s0Var.f(), iG2);
            strArr[i13] = new String(s0Var.f(), iG2, iZ2 - iG2, StandardCharsets.ISO_8859_1);
            s0Var.j0(iZ2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = iG + i10;
        while (s0Var.g() < i14) {
            i iVarK = k(i11, s0Var, z10, i12, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new d(str, z11, z12, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    @q0
    private static e j(s0 s0Var, int i10) {
        if (i10 < 4) {
            return null;
        }
        int iU = s0Var.U();
        Charset charsetW = w(iU);
        byte[] bArr = new byte[3];
        s0Var.w(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        s0Var.w(bArr2, 0, i11);
        int iY = y(bArr2, 0, iU);
        String str2 = new String(bArr2, 0, iY, charsetW);
        int iV = iY + v(iU);
        return new e(str, str2, p(bArr2, iV, y(bArr2, iV, iU), charsetW));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x024b  */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [androidx.media3.extractor.metadata.id3.i] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.media3.common.util.s0] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [androidx.media3.common.util.s0] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [androidx.media3.common.util.s0] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static i k(int i10, s0 s0Var, boolean z10, int i11, @q0 a aVar) throws Throwable {
        int iY;
        int i12;
        ?? r12;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        ?? r92;
        int i13;
        int i14;
        ?? r13;
        Throwable th;
        ?? r14;
        ?? r122;
        ?? r93;
        ?? r94;
        g1.a aVarH;
        int i15 = i10;
        int iU = s0Var.U();
        int iU2 = s0Var.U();
        int iU3 = s0Var.U();
        int iU4 = i15 >= 3 ? s0Var.U() : 0;
        if (i15 == 4) {
            iY = s0Var.Y();
            if (!z10) {
                iY = (((iY >> 24) & 255) << 21) | (iY & 255) | (((iY >> 8) & 255) << 7) | (((iY >> 16) & 255) << 14);
            }
        } else {
            iY = i15 == 3 ? s0Var.Y() : s0Var.X();
        }
        int iB = iY;
        int iC0 = i15 >= 3 ? s0Var.c0() : 0;
        if (iU == 0 && iU2 == 0 && iU3 == 0 && iU4 == 0 && iB == 0 && iC0 == 0) {
            s0Var.j0(s0Var.j());
            return null;
        }
        int iG = s0Var.g() + iB;
        if (iG > s0Var.j()) {
            c0.n("Id3Decoder", "Frame size exceeds remaining tag data");
            s0Var.j0(s0Var.j());
            return null;
        }
        if (aVar != null) {
            boolean zA = aVar.a(i15, iU, iU2, iU3, iU4);
            i15 = i15;
            r12 = iU;
            i12 = iU2;
            if (!zA) {
                s0Var.j0(iG);
                return null;
            }
        } else {
            i12 = iU2;
            r12 = iU;
        }
        if (i15 == 3) {
            z11 = (iC0 & 128) != 0;
            boolean z15 = (iC0 & 64) != 0;
            z14 = false;
            z = z11;
            z12 = (iC0 & 32) != 0;
            z13 = z15;
        } else if (i15 == 4) {
            boolean z16 = (iC0 & 64) != 0;
            boolean z17 = (iC0 & 8) != 0;
            boolean z18 = (iC0 & 4) != 0;
            boolean z19 = (iC0 & 2) != 0;
            z = (iC0 & 1) != 0;
            z12 = z16;
            z11 = z;
            z = z17;
            z13 = z18;
            z14 = z19;
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if (z || z13) {
            c0.n("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            s0Var.j0(iG);
            return null;
        }
        if (z12) {
            iB--;
            s0Var.l0(1);
        }
        if (z11) {
            iB -= 4;
            s0Var.l0(4);
        }
        if (z14) {
            iB = B(s0Var, iB);
        }
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
                r14 = s0Var;
            }
        } catch (Exception e10) {
            e = e10;
            int i16 = iB;
            iB = i12;
            i12 = i16;
            r92 = r12;
            i13 = iU3;
            i14 = iU4;
            r13 = s0Var;
            th = null;
            r13.j0(iG);
            r122 = th;
            r93 = r92;
            if (r122 == 0) {
            }
            return r122;
        } catch (OutOfMemoryError e11) {
            e = e11;
            int i162 = iB;
            iB = i12;
            i12 = i162;
            r92 = r12;
            i13 = iU3;
            i14 = iU4;
            r13 = s0Var;
            th = null;
            r13.j0(iG);
            r122 = th;
            r93 = r92;
            if (r122 == 0) {
            }
            return r122;
        }
        if (r12 == 84 && i12 == 88 && iU3 == 88 && (i15 == 2 || iU4 == 88)) {
            aVarH = s(s0Var, iB);
        } else if (r12 == 84) {
            aVarH = q(s0Var, iB, x(i15, r12, i12, iU3, iU4));
        } else if (r12 == 87 && i12 == 88 && iU3 == 88 && (i15 == 2 || iU4 == 88)) {
            aVarH = u(s0Var, iB);
        } else if (r12 == 87) {
            aVarH = t(s0Var, iB, x(i15, r12, i12, iU3, iU4));
        } else if (r12 == 80 && i12 == 82 && iU3 == 73 && iU4 == 86) {
            aVarH = o(s0Var, iB);
        } else {
            if (r12 != 71 || i12 != 69 || iU3 != 79 || (iU4 != 66 && i15 != 2)) {
                th = null;
                try {
                } catch (Exception e12) {
                    e = e12;
                    int i17 = iB;
                    iB = i12;
                    i12 = i17;
                    r92 = r12;
                    i13 = iU3;
                    i14 = iU4;
                    r13 = s0Var;
                    r13.j0(iG);
                    r122 = th;
                    r93 = r92;
                    if (r122 == 0) {
                    }
                    return r122;
                } catch (OutOfMemoryError e13) {
                    e = e13;
                    int i172 = iB;
                    iB = i12;
                    i12 = i172;
                    r92 = r12;
                    i13 = iU3;
                    i14 = iU4;
                    r13 = s0Var;
                    r13.j0(iG);
                    r122 = th;
                    r93 = r92;
                    if (r122 == 0) {
                    }
                    return r122;
                }
                if (i15 != 2 ? r12 == 65 && i12 == 80 && iU3 == 73 && iU4 == 67 : r12 == 80 && i12 == 73 && iU3 == 67) {
                    aVarH = f(s0Var, iB, i15);
                } else {
                    if (r12 != 67 || i12 != 79 || iU3 != 77 || (iU4 != 77 && i15 != 2)) {
                        if (r12 == 67 && i12 == 72 && iU3 == 65 && iU4 == 80) {
                            int i18 = iB;
                            iB = i12;
                            i12 = i18;
                            r94 = r12;
                            i13 = iU3;
                            i14 = iU4;
                            try {
                                aVarH = h(s0Var, i12, i15, z10, i11, aVar);
                                i15 = i10;
                                r12 = s0Var;
                                r12.j0(iG);
                                r122 = aVarH;
                                e = th;
                                r93 = r94;
                            } catch (Exception e14) {
                                e = e14;
                                i15 = i10;
                                r13 = s0Var;
                                r92 = r94;
                                r13.j0(iG);
                                r122 = th;
                                r93 = r92;
                            } catch (OutOfMemoryError e15) {
                                e = e15;
                                i15 = i10;
                                r13 = s0Var;
                                r92 = r94;
                                r13.j0(iG);
                                r122 = th;
                                r93 = r92;
                            } catch (Throwable th3) {
                                th = th3;
                                r14 = s0Var;
                                r14.j0(iG);
                                throw th;
                            }
                        } else {
                            int i19 = iB;
                            iB = i12;
                            i12 = i19;
                            r94 = r12;
                            i13 = iU3;
                            i14 = iU4;
                            try {
                                if (r94 == 67 && iB == 84 && i13 == 79 && i14 == 67) {
                                    i15 = i10;
                                    s0 s0Var2 = s0Var;
                                    aVarH = i(s0Var2, i12, i15, z10, i11, aVar);
                                    r12 = s0Var2;
                                } else {
                                    i15 = i10;
                                    s0 s0Var3 = s0Var;
                                    if (r94 == 77 && iB == 76 && i13 == 76 && i14 == 84) {
                                        aVarH = n(s0Var3, i12);
                                        r12 = s0Var3;
                                    } else {
                                        aVarH = g(s0Var3, i12, x(i15, r94 == true ? 1 : 0, iB, i13, i14));
                                        r12 = s0Var3;
                                    }
                                }
                                r12.j0(iG);
                                r122 = aVarH;
                                e = th;
                                r93 = r94;
                            } catch (Exception e16) {
                                e = e16;
                                r13 = r12;
                                r92 = r94;
                                r13.j0(iG);
                                r122 = th;
                                r93 = r92;
                            } catch (OutOfMemoryError e17) {
                                e = e17;
                                r13 = r12;
                                r92 = r94;
                                r13.j0(iG);
                                r122 = th;
                                r93 = r92;
                            } catch (Throwable th4) {
                                th = th4;
                                r14 = r12;
                                r14.j0(iG);
                                throw th;
                            }
                        }
                        if (r122 == 0) {
                            c0.o("Id3Decoder", "Failed to decode frame: id=" + x(i15, r93, iB, i13, i14) + ", frameSize=" + i12, e);
                        }
                        return r122;
                    }
                    aVarH = j(s0Var, iB);
                }
                int i20 = iB;
                iB = i12;
                i12 = i20;
                r94 = r12;
                i13 = iU3;
                i14 = iU4;
                r12 = s0Var;
                r12.j0(iG);
                r122 = aVarH;
                e = th;
                r93 = r94;
                if (r122 == 0) {
                }
                return r122;
            }
            aVarH = l(s0Var, iB);
        }
        int i21 = iB;
        iB = i12;
        i12 = i21;
        r94 = r12;
        i13 = iU3;
        i14 = iU4;
        r12 = s0Var;
        th = null;
        r12.j0(iG);
        r122 = aVarH;
        e = th;
        r93 = r94;
        if (r122 == 0) {
        }
        return r122;
    }

    private static f l(s0 s0Var, int i10) {
        int iU = s0Var.U();
        Charset charsetW = w(iU);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        s0Var.w(bArr, 0, i11);
        int iZ = z(bArr, 0);
        String strX = androidx.media3.common.h1.x(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1));
        int i12 = iZ + 1;
        int iY = y(bArr, i12, iU);
        String strP = p(bArr, i12, iY, charsetW);
        int iV = iY + v(iU);
        int iY2 = y(bArr, iV, iU);
        return new f(strX, strP, p(bArr, iV, iY2, charsetW), d(bArr, iY2 + v(iU), i11));
    }

    @q0
    private static b m(s0 s0Var) {
        if (s0Var.a() < 10) {
            c0.n("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iX = s0Var.X();
        if (iX != 4801587) {
            c0.n("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iX))));
            return null;
        }
        int iU = s0Var.U();
        s0Var.l0(1);
        int iU2 = s0Var.U();
        int iT = s0Var.T();
        if (iU == 2) {
            if ((iU2 & 64) != 0) {
                c0.n("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iU == 3) {
            if ((iU2 & 64) != 0) {
                int iB = s0Var.B();
                s0Var.l0(iB);
                iT -= iB + 4;
            }
        } else {
            if (iU != 4) {
                androidx.media3.common.audio.g.a("Skipped ID3 tag with unsupported majorVersion=", iU, "Id3Decoder");
                return null;
            }
            if ((iU2 & 64) != 0) {
                int iT2 = s0Var.T();
                s0Var.l0(iT2 - 4);
                iT -= iT2;
            }
            if ((iU2 & 16) != 0) {
                iT -= 10;
            }
        }
        return new b(iU, iU < 4 && (iU2 & 128) != 0, iT);
    }

    private static l n(s0 s0Var, int i10) {
        int iC0 = s0Var.c0();
        int iX = s0Var.X();
        int iX2 = s0Var.X();
        int iU = s0Var.U();
        int iU2 = s0Var.U();
        r0 r0Var = new r0();
        r0Var.n(s0Var);
        int i11 = ((i10 - 10) * 8) / (iU + iU2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iH = r0Var.h(iU);
            int iH2 = r0Var.h(iU2);
            iArr[i12] = iH;
            iArr2[i12] = iH2;
        }
        return new l(iC0, iX, iX2, iArr, iArr2);
    }

    private static m o(s0 s0Var, int i10) {
        byte[] bArr = new byte[i10];
        s0Var.w(bArr, 0, i10);
        int iZ = z(bArr, 0);
        return new m(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1), d(bArr, iZ + 1, i10));
    }

    private static String p(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    @q0
    private static n q(s0 s0Var, int i10, String str) {
        if (i10 < 1) {
            return null;
        }
        int iU = s0Var.U();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        s0Var.w(bArr, 0, i11);
        return new n(str, (String) null, r(bArr, iU, 0));
    }

    private static k6<String> r(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return k6.J("");
        }
        k6.a aVarS = k6.s();
        int iY = y(bArr, i11, i10);
        while (i11 < iY) {
            aVarS.j(new String(bArr, i11, iY - i11, w(i10)));
            i11 = v(i10) + iY;
            iY = y(bArr, i11, i10);
        }
        k6<String> k6VarE = aVarS.e();
        return k6VarE.isEmpty() ? k6.J("") : k6VarE;
    }

    @q0
    private static n s(s0 s0Var, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iU = s0Var.U();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        s0Var.w(bArr, 0, i11);
        int iY = y(bArr, 0, iU);
        return new n("TXXX", new String(bArr, 0, iY, w(iU)), r(bArr, iU, iY + v(iU)));
    }

    private static o t(s0 s0Var, int i10, String str) {
        byte[] bArr = new byte[i10];
        s0Var.w(bArr, 0, i10);
        return new o(str, null, new String(bArr, 0, z(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    @q0
    private static o u(s0 s0Var, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iU = s0Var.U();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        s0Var.w(bArr, 0, i11);
        int iY = y(bArr, 0, iU);
        String str = new String(bArr, 0, iY, w(iU));
        int iV = iY + v(iU);
        return new o("WXXX", str, p(bArr, iV, z(bArr, iV), StandardCharsets.ISO_8859_1));
    }

    private static int v(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    private static Charset w(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8 : StandardCharsets.UTF_16BE : StandardCharsets.UTF_16;
    }

    private static String x(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    private static int y(byte[] bArr, int i10, int i11) {
        int iZ = z(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iZ;
        }
        while (iZ < bArr.length - 1) {
            if ((iZ - i10) % 2 == 0 && bArr[iZ + 1] == 0) {
                return iZ;
            }
            iZ = z(bArr, iZ + 1);
        }
        return bArr.length;
    }

    private static int z(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    @Override // androidx.media3.extractor.metadata.d
    @q0
    protected g1 b(androidx.media3.extractor.metadata.b bVar, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    @q0
    public g1 e(byte[] bArr, int i10) throws Throwable {
        ArrayList arrayList = new ArrayList();
        s0 s0Var = new s0(bArr, i10);
        b bVarM = m(s0Var);
        if (bVarM == null) {
            return null;
        }
        int iG = s0Var.g();
        int i11 = bVarM.f55672a == 2 ? 6 : 10;
        int iB = bVarM.f55674c;
        if (bVarM.f55673b) {
            iB = B(s0Var, bVarM.f55674c);
        }
        s0Var.i0(iG + iB);
        boolean z10 = false;
        if (!C(s0Var, bVarM.f55672a, i11, false)) {
            if (bVarM.f55672a != 4 || !C(s0Var, 4, i11, true)) {
                c0.n("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM.f55672a);
                return null;
            }
            z10 = true;
        }
        while (s0Var.a() >= i11) {
            i iVarK = k(bVarM.f55672a, s0Var, z10, i11, this.f55671a);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new g1(arrayList);
    }

    public h() {
        this(null);
    }
}