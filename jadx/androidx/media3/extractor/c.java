package androidx.media3.extractor;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Ac4Util.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f55245a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f55246b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f55247c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f55248d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f55249e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f55250f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f55251g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f55252h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f55253i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f55254j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f55255k = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f55256l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f55257m = 11;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f55258n = 12;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f55259o = 13;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f55260p = 14;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f55261q = 15;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f55262r = 44096;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f55263s = 44097;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f55264t = 336000;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f55266v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f55267w = 7;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f55268x = 16;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f55265u = "Ac4Util";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int[] f55269y = {2002, 2000, 1920, 1601, g4.b.f96924g, 1001, 1000, 960, 800, 800, g4.b.f96925h, 400, 400, 2048};

    /* JADX INFO: compiled from: Ac4Util.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f55270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f55271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f55272c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f55273d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f55274e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f55275f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f55276g;

        private b() {
            this.f55270a = true;
            this.f55271b = -1;
            this.f55272c = -1;
            this.f55273d = true;
            this.f55274e = 2;
            this.f55275f = 1;
            this.f55276g = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.extractor.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Ac4Util.java */
    public static final class C0460c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f55277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f55278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55279c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f55280d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55281e;

        private C0460c(int i10, int i11, int i12, int i13, int i14) {
            this.f55277a = i10;
            this.f55279c = i11;
            this.f55278b = i12;
            this.f55280d = i13;
            this.f55281e = i14;
        }
    }

    private c() {
    }

    private static String a(int i10, int i11, int i12) {
        return r1.V("ac-4.%02d.%02d.%02d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public static void b(int i10, androidx.media3.common.util.s0 s0Var) {
        s0Var.f0(7);
        byte[] bArrF = s0Var.f();
        bArrF[0] = -84;
        bArrF[1] = com.google.common.primitives.t.f84657a;
        bArrF[2] = -1;
        bArrF[3] = -1;
        bArrF[4] = (byte) ((i10 >> 16) & 255);
        bArrF[5] = (byte) ((i10 >> 8) & 255);
        bArrF[6] = (byte) (i10 & 255);
    }

    private static int c(int i10, boolean z10, int i11) {
        int iD = d(i10);
        if (i10 != 11 && i10 != 12 && i10 != 13 && i10 != 14) {
            return iD;
        }
        if (!z10) {
            iD -= 2;
        }
        return i11 != 0 ? i11 != 1 ? iD : iD - 2 : iD - 4;
    }

    private static int d(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 5;
            case 4:
                return 6;
            case 5:
            case 7:
            case 9:
                return 7;
            case 6:
            case 8:
            case 10:
                return 8;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 24;
            default:
                return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static androidx.media3.common.m0 e(androidx.media3.common.util.s0 s0Var, String str, @androidx.annotation.q0 String str2, @androidx.annotation.q0 DrmInitData drmInitData) throws ParserException {
        int i10;
        int i11;
        int iC;
        boolean zG;
        int i12;
        int iH;
        int iH2;
        int iH3;
        int i13;
        boolean z10;
        boolean zG2;
        int i14;
        androidx.media3.common.util.r0 r0Var = new androidx.media3.common.util.r0();
        r0Var.n(s0Var);
        int iB = r0Var.b();
        int iH4 = r0Var.h(3);
        if (iH4 > 1) {
            throw ParserException.f("Unsupported AC-4 DSI version: " + iH4);
        }
        int iH5 = r0Var.h(7);
        int i15 = r0Var.g() ? 48000 : 44100;
        r0Var.s(4);
        int iH6 = r0Var.h(9);
        if (iH5 > 1) {
            if (iH4 == 0) {
                throw ParserException.f("Invalid AC-4 DSI version: " + iH4);
            }
            if (r0Var.g()) {
                r0Var.s(16);
                if (r0Var.g()) {
                    r0Var.s(128);
                }
            }
        }
        if (iH4 == 1) {
            if (!l(r0Var)) {
                throw ParserException.f("Invalid AC-4 DSI bitrate.");
            }
            r0Var.c();
        }
        b bVar = new b();
        for (int i16 = 0; i16 < iH6; i16++) {
            if (iH4 == 0) {
                zG = r0Var.g();
                i12 = 8;
                iH = r0Var.h(5);
                iH2 = r0Var.h(5);
                iH3 = 0;
                i13 = 0;
                z10 = false;
            } else {
                int iH7 = r0Var.h(8);
                iH3 = r0Var.h(8);
                i12 = 8;
                if (iH3 == 255) {
                    iH3 += r0Var.h(16);
                }
                if (iH7 > 2) {
                    r0Var.s(iH3 * 8);
                } else {
                    int iB2 = (iB - r0Var.b()) / 8;
                    int iH8 = r0Var.h(5);
                    iH2 = iH7;
                    iH = iH8;
                    z10 = iH8 == 31;
                    i13 = iB2;
                    zG = false;
                }
            }
            bVar.f55275f = iH2;
            if (zG || z10 || iH != 6) {
                bVar.f55276g = r0Var.h(3);
                if (r0Var.g()) {
                    r0Var.s(5);
                }
                r0Var.s(2);
                int i17 = 1;
                if (iH4 == 1 && (iH2 == 1 || iH2 == 2)) {
                    r0Var.s(2);
                }
                r0Var.s(5);
                r0Var.s(10);
                if (iH4 == 1) {
                    if (iH2 > 0) {
                        bVar.f55270a = r0Var.g();
                    }
                    if (bVar.f55270a) {
                        if (iH2 != 1) {
                            i14 = 2;
                            if (iH2 == 2) {
                                int iH9 = r0Var.h(5);
                                if (iH9 >= 0 && iH9 <= 15) {
                                    bVar.f55271b = iH9;
                                }
                                if (iH9 < 11 || iH9 > 14) {
                                    i14 = 2;
                                } else {
                                    bVar.f55273d = r0Var.g();
                                    i14 = 2;
                                    bVar.f55274e = r0Var.h(2);
                                }
                            }
                            r0Var.s(24);
                            i17 = 1;
                        }
                        if (bVar.f55270a) {
                            iC = c(bVar.f55271b, bVar.f55273d, bVar.f55274e);
                        } else {
                            int i18 = bVar.f55272c;
                            if (i18 > 0) {
                                int i19 = i18 + 1;
                                if (bVar.f55276g == 4 && i19 == 17) {
                                    i19 = 21;
                                }
                                iC = i19;
                            } else {
                                int i20 = bVar.f55276g;
                                if (i20 == 0) {
                                    i11 = 2;
                                } else if (i20 != 1) {
                                    i11 = 2;
                                    if (i20 == 2) {
                                        iC = i10;
                                    } else if (i20 == 3) {
                                        iC = 10;
                                    } else if (i20 != 4) {
                                        androidx.media3.common.util.c0.n("Ac4Util", "AC-4 level " + bVar.f55276g + " has not been defined.");
                                    } else {
                                        iC = 12;
                                    }
                                } else {
                                    iC = 6;
                                }
                                iC = i11;
                            }
                        }
                        if (iC <= 0) {
                            throw ParserException.f("Cannot determine channel count of presentation.");
                        }
                        String strA = a(iH5, bVar.f55275f, bVar.f55276g);
                        m0.b bVar2 = new m0.b();
                        bVar2.k0(str);
                        bVar2.A0("audio/ac4");
                        bVar2.U(iC);
                        bVar2.B0(i15);
                        bVar2.d0(drmInitData);
                        bVar2.o0(str2);
                        bVar2.V(strA);
                        return bVar2.Q();
                    }
                    i14 = 2;
                    if (iH2 == i17 || iH2 == i14) {
                        if (r0Var.g() && r0Var.g()) {
                            r0Var.s(i14);
                        }
                        if (r0Var.g()) {
                            r0Var.r();
                            int i21 = i12;
                            int iH10 = r0Var.h(i21);
                            int i22 = 0;
                            while (i22 < iH10) {
                                r0Var.s(i21);
                                i22++;
                                i21 = 8;
                            }
                        }
                    }
                }
                if (!zG && !z10) {
                    r0Var.r();
                    if (iH == 0 || iH == 1 || iH == 2) {
                        if (iH2 == 0) {
                            for (int i23 = 0; i23 < 2; i23++) {
                                i(r0Var, bVar);
                            }
                        } else {
                            for (int i24 = 0; i24 < 2; i24++) {
                                j(r0Var, bVar);
                            }
                        }
                    } else if (iH == 3 || iH == 4) {
                        if (iH2 == 0) {
                            for (int i25 = 0; i25 < 3; i25++) {
                                i(r0Var, bVar);
                            }
                        } else {
                            for (int i26 = 0; i26 < 3; i26++) {
                                j(r0Var, bVar);
                            }
                        }
                    } else if (iH != 5) {
                        int iH11 = r0Var.h(7);
                        for (int i27 = 0; i27 < iH11; i27++) {
                            r0Var.s(8);
                        }
                    } else if (iH2 == 0) {
                        i(r0Var, bVar);
                    } else {
                        int iH12 = r0Var.h(3);
                        for (int i28 = 0; i28 < iH12 + 2; i28++) {
                            j(r0Var, bVar);
                        }
                    }
                } else if (iH2 == 0) {
                    i(r0Var, bVar);
                } else {
                    j(r0Var, bVar);
                }
                r0Var.r();
                zG2 = r0Var.g();
            } else {
                zG2 = true;
            }
            if (zG2) {
                int iH13 = r0Var.h(7);
                for (int i29 = 0; i29 < iH13; i29++) {
                    r0Var.s(15);
                }
            }
            if (iH2 > 0) {
                if (r0Var.g() && !l(r0Var)) {
                    throw ParserException.f("Can't parse bitrate DSI.");
                }
                if (r0Var.g()) {
                    r0Var.c();
                    r0Var.t(r0Var.h(16));
                    int iH14 = r0Var.h(5);
                    for (int i30 = 0; i30 < iH14; i30++) {
                        r0Var.s(3);
                        r0Var.s(8);
                    }
                }
            }
            i10 = 8;
            r0Var.c();
            if (iH4 == 1) {
                int iB3 = ((iB - r0Var.b()) / 8) - i13;
                if (iH3 < iB3) {
                    throw ParserException.f("pres_bytes is smaller than presentation bytes read.");
                }
                r0Var.t(iH3 - iB3);
            }
            if (bVar.f55270a && bVar.f55271b == -1) {
                throw ParserException.f("Can't determine channel mode of presentation " + i16);
            }
            if (bVar.f55270a) {
            }
            if (iC <= 0) {
            }
        }
        i10 = 8;
        if (bVar.f55270a) {
        }
        if (iC <= 0) {
        }
    }

    public static int f(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return g(new androidx.media3.common.util.r0(bArr, 16)).f55281e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r11 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0089, code lost:
    
        if (r11 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008e, code lost:
    
        if (r11 != 8) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0460c g(androidx.media3.common.util.r0 r0Var) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iH = r0Var.h(16);
        int iH2 = r0Var.h(16);
        if (iH2 == 65535) {
            iH2 = r0Var.h(24);
            i10 = 7;
        } else {
            i10 = 4;
        }
        int i14 = iH2 + i10;
        if (iH == 44097) {
            i14 += 2;
        }
        int i15 = i14;
        int iH3 = r0Var.h(2);
        if (iH3 == 3) {
            iH3 += k(r0Var, 2);
        }
        int i16 = iH3;
        int iH4 = r0Var.h(10);
        if (r0Var.g() && r0Var.h(3) > 0) {
            r0Var.s(2);
        }
        int i17 = 48000;
        if (r0Var.g()) {
            i11 = 48000;
        } else {
            i11 = 48000;
            i17 = 44100;
        }
        int iH5 = r0Var.h(4);
        if (i17 != 44100 || iH5 != 13) {
            if (i17 == i11) {
                int[] iArr = f55269y;
                if (iH5 < iArr.length) {
                    int i18 = iArr[iH5];
                    int i19 = iH4 % 5;
                    if (i19 == 1) {
                        if (iH5 != 3) {
                        }
                        i12 = i18 + 1;
                    } else if (i19 == 2) {
                        if (iH5 != 8) {
                        }
                        i12 = i18 + 1;
                    } else if (i19 != 3) {
                        if (i19 == 4) {
                            if (iH5 != 3) {
                                if (iH5 != 8) {
                                }
                            }
                            i12 = i18 + 1;
                        }
                        i13 = i18;
                    }
                } else {
                    i12 = 0;
                }
            }
            return new C0460c(i16, 2, i17, i15, i13);
        }
        i12 = f55269y[iH5];
        i13 = i12;
        return new C0460c(i16, 2, i17, i15, i13);
    }

    public static int h(byte[] bArr, int i10) {
        int i11 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i12 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i12 == 65535) {
            i12 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i11 = 4;
        }
        if (i10 == 44097) {
            i11 += 2;
        }
        return i12 + i11;
    }

    private static void i(androidx.media3.common.util.r0 r0Var, b bVar) throws ParserException {
        int iH = r0Var.h(5);
        r0Var.s(2);
        if (r0Var.g()) {
            r0Var.s(5);
        }
        if (iH >= 7 && iH <= 10) {
            r0Var.r();
        }
        if (r0Var.g()) {
            int iH2 = r0Var.h(3);
            if (bVar.f55271b == -1 && iH >= 0 && iH <= 15 && (iH2 == 0 || iH2 == 1)) {
                bVar.f55271b = iH;
            }
            if (r0Var.g()) {
                m(r0Var);
            }
        }
    }

    private static void j(androidx.media3.common.util.r0 r0Var, b bVar) throws ParserException {
        r0Var.s(2);
        boolean zG = r0Var.g();
        int iH = r0Var.h(8);
        for (int i10 = 0; i10 < iH; i10++) {
            r0Var.s(2);
            if (r0Var.g()) {
                r0Var.s(5);
            }
            if (zG) {
                r0Var.s(24);
            } else {
                if (r0Var.g()) {
                    if (!r0Var.g()) {
                        r0Var.s(4);
                    }
                    bVar.f55272c = r0Var.h(6) + 1;
                }
                r0Var.s(4);
            }
        }
        if (r0Var.g()) {
            r0Var.s(3);
            if (r0Var.g()) {
                m(r0Var);
            }
        }
    }

    private static int k(androidx.media3.common.util.r0 r0Var, int i10) {
        int i11 = 0;
        while (true) {
            int iH = r0Var.h(i10) + i11;
            if (!r0Var.g()) {
                return iH;
            }
            i11 = (iH + 1) << i10;
        }
    }

    private static boolean l(androidx.media3.common.util.r0 r0Var) {
        if (r0Var.b() < 66) {
            return false;
        }
        r0Var.s(66);
        return true;
    }

    private static void m(androidx.media3.common.util.r0 r0Var) throws ParserException {
        int iH = r0Var.h(6);
        if (iH < 2 || iH > 42) {
            throw ParserException.f(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iH)));
        }
        r0Var.s(iH * 8);
    }
}