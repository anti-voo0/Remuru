package androidx.media3.exoplayer.analytics;

import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.b5;
import androidx.media3.common.m0;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.x4;
import androidx.media3.exoplayer.analytics.b;
import androidx.media3.exoplayer.analytics.g4;
import androidx.media3.exoplayer.analytics.h4;
import androidx.media3.exoplayer.source.s0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: PlaybackStatsListener.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class i4 implements androidx.media3.exoplayer.analytics.b, g4.a {
    private long A0;
    private long B0;

    @androidx.annotation.q0
    private androidx.media3.common.m0 C0;

    @androidx.annotation.q0
    private androidx.media3.common.m0 D0;
    private b5 E0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final g4 f50533o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Map<String, b> f50534p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final Map<String, b.C0437b> f50535q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    @androidx.annotation.q0
    private final a f50536r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final boolean f50537s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final o4.b f50538t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private h4 f50539u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    @androidx.annotation.q0
    private String f50540v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private long f50541w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f50542x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f50543y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    @androidx.annotation.q0
    private Exception f50544z0;

    /* JADX INFO: compiled from: PlaybackStatsListener.java */
    public interface a {
        void a(b.C0437b c0437b, h4 h4Var);
    }

    /* JADX INFO: compiled from: PlaybackStatsListener.java */
    private static final class b {
        private long A;
        private long B;
        private long C;
        private long D;
        private long E;
        private int F;
        private int G;
        private int H;
        private long I;
        private boolean J;
        private boolean K;
        private boolean L;
        private boolean M;
        private boolean N;
        private long O;

        @androidx.annotation.q0
        private androidx.media3.common.m0 P;

        @androidx.annotation.q0
        private androidx.media3.common.m0 Q;
        private long R;
        private long S;
        private float T;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f50545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f50546b = new long[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<h4.c> f50547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<long[]> f50548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<h4.b> f50549e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<h4.b> f50550f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List<h4.a> f50551g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final List<h4.a> f50552h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f50553i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f50554j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f50555k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f50556l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f50557m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f50558n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f50559o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f50560p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f50561q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private long f50562r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f50563s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f50564t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private long f50565u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private long f50566v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private long f50567w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private long f50568x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private long f50569y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private long f50570z;

        public b(boolean z10, b.C0437b c0437b) {
            this.f50545a = z10;
            this.f50547c = z10 ? new ArrayList<>() : Collections.EMPTY_LIST;
            this.f50548d = z10 ? new ArrayList<>() : Collections.EMPTY_LIST;
            this.f50549e = z10 ? new ArrayList<>() : Collections.EMPTY_LIST;
            this.f50550f = z10 ? new ArrayList<>() : Collections.EMPTY_LIST;
            this.f50551g = z10 ? new ArrayList<>() : Collections.EMPTY_LIST;
            this.f50552h = z10 ? new ArrayList<>() : Collections.EMPTY_LIST;
            boolean z11 = false;
            this.H = 0;
            this.I = c0437b.f50408a;
            this.f50554j = -9223372036854775807L;
            this.f50562r = -9223372036854775807L;
            s0.b bVar = c0437b.f50411d;
            if (bVar != null && bVar.c()) {
                z11 = true;
            }
            this.f50553i = z11;
            this.f50565u = -1L;
            this.f50564t = -1L;
            this.f50563s = -1;
            this.T = 1.0f;
        }

        private long[] b(long j10) {
            return new long[]{j10, ((long[]) androidx.appcompat.view.menu.d.a(this.f50548d, 1))[1] + ((long) ((j10 - r0[0]) * this.T))};
        }

        private static boolean c(int i10, int i11) {
            return ((i10 != 1 && i10 != 2 && i10 != 14) || i11 == 1 || i11 == 2 || i11 == 14 || i11 == 3 || i11 == 4 || i11 == 9 || i11 == 11) ? false : true;
        }

        private static boolean d(int i10) {
            return i10 == 4 || i10 == 7;
        }

        private static boolean e(int i10) {
            return i10 == 3 || i10 == 4 || i10 == 9;
        }

        private static boolean f(int i10) {
            return i10 == 6 || i10 == 7 || i10 == 10;
        }

        private void g(long j10) {
            androidx.media3.common.m0 m0Var;
            int i10;
            if (this.H == 3 && (m0Var = this.Q) != null && (i10 = m0Var.f48322j) != -1) {
                long j11 = (long) ((j10 - this.S) * this.T);
                this.f50570z += j11;
                this.A = (j11 * ((long) i10)) + this.A;
            }
            this.S = j10;
        }

        private void h(long j10) {
            androidx.media3.common.m0 m0Var;
            if (this.H == 3 && (m0Var = this.P) != null) {
                long j11 = (long) ((j10 - this.R) * this.T);
                int i10 = m0Var.f48336x;
                if (i10 != -1) {
                    this.f50566v += j11;
                    this.f50567w = (((long) i10) * j11) + this.f50567w;
                }
                int i11 = m0Var.f48322j;
                if (i11 != -1) {
                    this.f50568x += j11;
                    this.f50569y = (j11 * ((long) i11)) + this.f50569y;
                }
            }
            this.R = j10;
        }

        private void i(b.C0437b c0437b, @androidx.annotation.q0 androidx.media3.common.m0 m0Var) {
            int i10;
            if (Objects.equals(this.Q, m0Var)) {
                return;
            }
            g(c0437b.f50408a);
            if (m0Var != null && this.f50565u == -1 && (i10 = m0Var.f48322j) != -1) {
                this.f50565u = i10;
            }
            this.Q = m0Var;
            if (this.f50545a) {
                this.f50550f.add(new h4.b(c0437b, m0Var));
            }
        }

        private void j(long j10) {
            if (f(this.H)) {
                long j11 = j10 - this.O;
                long j12 = this.f50562r;
                if (j12 == -9223372036854775807L || j11 > j12) {
                    this.f50562r = j11;
                }
            }
        }

        private void k(long j10, long j11) {
            if (this.f50545a) {
                if (this.H != 3) {
                    if (j11 == -9223372036854775807L) {
                        return;
                    }
                    if (!this.f50548d.isEmpty()) {
                        long j12 = ((long[]) androidx.appcompat.view.menu.d.a(this.f50548d, 1))[1];
                        if (j12 != j11) {
                            this.f50548d.add(new long[]{j10, j12});
                        }
                    }
                }
                if (j11 != -9223372036854775807L) {
                    this.f50548d.add(new long[]{j10, j11});
                } else {
                    if (this.f50548d.isEmpty()) {
                        return;
                    }
                    this.f50548d.add(b(j10));
                }
            }
        }

        private void l(b.C0437b c0437b, @androidx.annotation.q0 androidx.media3.common.m0 m0Var) {
            int i10;
            int i11;
            if (Objects.equals(this.P, m0Var)) {
                return;
            }
            h(c0437b.f50408a);
            if (m0Var != null) {
                if (this.f50563s == -1 && (i11 = m0Var.f48336x) != -1) {
                    this.f50563s = i11;
                }
                if (this.f50564t == -1 && (i10 = m0Var.f48322j) != -1) {
                    this.f50564t = i10;
                }
            }
            this.P = m0Var;
            if (this.f50545a) {
                this.f50549e.add(new h4.b(c0437b, m0Var));
            }
        }

        private int q(androidx.media3.common.m1 m1Var) {
            int playbackState = m1Var.getPlaybackState();
            if (this.J && this.K) {
                return 5;
            }
            if (this.M) {
                return 13;
            }
            if (!this.K) {
                return this.N ? 1 : 0;
            }
            if (this.L) {
                return 14;
            }
            if (playbackState == 4) {
                return 11;
            }
            if (playbackState != 2) {
                if (playbackState == 3) {
                    if (m1Var.p0()) {
                        return m1Var.M1() != 0 ? 9 : 3;
                    }
                    return 4;
                }
                if (playbackState != 1 || this.H == 0) {
                    return this.H;
                }
                return 12;
            }
            int i10 = this.H;
            if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 14) {
                return 2;
            }
            if (m1Var.p0()) {
                return m1Var.M1() != 0 ? 10 : 6;
            }
            return 7;
        }

        private void r(int i10, b.C0437b c0437b) {
            com.google.common.base.j0.d(c0437b.f50408a >= this.I);
            long j10 = c0437b.f50408a;
            long j11 = j10 - this.I;
            long[] jArr = this.f50546b;
            int i11 = this.H;
            jArr[i11] = jArr[i11] + j11;
            if (this.f50554j == -9223372036854775807L) {
                this.f50554j = j10;
            }
            this.f50557m |= c(i11, i10);
            this.f50555k |= e(i10);
            this.f50556l |= i10 == 11;
            if (!d(this.H) && d(i10)) {
                this.f50558n++;
            }
            if (i10 == 5) {
                this.f50560p++;
            }
            if (!f(this.H) && f(i10)) {
                this.f50561q++;
                this.O = c0437b.f50408a;
            }
            if (f(this.H) && this.H != 7 && i10 == 7) {
                this.f50559o++;
            }
            j(c0437b.f50408a);
            this.H = i10;
            this.I = c0437b.f50408a;
            if (this.f50545a) {
                this.f50547c.add(new h4.c(c0437b, i10));
            }
        }

        public h4 a(boolean z10) {
            long[] jArr;
            List list;
            long[] jArr2 = this.f50546b;
            List<long[]> list2 = this.f50548d;
            if (z10) {
                jArr = jArr2;
                list = list2;
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long[] jArrCopyOf = Arrays.copyOf(this.f50546b, 16);
                long jMax = Math.max(0L, jElapsedRealtime - this.I);
                int i10 = this.H;
                jArrCopyOf[i10] = jArrCopyOf[i10] + jMax;
                j(jElapsedRealtime);
                h(jElapsedRealtime);
                g(jElapsedRealtime);
                ArrayList arrayList = new ArrayList(this.f50548d);
                if (this.f50545a && this.H == 3) {
                    arrayList.add(b(jElapsedRealtime));
                }
                jArr = jArrCopyOf;
                list = arrayList;
            }
            int i11 = (this.f50557m || !this.f50555k) ? 1 : 0;
            long j10 = i11 != 0 ? -9223372036854775807L : jArr[2];
            int i12 = jArr[1] > 0 ? 1 : 0;
            List arrayList2 = z10 ? this.f50549e : new ArrayList(this.f50549e);
            List arrayList3 = z10 ? this.f50550f : new ArrayList(this.f50550f);
            List arrayList4 = z10 ? this.f50547c : new ArrayList(this.f50547c);
            long j11 = this.f50554j;
            boolean z11 = this.K;
            int i13 = !this.f50555k ? 1 : 0;
            boolean z12 = this.f50556l;
            int i14 = i11 ^ 1;
            int i15 = this.f50558n;
            int i16 = this.f50559o;
            int i17 = this.f50560p;
            int i18 = this.f50561q;
            long j12 = this.f50562r;
            boolean z13 = this.f50553i;
            long j13 = this.f50566v;
            long j14 = this.f50567w;
            long j15 = this.f50568x;
            long j16 = this.f50569y;
            long j17 = this.f50570z;
            long j18 = this.A;
            int i19 = this.f50563s;
            int i20 = i19 == -1 ? 0 : 1;
            long j19 = this.f50564t;
            int i21 = j19 == -1 ? 0 : 1;
            long j20 = this.f50565u;
            int i22 = j20 == -1 ? 0 : 1;
            long j21 = this.B;
            long j22 = this.C;
            long j23 = this.D;
            long j24 = this.E;
            int i23 = this.F;
            return new h4(1, jArr, arrayList4, list, j11, z11 ? 1 : 0, i13, z12 ? 1 : 0, i12, j10, i14, i15, i16, i17, i18, j12, z13 ? 1 : 0, arrayList2, arrayList3, j13, j14, j15, j16, j17, j18, i20, i21, i19, j19, i22, j20, j21, j22, j23, j24, i23 > 0 ? 1 : 0, i23, this.G, this.f50551g, this.f50552h);
        }

        public void m(androidx.media3.common.m1 m1Var, b.C0437b c0437b, boolean z10, long j10, boolean z11, int i10, boolean z12, boolean z13, @androidx.annotation.q0 PlaybackException playbackException, @androidx.annotation.q0 Exception exc, long j11, long j12, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.common.m0 m0Var2, @androidx.annotation.q0 b5 b5Var) {
            if (j10 != -9223372036854775807L) {
                k(c0437b.f50408a, j10);
                this.J = true;
            }
            if (m1Var.getPlaybackState() != 2) {
                this.J = false;
            }
            int playbackState = m1Var.getPlaybackState();
            if (playbackState == 1 || playbackState == 4 || z11) {
                this.L = false;
            }
            if (playbackException != null) {
                this.M = true;
                this.F++;
                if (this.f50545a) {
                    this.f50551g.add(new h4.a(c0437b, playbackException));
                }
            } else if (m1Var.e() == null) {
                this.M = false;
            }
            if (this.K && !this.L) {
                x4 x4VarW = m1Var.W();
                if (!x4VarW.e(2)) {
                    l(c0437b, null);
                }
                if (!x4VarW.e(1)) {
                    i(c0437b, null);
                }
            }
            if (m0Var != null) {
                l(c0437b, m0Var);
            }
            if (m0Var2 != null) {
                i(c0437b, m0Var2);
            }
            androidx.media3.common.m0 m0Var3 = this.P;
            if (m0Var3 != null && m0Var3.f48336x == -1 && b5Var != null) {
                m0.b bVarB = m0Var3.b();
                bVarB.H0(b5Var.f47842a);
                bVarB.i0(b5Var.f47843b);
                l(c0437b, bVarB.Q());
            }
            if (z13) {
                this.N = true;
            }
            if (z12) {
                this.E++;
            }
            this.D += (long) i10;
            this.B += j11;
            this.C += j12;
            if (exc != null) {
                this.G++;
                if (this.f50545a) {
                    this.f50552h.add(new h4.a(c0437b, exc));
                }
            }
            int iQ = q(m1Var);
            float f10 = m1Var.d().f48274a;
            if (this.H != iQ || this.T != f10) {
                k(c0437b.f50408a, z10 ? c0437b.f50412e : -9223372036854775807L);
                h(c0437b.f50408a);
                g(c0437b.f50408a);
            }
            this.T = f10;
            if (this.H != iQ) {
                r(iQ, c0437b);
            }
        }

        public void n(b.C0437b c0437b, boolean z10, long j10) {
            int i10 = 11;
            if (this.H != 11 && !z10) {
                i10 = 15;
            }
            k(c0437b.f50408a, j10);
            h(c0437b.f50408a);
            g(c0437b.f50408a);
            r(i10, c0437b);
        }

        public void o() {
            this.K = true;
        }

        public void p() {
            this.L = true;
            this.J = false;
        }
    }

    public i4(boolean z10, @androidx.annotation.q0 a aVar) {
        this.f50536r0 = aVar;
        this.f50537s0 = z10;
        y1 y1Var = new y1();
        this.f50533o0 = y1Var;
        this.f50534p0 = new HashMap();
        this.f50535q0 = new HashMap();
        this.f50539u0 = h4.f50494e0;
        this.f50538t0 = new o4.b();
        this.E0 = b5.f47838h;
        y1Var.b(this);
    }

    private Pair<b.C0437b, Boolean> F0(b.c cVar, String str) {
        s0.b bVar;
        b.C0437b c0437b = null;
        boolean zF = false;
        for (int i10 = 0; i10 < cVar.e(); i10++) {
            b.C0437b c0437bD = cVar.d(cVar.c(i10));
            boolean zF2 = this.f50533o0.f(c0437bD, str);
            if (c0437b == null || ((zF2 && !zF) || (zF2 == zF && c0437bD.f50408a > c0437b.f50408a))) {
                c0437b = c0437bD;
                zF = zF2;
            }
        }
        c0437b.getClass();
        if (!zF && (bVar = c0437b.f50411d) != null && bVar.c()) {
            long jH = c0437b.f50409b.o(c0437b.f50411d.f53722a, this.f50538t0).h(c0437b.f50411d.f53723b);
            if (jH == Long.MIN_VALUE) {
                jH = this.f50538t0.f48502d;
            }
            long j10 = jH + this.f50538t0.f48503e;
            long j11 = c0437b.f50408a;
            o4 o4Var = c0437b.f50409b;
            int i11 = c0437b.f50410c;
            s0.b bVar2 = c0437b.f50411d;
            b.C0437b c0437b2 = new b.C0437b(j11, o4Var, i11, new s0.b(bVar2.f53722a, bVar2.f53725d, bVar2.f53723b), androidx.media3.common.util.r1.Q2(j10), c0437b.f50409b, c0437b.f50414g, c0437b.f50415h, c0437b.f50416i, c0437b.f50417j);
            zF = this.f50533o0.f(c0437b2, str);
            c0437b = c0437b2;
        }
        return Pair.create(c0437b, Boolean.valueOf(zF));
    }

    private boolean I0(b.c cVar, String str, int i10) {
        return cVar.a(i10) && this.f50533o0.f(cVar.d(i10), str);
    }

    private void J0(b.c cVar) {
        for (int i10 = 0; i10 < cVar.e(); i10++) {
            int iC = cVar.c(i10);
            b.C0437b c0437bD = cVar.d(iC);
            if (iC == 0) {
                this.f50533o0.g(c0437bD);
            } else if (iC == 11) {
                this.f50533o0.c(c0437bD, this.f50542x0);
            } else {
                this.f50533o0.a(c0437bD);
            }
        }
    }

    @Override // androidx.media3.exoplayer.analytics.g4.a
    public void B0(b.C0437b c0437b, String str) {
        this.f50534p0.put(str, new b(this.f50537s0, c0437b));
        this.f50535q0.put(str, c0437b);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void C(b.C0437b c0437b, int i10, long j10) {
        this.f50543y0 = i10;
    }

    @Override // androidx.media3.exoplayer.analytics.g4.a
    public void D0(b.C0437b c0437b, String str) {
        b bVar = this.f50534p0.get(str);
        bVar.getClass();
        bVar.o();
    }

    @Override // androidx.media3.exoplayer.analytics.g4.a
    public void G(b.C0437b c0437b, String str, boolean z10) {
        b bVarRemove = this.f50534p0.remove(str);
        bVarRemove.getClass();
        b.C0437b c0437bRemove = this.f50535q0.remove(str);
        c0437bRemove.getClass();
        bVarRemove.n(c0437b, z10, str.equals(this.f50540v0) ? this.f50541w0 : -9223372036854775807L);
        h4 h4VarA = bVarRemove.a(true);
        this.f50539u0 = h4.W(this.f50539u0, h4VarA);
        a aVar = this.f50536r0;
        if (aVar != null) {
            aVar.a(c0437bRemove, h4VarA);
        }
    }

    public h4 G0() {
        int i10 = 1;
        h4[] h4VarArr = new h4[this.f50534p0.size() + 1];
        h4VarArr[0] = this.f50539u0;
        Iterator<b> it = this.f50534p0.values().iterator();
        while (it.hasNext()) {
            h4VarArr[i10] = it.next().a(false);
            i10++;
        }
        return h4.W(h4VarArr);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void H(b.C0437b c0437b, b5 b5Var) {
        this.E0 = b5Var;
    }

    @androidx.annotation.q0
    public h4 H0() {
        String strD = this.f50533o0.d();
        b bVar = strD == null ? null : this.f50534p0.get(strD);
        if (bVar == null) {
            return null;
        }
        return bVar.a(false);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void K(b.C0437b c0437b, androidx.media3.exoplayer.source.g0 g0Var) {
        int i10 = g0Var.f53207b;
        if (i10 == 2 || i10 == 0) {
            this.C0 = g0Var.f53208c;
        } else if (i10 == 1) {
            this.D0 = g0Var.f53208c;
        }
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void L(androidx.media3.common.m1 m1Var, b.c cVar) {
        if (cVar.e() == 0) {
            return;
        }
        J0(cVar);
        Iterator<String> it = this.f50534p0.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            Pair<b.C0437b, Boolean> pairF0 = F0(cVar, next);
            b bVar = this.f50534p0.get(next);
            boolean zI0 = I0(cVar, next, 11);
            boolean zI02 = I0(cVar, next, 1018);
            boolean zI03 = I0(cVar, next, 1011);
            boolean zI04 = I0(cVar, next, 1000);
            boolean zI05 = I0(cVar, next, 10);
            boolean z10 = I0(cVar, next, 1003) || I0(cVar, next, 1024);
            boolean zI06 = I0(cVar, next, 1006);
            boolean zI07 = I0(cVar, next, 1004);
            boolean zI08 = I0(cVar, next, 25);
            Iterator<String> it2 = it;
            bVar.m(m1Var, (b.C0437b) pairF0.first, ((Boolean) pairF0.second).booleanValue(), next.equals(this.f50540v0) ? this.f50541w0 : -9223372036854775807L, zI0, zI02 ? this.f50543y0 : 0, zI03, zI04, zI05 ? m1Var.e() : null, z10 ? this.f50544z0 : null, zI06 ? this.A0 : 0L, zI06 ? this.B0 : 0L, zI07 ? this.C0 : null, zI07 ? this.D0 : null, zI08 ? this.E0 : null);
            it = it2;
        }
        this.C0 = null;
        this.D0 = null;
        this.f50540v0 = null;
        if (cVar.a(1028)) {
            this.f50533o0.h(cVar.d(1028));
        }
    }

    @Override // androidx.media3.exoplayer.analytics.g4.a
    public void a(b.C0437b c0437b, String str, String str2) {
        b bVar = this.f50534p0.get(str);
        bVar.getClass();
        bVar.p();
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void d0(b.C0437b c0437b, m1.k kVar, m1.k kVar2, int i10) {
        if (this.f50540v0 == null) {
            this.f50540v0 = this.f50533o0.d();
            this.f50541w0 = kVar.f48436g;
        }
        this.f50542x0 = i10;
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void f(b.C0437b c0437b, int i10, long j10, long j11) {
        this.A0 = i10;
        this.B0 = j10;
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void h0(b.C0437b c0437b, androidx.media3.exoplayer.source.c0 c0Var, androidx.media3.exoplayer.source.g0 g0Var, IOException iOException, boolean z10) {
        this.f50544z0 = iOException;
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void k(b.C0437b c0437b, Exception exc) {
        this.f50544z0 = exc;
    }
}