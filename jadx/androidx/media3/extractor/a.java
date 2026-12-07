package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.apache.log4j.helpers.UtilLoggingLevel;

/* JADX INFO: compiled from: AacUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f55070b = 1024;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f55071c = 1024;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f55072d = 2048;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f55073e = 512;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f55074f = 100000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f55076h = 7000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f55077i = 256000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f55078j = 8000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f55079k = 15;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f55081m = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f55084p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f55085q = 5;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f55086r = 22;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f55087s = 23;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f55088t = 29;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f55089u = 31;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f55090v = 42;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f55069a = "AacUtil";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f55083o = "mp4a.40.";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f55075g = 16000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f55080l = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, f55075g, UtilLoggingLevel.FINER_INT, 11025, 8000, 7350};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f55082n = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: compiled from: AacUtil.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: AacUtil.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f55091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f55092b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f55093c;

        private c(int i10, int i11, String str) {
            this.f55091a = i10;
            this.f55092b = i11;
            this.f55093c = str;
        }
    }

    private a() {
    }

    public static byte[] a(int i10, int i11) {
        int i12 = 0;
        int i13 = -1;
        int i14 = 0;
        while (true) {
            int[] iArr = f55080l;
            if (i14 >= iArr.length) {
                break;
            }
            if (i10 == iArr[i14]) {
                i13 = i14;
            }
            i14++;
        }
        int i15 = -1;
        while (true) {
            int[] iArr2 = f55082n;
            if (i12 >= iArr2.length) {
                break;
            }
            if (i11 == iArr2[i12]) {
                i15 = i12;
            }
            i12++;
        }
        if (i10 == -1 || i15 == -1) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Invalid sample rate or number of channels: ", i10, ", ", i11));
        }
        return b(2, i13, i15);
    }

    public static byte[] b(int i10, int i11, int i12) {
        return new byte[]{(byte) (((i10 << 3) & 248) | ((i11 >> 1) & 7)), (byte) (((i11 << 7) & 128) | ((i12 << 3) & 120))};
    }

    private static int c(androidx.media3.common.util.r0 r0Var) {
        int iH = r0Var.h(5);
        return iH == 31 ? r0Var.h(6) + 32 : iH;
    }

    private static int d(androidx.media3.common.util.r0 r0Var) throws ParserException {
        int iH = r0Var.h(4);
        if (iH == 15) {
            if (r0Var.b() >= 24) {
                return r0Var.h(24);
            }
            throw ParserException.a("AAC header insufficient data", null);
        }
        if (iH < 13) {
            return f55080l[iH];
        }
        throw ParserException.a("AAC header wrong Sampling Frequency Index", null);
    }

    public static c e(androidx.media3.common.util.r0 r0Var, boolean z10) throws ParserException {
        int iC = c(r0Var);
        int iD = d(r0Var);
        int iH = r0Var.h(4);
        String strA = android.support.v4.media.a.a("mp4a.40.", iC);
        if (iC == 5 || iC == 29) {
            iD = d(r0Var);
            iC = c(r0Var);
            if (iC == 22) {
                iH = r0Var.h(4);
            }
        }
        if (z10) {
            if (iC != 1 && iC != 2 && iC != 3 && iC != 4 && iC != 6 && iC != 7 && iC != 17) {
                switch (iC) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.f("Unsupported audio object type: " + iC);
                }
            }
            g(r0Var, iC, iH);
            switch (iC) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH2 = r0Var.h(2);
                    if (iH2 == 2 || iH2 == 3) {
                        throw ParserException.f("Unsupported epConfig: " + iH2);
                    }
                    break;
            }
        }
        int i10 = f55082n[iH];
        if (i10 != -1) {
            return new c(iD, i10, strA);
        }
        throw ParserException.a(null, null);
    }

    public static c f(byte[] bArr) throws ParserException {
        return e(new androidx.media3.common.util.r0(bArr, bArr.length), false);
    }

    private static void g(androidx.media3.common.util.r0 r0Var, int i10, int i11) {
        if (r0Var.g()) {
            androidx.media3.common.util.c0.n("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (r0Var.g()) {
            r0Var.s(14);
        }
        boolean zG = r0Var.g();
        if (i11 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i10 == 6 || i10 == 20) {
            r0Var.s(3);
        }
        if (zG) {
            if (i10 == 22) {
                r0Var.s(16);
            }
            if (i10 == 17 || i10 == 19 || i10 == 20 || i10 == 23) {
                r0Var.s(3);
            }
            r0Var.s(1);
        }
    }
}