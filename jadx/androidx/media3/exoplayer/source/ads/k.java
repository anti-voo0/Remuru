package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.b;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.source.s0;
import java.util.Objects;

/* JADX INFO: compiled from: ServerSideAdInsertionUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class k {
    private k() {
    }

    @androidx.annotation.j
    public static androidx.media3.common.b a(androidx.media3.common.b bVar, long j10, long j11, long... jArr) {
        long jF = f(j10, -1, bVar);
        int i10 = bVar.f47795e;
        while (i10 < bVar.f47792b && bVar.h(i10).f47809a != Long.MIN_VALUE && bVar.h(i10).f47809a <= jF) {
            i10++;
        }
        androidx.media3.common.b bVarE = bVar.K(i10, jF).G(i10, true).r(i10, jArr.length).s(i10, jArr).E(i10, j11);
        androidx.media3.common.b bVarQ = bVarE;
        for (int i11 = 0; i11 < jArr.length && jArr[i11] == 0; i11++) {
            bVarQ = bVarQ.Q(i10, i11);
        }
        return b(bVarQ, i10, r1.F2(jArr), j11);
    }

    private static androidx.media3.common.b b(androidx.media3.common.b bVar, int i10, long j10, long j11) {
        long j12 = (-j10) + j11;
        while (true) {
            i10++;
            if (i10 >= bVar.f47792b) {
                return bVar;
            }
            long j13 = bVar.h(i10).f47809a;
            if (j13 != Long.MIN_VALUE) {
                bVar = bVar.u(i10, j13 + j12);
            }
        }
    }

    public static int c(androidx.media3.common.b bVar, int i10) {
        int i11 = bVar.h(i10).f47810b;
        if (i11 == -1) {
            return 0;
        }
        return i11;
    }

    public static long d(long j10, s0.b bVar, androidx.media3.common.b bVar2) {
        return bVar.c() ? e(j10, bVar.f53723b, bVar.f53724c, bVar2) : f(j10, bVar.f53726e, bVar2);
    }

    public static long e(long j10, int i10, int i11, androidx.media3.common.b bVar) {
        int i12;
        b.C0428b c0428bH = bVar.h(i10);
        long j11 = j10 - c0428bH.f47809a;
        int i13 = bVar.f47795e;
        while (true) {
            i12 = 0;
            if (i13 >= i10) {
                break;
            }
            b.C0428b c0428bH2 = bVar.h(i13);
            while (i12 < c(bVar, i13)) {
                j11 -= c0428bH2.f47815g[i12];
                i12++;
            }
            j11 += c0428bH2.f47818j;
            i13++;
        }
        if (i11 < c(bVar, i10)) {
            while (i12 < i11) {
                j11 -= c0428bH.f47815g[i12];
                i12++;
            }
        }
        return j11;
    }

    public static long f(long j10, int i10, androidx.media3.common.b bVar) {
        if (i10 == -1) {
            i10 = bVar.f47792b;
        }
        long j11 = 0;
        for (int i11 = bVar.f47795e; i11 < i10; i11++) {
            b.C0428b c0428bH = bVar.h(i11);
            long j12 = c0428bH.f47809a;
            if (j12 == Long.MIN_VALUE || j12 > j10 - j11) {
                break;
            }
            for (int i12 = 0; i12 < c(bVar, i11); i12++) {
                j11 += c0428bH.f47815g[i12];
            }
            long j13 = c0428bH.f47818j;
            j11 -= j13;
            long j14 = c0428bH.f47809a;
            long j15 = j10 - j11;
            if (j13 + j14 > j15) {
                return Math.max(j14, j15);
            }
        }
        return j10 - j11;
    }

    public static long g(long j10, s0.b bVar, androidx.media3.common.b bVar2) {
        return bVar.c() ? i(j10, bVar.f53723b, bVar.f53724c, bVar2) : j(j10, bVar.f53726e, bVar2);
    }

    public static long h(m1 m1Var, Object obj) {
        o4 o4VarN1 = m1Var.N1();
        if (o4VarN1.z()) {
            return -9223372036854775807L;
        }
        o4.b bVarN = o4VarN1.n(m1Var.x0(), new o4.b(), false);
        if (!Objects.equals(bVarN.f48505g.f47791a, obj)) {
            return -9223372036854775807L;
        }
        if (!m1Var.w()) {
            return j(r1.N1(m1Var.b1()) - bVarN.f48503e, -1, bVarN.f48505g);
        }
        return i(r1.N1(m1Var.b1()), m1Var.a0(), m1Var.C0(), bVarN.f48505g);
    }

    public static long i(long j10, int i10, int i11, androidx.media3.common.b bVar) {
        int i12;
        b.C0428b c0428bH = bVar.h(i10);
        long j11 = j10 + c0428bH.f47809a;
        int i13 = bVar.f47795e;
        while (true) {
            i12 = 0;
            if (i13 >= i10) {
                break;
            }
            b.C0428b c0428bH2 = bVar.h(i13);
            while (i12 < c(bVar, i13)) {
                j11 += c0428bH2.f47815g[i12];
                i12++;
            }
            j11 -= c0428bH2.f47818j;
            i13++;
        }
        if (i11 < c(bVar, i10)) {
            while (i12 < i11) {
                j11 += c0428bH.f47815g[i12];
                i12++;
            }
        }
        return j11;
    }

    public static long j(long j10, int i10, androidx.media3.common.b bVar) {
        if (i10 == -1) {
            i10 = bVar.f47792b;
        }
        long j11 = 0;
        for (int i11 = bVar.f47795e; i11 < i10; i11++) {
            b.C0428b c0428bH = bVar.h(i11);
            long j12 = c0428bH.f47809a;
            if (j12 == Long.MIN_VALUE || j12 > j10) {
                break;
            }
            long j13 = j12 + j11;
            for (int i12 = 0; i12 < c(bVar, i11); i12++) {
                j11 += c0428bH.f47815g[i12];
            }
            long j14 = c0428bH.f47818j;
            j11 -= j14;
            if (c0428bH.f47809a + j14 > j10) {
                return Math.max(j13, j10 + j11);
            }
        }
        return j10 + j11;
    }
}