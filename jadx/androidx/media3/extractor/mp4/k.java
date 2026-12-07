package androidx.media3.extractor.mp4;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.k0;
import com.google.common.collect.k6;
import com.google.common.collect.mb;

/* JADX INFO: compiled from: MetadataUtil.java */
/* JADX INFO: loaded from: classes3.dex */
final class k {
    private static final int A = 1936679791;
    private static final int B = 1920233063;
    private static final int C = 1885823344;
    private static final int D = 1936683886;
    private static final int E = 1953919848;
    private static final int F = 757935405;
    private static final int G = 3;
    private static final int H = 169;
    private static final int I = 253;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f56186a = "MetadataUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f56187b = 7233901;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f56188c = 7631467;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f56189d = 6516084;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f56190e = 6578553;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f56191f = 4280916;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f56192g = 7630703;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f56193h = 6384738;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f56194i = 6516589;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f56195j = 7828084;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f56196k = 7108978;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f56197l = 6776174;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f56198m = 7173742;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f56199n = 7173737;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f56200o = 1668249202;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f56201p = 1735291493;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f56202q = 6779504;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f56203r = 1684632427;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f56204s = 1953655662;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f56205t = 1953329263;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f56206u = 1668311404;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f56207v = 1631670868;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f56208w = 1936682605;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f56209x = 1936679276;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f56210y = 1936679282;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f56211z = 1936679265;

    private k() {
    }

    @q0
    @Deprecated
    public static androidx.media3.container.b a(g1 g1Var, String str) {
        for (int i10 = 0; i10 < g1Var.j(); i10++) {
            g1.a aVarE = g1Var.e(i10);
            if (aVarE instanceof androidx.media3.container.b) {
                androidx.media3.container.b bVar = (androidx.media3.container.b) aVarE;
                if (bVar.f49508a.equals(str)) {
                    return bVar;
                }
            }
        }
        return null;
    }

    @q0
    private static androidx.media3.extractor.metadata.id3.e b(int i10, s0 s0Var) {
        int iB = s0Var.B();
        if (s0Var.B() == 1684108385) {
            s0Var.l0(8);
            String strP = s0Var.P(iB - 16);
            return new androidx.media3.extractor.metadata.id3.e("und", strP, strP);
        }
        androidx.media3.common.util.c0.n("MetadataUtil", "Failed to parse comment attribute: " + androidx.media3.container.d.a(i10));
        return null;
    }

    @q0
    private static androidx.media3.extractor.metadata.id3.a c(s0 s0Var) {
        int iB = s0Var.B();
        if (s0Var.B() != 1684108385) {
            androidx.media3.common.util.c0.n("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iP = b.p(s0Var.B());
        String str = iP == 13 ? "image/jpeg" : iP == 14 ? "image/png" : null;
        if (str == null) {
            androidx.media3.common.audio.g.a("Unrecognized cover art flags: ", iP, "MetadataUtil");
            return null;
        }
        s0Var.l0(4);
        int i10 = iB - 16;
        byte[] bArr = new byte[i10];
        s0Var.w(bArr, 0, i10);
        return new androidx.media3.extractor.metadata.id3.a(str, null, 3, bArr);
    }

    @q0
    public static g1.a d(s0 s0Var) {
        int iB = s0Var.B() + s0Var.g();
        int iB2 = s0Var.B();
        int i10 = (iB2 >> 24) & 255;
        try {
            if (i10 == 169 || i10 == I) {
                int i11 = 16777215 & iB2;
                if (i11 == f56189d) {
                    return b(iB2, s0Var);
                }
                if (i11 == f56187b || i11 == f56188c) {
                    return k(iB2, "TIT2", s0Var);
                }
                if (i11 == f56194i || i11 == f56195j) {
                    return k(iB2, "TCOM", s0Var);
                }
                if (i11 == f56190e) {
                    return k(iB2, "TDRC", s0Var);
                }
                if (i11 == f56191f) {
                    return k(iB2, "TPE1", s0Var);
                }
                if (i11 == f56192g) {
                    return k(iB2, "TSSE", s0Var);
                }
                if (i11 == f56193h) {
                    return k(iB2, "TALB", s0Var);
                }
                if (i11 == f56196k) {
                    return k(iB2, "USLT", s0Var);
                }
                if (i11 == f56197l) {
                    return k(iB2, "TCON", s0Var);
                }
                if (i11 == f56202q) {
                    return k(iB2, "TIT1", s0Var);
                }
                if (i11 == f56198m) {
                    return k(iB2, "MVNM", s0Var);
                }
                if (i11 == f56199n) {
                    return g(iB2, "MVIN", s0Var, true, false);
                }
            } else {
                if (iB2 == f56201p) {
                    return j(s0Var);
                }
                if (iB2 == f56203r) {
                    return e(iB2, "TPOS", s0Var);
                }
                if (iB2 == f56204s) {
                    return e(iB2, "TRCK", s0Var);
                }
                if (iB2 == f56205t) {
                    return g(iB2, "TBPM", s0Var, true, false);
                }
                if (iB2 == f56206u) {
                    return g(iB2, "TCMP", s0Var, true, true);
                }
                if (iB2 == f56200o) {
                    return c(s0Var);
                }
                if (iB2 == f56207v) {
                    return k(iB2, "TPE2", s0Var);
                }
                if (iB2 == f56208w) {
                    return k(iB2, "TSOT", s0Var);
                }
                if (iB2 == f56209x) {
                    return k(iB2, "TSOA", s0Var);
                }
                if (iB2 == f56210y) {
                    return k(iB2, "TSOP", s0Var);
                }
                if (iB2 == f56211z) {
                    return k(iB2, "TSO2", s0Var);
                }
                if (iB2 == A) {
                    return k(iB2, "TSOC", s0Var);
                }
                if (iB2 == B) {
                    return g(iB2, "ITUNESADVISORY", s0Var, false, false);
                }
                if (iB2 == C) {
                    return g(iB2, "ITUNESGAPLESS", s0Var, false, true);
                }
                if (iB2 == D) {
                    return k(iB2, "TVSHOWSORT", s0Var);
                }
                if (iB2 == E) {
                    return k(iB2, "TVSHOW", s0Var);
                }
                if (iB2 == F) {
                    return h(s0Var, iB);
                }
            }
            androidx.media3.common.util.c0.b("MetadataUtil", "Skipped unknown metadata entry: " + androidx.media3.container.d.a(iB2));
            s0Var.j0(iB);
            return null;
        } finally {
            s0Var.j0(iB);
        }
    }

    @q0
    private static androidx.media3.extractor.metadata.id3.n e(int i10, String str, s0 s0Var) {
        int iB = s0Var.B();
        if (s0Var.B() == 1684108385 && iB >= 22) {
            s0Var.l0(10);
            int iC0 = s0Var.c0();
            if (iC0 > 0) {
                String strA = android.support.v4.media.a.a("", iC0);
                int iC02 = s0Var.c0();
                if (iC02 > 0) {
                    strA = strA + "/" + iC02;
                }
                return new androidx.media3.extractor.metadata.id3.n(str, (String) null, k6.J(strA));
            }
        }
        androidx.media3.common.util.c0.n("MetadataUtil", "Failed to parse index/count attribute: " + androidx.media3.container.d.a(i10));
        return null;
    }

    private static int f(s0 s0Var) {
        int iB = s0Var.B();
        if (s0Var.B() == 1684108385) {
            s0Var.l0(8);
            int i10 = iB - 16;
            if (i10 == 1) {
                return s0Var.U();
            }
            if (i10 == 2) {
                return s0Var.c0();
            }
            if (i10 == 3) {
                return s0Var.X();
            }
            if (i10 == 4 && (s0Var.r() & 128) == 0) {
                return s0Var.Y();
            }
        }
        androidx.media3.common.util.c0.n("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    @q0
    private static androidx.media3.extractor.metadata.id3.i g(int i10, String str, s0 s0Var, boolean z10, boolean z11) {
        int iF = f(s0Var);
        if (z11) {
            iF = Math.min(1, iF);
        }
        if (iF >= 0) {
            return z10 ? new androidx.media3.extractor.metadata.id3.n(str, (String) null, k6.J(Integer.toString(iF))) : new androidx.media3.extractor.metadata.id3.e("und", str, Integer.toString(iF));
        }
        androidx.media3.common.util.c0.n("MetadataUtil", "Failed to parse uint8 attribute: " + androidx.media3.container.d.a(i10));
        return null;
    }

    @q0
    private static androidx.media3.extractor.metadata.id3.i h(s0 s0Var, int i10) {
        String strP = null;
        String strP2 = null;
        int i11 = -1;
        int i12 = -1;
        while (s0Var.g() < i10) {
            int iG = s0Var.g();
            int iB = s0Var.B();
            int iB2 = s0Var.B();
            s0Var.l0(4);
            if (iB2 == 1835360622) {
                strP = s0Var.P(iB - 12);
            } else if (iB2 == 1851878757) {
                strP2 = s0Var.P(iB - 12);
            } else {
                if (iB2 == 1684108385) {
                    i11 = iG;
                    i12 = iB;
                }
                s0Var.l0(iB - 12);
            }
        }
        if (strP == null || strP2 == null || i11 == -1) {
            return null;
        }
        s0Var.j0(i11);
        s0Var.l0(16);
        return new androidx.media3.extractor.metadata.id3.k(strP, strP2, s0Var.P(i12 - 16));
    }

    @q0
    public static androidx.media3.container.b i(s0 s0Var, int i10, String str) {
        while (true) {
            int iG = s0Var.g();
            if (iG >= i10) {
                return null;
            }
            int iB = s0Var.B();
            if (s0Var.B() == 1684108385) {
                int iB2 = s0Var.B();
                int iB3 = s0Var.B();
                int i11 = iB - 16;
                byte[] bArr = new byte[i11];
                s0Var.w(bArr, 0, i11);
                try {
                    return new androidx.media3.container.b(str, bArr, iB3, iB2);
                } catch (Exception unused) {
                    androidx.media3.common.util.l.a("Failed to parse metadata entry with key: ", str, "MetadataUtil");
                    return null;
                }
            }
            s0Var.j0(iG + iB);
        }
    }

    @q0
    private static androidx.media3.extractor.metadata.id3.n j(s0 s0Var) {
        String strA = androidx.media3.extractor.metadata.id3.j.a(f(s0Var) - 1);
        if (strA != null) {
            return new androidx.media3.extractor.metadata.id3.n("TCON", (String) null, k6.J(strA));
        }
        androidx.media3.common.util.c0.n("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    @q0
    private static androidx.media3.extractor.metadata.id3.n k(int i10, String str, s0 s0Var) {
        int iB = s0Var.B();
        if (s0Var.B() == 1684108385) {
            s0Var.l0(8);
            return new androidx.media3.extractor.metadata.id3.n(str, (String) null, k6.J(s0Var.P(iB - 16)));
        }
        androidx.media3.common.util.c0.n("MetadataUtil", "Failed to parse text attribute: " + androidx.media3.container.d.a(i10));
        return null;
    }

    public static void l(int i10, k0 k0Var, m0.b bVar) {
        if (i10 == 1 && k0Var.c()) {
            bVar.e0(k0Var.f55553a);
            bVar.f0(k0Var.f55554b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void m(int i10, @q0 g1 g1Var, m0.b bVar, @q0 g1 g1Var2, g1... g1VarArr) {
        if (g1Var2 == null) {
            g1Var2 = new g1(new g1.a[0]);
        }
        if (g1Var != null) {
            mb it = g1Var.f(androidx.media3.container.b.class).iterator();
            while (it.hasNext()) {
                androidx.media3.container.b bVar2 = (androidx.media3.container.b) it.next();
                if (!bVar2.f49508a.equals("com.android.capture.fps") || i10 == 2) {
                    g1Var2 = g1Var2.a(bVar2);
                }
            }
        }
        for (g1 g1Var3 : g1VarArr) {
            g1Var2 = g1Var2.b(g1Var3);
        }
        if (g1Var2.j() > 0) {
            bVar.s0(g1Var2);
        }
    }
}