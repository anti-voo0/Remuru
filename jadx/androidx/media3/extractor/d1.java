package androidx.media3.extractor;

import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.collect.k6;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: VorbisUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f55300a = "VorbisUtil";

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f55301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f55302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55303c;

        public a(String str, String[] strArr, int i10) {
            this.f55301a = str;
            this.f55302b = strArr;
            this.f55303c = i10;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f55304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f55305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55306c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f55307d;

        public b(boolean z10, int i10, int i11, int i12) {
            this.f55304a = z10;
            this.f55305b = i10;
            this.f55306c = i11;
            this.f55307d = i12;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f55308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f55309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f55311d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55312e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f55313f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f55314g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f55315h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f55316i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final byte[] f55317j;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, byte[] bArr) {
            this.f55308a = i10;
            this.f55309b = i11;
            this.f55310c = i12;
            this.f55311d = i13;
            this.f55312e = i14;
            this.f55313f = i15;
            this.f55314g = i16;
            this.f55315h = i17;
            this.f55316i = z10;
            this.f55317j = bArr;
        }
    }

    private d1() {
    }

    @androidx.annotation.q0
    public static int[] a(int i10) {
        if (i10 == 3) {
            return new int[]{0, 2, 1};
        }
        if (i10 == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i10 == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i10 == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i10 != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    public static int b(int i10) {
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    private static long c(long j10, long j11) {
        return (long) Math.floor(Math.pow(j10, 1.0d / j11));
    }

    @androidx.annotation.q0
    public static androidx.media3.common.g1 d(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            String[] strArrA2 = r1.A2(str, "=");
            if (strArrA2.length != 2) {
                androidx.media3.common.util.c0.n("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrA2[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(androidx.media3.extractor.metadata.flac.a.d(new androidx.media3.common.util.s0(Base64.decode(strArrA2[1], 0))));
                } catch (RuntimeException e10) {
                    androidx.media3.common.util.c0.o("VorbisUtil", "Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new androidx.media3.extractor.metadata.vorbis.a(strArrA2[0], strArrA2[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new androidx.media3.common.g1(arrayList);
    }

    public static k6<byte[]> e(byte[] bArr) {
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(bArr);
        s0Var.l0(1);
        int i10 = 0;
        while (s0Var.a() > 0 && s0Var.r() == 255) {
            i10 += 255;
            s0Var.l0(1);
        }
        int iU = s0Var.U() + i10;
        int i11 = 0;
        while (s0Var.a() > 0 && s0Var.r() == 255) {
            i11 += 255;
            s0Var.l0(1);
        }
        int iU2 = s0Var.U() + i11;
        byte[] bArr2 = new byte[iU];
        int iG = s0Var.g();
        System.arraycopy(bArr, iG, bArr2, 0, iU);
        int i12 = iG + iU + iU2;
        int length = bArr.length - i12;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i12, bArr3, 0, length);
        return k6.M(bArr2, bArr3);
    }

    private static void f(c1 c1Var) throws ParserException {
        int iE = c1Var.e(6) + 1;
        for (int i10 = 0; i10 < iE; i10++) {
            int iE2 = c1Var.e(16);
            if (iE2 == 0) {
                c1Var.h(8);
                c1Var.h(16);
                c1Var.h(16);
                c1Var.h(6);
                c1Var.h(8);
                int iE3 = c1Var.e(4) + 1;
                for (int i11 = 0; i11 < iE3; i11++) {
                    c1Var.h(8);
                }
            } else {
                if (iE2 != 1) {
                    throw ParserException.a("floor type greater than 1 not decodable: " + iE2, null);
                }
                int iE4 = c1Var.e(5);
                int[] iArr = new int[iE4];
                int i12 = -1;
                for (int i13 = 0; i13 < iE4; i13++) {
                    int iE5 = c1Var.e(4);
                    iArr[i13] = iE5;
                    if (iE5 > i12) {
                        i12 = iE5;
                    }
                }
                int i14 = i12 + 1;
                int[] iArr2 = new int[i14];
                for (int i15 = 0; i15 < i14; i15++) {
                    iArr2[i15] = c1Var.e(3) + 1;
                    int iE6 = c1Var.e(2);
                    if (iE6 > 0) {
                        c1Var.h(8);
                    }
                    for (int i16 = 0; i16 < (1 << iE6); i16++) {
                        c1Var.h(8);
                    }
                }
                c1Var.h(2);
                int iE7 = c1Var.e(4);
                int i17 = 0;
                int i18 = 0;
                for (int i19 = 0; i19 < iE4; i19++) {
                    i17 += iArr2[iArr[i19]];
                    while (i18 < i17) {
                        c1Var.h(iE7);
                        i18++;
                    }
                }
            }
        }
    }

    private static void g(int i10, c1 c1Var) throws ParserException {
        int iE = c1Var.e(6) + 1;
        for (int i11 = 0; i11 < iE; i11++) {
            int iE2 = c1Var.e(16);
            if (iE2 != 0) {
                androidx.media3.common.util.c0.d("VorbisUtil", "mapping type other than 0 not supported: " + iE2);
            } else {
                int iE3 = c1Var.d() ? c1Var.e(4) + 1 : 1;
                if (c1Var.d()) {
                    int iE4 = c1Var.e(8) + 1;
                    for (int i12 = 0; i12 < iE4; i12++) {
                        int i13 = i10 - 1;
                        c1Var.h(b(i13));
                        c1Var.h(b(i13));
                    }
                }
                if (c1Var.e(2) != 0) {
                    throw ParserException.a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iE3 > 1) {
                    for (int i14 = 0; i14 < i10; i14++) {
                        c1Var.h(4);
                    }
                }
                for (int i15 = 0; i15 < iE3; i15++) {
                    c1Var.h(8);
                    c1Var.h(8);
                    c1Var.h(8);
                }
            }
        }
    }

    private static b[] h(c1 c1Var) {
        int iE = c1Var.e(6) + 1;
        b[] bVarArr = new b[iE];
        for (int i10 = 0; i10 < iE; i10++) {
            bVarArr[i10] = new b(c1Var.d(), c1Var.e(16), c1Var.e(16), c1Var.e(8));
        }
        return bVarArr;
    }

    private static void i(c1 c1Var) throws ParserException {
        int iE = c1Var.e(6) + 1;
        for (int i10 = 0; i10 < iE; i10++) {
            if (c1Var.e(16) > 2) {
                throw ParserException.a("residueType greater than 2 is not decodable", null);
            }
            c1Var.h(24);
            c1Var.h(24);
            c1Var.h(24);
            int iE2 = c1Var.e(6) + 1;
            c1Var.h(8);
            int[] iArr = new int[iE2];
            for (int i11 = 0; i11 < iE2; i11++) {
                iArr[i11] = ((c1Var.d() ? c1Var.e(5) : 0) * 8) + c1Var.e(3);
            }
            for (int i12 = 0; i12 < iE2; i12++) {
                for (int i13 = 0; i13 < 8; i13++) {
                    if ((iArr[i12] & (1 << i13)) != 0) {
                        c1Var.h(8);
                    }
                }
            }
        }
    }

    public static a j(androidx.media3.common.util.s0 s0Var) throws ParserException {
        return k(s0Var, true, true);
    }

    public static a k(androidx.media3.common.util.s0 s0Var, boolean z10, boolean z11) throws ParserException {
        if (z10) {
            o(3, s0Var, false);
        }
        String strS = s0Var.S((int) s0Var.J(), StandardCharsets.UTF_8);
        int length = strS.length();
        long J = s0Var.J();
        String[] strArr = new String[(int) J];
        int length2 = length + 15;
        for (int i10 = 0; i10 < J; i10++) {
            String strS2 = s0Var.S((int) s0Var.J(), StandardCharsets.UTF_8);
            strArr[i10] = strS2;
            length2 = length2 + 4 + strS2.length();
        }
        if (z11 && (s0Var.U() & 1) == 0) {
            throw ParserException.a("framing bit expected to be set", null);
        }
        return new a(strS, strArr, length2 + 1);
    }

    public static c l(androidx.media3.common.util.s0 s0Var) throws ParserException {
        o(1, s0Var, false);
        int iL = s0Var.L();
        int iU = s0Var.U();
        int iL2 = s0Var.L();
        int iF = s0Var.F();
        if (iF <= 0) {
            iF = -1;
        }
        int iF2 = s0Var.F();
        if (iF2 <= 0) {
            iF2 = -1;
        }
        int iF3 = s0Var.F();
        if (iF3 <= 0) {
            iF3 = -1;
        }
        int iU2 = s0Var.U();
        return new c(iL, iU, iL2, iF, iF2, iF3, (int) Math.pow(2.0d, iU2 & 15), (int) Math.pow(2.0d, (iU2 & androidx.media3.extractor.ts.c0.A) >> 4), (s0Var.U() & 1) > 0, Arrays.copyOf(s0Var.f(), s0Var.j()));
    }

    public static b[] m(androidx.media3.common.util.s0 s0Var, int i10) throws ParserException {
        o(5, s0Var, false);
        int iU = s0Var.U() + 1;
        c1 c1Var = new c1(s0Var.f());
        c1Var.h(s0Var.g() * 8);
        for (int i11 = 0; i11 < iU; i11++) {
            n(c1Var);
        }
        int iE = c1Var.e(6) + 1;
        for (int i12 = 0; i12 < iE; i12++) {
            if (c1Var.e(16) != 0) {
                throw ParserException.a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        f(c1Var);
        i(c1Var);
        g(i10, c1Var);
        b[] bVarArrH = h(c1Var);
        if (c1Var.d()) {
            return bVarArrH;
        }
        throw ParserException.a("framing bit after modes not set as expected", null);
    }

    private static void n(c1 c1Var) throws ParserException {
        if (c1Var.e(24) != 5653314) {
            throw ParserException.a("expected code book to start with [0x56, 0x43, 0x42] at " + c1Var.c(), null);
        }
        int iE = c1Var.e(16);
        int iE2 = c1Var.e(24);
        int iE3 = 0;
        if (c1Var.d()) {
            c1Var.h(5);
            while (iE3 < iE2) {
                iE3 += c1Var.e(b(iE2 - iE3));
            }
        } else {
            boolean zD = c1Var.d();
            while (iE3 < iE2) {
                if (!zD) {
                    c1Var.h(5);
                } else if (c1Var.d()) {
                    c1Var.h(5);
                }
                iE3++;
            }
        }
        int iE4 = c1Var.e(4);
        if (iE4 > 2) {
            throw ParserException.a("lookup type greater than 2 not decodable: " + iE4, null);
        }
        if (iE4 == 1 || iE4 == 2) {
            c1Var.h(32);
            c1Var.h(32);
            int iE5 = c1Var.e(4) + 1;
            c1Var.h(1);
            c1Var.h((int) ((iE4 == 1 ? iE != 0 ? c(iE2, iE) : 0L : ((long) iE) * ((long) iE2)) * ((long) iE5)));
        }
    }

    public static boolean o(int i10, androidx.media3.common.util.s0 s0Var, boolean z10) throws ParserException {
        if (s0Var.a() < 7) {
            if (z10) {
                return false;
            }
            throw ParserException.a("too short header: " + s0Var.a(), null);
        }
        if (s0Var.U() != i10) {
            if (z10) {
                return false;
            }
            throw ParserException.a("expected header type " + Integer.toHexString(i10), null);
        }
        if (s0Var.U() == 118 && s0Var.U() == 111 && s0Var.U() == 114 && s0Var.U() == 98 && s0Var.U() == 105 && s0Var.U() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw ParserException.a("expected characters 'vorbis'", null);
    }
}