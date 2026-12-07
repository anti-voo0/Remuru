package androidx.media3.exoplayer.dash.manifest;

import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: compiled from: SegmentBase.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    final i f51558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f51559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f51560c;

    /* JADX INFO: compiled from: SegmentBase.java */
    public static abstract class a extends k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f51561d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f51562e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        final List<d> f51563f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f51564g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f51565h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @m1
        final long f51566i;

        public a(@q0 i iVar, long j10, long j11, long j12, long j13, @q0 List<d> list, long j14, long j15, long j16) {
            super(iVar, j10, j11);
            this.f51561d = j12;
            this.f51562e = j13;
            this.f51563f = list;
            this.f51566i = j14;
            this.f51564g = j15;
            this.f51565h = j16;
        }

        public long c(long j10, long j11) {
            long jG = g(j10);
            return jG != -1 ? jG : (int) (i((j11 - this.f51565h) + this.f51566i, j10) - d(j10, j11));
        }

        public long d(long j10, long j11) {
            if (g(j10) == -1) {
                long j12 = this.f51564g;
                if (j12 != -9223372036854775807L) {
                    return Math.max(e(), i((j11 - this.f51565h) - j12, j10));
                }
            }
            return e();
        }

        public long e() {
            return this.f51561d;
        }

        public long f(long j10, long j11) {
            if (this.f51563f != null) {
                return -9223372036854775807L;
            }
            long jC = c(j10, j11) + d(j10, j11);
            return (h(jC, j10) + j(jC)) - this.f51566i;
        }

        public abstract long g(long j10);

        public final long h(long j10, long j11) {
            List<d> list = this.f51563f;
            if (list != null) {
                return (list.get((int) (j10 - this.f51561d)).f51572b * 1000000) / this.f51559b;
            }
            long jG = g(j11);
            return (jG == -1 || j10 != (e() + jG) - 1) ? (this.f51562e * 1000000) / this.f51559b : j11 - j(j10);
        }

        public long i(long j10, long j11) {
            long jE = e();
            long jG = g(j11);
            if (jG != 0) {
                if (this.f51563f != null) {
                    long j12 = (jG + jE) - 1;
                    long j13 = jE;
                    while (j13 <= j12) {
                        long j14 = ((j12 - j13) / 2) + j13;
                        long j15 = j(j14);
                        if (j15 < j10) {
                            j13 = j14 + 1;
                        } else {
                            if (j15 <= j10) {
                                return j14;
                            }
                            j12 = j14 - 1;
                        }
                    }
                    return j13 == jE ? j13 : j12;
                }
                long j16 = (j10 / ((this.f51562e * 1000000) / this.f51559b)) + this.f51561d;
                if (j16 >= jE) {
                    return jG == -1 ? j16 : Math.min(j16, (jE + jG) - 1);
                }
            }
            return jE;
        }

        public final long j(long j10) {
            List<d> list = this.f51563f;
            return r1.l2(list != null ? list.get((int) (j10 - this.f51561d)).f51571a - this.f51560c : (j10 - this.f51561d) * this.f51562e, 1000000L, this.f51559b);
        }

        public abstract i k(j jVar, long j10);

        public boolean l() {
            return this.f51563f != null;
        }
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static final class b extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @q0
        final List<i> f51567j;

        public b(i iVar, long j10, long j11, long j12, long j13, @q0 List<d> list, long j14, @q0 List<i> list2, long j15, long j16) {
            super(iVar, j10, j11, j12, j13, list, j14, j15, j16);
            this.f51567j = list2;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.k.a
        public long g(long j10) {
            return this.f51567j.size();
        }

        @Override // androidx.media3.exoplayer.dash.manifest.k.a
        public i k(j jVar, long j10) {
            return this.f51567j.get((int) (j10 - this.f51561d));
        }

        @Override // androidx.media3.exoplayer.dash.manifest.k.a
        public boolean l() {
            return true;
        }
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static final class c extends a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @q0
        final n f51568j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @q0
        final n f51569k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final long f51570l;

        public c(i iVar, long j10, long j11, long j12, long j13, long j14, @q0 List<d> list, long j15, @q0 n nVar, @q0 n nVar2, long j16, long j17) {
            super(iVar, j10, j11, j12, j14, list, j15, j16, j17);
            this.f51568j = nVar;
            this.f51569k = nVar2;
            this.f51570l = j13;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.k
        @q0
        public i a(j jVar) {
            n nVar = this.f51568j;
            if (nVar == null) {
                return this.f51558a;
            }
            m0 m0Var = jVar.f51545c;
            return new i(nVar.a(m0Var.f48313a, 0L, m0Var.f48322j, 0L), 0L, -1L);
        }

        @Override // androidx.media3.exoplayer.dash.manifest.k.a
        public long g(long j10) {
            if (this.f51563f != null) {
                return r0.size();
            }
            long j11 = this.f51570l;
            if (j11 != -1) {
                return (j11 - this.f51561d) + 1;
            }
            if (j10 != -9223372036854775807L) {
                return com.google.common.math.b.c(BigInteger.valueOf(j10).multiply(BigInteger.valueOf(this.f51559b)), BigInteger.valueOf(this.f51562e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // androidx.media3.exoplayer.dash.manifest.k.a
        public i k(j jVar, long j10) {
            List<d> list = this.f51563f;
            long j11 = list != null ? list.get((int) (j10 - this.f51561d)).f51571a : (j10 - this.f51561d) * this.f51562e;
            n nVar = this.f51569k;
            m0 m0Var = jVar.f51545c;
            return new i(nVar.a(m0Var.f48313a, j10, m0Var.f48322j, j11), 0L, -1L);
        }
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f51571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f51572b;

        public d(long j10, long j11) {
            this.f51571a = j10;
            this.f51572b = j11;
        }

        public boolean equals(@q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f51571a == dVar.f51571a && this.f51572b == dVar.f51572b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((int) this.f51571a) * 31) + ((int) this.f51572b);
        }
    }

    public k(@q0 i iVar, long j10, long j11) {
        this.f51558a = iVar;
        this.f51559b = j10;
        this.f51560c = j11;
    }

    @q0
    public i a(j jVar) {
        return this.f51558a;
    }

    public long b() {
        return r1.l2(this.f51560c, 1000000L, this.f51559b);
    }

    /* JADX INFO: compiled from: SegmentBase.java */
    public static class e extends k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f51573d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f51574e;

        public e(@q0 i iVar, long j10, long j11, long j12, long j13) {
            super(iVar, j10, j11);
            this.f51573d = j12;
            this.f51574e = j13;
        }

        @q0
        public i c() {
            long j10 = this.f51574e;
            if (j10 <= 0) {
                return null;
            }
            return new i(null, this.f51573d, j10);
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }
}