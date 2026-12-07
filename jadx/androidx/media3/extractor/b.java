package androidx.media3.extractor;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.i5;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: Ac3Util.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f55195a = 80000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f55196b = 768000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f55197c = 3062500;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f55198d = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f55199e = 10;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f55200f = 256;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f55201g = 1536;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f55202h = {1, 2, 3, 6};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f55203i = {48000, 44100, 32000};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f55204j = {24000, 22050, androidx.media3.extractor.a.f55075g};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f55205k = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f55206l = {32, 40, 48, 56, 64, 80, 96, org.objectweb.asm.w.Y1, 128, 160, 192, 224, 256, 320, i5.R0, 448, 512, 576, 640};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f55207m = {69, 87, 104, org.objectweb.asm.w.f117675h2, 139, org.objectweb.asm.w.f117681i3, 208, 243, 278, 348, HttpStatus.SC_EXPECTATION_FAILED, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: androidx.media3.extractor.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Ac3Util.java */
    public static final class C0459b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f55208h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f55209i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f55210j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f55211k = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f55212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f55213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f55214c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f55215d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55216e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f55217f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f55218g;

        /* JADX INFO: renamed from: androidx.media3.extractor.b$b$a */
        /* JADX INFO: compiled from: Ac3Util.java */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private C0459b(@androidx.annotation.q0 String str, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f55212a = str;
            this.f55213b = i10;
            this.f55215d = i11;
            this.f55214c = i12;
            this.f55216e = i13;
            this.f55217f = i14;
            this.f55218g = i15;
        }
    }

    private b() {
    }

    private static int a(int i10, int i11, int i12) {
        return (i10 * i11) / (i12 * 32);
    }

    public static int b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i10 = iPosition; i10 <= iLimit; i10++) {
            if ((r1.h0(byteBuffer, i10 + 4) & (-2)) == -126718022) {
                return i10 - iPosition;
            }
        }
        return -1;
    }

    private static int c(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = f55203i;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = f55207m;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return ((i11 % 2) + iArr2[i12]) * 2;
        }
        int i14 = f55206l[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    public static androidx.media3.common.m0 d(androidx.media3.common.util.s0 s0Var, String str, @androidx.annotation.q0 String str2, @androidx.annotation.q0 DrmInitData drmInitData) {
        androidx.media3.common.util.r0 r0Var = new androidx.media3.common.util.r0();
        r0Var.n(s0Var);
        int i10 = f55203i[r0Var.h(2)];
        r0Var.s(8);
        int i11 = f55205k[r0Var.h(3)];
        if (r0Var.h(1) != 0) {
            i11++;
        }
        int i12 = f55206l[r0Var.h(5)] * 1000;
        r0Var.c();
        s0Var.j0(r0Var.d());
        m0.b bVar = new m0.b();
        bVar.k0(str);
        bVar.A0("audio/ac3");
        bVar.U(i11);
        bVar.B0(i10);
        bVar.d0(drmInitData);
        bVar.o0(str2);
        bVar.T(i12);
        bVar.u0(i12);
        return bVar.Q();
    }

    public static int e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f55202h[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return f55201g;
    }

    public static C0459b f(androidx.media3.common.util.r0 r0Var) {
        int iC;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iE = r0Var.e();
        r0Var.s(40);
        boolean z10 = r0Var.h(5) > 10;
        r0Var.q(iE);
        int i19 = -1;
        if (z10) {
            r0Var.s(16);
            int iH = r0Var.h(2);
            if (iH == 0) {
                i19 = 0;
            } else if (iH == 1) {
                i19 = 1;
            } else if (iH == 2) {
                i19 = 2;
            }
            r0Var.s(3);
            iC = (r0Var.h(11) + 1) * 2;
            int iH2 = r0Var.h(2);
            if (iH2 == 3) {
                i10 = f55204j[r0Var.h(2)];
                i14 = 3;
                i15 = 6;
            } else {
                int iH3 = r0Var.h(2);
                int i20 = f55202h[iH3];
                i14 = iH3;
                i10 = f55203i[iH2];
                i15 = i20;
            }
            i12 = i15 * 256;
            int iA = a(iC, i10, i15);
            int iH4 = r0Var.h(3);
            boolean zG = r0Var.g();
            i11 = f55205k[iH4] + (zG ? 1 : 0);
            r0Var.s(10);
            if (r0Var.g()) {
                r0Var.s(8);
            }
            if (iH4 == 0) {
                r0Var.s(5);
                if (r0Var.g()) {
                    r0Var.s(8);
                }
            }
            if (i19 == 1 && r0Var.g()) {
                r0Var.s(16);
            }
            if (r0Var.g()) {
                if (iH4 > 2) {
                    r0Var.s(2);
                }
                if ((iH4 & 1) == 0 || iH4 <= 2) {
                    i17 = 6;
                } else {
                    i17 = 6;
                    r0Var.s(6);
                }
                if ((iH4 & 4) != 0) {
                    r0Var.s(i17);
                }
                if (zG && r0Var.g()) {
                    r0Var.s(5);
                }
                if (i19 == 0) {
                    if (r0Var.g()) {
                        i18 = 6;
                        r0Var.s(6);
                    } else {
                        i18 = 6;
                    }
                    if (iH4 == 0 && r0Var.g()) {
                        r0Var.s(i18);
                    }
                    if (r0Var.g()) {
                        r0Var.s(i18);
                    }
                    int iH5 = r0Var.h(2);
                    if (iH5 == 1) {
                        r0Var.s(5);
                    } else if (iH5 == 2) {
                        r0Var.s(12);
                    } else if (iH5 == 3) {
                        int iH6 = r0Var.h(5);
                        if (r0Var.g()) {
                            r0Var.s(5);
                            if (r0Var.g()) {
                                r0Var.s(4);
                            }
                            if (r0Var.g()) {
                                r0Var.s(4);
                            }
                            if (r0Var.g()) {
                                r0Var.s(4);
                            }
                            if (r0Var.g()) {
                                r0Var.s(4);
                            }
                            if (r0Var.g()) {
                                r0Var.s(4);
                            }
                            if (r0Var.g()) {
                                r0Var.s(4);
                            }
                            if (r0Var.g()) {
                                r0Var.s(4);
                            }
                            if (r0Var.g()) {
                                if (r0Var.g()) {
                                    r0Var.s(4);
                                }
                                if (r0Var.g()) {
                                    r0Var.s(4);
                                }
                            }
                        }
                        if (r0Var.g()) {
                            r0Var.s(5);
                            if (r0Var.g()) {
                                r0Var.s(7);
                                if (r0Var.g()) {
                                    r0Var.s(8);
                                }
                            }
                        }
                        r0Var.s((iH6 + 2) * 8);
                        r0Var.c();
                    }
                    if (iH4 < 2) {
                        if (r0Var.g()) {
                            r0Var.s(14);
                        }
                        if (iH4 == 0 && r0Var.g()) {
                            r0Var.s(14);
                        }
                    }
                    if (r0Var.g()) {
                        if (i14 == 0) {
                            r0Var.s(5);
                        } else {
                            for (int i21 = 0; i21 < i15; i21++) {
                                if (r0Var.g()) {
                                    r0Var.s(5);
                                }
                            }
                        }
                    }
                }
            }
            if (r0Var.g()) {
                r0Var.s(5);
                if (iH4 == 2) {
                    r0Var.s(4);
                }
                if (iH4 >= 6) {
                    r0Var.s(2);
                }
                if (r0Var.g()) {
                    r0Var.s(8);
                }
                if (iH4 == 0 && r0Var.g()) {
                    r0Var.s(8);
                }
                if (iH2 < 3) {
                    r0Var.r();
                }
            }
            if (i19 == 0 && i14 != 3) {
                r0Var.r();
            }
            if (i19 == 2 && (i14 == 3 || r0Var.g())) {
                i16 = 6;
                r0Var.s(6);
            } else {
                i16 = 6;
            }
            str = (r0Var.g() && r0Var.h(i16) == 1 && r0Var.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i13 = iA;
        } else {
            r0Var.s(32);
            int iH7 = r0Var.h(2);
            String str2 = iH7 == 3 ? null : "audio/ac3";
            int iH8 = r0Var.h(6);
            int i22 = f55206l[iH8 / 2] * 1000;
            iC = c(iH7, iH8);
            r0Var.s(8);
            int iH9 = r0Var.h(3);
            if ((iH9 & 1) != 0 && iH9 != 1) {
                r0Var.s(2);
            }
            if ((iH9 & 4) != 0) {
                r0Var.s(2);
            }
            if (iH9 == 2) {
                r0Var.s(2);
            }
            int[] iArr = f55203i;
            i10 = iH7 < iArr.length ? iArr[iH7] : -1;
            i11 = f55205k[iH9] + (r0Var.g() ? 1 : 0);
            i12 = f55201g;
            str = str2;
            i13 = i22;
        }
        return new C0459b(str, i19, i11, i10, iC, i12, i13);
    }

    public static int g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b10 = bArr[4];
        return c((b10 & 192) >> 6, b10 & okio.h1.f115764a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static androidx.media3.common.m0 h(androidx.media3.common.util.s0 s0Var, String str, @androidx.annotation.q0 String str2, @androidx.annotation.q0 DrmInitData drmInitData) {
        String str3;
        androidx.media3.common.util.r0 r0Var = new androidx.media3.common.util.r0();
        r0Var.n(s0Var);
        int iH = r0Var.h(13) * 1000;
        r0Var.s(3);
        int i10 = f55203i[r0Var.h(2)];
        r0Var.s(10);
        int i11 = f55205k[r0Var.h(3)];
        if (r0Var.h(1) != 0) {
            i11++;
        }
        r0Var.s(3);
        int iH2 = r0Var.h(4);
        r0Var.s(1);
        if (iH2 > 0) {
            r0Var.s(6);
            if (r0Var.h(1) != 0) {
                i11 += 2;
            }
            r0Var.s(1);
        }
        if (r0Var.b() > 7) {
            r0Var.s(7);
            str3 = r0Var.h(1) != 0 ? "audio/eac3-joc" : "audio/eac3";
        }
        r0Var.c();
        s0Var.j0(r0Var.d());
        m0.b bVar = new m0.b();
        bVar.k0(str);
        bVar.A0(str3);
        bVar.U(i11);
        bVar.B0(i10);
        bVar.d0(drmInitData);
        bVar.o0(str2);
        bVar.u0(iH);
        return bVar.Q();
    }

    public static int i(ByteBuffer byteBuffer, int i10) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                return 40 << ((bArr[(b10 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}