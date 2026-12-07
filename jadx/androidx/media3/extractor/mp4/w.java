package androidx.media3.extractor.mp4;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;

/* JADX INFO: compiled from: SmtaAtomUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f56277a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f56278b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f56279c = 7;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f56280d = 9;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f56281e = 12;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f56282f = 13;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f56283g = 21;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f56284h = 22;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f56285i = 23;

    private w() {
    }

    private static int a(int i10, s0 s0Var, int i11) {
        if (i10 == 12) {
            return androidx.media3.extractor.ts.c0.A;
        }
        if (i10 == 13) {
            return 120;
        }
        if (i10 == 21 && s0Var.a() >= 8 && s0Var.g() + 8 <= i11) {
            int iB = s0Var.B();
            int iB2 = s0Var.B();
            if (iB >= 12 && iB2 == 1936877170) {
                return s0Var.V();
            }
        }
        return -2147483647;
    }

    @q0
    public static g1 b(s0 s0Var, int i10) {
        s0Var.l0(12);
        while (s0Var.g() < i10) {
            int iG = s0Var.g();
            int iB = s0Var.B();
            if (s0Var.B() == 1935766900) {
                if (iB < 16) {
                    return null;
                }
                s0Var.l0(4);
                int i11 = -1;
                int i12 = 0;
                for (int i13 = 0; i13 < 2; i13++) {
                    int iU = s0Var.U();
                    int iU2 = s0Var.U();
                    if (iU == 0) {
                        i11 = iU2;
                    } else if (iU == 1) {
                        i12 = iU2;
                    }
                }
                int iA = a(i11, s0Var, i10);
                if (iA == -2147483647) {
                    return null;
                }
                return new g1(new androidx.media3.extractor.metadata.mp4.d(iA, i12));
            }
            s0Var.j0(iG + iB);
        }
        return null;
    }
}