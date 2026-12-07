package androidx.media3.extractor;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: CeaUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f55351a = "CeaUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f55352b = 1195456820;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f55353c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f55354d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f55355e = 181;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f55356f = 49;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f55357g = 47;

    private f() {
    }

    public static void a(long j10, androidx.media3.common.util.s0 s0Var, a1[] a1VarArr) {
        while (true) {
            if (s0Var.a() <= 1) {
                return;
            }
            int iC = c(s0Var);
            int iC2 = c(s0Var);
            int iG = s0Var.g() + iC2;
            if (iC2 == -1 || iC2 > s0Var.a()) {
                androidx.media3.common.util.c0.n("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iG = s0Var.j();
            } else if (iC == 4 && iC2 >= 8) {
                int iU = s0Var.U();
                int iC0 = s0Var.c0();
                int iB = iC0 == 49 ? s0Var.B() : 0;
                int iU2 = s0Var.U();
                if (iC0 == 47) {
                    s0Var.l0(1);
                }
                boolean z10 = iU == 181 && (iC0 == 49 || iC0 == 47) && iU2 == 3;
                if (iC0 == 49) {
                    z10 &= iB == 1195456820;
                }
                if (z10) {
                    b(j10, s0Var, a1VarArr);
                }
            }
            s0Var.j0(iG);
        }
    }

    public static void b(long j10, androidx.media3.common.util.s0 s0Var, a1[] a1VarArr) {
        int iU = s0Var.U();
        if ((iU & 64) != 0) {
            s0Var.l0(1);
            int i10 = (iU & 31) * 3;
            int iG = s0Var.g();
            for (a1 a1Var : a1VarArr) {
                s0Var.j0(iG);
                a1Var.b(s0Var, i10);
                com.google.common.base.j0.g0(j10 != -9223372036854775807L);
                a1Var.g(j10, 1, i10, 0, null);
            }
        }
    }

    private static int c(androidx.media3.common.util.s0 s0Var) {
        int i10 = 0;
        while (s0Var.a() != 0) {
            int iU = s0Var.U();
            i10 += iU;
            if (iU != 255) {
                return i10;
            }
        }
        return -1;
    }
}