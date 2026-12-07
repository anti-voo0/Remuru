package androidx.media3.exoplayer;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Trace;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.audio.h;
import androidx.media3.common.b;
import androidx.media3.common.g1;
import androidx.media3.common.o4;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.d4;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.e5;
import androidx.media3.exoplayer.h5;
import androidx.media3.exoplayer.i;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.trackselection.e0;
import androidx.media3.exoplayer.v3;
import androidx.media3.exoplayer.v4;
import androidx.media3.exoplayer.w3;
import com.google.common.collect.k6;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: ExoPlayerImplInternal.java */
/* JADX INFO: loaded from: classes3.dex */
final class r3 implements Handler.Callback, r0.a, e0.b, v4.d, i.a, e5.a, h.b, androidx.media3.exoplayer.video.u {
    private static final int A3 = 39;
    private static final long C3 = 1000;
    private static final int D3 = 4000;
    private static final long E3 = 500000;
    private static final long F3 = 10000000;
    private static final int P2 = 1;
    private static final int Q2 = 2;
    private static final int R2 = 3;
    private static final int S2 = 4;
    private static final int T2 = 5;
    private static final int U2 = 6;
    private static final int V2 = 7;
    private static final int W2 = 8;
    private static final int X2 = 9;
    private static final int Y2 = 10;
    private static final int Z2 = 11;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private static final int f52723a3 = 12;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private static final int f52724b3 = 13;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private static final int f52725c3 = 14;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private static final int f52726d3 = 15;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private static final int f52727e3 = 16;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private static final int f52728f3 = 17;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private static final int f52729g3 = 18;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private static final int f52730h3 = 19;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private static final int f52731i3 = 20;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private static final int f52732j3 = 21;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private static final int f52733k3 = 22;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private static final int f52734l3 = 23;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private static final int f52735m3 = 25;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    private static final int f52736n3 = 26;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private static final int f52737o3 = 27;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private static final int f52738p3 = 28;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    private static final int f52739q3 = 29;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    private static final int f52740r3 = 30;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    private static final int f52741s3 = 31;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private static final int f52742t3 = 32;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private static final int f52743u3 = 33;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private static final int f52744v3 = 34;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    private static final int f52745w3 = 35;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    private static final int f52746x3 = 36;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    private static final int f52747y3 = 37;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    private static final int f52748z3 = 38;
    private final boolean A;
    private int A2;
    private final androidx.media3.common.audio.h B;

    @androidx.annotation.q0
    private h B2;
    private final boolean C;
    private long C2;
    private o5 D;
    private long D2;
    private int E2;

    @androidx.annotation.q0
    private o5 F;
    private boolean F2;
    private boolean G;

    @androidx.annotation.q0
    private ExoPlaybackException G2;
    private boolean H;
    private long H2;

    @androidx.annotation.q0
    private h I;
    private ExoPlayer.c J2;
    private int L;
    private c5 M;
    private boolean M2;
    private e Q;
    private boolean Q1;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l5[] f52749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i5[] f52750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f52751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.trackselection.e0 f52752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.media3.exoplayer.trackselection.f0 f52753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v3 f52754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.d f52755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.media3.common.util.x f52756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d5 f52757i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Looper f52758j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final o4.d f52759k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o4.b f52760l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f52761m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f52762n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final i f52763o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList<d> f52764p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f52765p0;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f52767p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.media3.common.util.k f52768q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f52769r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final g4 f52770s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final v4 f52771t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final u3 f52772u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f52773v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final androidx.media3.exoplayer.analytics.j4 f52774w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private boolean f52775w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f52776x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f52777x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final androidx.media3.exoplayer.analytics.a f52778y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f52779y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final androidx.media3.common.util.x f52780z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private boolean f52781z2;
    private static final String O2 = "ExoPlayerImplInternal";
    private static final long B3 = androidx.media3.common.util.r1.Q2(10000);
    private long L2 = -9223372036854775807L;
    private float N2 = 1.0f;
    private n5 E = n5.f52381j;
    private long I2 = -9223372036854775807L;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private long f52766p1 = -9223372036854775807L;
    private androidx.media3.common.o4 K2 = androidx.media3.common.o4.f48490a;

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    class a implements h5.c {
        a() {
        }

        @Override // androidx.media3.exoplayer.h5.c
        public void a() {
            r3.this.f52779y2 = true;
        }

        @Override // androidx.media3.exoplayer.h5.c
        public void b() {
            if (r3.this.i0() || r3.this.f52781z2) {
                r3.this.f52756h.n(2);
            }
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<v4.c> f52783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.exoplayer.source.s1 f52784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f52785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f52786d;

        /* synthetic */ b(List list, androidx.media3.exoplayer.source.s1 s1Var, int i10, long j10, a aVar) {
            this(list, s1Var, i10, j10);
        }

        private b(List<v4.c> list, androidx.media3.exoplayer.source.s1 s1Var, int i10, long j10) {
            this.f52783a = list;
            this.f52784b = s1Var;
            this.f52785c = i10;
            this.f52786d = j10;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f52787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f52788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f52789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.s1 f52790d;

        public c(int i10, int i11, int i12, androidx.media3.exoplayer.source.s1 s1Var) {
            this.f52787a = i10;
            this.f52788b = i11;
            this.f52789c = i12;
            this.f52790d = s1Var;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e5 f52791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f52793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        public Object f52794d;

        public d(e5 e5Var) {
            this.f52791a = e5Var;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f52794d;
            if ((obj == null) != (dVar.f52794d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.f52792b - dVar.f52792b;
            return i10 != 0 ? i10 : Long.compare(this.f52793c, dVar.f52793c);
        }

        public void b(int i10, long j10, Object obj) {
            this.f52792b = i10;
            this.f52793c = j10;
            this.f52794d = obj;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f52795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c5 f52796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f52797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f52798d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f52799e;

        public e(c5 c5Var) {
            this.f52796b = c5Var;
        }

        public void b(int i10) {
            this.f52795a |= i10 > 0;
            this.f52797c += i10;
        }

        public void c(c5 c5Var) {
            this.f52795a |= this.f52796b != c5Var;
            this.f52796b = c5Var;
        }

        public void d(int i10) {
            if (this.f52798d && this.f52799e != 5) {
                com.google.common.base.j0.d(i10 == 5);
                return;
            }
            this.f52795a = true;
            this.f52798d = true;
            this.f52799e = i10;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public interface f {
        void a(e eVar);
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s0.b f52800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f52801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f52802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f52803d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f52804e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f52805f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f52806g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f52807h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f52808i;

        public g(s0.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10) {
            this.f52800a = bVar;
            this.f52801b = j10;
            this.f52802c = j11;
            this.f52803d = z10;
            this.f52804e = z11;
            this.f52805f = z12;
            this.f52806g = z13;
            this.f52807h = z14;
            this.f52808i = i10;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.o4 f52809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f52810b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f52811c;

        public h(androidx.media3.common.o4 o4Var, int i10, long j10) {
            this.f52809a = o4Var;
            this.f52810b = i10;
            this.f52811c = j10;
        }
    }

    public r3(Context context, h5[] h5VarArr, h5[] h5VarArr2, androidx.media3.exoplayer.trackselection.e0 e0Var, androidx.media3.exoplayer.trackselection.f0 f0Var, v3 v3Var, androidx.media3.exoplayer.upstream.d dVar, int i10, boolean z10, androidx.media3.exoplayer.analytics.a aVar, o5 o5Var, u3 u3Var, long j10, boolean z11, boolean z12, Looper looper, androidx.media3.common.util.k kVar, f fVar, androidx.media3.exoplayer.analytics.j4 j4Var, @androidx.annotation.q0 d5 d5Var, ExoPlayer.c cVar, final androidx.media3.exoplayer.video.u uVar, boolean z13) {
        this.f52769r = fVar;
        this.f52752d = e0Var;
        this.f52753e = f0Var;
        this.f52754f = v3Var;
        this.f52755g = dVar;
        this.f52767p2 = i10;
        this.f52775w2 = z10;
        this.D = o5Var;
        this.f52772u = u3Var;
        this.f52773v = j10;
        this.H2 = j10;
        this.Y = z11;
        this.f52776x = z12;
        this.f52768q = kVar;
        this.f52774w = j4Var;
        this.J2 = cVar;
        this.f52778y = aVar;
        this.C = z13;
        this.f52761m = v3Var.l(j4Var);
        this.f52762n = v3Var.v(j4Var);
        c5 c5VarK = c5.k(f0Var);
        this.M = c5VarK;
        this.Q = new e(c5VarK);
        this.f52750b = new i5[h5VarArr.length];
        this.f52751c = new boolean[h5VarArr.length];
        i5.f fVarD = e0Var.d();
        this.f52749a = new l5[h5VarArr.length];
        boolean z14 = false;
        for (int i11 = 0; i11 < h5VarArr.length; i11++) {
            h5VarArr[i11].E(i11, j4Var, kVar);
            this.f52750b[i11] = h5VarArr[i11].P();
            if (fVarD != null) {
                this.f52750b[i11].Q(fVarD);
            }
            h5 h5Var = h5VarArr2[i11];
            if (h5Var != null) {
                h5Var.E(i11, j4Var, kVar);
                z14 = true;
            }
            this.f52749a[i11] = new l5(h5VarArr[i11], h5VarArr2[i11], i11);
        }
        this.A = z14;
        this.f52763o = new i(this, kVar);
        this.f52764p = new ArrayList<>();
        this.f52759k = new o4.d();
        this.f52760l = new o4.b();
        e0Var.e(this, dVar);
        this.F2 = true;
        androidx.media3.common.util.x xVarC = kVar.c(looper, null);
        this.f52780z = xVarC;
        this.f52770s = new g4(aVar, xVarC, new d4.a() { // from class: androidx.media3.exoplayer.n3
            @Override // androidx.media3.exoplayer.d4.a
            public final d4 a(e4 e4Var, long j11) {
                return this.f52378a.A(e4Var, j11);
            }
        }, cVar);
        this.f52771t = new v4(this, aVar, xVarC, j4Var);
        d5 d5Var2 = d5Var == null ? new d5(null) : d5Var;
        this.f52757i = d5Var2;
        Looper looperA = d5Var2.a();
        this.f52758j = looperA;
        androidx.media3.common.util.x xVarC2 = kVar.c(looperA, this);
        this.f52756h = xVarC2;
        this.B = new androidx.media3.common.audio.h(context, looperA, this);
        xVarC2.e(35, new androidx.media3.exoplayer.video.u() { // from class: androidx.media3.exoplayer.o3
            @Override // androidx.media3.exoplayer.video.u
            public final void j(long j11, long j12, androidx.media3.common.m0 m0Var, MediaFormat mediaFormat) {
                r3.k(this.f52403a, uVar, j11, j12, m0Var, mediaFormat);
            }
        }).a();
        xVarC2.e(39, new androidx.media3.exoplayer.image.d() { // from class: androidx.media3.exoplayer.p3
            @Override // androidx.media3.exoplayer.image.d
            public final void a(long j11, androidx.media3.common.m0 m0Var) {
                r3.l(this.f52696a, j11, m0Var);
            }
        }).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d4 A(e4 e4Var, long j10) {
        return new d4(this.f52750b, j10, this.f52752d, this.f52754f.u(this.f52774w), this.f52771t, e4Var, this.f52753e, this.J2.f50302a);
    }

    private void A0() throws ExoPlaybackException {
        d4 d4VarX;
        if (this.Z || !this.A || this.M2 || y() || (d4VarX = this.f52770s.x()) == null || d4VarX != this.f52770s.y() || d4VarX.k() == null || !d4VarX.k().f51309f || M(d4VarX.k()) > F3) {
            return;
        }
        this.f52770s.c();
        s0();
    }

    private void A1(androidx.media3.common.l1 l1Var) throws ExoPlaybackException {
        r1(l1Var);
        f0(this.f52763o.d(), true);
    }

    private void B(e5 e5Var) throws ExoPlaybackException {
        if (e5Var.l()) {
            return;
        }
        try {
            e5Var.i().o(e5Var.k(), e5Var.g());
        } finally {
            e5Var.m(true);
        }
    }

    private void B0() throws ExoPlaybackException {
        d4 d4VarY = this.f52770s.y();
        if (d4VarY == null) {
            return;
        }
        int i10 = 0;
        if (d4VarY.k() == null || this.Z) {
            if (d4VarY.f51311h.f51832k || this.Z) {
                l5[] l5VarArr = this.f52749a;
                int length = l5VarArr.length;
                while (i10 < length) {
                    l5 l5Var = l5VarArr[i10];
                    if (l5Var.x(d4VarY) && l5Var.r(d4VarY)) {
                        long j10 = d4VarY.f51311h.f51827f;
                        l5Var.O(d4VarY, (j10 == -9223372036854775807L || j10 == Long.MIN_VALUE) ? -9223372036854775807L : d4VarY.m() + d4VarY.f51311h.f51827f);
                    }
                    i10++;
                }
                return;
            }
            return;
        }
        if (h0()) {
            if (y() && this.f52770s.x() == this.f52770s.y()) {
                return;
            }
            if (d4VarY.k().f51309f || this.C2 >= d4VarY.k().n()) {
                if (!d4VarY.k().f51309f || M(d4VarY.k()) <= F3) {
                    androidx.media3.exoplayer.trackselection.f0 f0VarP = d4VarY.p();
                    d4 d4VarD = this.f52770s.d();
                    androidx.media3.exoplayer.trackselection.f0 f0VarP2 = d4VarD.p();
                    androidx.media3.common.o4 o4Var = this.M.f51278a;
                    p2(o4Var, d4VarD.f51311h.f51822a, o4Var, d4VarY.f51311h.f51822a, -9223372036854775807L, false);
                    if (d4VarD.f51309f && ((this.A && this.L2 != -9223372036854775807L) || d4VarD.f51304a.k() != -9223372036854775807L)) {
                        this.L2 = -9223372036854775807L;
                        boolean z10 = this.A && !this.M2;
                        if (z10) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < this.f52749a.length) {
                                    if (f0VarP2.c(i11) && this.f52749a[i11].m() != -2 && !androidx.media3.common.h1.a(f0VarP2.f53931c[i11].n().f48328p, f0VarP2.f53931c[i11].n().f48323k) && !this.f52749a[i11].u()) {
                                        z10 = false;
                                        break;
                                    }
                                    i11++;
                                } else {
                                    break;
                                }
                            }
                        }
                        if (!z10) {
                            l1(d4VarD.n());
                            if (d4VarD.s()) {
                                return;
                            }
                            this.f52770s.N(d4VarD);
                            a0(false);
                            o0();
                            return;
                        }
                    }
                    l5[] l5VarArr2 = this.f52749a;
                    int length2 = l5VarArr2.length;
                    while (i10 < length2) {
                        l5VarArr2[i10].F(f0VarP, f0VarP2, d4VarD.n());
                        i10++;
                    }
                }
            }
        }
    }

    private void C() {
        if (this.A && y()) {
            for (l5 l5Var : this.f52749a) {
                int iH = l5Var.h();
                l5Var.c(this.f52763o);
                this.A2 -= iH - l5Var.h();
            }
            this.L2 = -9223372036854775807L;
        }
    }

    private void C0() throws ExoPlaybackException {
        d4 d4VarY = this.f52770s.y();
        if (d4VarY == null || this.f52770s.u() == d4VarY || d4VarY.f51312i || !s2()) {
            return;
        }
        this.f52770s.y().f51312i = true;
    }

    private void C1(ExoPlayer.c cVar) {
        this.J2 = cVar;
        this.f52770s.X(this.M.f51278a, cVar);
    }

    private void D(int i10) throws ExoPlaybackException {
        int iH = this.f52749a[i10].h();
        this.f52749a[i10].b(this.f52763o);
        u0(i10, false);
        this.A2 -= iH;
    }

    private void D0() throws Throwable {
        c0(this.f52771t.j(), true);
    }

    private void E() throws ExoPlaybackException {
        for (int i10 = 0; i10 < this.f52749a.length; i10++) {
            D(i10);
        }
        this.L2 = -9223372036854775807L;
    }

    private void E0(c cVar) throws Throwable {
        this.Q.b(1);
        c0(this.f52771t.x(cVar.f52787a, cVar.f52788b, cVar.f52789c, cVar.f52790d), false);
    }

    private void E1(int i10) throws ExoPlaybackException {
        this.f52767p2 = i10;
        int iZ = this.f52770s.Z(this.M.f51278a, i10);
        if ((iZ & 1) != 0) {
            e1(true);
        } else if ((iZ & 2) != 0) {
            C();
        }
        a0(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void F() throws ExoPlaybackException, IOException {
        boolean z10;
        boolean z11;
        long j10;
        boolean z12;
        boolean z13;
        c5 c5Var;
        int i10;
        long jA = this.f52768q.a();
        this.f52756h.p(2);
        if (!this.C) {
            j2();
        }
        int i11 = this.M.f51282e;
        if (i11 == 1 || i11 == 4) {
            return;
        }
        if (this.C) {
            j2();
        }
        d4 d4VarU = this.f52770s.u();
        if (d4VarU == null) {
            c1(jA);
            return;
        }
        Trace.beginSection("doSomeWork");
        o2();
        if (d4VarU.f51309f) {
            this.D2 = androidx.media3.common.util.r1.N1(this.f52768q.elapsedRealtime());
            d4VarU.f51304a.x(this.M.f51296s - this.f52761m, this.f52762n);
            z10 = true;
            z11 = true;
            int i12 = 0;
            while (true) {
                l5[] l5VarArr = this.f52749a;
                if (i12 >= l5VarArr.length) {
                    break;
                }
                l5 l5Var = l5VarArr[i12];
                if (l5Var.h() == 0) {
                    u0(i12, false);
                } else {
                    l5Var.I(this.C2, this.D2);
                    z10 = z10 && l5Var.t();
                    boolean zA = l5Var.a(d4VarU);
                    u0(i12, zA);
                    z11 = z11 && zA;
                    if (!zA) {
                        t0(i12);
                    }
                }
                i12++;
            }
        } else {
            d4VarU.f51304a.u();
            z10 = true;
            z11 = true;
        }
        long j11 = d4VarU.f51311h.f51827f;
        if (z10 && d4VarU.f51309f) {
            if (j11 != -9223372036854775807L) {
                j10 = -9223372036854775807L;
                if (j11 <= this.M.f51296s) {
                }
                if (z12 && this.Z) {
                    this.Z = false;
                    y1(false, this.M.f51291n, false, 5);
                }
                if (z12 && d4VarU.f51311h.f51832k) {
                    P1(4);
                    e2();
                } else if (this.M.f51282e != 2 && Z1(z11)) {
                    P1(3);
                    this.G2 = null;
                    if (X1()) {
                        r2(false, false);
                        this.f52763o.g();
                        b2();
                    }
                } else if (this.M.f51282e == 3 && (this.A2 != 0 ? !z11 : !m0())) {
                    r2(X1(), false);
                    P1(2);
                    if (this.f52765p0) {
                        I0();
                        this.f52772u.d();
                    }
                    e2();
                }
                if (this.M.f51282e == 2) {
                    int i13 = 0;
                    while (true) {
                        l5[] l5VarArr2 = this.f52749a;
                        if (i13 >= l5VarArr2.length) {
                            break;
                        }
                        if (l5VarArr2[i13].x(d4VarU)) {
                            t0(i13);
                        }
                        i13++;
                    }
                    c5 c5Var2 = this.M;
                    if (c5Var2.f51284g || c5Var2.f51295r >= E3 || !k0(this.f52770s.n()) || !X1()) {
                        this.I2 = j10;
                    } else if (this.I2 == j10) {
                        this.I2 = this.f52768q.elapsedRealtime();
                    } else if (this.f52768q.elapsedRealtime() - this.I2 >= 4000) {
                        throw new StuckPlayerException(0, 4000);
                    }
                }
                boolean z14 = X1() && this.M.f51282e == 3;
                z13 = this.f52781z2 && this.f52779y2 && z14;
                c5Var = this.M;
                if (c5Var.f51293p != z13) {
                    this.M = c5Var.i(z13);
                }
                this.f52779y2 = false;
                if (!z13 && (i10 = this.M.f51282e) != 4 && (z14 || i10 == 2 || (i10 == 3 && this.A2 != 0))) {
                    c1(jA);
                }
                Trace.endSection();
            }
            j10 = -9223372036854775807L;
            z12 = true;
            if (z12) {
                this.Z = false;
                y1(false, this.M.f51291n, false, 5);
            }
            if (z12) {
                if (this.M.f51282e != 2) {
                    if (this.M.f51282e == 3) {
                        r2(X1(), false);
                        P1(2);
                        if (this.f52765p0) {
                        }
                        e2();
                    }
                }
            }
            if (this.M.f51282e == 2) {
            }
            if (X1()) {
            }
            if (this.f52781z2) {
            }
            c5Var = this.M;
            if (c5Var.f51293p != z13) {
            }
            this.f52779y2 = false;
            if (!z13) {
                c1(jA);
            }
            Trace.endSection();
        }
        j10 = -9223372036854775807L;
        z12 = false;
        if (z12) {
        }
        if (z12) {
        }
        if (this.M.f51282e == 2) {
        }
        if (X1()) {
        }
        if (this.f52781z2) {
        }
        c5Var = this.M;
        if (c5Var.f51293p != z13) {
        }
        this.f52779y2 = false;
        if (!z13) {
        }
        Trace.endSection();
    }

    private void G(d4 d4Var, int i10, boolean z10, long j10) throws ExoPlaybackException {
        l5 l5Var = this.f52749a[i10];
        if (l5Var.y()) {
            return;
        }
        boolean z11 = d4Var == this.f52770s.u();
        androidx.media3.exoplayer.trackselection.f0 f0VarP = d4Var.p();
        k5 k5Var = f0VarP.f53930b[i10];
        androidx.media3.exoplayer.trackselection.v vVar = f0VarP.f53931c[i10];
        boolean z12 = X1() && this.M.f51282e == 3;
        boolean z13 = !z10 && z12;
        this.A2++;
        l5Var.e(k5Var, vVar, d4Var.f51306c[i10], this.C2, z13, z11, j10, d4Var.m(), d4Var.f51311h.f51822a, this.f52763o);
        l5Var.n(11, new a(), d4Var);
        if (z12 && z11) {
            l5Var.X();
        }
    }

    private void G0() {
        for (d4 d4VarU = this.f52770s.u(); d4VarU != null; d4VarU = d4VarU.k()) {
            for (androidx.media3.exoplayer.trackselection.v vVar : d4VarU.p().f53931c) {
                if (vVar != null) {
                    vVar.g();
                }
            }
        }
    }

    private void G1(boolean z10) throws Throwable {
        if (!z10) {
            if (this.I != null && this.H && !this.f52756h.d(37)) {
                this.L++;
            }
            final int i10 = this.L;
            if (i10 > 0) {
                this.f52780z.l(new Runnable() { // from class: androidx.media3.exoplayer.l3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f52118a.f52778y.j0(i10);
                    }
                });
            }
            this.L = 0;
            this.H = false;
            this.f52756h.p(37);
            h hVar = this.I;
            if (hVar != null) {
                f1(hVar);
                this.I = null;
                this.H = false;
            }
        }
        this.G = z10;
        x();
    }

    private void H() throws ExoPlaybackException {
        I(new boolean[this.f52749a.length], this.f52770s.y().n());
    }

    private void H0(boolean z10) {
        for (d4 d4VarU = this.f52770s.u(); d4VarU != null; d4VarU = d4VarU.k()) {
            for (androidx.media3.exoplayer.trackselection.v vVar : d4VarU.p().f53931c) {
                if (vVar != null) {
                    vVar.u(z10);
                }
            }
        }
    }

    private void I(boolean[] zArr, long j10) throws ExoPlaybackException {
        long j11;
        d4 d4VarY = this.f52770s.y();
        androidx.media3.exoplayer.trackselection.f0 f0VarP = d4VarY.p();
        for (int i10 = 0; i10 < this.f52749a.length; i10++) {
            if (!f0VarP.c(i10)) {
                this.f52749a[i10].L();
            }
        }
        int i11 = 0;
        while (i11 < this.f52749a.length) {
            if (!f0VarP.c(i11) || this.f52749a[i11].x(d4VarY)) {
                j11 = j10;
            } else {
                j11 = j10;
                G(d4VarY, i11, zArr[i11], j11);
            }
            i11++;
            j10 = j11;
        }
    }

    private void I0() {
        for (d4 d4VarU = this.f52770s.u(); d4VarU != null; d4VarU = d4VarU.k()) {
            for (androidx.media3.exoplayer.trackselection.v vVar : d4VarU.p().f53931c) {
                if (vVar != null) {
                    vVar.o();
                }
            }
        }
    }

    private void I1(n5 n5Var) throws ExoPlaybackException {
        this.E = n5Var;
        x();
    }

    private k6<androidx.media3.common.g1> K(androidx.media3.exoplayer.trackselection.v[] vVarArr) {
        k6.a aVar = new k6.a();
        boolean z10 = false;
        for (androidx.media3.exoplayer.trackselection.v vVar : vVarArr) {
            if (vVar != null) {
                androidx.media3.common.g1 g1Var = vVar.q(0).f48324l;
                if (g1Var == null) {
                    aVar.j(new androidx.media3.common.g1(new g1.a[0]));
                } else {
                    aVar.j(g1Var);
                    z10 = true;
                }
            }
        }
        return z10 ? aVar.e() : k6.I();
    }

    private void K1(o5 o5Var) {
        this.D = o5Var;
    }

    private long L() {
        c5 c5Var = this.M;
        return O(c5Var.f51278a, c5Var.f51279b.f53722a, c5Var.f51296s);
    }

    private void L0() throws ExoPlaybackException {
        this.Q.b(1);
        T0(false, false, false, true);
        this.f52754f.f(this.f52774w);
        P1(this.M.f51278a.z() ? 4 : 2);
        l2();
        this.f52771t.y(this.f52755g.g());
        this.f52756h.n(2);
    }

    private long M(d4 d4Var) {
        com.google.common.base.j0.g0(d4Var.f51309f);
        return (long) ((d4Var.n() - this.C2) / this.f52763o.d().f48274a);
    }

    private void M1(boolean z10) throws ExoPlaybackException {
        this.f52775w2 = z10;
        int iA0 = this.f52770s.a0(this.M.f51278a, z10);
        if ((iA0 & 1) != 0) {
            e1(true);
        } else if ((iA0 & 2) != 0) {
            C();
        }
        a0(false);
    }

    private long N() {
        long jMin = this.M.f51282e == 3 ? 1000L : B3;
        for (l5 l5Var : this.f52749a) {
            jMin = Math.min(jMin, androidx.media3.common.util.r1.Q2(l5Var.j(this.C2, this.D2)));
        }
        if (!this.M.n()) {
            return jMin;
        }
        d4 d4VarK = this.f52770s.u() != null ? this.f52770s.u().k() : null;
        if (d4VarK != null) {
            return (((float) androidx.media3.common.util.r1.N1(jMin)) * this.M.f51292o.f48274a) + ((float) this.C2) >= ((float) d4VarK.n()) ? Math.min(jMin, B3) : jMin;
        }
        return jMin;
    }

    private void N0(androidx.media3.common.util.p pVar) {
        try {
            T0(true, false, true, false);
            O0();
            this.f52754f.r(this.f52774w);
            this.B.i();
            this.f52752d.j();
            P1(1);
        } finally {
            this.f52756h.f(null);
            this.f52757i.b();
            pVar.g();
        }
    }

    private long O(androidx.media3.common.o4 o4Var, Object obj, long j10) {
        o4Var.w(o4Var.o(obj, this.f52760l).f48501c, this.f52759k);
        o4.d dVar = this.f52759k;
        if (dVar.f48525f != -9223372036854775807L && dVar.j()) {
            o4.d dVar2 = this.f52759k;
            if (dVar2.f48528i) {
                return androidx.media3.common.util.r1.N1(androidx.media3.common.util.r1.G0(dVar2.f48526g) - this.f52759k.f48525f) - (j10 + this.f52760l.f48503e);
            }
        }
        return -9223372036854775807L;
    }

    private void O0() {
        for (int i10 = 0; i10 < this.f52749a.length; i10++) {
            this.f52750b[i10].B();
            this.f52749a[i10].H();
        }
    }

    private void O1(androidx.media3.exoplayer.source.s1 s1Var) throws Throwable {
        this.Q.b(1);
        c0(this.f52771t.F(s1Var), false);
    }

    private long P(d4 d4Var) {
        if (d4Var == null) {
            return 0L;
        }
        long jM = d4Var.m();
        if (!d4Var.f51309f) {
            return jM;
        }
        int i10 = 0;
        while (true) {
            l5[] l5VarArr = this.f52749a;
            if (i10 >= l5VarArr.length) {
                return jM;
            }
            if (l5VarArr[i10].x(d4Var)) {
                long jK = this.f52749a[i10].k(d4Var);
                if (jK == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM = Math.max(jK, jM);
            }
            i10++;
        }
    }

    private void P0(int i10, int i11, androidx.media3.exoplayer.source.s1 s1Var) throws Throwable {
        this.Q.b(1);
        c0(this.f52771t.C(i10, i11, s1Var), false);
    }

    private void P1(int i10) {
        c5 c5Var = this.M;
        if (c5Var.f51282e != i10) {
            if (i10 != 2) {
                this.I2 = -9223372036854775807L;
            }
            if (i10 != 3 && c5Var.f51293p) {
                this.M = c5Var.i(false);
            }
            this.M = this.M.h(i10);
        }
    }

    private Pair<s0.b, Long> Q(androidx.media3.common.o4 o4Var) {
        if (o4Var.z()) {
            return Pair.create(c5.l(), 0L);
        }
        Pair pairS = o4Var.s(this.f52759k, this.f52760l, o4Var.h(this.f52775w2), -9223372036854775807L);
        s0.b bVarR = this.f52770s.R(o4Var, pairS.first, 0L);
        long jLongValue = ((Long) pairS.second).longValue();
        if (bVarR.c()) {
            o4Var.o(bVarR.f53722a, this.f52760l);
            jLongValue = bVarR.f53724c == this.f52760l.o(bVarR.f53723b) ? this.f52760l.f48505g.f47793c : 0L;
        }
        return Pair.create(bVarR, Long.valueOf(jLongValue));
    }

    private void Q1(androidx.media3.exoplayer.video.u uVar) throws ExoPlaybackException {
        for (l5 l5Var : this.f52749a) {
            l5Var.U(uVar);
        }
    }

    private void R0() throws ExoPlaybackException {
        int i10;
        float f10 = this.f52763o.d().f48274a;
        d4 d4VarU = this.f52770s.u();
        d4 d4VarY = this.f52770s.y();
        androidx.media3.exoplayer.trackselection.f0 f0Var = null;
        boolean z10 = true;
        while (d4VarU != null && d4VarU.f51309f) {
            c5 c5Var = this.M;
            androidx.media3.exoplayer.trackselection.f0 f0VarZ = d4VarU.z(f10, c5Var.f51278a, c5Var.f51289l);
            androidx.media3.exoplayer.trackselection.f0 f0Var2 = d4VarU == this.f52770s.u() ? f0VarZ : f0Var;
            if (!f0VarZ.a(d4VarU.p())) {
                if (z10) {
                    d4 d4VarU2 = this.f52770s.u();
                    boolean z11 = (this.f52770s.N(d4VarU2) & 1) != 0;
                    boolean[] zArr = new boolean[this.f52749a.length];
                    f0Var2.getClass();
                    long jB = d4VarU2.b(f0Var2, this.M.f51296s, z11, zArr);
                    c5 c5Var2 = this.M;
                    boolean z12 = (c5Var2.f51282e == 4 || jB == c5Var2.f51296s) ? false : true;
                    c5 c5Var3 = this.M;
                    i10 = 4;
                    this.M = g0(c5Var3.f51279b, jB, c5Var3.f51280c, c5Var3.f51281d, z12, 5);
                    if (z12) {
                        V0(jB, true);
                    }
                    C();
                    boolean[] zArr2 = new boolean[this.f52749a.length];
                    int i11 = 0;
                    while (true) {
                        l5[] l5VarArr = this.f52749a;
                        if (i11 >= l5VarArr.length) {
                            break;
                        }
                        int iH = l5VarArr[i11].h();
                        zArr2[i11] = this.f52749a[i11].y();
                        this.f52749a[i11].B(d4VarU2.f51306c[i11], this.f52763o, this.C2, zArr[i11]);
                        if (iH - this.f52749a[i11].h() > 0) {
                            u0(i11, false);
                        }
                        this.A2 -= iH - this.f52749a[i11].h();
                        i11++;
                    }
                    I(zArr2, this.C2);
                    d4VarU2.f51312i = true;
                } else {
                    i10 = 4;
                    this.f52770s.N(d4VarU);
                    if (d4VarU.f51309f) {
                        long jMax = Math.max(d4VarU.f51311h.f51823b, d4VarU.C(this.C2));
                        if (this.A && y() && this.f52770s.x() == d4VarU) {
                            C();
                        }
                        d4VarU.a(f0VarZ, jMax, false);
                    }
                }
                a0(true);
                if (this.M.f51282e != i10) {
                    o0();
                    o2();
                    this.f52756h.n(2);
                    return;
                }
                return;
            }
            f0Var = f0Var2;
            if (d4VarU == d4VarY) {
                z10 = false;
            }
            d4VarU = d4VarU.k();
        }
    }

    private o5 S(long j10) {
        n5 n5Var;
        Double d10;
        if (!this.G || j10 == -9223372036854775807L || (d10 = (n5Var = this.E).f52383b) == null || n5Var.f52384c == null) {
            return this.D;
        }
        double d11 = j10;
        double dDoubleValue = d10.doubleValue() * d11;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        long jQ = com.google.common.math.c.q(dDoubleValue, roundingMode);
        long jQ2 = com.google.common.math.c.q(this.E.f52384c.doubleValue() * d11, roundingMode);
        o5 o5Var = this.F;
        if (o5Var == null || o5Var.f52413a != jQ || o5Var.f52414b != jQ2) {
            this.F = new o5(jQ, jQ2);
        }
        return this.F;
    }

    private void S0() throws ExoPlaybackException {
        R0();
        e1(true);
    }

    private void S1(@androidx.annotation.q0 Object obj, @androidx.annotation.q0 androidx.media3.common.util.p pVar) throws ExoPlaybackException {
        for (l5 l5Var : this.f52749a) {
            l5Var.V(obj);
        }
        int i10 = this.M.f51282e;
        if (i10 == 3 || i10 == 2) {
            this.f52756h.n(2);
        }
        if (pVar != null) {
            pVar.g();
        }
    }

    private long T() {
        if (this.M.f51282e != 3 || X1()) {
            return B3;
        }
        return 1000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009e A[PHI: r2 r6 r8
      0x009e: PHI (r2v2 androidx.media3.exoplayer.source.s0$b) = (r2v1 androidx.media3.exoplayer.source.s0$b), (r2v12 androidx.media3.exoplayer.source.s0$b) binds: [B:28:0x0074, B:30:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r6v3 long) = (r6v2 long), (r6v10 long) binds: [B:28:0x0074, B:30:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r8v2 long) = (r8v1 long), (r8v7 long) binds: [B:28:0x0074, B:30:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6 A[PHI: r0
      0x00e6: PHI (r0v12 androidx.media3.common.o4) = 
      (r0v37 androidx.media3.common.o4)
      (r0v38 androidx.media3.common.o4)
      (r0v39 androidx.media3.common.o4)
      (r0v40 androidx.media3.common.o4)
     binds: [B:34:0x00ab, B:36:0x00af, B:38:0x00c0, B:40:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void T0(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        androidx.media3.common.o4 o4Var;
        s0.b bVar;
        this.f52756h.p(2);
        this.H = false;
        if (this.I != null) {
            this.Q.b(1);
            this.I = null;
        }
        this.G2 = null;
        r2(false, true);
        this.f52763o.h();
        this.C2 = 1000000000000L;
        try {
            E();
        } catch (ExoPlaybackException | RuntimeException e10) {
            androidx.media3.common.util.c0.e("ExoPlayerImplInternal", "Disable failed.", e10);
        }
        if (z10) {
            for (l5 l5Var : this.f52749a) {
                try {
                    l5Var.L();
                } catch (RuntimeException e11) {
                    androidx.media3.common.util.c0.e("ExoPlayerImplInternal", "Reset failed.", e11);
                }
            }
        }
        this.A2 = 0;
        c5 c5Var = this.M;
        s0.b bVar2 = c5Var.f51279b;
        long jLongValue = c5Var.f51296s;
        long j10 = (this.M.f51279b.c() || n0(this.M, this.f52760l)) ? this.M.f51280c : this.M.f51296s;
        if (z11) {
            this.B2 = null;
            Pair<s0.b, Long> pairQ = Q(this.M.f51278a);
            bVar2 = (s0.b) pairQ.first;
            jLongValue = ((Long) pairQ.second).longValue();
            j10 = -9223372036854775807L;
            z14 = bVar2.equals(this.M.f51279b) ? false : true;
        }
        long j11 = jLongValue;
        long j12 = j10;
        this.f52770s.g();
        this.Q1 = false;
        androidx.media3.common.o4 o4Var2 = this.M.f51278a;
        androidx.media3.common.o4 o4Var3 = o4Var2;
        if (z12) {
            boolean z15 = o4Var2 instanceof f5;
            o4Var3 = o4Var2;
            if (z15) {
                f5 f5VarP = ((f5) o4Var2).P(this.f52771t.r());
                o4Var3 = f5VarP;
                if (bVar2.f53723b != -1) {
                    f5VarP.o(bVar2.f53722a, this.f52760l);
                    int i10 = this.f52760l.f48501c;
                    o4.d dVar = this.f52759k;
                    f5VarP.x(i10, dVar, 0L);
                    o4Var3 = f5VarP;
                    if (dVar.j()) {
                        o4Var = f5VarP;
                        bVar = new s0.b(bVar2.f53722a, bVar2.f53725d);
                    } else {
                        o4Var = o4Var3;
                        bVar = bVar2;
                    }
                }
            }
        }
        c5 c5Var2 = this.M;
        int i11 = c5Var2.f51282e;
        ExoPlaybackException exoPlaybackException = z13 ? null : c5Var2.f51283f;
        androidx.media3.exoplayer.source.f2 f2Var = z14 ? androidx.media3.exoplayer.source.f2.f53197e : c5Var2.f51285h;
        androidx.media3.exoplayer.trackselection.f0 f0Var = z14 ? this.f52753e : c5Var2.f51286i;
        List listI = z14 ? k6.I() : c5Var2.f51287j;
        c5 c5Var3 = this.M;
        this.M = new c5(o4Var, bVar, j12, j11, i11, exoPlaybackException, false, f2Var, f0Var, listI, bVar, c5Var3.f51289l, c5Var3.f51290m, c5Var3.f51291n, c5Var3.f51292o, j11, 0L, j11, 0L, false);
        if (z12) {
            this.f52770s.M();
            this.f52771t.A();
        }
    }

    private long U() {
        return V(this.M.f51294q);
    }

    private void U0() {
        d4 d4VarU = this.f52770s.u();
        this.Z = d4VarU != null && d4VarU.f51311h.f51831j && this.Y;
    }

    private void U1(float f10) throws ExoPlaybackException {
        this.N2 = f10;
        float fG = this.B.g() * f10;
        for (l5 l5Var : this.f52749a) {
            l5Var.W(fG);
        }
    }

    private long V(long j10) {
        d4 d4VarN = this.f52770s.n();
        if (d4VarN == null) {
            return 0L;
        }
        return Math.max(0L, j10 - d4VarN.C(this.C2));
    }

    private void V0(long j10, boolean z10) throws ExoPlaybackException {
        d4 d4VarU = this.f52770s.u();
        long jD = d4VarU == null ? j10 + 1000000000000L : d4VarU.D(j10);
        this.C2 = jD;
        this.f52763o.e(jD);
        for (l5 l5Var : this.f52749a) {
            l5Var.M(d4VarU, this.C2, z10);
        }
        G0();
    }

    private boolean V1() {
        d4 d4VarU;
        d4 d4VarK;
        return X1() && !this.Z && (d4VarU = this.f52770s.u()) != null && (d4VarK = d4VarU.k()) != null && this.C2 >= d4VarK.n() && d4VarK.f51312i;
    }

    private void W(int i10) throws ExoPlaybackException {
        c5 c5Var = this.M;
        n2(c5Var.f51289l, i10, c5Var.f51291n, c5Var.f51290m);
    }

    private static void W0(androidx.media3.common.o4 o4Var, d dVar, o4.d dVar2, o4.b bVar) {
        int i10 = o4Var.x(o4Var.o(dVar.f52794d, bVar).f48501c, dVar2, 0L).f48534o;
        Object obj = o4Var.n(i10, bVar, true).f48500b;
        long j10 = bVar.f48502d;
        dVar.b(i10, j10 != -9223372036854775807L ? j10 - 1 : Long.MAX_VALUE, obj);
    }

    private boolean W1() {
        if (!k0(this.f52770s.n())) {
            return false;
        }
        d4 d4VarN = this.f52770s.n();
        long jV = V(d4VarN.l());
        v3.a aVar = new v3.a(this.f52774w, this.M.f51278a, d4VarN.f51311h.f51822a, d4VarN == this.f52770s.u() ? d4VarN.C(this.C2) : d4VarN.C(this.C2) - d4VarN.f51311h.f51823b, jV, this.f52763o.d().f48274a, this.M.f51289l, this.f52765p0, a2(this.M.f51278a, d4VarN.f51311h.f51822a) ? this.f52772u.c() : -9223372036854775807L, this.f52766p1);
        boolean zH = this.f52754f.h(aVar);
        d4 d4VarU = this.f52770s.u();
        if (zH || !d4VarU.f51309f || jV >= E3) {
            return zH;
        }
        if (this.f52761m <= 0 && !this.f52762n) {
            return zH;
        }
        d4VarU.f51304a.x(this.M.f51296s, false);
        return this.f52754f.h(aVar);
    }

    private void X() throws ExoPlaybackException {
        U1(this.N2);
    }

    private static boolean X0(d dVar, androidx.media3.common.o4 o4Var, androidx.media3.common.o4 o4Var2, int i10, boolean z10, o4.d dVar2, o4.b bVar) {
        Object obj = dVar.f52794d;
        if (obj == null) {
            Pair<Object, Long> pairA1 = a1(o4Var, new h(dVar.f52791a.j(), dVar.f52791a.f(), dVar.f52791a.h() == Long.MIN_VALUE ? -9223372036854775807L : androidx.media3.common.util.r1.N1(dVar.f52791a.h())), false, i10, z10, dVar2, bVar);
            if (pairA1 == null) {
                return false;
            }
            dVar.b(o4Var.i(pairA1.first), ((Long) pairA1.second).longValue(), pairA1.first);
            if (dVar.f52791a.h() == Long.MIN_VALUE) {
                W0(o4Var, dVar, dVar2, bVar);
            }
            return true;
        }
        int i11 = o4Var.i(obj);
        if (i11 == -1) {
            return false;
        }
        if (dVar.f52791a.h() == Long.MIN_VALUE) {
            W0(o4Var, dVar, dVar2, bVar);
            return true;
        }
        dVar.f52792b = i11;
        o4Var2.o(dVar.f52794d, bVar);
        if (bVar.f48504f && o4Var2.x(bVar.f48501c, dVar2, 0L).f48533n == o4Var2.i(dVar.f52794d)) {
            Pair pairS = o4Var.s(dVar2, bVar, o4Var.o(dVar.f52794d, bVar).f48501c, dVar.f52793c + bVar.f48503e);
            dVar.b(o4Var.i(pairS.first), ((Long) pairS.second).longValue(), pairS.first);
        }
        return true;
    }

    private boolean X1() {
        c5 c5Var = this.M;
        return c5Var.f51289l && c5Var.f51291n == 0;
    }

    private void Y(androidx.media3.exoplayer.source.r0 r0Var) {
        if (this.f52770s.F(r0Var)) {
            this.f52770s.K(this.C2);
            o0();
        } else if (this.f52770s.G(r0Var)) {
            p0();
        }
    }

    private void Y0(androidx.media3.common.o4 o4Var, androidx.media3.common.o4 o4Var2) {
        if (o4Var.z() && o4Var2.z()) {
            return;
        }
        int size = this.f52764p.size() - 1;
        while (size >= 0) {
            androidx.media3.common.o4 o4Var3 = o4Var;
            androidx.media3.common.o4 o4Var4 = o4Var2;
            if (!X0(this.f52764p.get(size), o4Var3, o4Var4, this.f52767p2, this.f52775w2, this.f52759k, this.f52760l)) {
                this.f52764p.get(size).f52791a.m(false);
                this.f52764p.remove(size);
            }
            size--;
            o4Var = o4Var3;
            o4Var2 = o4Var4;
        }
        Collections.sort(this.f52764p);
    }

    private boolean Y1(d4 d4Var, long j10) {
        if (!this.M.f51278a.z() && d4Var.f51311h.f51822a.equals(this.M.f51279b)) {
            long jD = d4Var.D(j10);
            boolean zA0 = true;
            for (l5 l5Var : this.f52749a) {
                if (l5Var.y()) {
                    zA0 &= l5Var.a0(d4Var, jD);
                }
            }
            if (!zA0) {
                return false;
            }
            androidx.media3.exoplayer.source.r0 r0Var = d4Var.f51304a;
            long j11 = this.M.f51296s;
            o5 o5Var = o5.f52410e;
            if (r0Var.c(j11, o5Var) == d4Var.f51304a.c(j10, o5Var)) {
                return true;
            }
        }
        return false;
    }

    private void Z(IOException iOException, int i10) {
        ExoPlaybackException exoPlaybackExceptionO = ExoPlaybackException.o(iOException, i10);
        d4 d4VarU = this.f52770s.u();
        if (d4VarU != null) {
            exoPlaybackExceptionO = exoPlaybackExceptionO.k(d4VarU.f51311h.f51822a);
        }
        androidx.media3.common.util.c0.e("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionO);
        d2(false, false);
        this.M = this.M.f(exoPlaybackExceptionO);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static g Z0(androidx.media3.common.o4 o4Var, c5 c5Var, @androidx.annotation.q0 h hVar, g4 g4Var, int i10, boolean z10, boolean z11, o4.d dVar, o4.b bVar) {
        int i11;
        androidx.media3.common.o4 o4Var2;
        o4.b bVar2;
        int iH;
        long jY;
        long jLongValue;
        boolean z12;
        boolean z13;
        boolean z14;
        int iH2;
        boolean z15;
        long j10;
        long jMin;
        long j11;
        int i12;
        int i13;
        int i14;
        long jLongValue2;
        int iH3;
        boolean z16;
        boolean z17;
        boolean z18;
        c5 c5Var2 = c5Var;
        if (o4Var.z()) {
            s0.b bVarL = c5.l();
            boolean z19 = (bVarL.equals(c5Var2.f51279b) && c5Var2.f51296s == 0) ? false : true;
            return new g(bVarL, 0L, -9223372036854775807L, false, true, false, z19, z19 && z11 && !c5Var2.f51278a.z() && !c5Var2.f51278a.o(c5Var2.f51279b.f53722a, bVar).f48504f, 4);
        }
        s0.b bVar3 = c5Var2.f51279b;
        Object obj = bVar3.f53722a;
        boolean zN0 = n0(c5Var2, bVar);
        long j12 = (c5Var2.f51279b.c() || zN0) ? c5Var2.f51280c : c5Var2.f51296s;
        if (hVar != null) {
            i11 = -1;
            o4Var2 = o4Var;
            Pair<Object, Long> pairA1 = a1(o4Var2, hVar, true, i10, z10, dVar, bVar);
            if (pairA1 == null) {
                iH3 = o4Var2.h(z10);
                jLongValue2 = j12;
                z16 = false;
                z17 = false;
                z18 = true;
            } else {
                if (hVar.f52811c == -9223372036854775807L) {
                    iH3 = o4Var2.o(pairA1.first, bVar).f48501c;
                    jLongValue2 = j12;
                    z16 = false;
                } else {
                    obj = pairA1.first;
                    jLongValue2 = ((Long) pairA1.second).longValue();
                    iH3 = -1;
                    z16 = true;
                }
                z17 = c5Var2.f51282e == 4;
                z18 = false;
            }
            z14 = z16;
            z12 = z17;
            z13 = z18;
            jLongValue = jLongValue2;
            bVar2 = bVar;
            iH = iH3;
        } else {
            i11 = -1;
            o4Var2 = o4Var;
            if (c5Var2.f51278a.z()) {
                iH = o4Var2.h(z10);
            } else if (o4Var2.i(obj) == -1) {
                int iB1 = b1(dVar, bVar, i10, z10, obj, c5Var2.f51278a, o4Var2);
                o4Var2 = o4Var2;
                if (iB1 == -1) {
                    iH2 = o4Var2.h(z10);
                    z15 = true;
                } else {
                    iH2 = iB1;
                    z15 = false;
                }
                iH = iH2;
                obj = obj;
                bVar2 = bVar;
                jLongValue = j12;
                z13 = z15;
                z12 = false;
                z14 = false;
            } else if (j12 == -9223372036854775807L) {
                iH = o4Var2.o(obj, bVar).f48501c;
                obj = obj;
            } else if (zN0) {
                c5Var2.f51278a.o(bVar3.f53722a, bVar);
                if (c5Var2.f51278a.x(bVar.f48501c, dVar, 0L).f48533n == c5Var2.f51278a.i(bVar3.f53722a)) {
                    bVar2 = bVar;
                    Pair pairS = o4Var2.s(dVar, bVar2, o4Var2.o(obj, bVar).f48501c, bVar.f48503e + j12);
                    obj = pairS.first;
                    jY = ((Long) pairS.second).longValue();
                } else {
                    bVar2 = bVar;
                    if (o4Var2.o(obj, bVar2).f48502d != -9223372036854775807L) {
                        obj = obj;
                        jY = androidx.media3.common.util.r1.y(j12, 0L, bVar2.f48502d - 1);
                    } else {
                        obj = obj;
                        jY = j12;
                    }
                }
                jLongValue = jY;
                iH = -1;
                z12 = false;
                z13 = false;
                z14 = true;
            } else {
                bVar2 = bVar;
                obj = obj;
                iH = -1;
                jLongValue = j12;
                z12 = false;
                z13 = false;
                z14 = false;
            }
            bVar2 = bVar;
            jLongValue = j12;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if (iH != i11) {
            Pair pairS2 = o4Var2.s(dVar, bVar2, iH, -9223372036854775807L);
            obj = pairS2.first;
            jLongValue = ((Long) pairS2.second).longValue();
            j10 = -9223372036854775807L;
        } else {
            j10 = jLongValue;
        }
        s0.b bVarR = g4Var.R(o4Var2, obj, jLongValue);
        int i15 = bVarR.f53726e;
        boolean z20 = i15 == i11 || ((i14 = bVar3.f53726e) != i11 && i15 >= i14);
        boolean zEquals = bVar3.f53722a.equals(obj);
        s0.b bVar4 = ((zEquals && !bVar3.c() && !bVarR.c() && z20) || j0(zN0, bVar3, j12, bVarR, o4Var2.o(obj, bVar2), j10)) ? bVar3 : bVarR;
        if (!bVar4.c()) {
            if (zEquals && bVar3.c()) {
                b.C0428b c0428bH = o4Var2.o(obj, bVar2).f48505g.h(bVar3.f53723b);
                long j13 = c0428bH.f47818j;
                long j14 = c5Var2.f51280c;
                if (j14 != -9223372036854775807L) {
                    long j15 = c0428bH.f47809a;
                    if (j15 == Long.MIN_VALUE || j15 + j13 > j14) {
                        int i16 = c0428bH.f47810b;
                        int i17 = bVar3.f53724c;
                        if (i16 > i17 && c0428bH.f47814f[i17] == 2) {
                            long j16 = o4Var2.o(obj, bVar2).f48502d;
                            c5Var2 = c5Var;
                            jMin = j16 != -9223372036854775807L ? Math.min(j16 - 1, jLongValue + j13) : jLongValue + j13;
                            j11 = jMin;
                        }
                    }
                }
                if (bVar4.equals(c5Var2.f51279b)) {
                }
                if (o4Var2.i(c5Var2.f51279b.f53722a) == -1) {
                }
                if (bVar4.f53722a.equals(c5Var2.f51279b.f53722a)) {
                    i13 = i12;
                }
                return new g(bVar4, jMin, j11, z12, z13, z14, z, z && z11 && !c5Var2.f51278a.z() && !c5Var2.f51278a.o(c5Var2.f51279b.f53722a, bVar2).f48504f, i13);
            }
            c5Var2 = c5Var;
        } else {
            if (!bVar4.equals(bVar3)) {
                o4Var2.o(bVar4.f53722a, bVar2);
                jMin = bVar4.f53724c == bVar2.o(bVar4.f53723b) ? bVar2.f48505g.f47793c : 0L;
                j11 = j10;
                boolean z21 = (bVar4.equals(c5Var2.f51279b) && jMin == c5Var2.f51296s) ? false : true;
                i12 = o4Var2.i(c5Var2.f51279b.f53722a) == -1 ? 4 : 3;
                if (!bVar4.f53722a.equals(c5Var2.f51279b.f53722a) || bVar4.f53723b == -1) {
                    i13 = i12;
                } else {
                    b.C0428b c0428bH2 = o4Var2.o(bVar4.f53722a, bVar2).f48505g.h(bVar4.f53723b);
                    int i18 = bVar4.f53724c;
                    int[] iArr = c0428bH2.f47814f;
                    if (i18 >= iArr.length || iArr[i18] != 2) {
                        i13 = 0;
                    }
                }
                return new g(bVar4, jMin, j11, z12, z13, z14, z21, z21 && z11 && !c5Var2.f51278a.z() && !c5Var2.f51278a.o(c5Var2.f51279b.f53722a, bVar2).f48504f, i13);
            }
            jLongValue = c5Var2.f51296s;
        }
        jMin = jLongValue;
        j11 = j10;
        if (bVar4.equals(c5Var2.f51279b)) {
        }
        if (o4Var2.i(c5Var2.f51279b.f53722a) == -1) {
        }
        if (bVar4.f53722a.equals(c5Var2.f51279b.f53722a)) {
        }
        return new g(bVar4, jMin, j11, z12, z13, z14, z21, z21 && z11 && !c5Var2.f51278a.z() && !c5Var2.f51278a.o(c5Var2.f51279b.f53722a, bVar2).f48504f, i13);
    }

    private boolean Z1(boolean z10) {
        if (this.A2 == 0) {
            return m0();
        }
        boolean z11 = false;
        if (!z10) {
            return false;
        }
        if (this.M.f51284g) {
            d4 d4VarU = this.f52770s.u();
            long jC = a2(this.M.f51278a, d4VarU.f51311h.f51822a) ? this.f52772u.c() : -9223372036854775807L;
            d4 d4VarN = this.f52770s.n();
            boolean z12 = d4VarN.s() && d4VarN.f51311h.f51832k;
            if (d4VarN.f51311h.f51822a.c() && !d4VarN.f51309f) {
                z11 = true;
            }
            if (!z12 && !z11) {
                return this.f52754f.m(new v3.a(this.f52774w, this.M.f51278a, d4VarU.f51311h.f51822a, d4VarU.C(this.C2), V(d4VarN.j()), this.f52763o.d().f48274a, this.M.f51289l, this.f52765p0, jC, this.f52766p1));
            }
        }
        return true;
    }

    private void a0(boolean z10) {
        d4 d4VarN = this.f52770s.n();
        s0.b bVar = d4VarN == null ? this.M.f51279b : d4VarN.f51311h.f51822a;
        boolean zEquals = this.M.f51288k.equals(bVar);
        if (!zEquals) {
            this.M = this.M.c(bVar);
        }
        c5 c5Var = this.M;
        c5Var.f51294q = d4VarN == null ? c5Var.f51296s : d4VarN.j();
        this.M.f51295r = U();
        if ((!zEquals || z10) && d4VarN != null && d4VarN.f51309f) {
            g2(d4VarN.f51311h.f51822a, d4VarN.o(), d4VarN.p());
        }
    }

    @androidx.annotation.q0
    private static Pair<Object, Long> a1(androidx.media3.common.o4 o4Var, h hVar, boolean z10, int i10, boolean z11, o4.d dVar, o4.b bVar) {
        Pair pairS;
        androidx.media3.common.o4 o4Var2;
        int iB1;
        androidx.media3.common.o4 o4Var3 = hVar.f52809a;
        if (o4Var.z()) {
            return null;
        }
        boolean z12 = o4Var3.z();
        androidx.media3.common.o4 o4Var4 = o4Var3;
        if (z12) {
            o4Var4 = o4Var;
        }
        try {
            pairS = o4Var4.s(dVar, bVar, hVar.f52810b, hVar.f52811c);
            o4Var2 = o4Var4;
        } catch (IndexOutOfBoundsException unused) {
        }
        if (!o4Var.equals(o4Var2)) {
            if (o4Var.i(pairS.first) == -1) {
                if (z10 && (iB1 = b1(dVar, bVar, i10, z11, pairS.first, o4Var2, o4Var)) != -1) {
                    return o4Var.s(dVar, bVar, iB1, -9223372036854775807L);
                }
                return null;
            }
            if (o4Var2.o(pairS.first, bVar).f48504f && o4Var2.x(bVar.f48501c, dVar, 0L).f48533n == o4Var2.i(pairS.first)) {
                return o4Var.s(dVar, bVar, o4Var.o(pairS.first, bVar).f48501c, hVar.f52811c);
            }
        }
        return pairS;
    }

    private boolean a2(androidx.media3.common.o4 o4Var, s0.b bVar) {
        if (!bVar.c() && !o4Var.z()) {
            o4Var.w(o4Var.o(bVar.f53722a, this.f52760l).f48501c, this.f52759k);
            if (this.f52759k.j()) {
                o4.d dVar = this.f52759k;
                if (dVar.f48528i && dVar.f48525f != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    private void b0(d4 d4Var) throws ExoPlaybackException {
        if (!d4Var.f51309f) {
            float f10 = this.f52763o.d().f48274a;
            c5 c5Var = this.M;
            d4Var.q(f10, c5Var.f51278a, c5Var.f51289l);
        }
        g2(d4Var.f51311h.f51822a, d4Var.o(), d4Var.p());
        if (d4Var == this.f52770s.u()) {
            V0(d4Var.f51311h.f51823b, true);
            H();
            d4Var.f51312i = true;
            c5 c5Var2 = this.M;
            s0.b bVar = c5Var2.f51279b;
            long j10 = d4Var.f51311h.f51823b;
            this.M = g0(bVar, j10, c5Var2.f51280c, j10, false, 5);
        }
        o0();
    }

    static int b1(o4.d dVar, o4.b bVar, int i10, boolean z10, Object obj, androidx.media3.common.o4 o4Var, androidx.media3.common.o4 o4Var2) {
        o4.d dVar2 = dVar;
        androidx.media3.common.o4 o4Var3 = o4Var;
        Object obj2 = o4Var3.x(o4Var3.o(obj, bVar).f48501c, dVar, 0L).f48520a;
        for (int i11 = 0; i11 < o4Var2.y(); i11++) {
            if (o4Var2.x(i11, dVar, 0L).f48520a.equals(obj2)) {
                return i11;
            }
        }
        int i12 = o4Var3.i(obj);
        int iP = o4Var3.p();
        int i13 = -1;
        int i14 = 0;
        while (i14 < iP && i13 == -1) {
            androidx.media3.common.o4 o4Var4 = o4Var3;
            int iK = o4Var4.k(i12, bVar, dVar2, i10, z10);
            if (iK == -1) {
                break;
            }
            i13 = o4Var2.i(o4Var4.v(iK));
            i14++;
            o4Var3 = o4Var4;
            i12 = iK;
            dVar2 = dVar;
        }
        if (i13 == -1) {
            return -1;
        }
        return o4Var2.n(i13, bVar, false).f48501c;
    }

    private void b2() throws ExoPlaybackException {
        d4 d4VarU = this.f52770s.u();
        if (d4VarU == null) {
            return;
        }
        androidx.media3.exoplayer.trackselection.f0 f0VarP = d4VarU.p();
        for (int i10 = 0; i10 < this.f52749a.length; i10++) {
            if (f0VarP.c(i10)) {
                this.f52749a[i10].X();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void c0(androidx.media3.common.o4 o4Var, boolean z10) throws Throwable {
        androidx.media3.common.o4 o4Var2;
        s0.b bVar;
        boolean z11;
        s0.b bVar2;
        int i10;
        androidx.media3.common.o4 o4Var3 = o4Var;
        g gVarZ0 = Z0(o4Var3, this.M, this.B2, this.f52770s, this.f52767p2, this.f52775w2, z10, this.f52759k, this.f52760l);
        s0.b bVar3 = gVarZ0.f52800a;
        long jG1 = gVarZ0.f52801b;
        try {
            if (gVarZ0.f52804e) {
                if (this.M.f51282e != 1) {
                    P1(4);
                }
                T0(false, false, false, true);
            }
            for (l5 l5Var : this.f52749a) {
                l5Var.T(o4Var3);
            }
            try {
                if (gVarZ0.f52806g) {
                    i10 = 2;
                    z11 = false;
                    if (!o4Var3.z()) {
                        for (d4 d4VarU = this.f52770s.u(); d4VarU != null; d4VarU = d4VarU.k()) {
                            if (d4VarU.f51311h.f51822a.equals(bVar3)) {
                                d4VarU.f51311h = this.f52770s.z(o4Var3, d4VarU.f51311h);
                                d4VarU.E();
                            }
                        }
                        jG1 = g1(bVar3, jG1, gVarZ0.f52803d);
                    }
                } else {
                    try {
                        long jP = 0;
                        long jP2 = this.f52770s.y() == null ? 0L : P(this.f52770s.y());
                        if (y() && this.f52770s.x() != null) {
                            jP = P(this.f52770s.x());
                        }
                        try {
                            try {
                                i10 = 2;
                                z11 = false;
                                try {
                                    int iY = this.f52770s.Y(o4Var, this.C2, jP2, jP);
                                    o4Var3 = o4Var;
                                    if ((iY & 1) != 0) {
                                        e1(false);
                                    } else if ((iY & 2) != 0) {
                                        C();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    o4Var3 = o4Var;
                                    o4Var2 = o4Var3;
                                    bVar = bVar3;
                                    c5 c5Var = this.M;
                                    androidx.media3.common.o4 o4Var4 = c5Var.f51278a;
                                    s0.b bVar4 = c5Var.f51279b;
                                    bVar2 = bVar;
                                    p2(o4Var2, bVar2, o4Var4, bVar4, !gVarZ0.f52805f ? jG1 : -9223372036854775807L, false);
                                    if (!gVarZ0.f52806g) {
                                        this.M = g0(bVar2, jG1, gVarZ0.f52802c, !gVarZ0.f52807h ? jG1 : this.M.f51281d, gVarZ0.f52807h, gVarZ0.f52808i);
                                    }
                                    U0();
                                    Y0(o4Var2, this.M.f51278a);
                                    this.M = this.M.j(o4Var2);
                                    if (!o4Var2.z()) {
                                    }
                                    a0(z11);
                                    this.f52756h.n(2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                o4Var3 = o4Var;
                                z11 = false;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            o4Var3 = o4Var;
                            z11 = false;
                            o4Var2 = o4Var3;
                            bVar = bVar3;
                            c5 c5Var2 = this.M;
                            androidx.media3.common.o4 o4Var42 = c5Var2.f51278a;
                            s0.b bVar42 = c5Var2.f51279b;
                            bVar2 = bVar;
                            p2(o4Var2, bVar2, o4Var42, bVar42, !gVarZ0.f52805f ? jG1 : -9223372036854775807L, false);
                            if (!gVarZ0.f52806g || gVarZ0.f52802c != this.M.f51280c) {
                                this.M = g0(bVar2, jG1, gVarZ0.f52802c, !gVarZ0.f52807h ? jG1 : this.M.f51281d, gVarZ0.f52807h, gVarZ0.f52808i);
                            }
                            U0();
                            Y0(o4Var2, this.M.f51278a);
                            this.M = this.M.j(o4Var2);
                            if (!o4Var2.z()) {
                                this.B2 = null;
                            }
                            a0(z11);
                            this.f52756h.n(2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                c5 c5Var3 = this.M;
                p2(o4Var3, bVar3, c5Var3.f51278a, c5Var3.f51279b, gVarZ0.f52805f ? jG1 : -9223372036854775807L, false);
                androidx.media3.common.o4 o4Var5 = o4Var3;
                if (gVarZ0.f52806g || gVarZ0.f52802c != this.M.f51280c) {
                    this.M = g0(bVar3, jG1, gVarZ0.f52802c, gVarZ0.f52807h ? jG1 : this.M.f51281d, gVarZ0.f52807h, gVarZ0.f52808i);
                }
                U0();
                Y0(o4Var5, this.M.f51278a);
                this.M = this.M.j(o4Var5);
                if (!o4Var5.z()) {
                    this.B2 = null;
                }
                a0(z11);
                this.f52756h.n(i10);
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
            o4Var2 = o4Var3;
            bVar = bVar3;
            z11 = false;
        }
    }

    private void c1(long j10) {
        this.f52756h.o(2, j10 + (i0() ? N() : T()));
    }

    private void d0(androidx.media3.exoplayer.source.r0 r0Var) throws ExoPlaybackException {
        if (this.f52770s.F(r0Var)) {
            d4 d4VarN = this.f52770s.n();
            d4VarN.getClass();
            b0(d4VarN);
            return;
        }
        d4 d4VarV = this.f52770s.v(r0Var);
        if (d4VarV != null) {
            com.google.common.base.j0.g0(!d4VarV.f51309f);
            float f10 = this.f52763o.d().f48274a;
            c5 c5Var = this.M;
            d4VarV.q(f10, c5Var.f51278a, c5Var.f51289l);
            if (this.f52770s.G(r0Var)) {
                p0();
            }
        }
    }

    private void d2(boolean z10, boolean z11) {
        T0(z10 || !this.f52777x2, false, true, false);
        this.Q.b(z11 ? 1 : 0);
        this.f52754f.s(this.f52774w);
        this.B.o(this.M.f51289l, 1);
        P1(1);
    }

    private void e0(androidx.media3.common.l1 l1Var, float f10, boolean z10, boolean z11) throws ExoPlaybackException {
        if (z10) {
            if (z11) {
                this.Q.b(1);
            }
            this.M = this.M.g(l1Var);
        }
        t2(l1Var.f48274a);
        for (l5 l5Var : this.f52749a) {
            l5Var.R(f10, l1Var.f48274a);
        }
    }

    private void e1(boolean z10) throws ExoPlaybackException {
        s0.b bVar = this.f52770s.u().f51311h.f51822a;
        long jH1 = h1(bVar, this.M.f51296s, true, false);
        if (jH1 != this.M.f51296s) {
            c5 c5Var = this.M;
            this.M = g0(bVar, jH1, c5Var.f51280c, c5Var.f51281d, z10, 5);
        }
    }

    private void e2() throws ExoPlaybackException {
        this.f52763o.h();
        for (l5 l5Var : this.f52749a) {
            l5Var.Z();
        }
    }

    private void f0(androidx.media3.common.l1 l1Var, boolean z10) throws ExoPlaybackException {
        e0(l1Var, l1Var.f48274a, true, z10);
    }

    private void f1(h hVar) throws Throwable {
        long jLongValue;
        s0.b bVarR;
        long j10;
        boolean z10;
        long jMax;
        boolean z11;
        s0.b bVar;
        long j11;
        s0.b bVar2;
        long jC;
        c5 c5Var;
        int i10;
        int i11;
        long j12;
        s0.b bVar3;
        long j13;
        long jG1;
        c5 c5Var2;
        androidx.media3.common.o4 o4Var;
        s0.b bVar4;
        long j14;
        r3 r3Var = this;
        if (r3Var.H) {
            if (r3Var.I != null) {
                r3Var.L++;
                r3Var.Q.b(1);
            }
            r3Var.I = hVar;
            return;
        }
        r3Var.Q.b(1);
        Pair<Object, Long> pairA1 = a1(r3Var.M.f51278a, hVar, true, r3Var.f52767p2, r3Var.f52775w2, r3Var.f52759k, r3Var.f52760l);
        if (pairA1 == null) {
            Pair<s0.b, Long> pairQ = r3Var.Q(r3Var.M.f51278a);
            bVarR = (s0.b) pairQ.first;
            jLongValue = ((Long) pairQ.second).longValue();
            z10 = !r3Var.M.f51278a.z();
            jMax = -9223372036854775807L;
            j10 = 0;
        } else {
            Object obj = pairA1.first;
            jLongValue = ((Long) pairA1.second).longValue();
            long j15 = hVar.f52811c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
            bVarR = r3Var.f52770s.R(r3Var.M.f51278a, obj, jLongValue);
            if (bVarR.c()) {
                r3Var.M.f51278a.o(bVarR.f53722a, r3Var.f52760l);
                jLongValue = r3Var.f52760l.o(bVarR.f53723b) == bVarR.f53724c ? r3Var.f52760l.f48505g.f47793c : 0L;
                b.C0428b c0428bH = r3Var.f52760l.f48505g.h(bVarR.f53723b);
                j10 = 0;
                jMax = Math.max(j15, c0428bH.f47809a + c0428bH.f47818j);
                z10 = true;
            } else {
                j10 = 0;
                z10 = hVar.f52811c == -9223372036854775807L;
                jMax = j15;
            }
        }
        try {
            if (r3Var.M.f51278a.z()) {
                r3Var.B2 = hVar;
            } else if (pairA1 == null) {
                if (r3Var.M.f51282e != 1) {
                    r3Var.P1(4);
                }
                r3Var.T0(false, true, false, true);
            } else {
                try {
                    try {
                        try {
                            if (bVarR.equals(r3Var.M.f51279b)) {
                                try {
                                    d4 d4VarU = r3Var.f52770s.u();
                                    jC = (d4VarU == null || !d4VarU.f51309f || jLongValue == j10) ? jLongValue : d4VarU.f51304a.c(jLongValue, r3Var.S(r3Var.f52759k.f48532m));
                                    bVar2 = bVarR;
                                    try {
                                        if (androidx.media3.common.util.r1.Q2(jC) != androidx.media3.common.util.r1.Q2(r3Var.M.f51296s) || ((i10 = (c5Var = r3Var.M).f51282e) != 2 && i10 != 3)) {
                                            z11 = z10;
                                        }
                                        long j16 = c5Var.f51296s;
                                        i11 = 2;
                                        z11 = z10;
                                        j12 = j16;
                                        bVar3 = bVar2;
                                        j13 = j16;
                                        r3Var.M = r3Var.g0(bVar3, j13, jMax, j12, z11, i11);
                                    } catch (Throwable th) {
                                        th = th;
                                        z11 = z10;
                                        bVar = bVar2;
                                        j11 = jLongValue;
                                        r3Var.M = r3Var.g0(bVar, j11, jMax, j11, z11, 2);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    z11 = z10;
                                    bVar2 = bVarR;
                                }
                            } else {
                                z11 = z10;
                                bVar2 = bVarR;
                                jC = jLongValue;
                            }
                            r3Var.p2(o4Var, bVar4, o4Var, c5Var2.f51279b, j14, true);
                            bVar3 = bVar4;
                            jMax = j14;
                            j13 = jG1;
                            i11 = 2;
                            j12 = j13;
                            r3Var = this;
                            r3Var.M = r3Var.g0(bVar3, j13, jMax, j12, z11, i11);
                        } catch (Throwable th3) {
                            th = th3;
                            bVar = bVar4;
                            jMax = j14;
                            j11 = jG1;
                            r3Var.M = r3Var.g0(bVar, j11, jMax, j11, z11, 2);
                            throw th;
                        }
                        c5Var2 = r3Var.M;
                        o4Var = c5Var2.f51278a;
                        bVar4 = bVar2;
                        j14 = jMax;
                    } catch (Throwable th4) {
                        th = th4;
                        bVar = bVar2;
                    }
                    jG1 = r3Var.g1(bVar2, jC, r3Var.M.f51282e == 4);
                    z11 |= jLongValue != jG1;
                } catch (Throwable th5) {
                    th = th5;
                    bVar = bVar2;
                    j11 = jLongValue;
                    r3Var.M = r3Var.g0(bVar, j11, jMax, j11, z11, 2);
                    throw th;
                }
            }
            z11 = z10;
            bVar3 = bVarR;
            j13 = jLongValue;
            i11 = 2;
            j12 = j13;
            r3Var = this;
            r3Var.M = r3Var.g0(bVar3, j13, jMax, j12, z11, i11);
        } catch (Throwable th6) {
            th = th6;
            z11 = z10;
            bVar = bVarR;
        }
    }

    private void f2() {
        d4 d4VarN = this.f52770s.n();
        boolean z10 = this.Q1 || (d4VarN != null && d4VarN.f51304a.a());
        c5 c5Var = this.M;
        if (z10 != c5Var.f51284g) {
            this.M = c5Var.b(z10);
        }
    }

    @androidx.annotation.j
    private c5 g0(s0.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        List list;
        androidx.media3.exoplayer.source.f2 f2Var;
        androidx.media3.exoplayer.trackselection.f0 f0Var;
        this.F2 = (!this.F2 && j10 == this.M.f51296s && bVar.equals(this.M.f51279b)) ? false : true;
        U0();
        c5 c5Var = this.M;
        androidx.media3.exoplayer.source.f2 f2Var2 = c5Var.f51285h;
        androidx.media3.exoplayer.trackselection.f0 f0Var2 = c5Var.f51286i;
        List listI = c5Var.f51287j;
        if (this.f52771t.u()) {
            d4 d4VarU = this.f52770s.u();
            androidx.media3.exoplayer.source.f2 f2VarO = d4VarU == null ? androidx.media3.exoplayer.source.f2.f53197e : d4VarU.o();
            androidx.media3.exoplayer.trackselection.f0 f0VarP = d4VarU == null ? this.f52753e : d4VarU.p();
            k6<androidx.media3.common.g1> k6VarK = K(f0VarP.f53931c);
            if (d4VarU != null) {
                e4 e4Var = d4VarU.f51311h;
                if (e4Var.f51825d != j11) {
                    d4VarU.f51311h = e4Var.a(j11);
                }
            }
            x0();
            f2Var = f2VarO;
            f0Var = f0VarP;
            list = k6VarK;
        } else {
            if (!bVar.equals(this.M.f51279b)) {
                f2Var2 = androidx.media3.exoplayer.source.f2.f53197e;
                f0Var2 = this.f52753e;
                listI = k6.I();
            }
            list = listI;
            f2Var = f2Var2;
            f0Var = f0Var2;
        }
        if (z10) {
            this.Q.d(i10);
        }
        return this.M.d(bVar, j10, j11, j12, U(), f2Var, f0Var, list);
    }

    private long g1(s0.b bVar, long j10, boolean z10) throws ExoPlaybackException {
        return h1(bVar, j10, this.f52770s.u() != this.f52770s.y(), z10);
    }

    private void g2(s0.b bVar, androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.exoplayer.trackselection.f0 f0Var) {
        d4 d4VarN = this.f52770s.n();
        d4VarN.getClass();
        this.f52754f.p(new v3.a(this.f52774w, this.M.f51278a, bVar, d4VarN == this.f52770s.u() ? d4VarN.C(this.C2) : d4VarN.C(this.C2) - d4VarN.f51311h.f51823b, V(d4VarN.j()), this.f52763o.d().f48274a, this.M.f51289l, this.f52765p0, a2(this.M.f51278a, d4VarN.f51311h.f51822a) ? this.f52772u.c() : -9223372036854775807L, this.f52766p1), f2Var, f0Var.f53931c);
    }

    private boolean h0() {
        d4 d4VarY = this.f52770s.y();
        if (!d4VarY.f51309f) {
            return false;
        }
        int i10 = 0;
        while (true) {
            l5[] l5VarArr = this.f52749a;
            if (i10 >= l5VarArr.length) {
                return true;
            }
            if (!l5VarArr[i10].o(d4VarY)) {
                return false;
            }
            i10++;
        }
    }

    private long h1(s0.b bVar, long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        e2();
        boolean z12 = true;
        r2(false, true);
        if (z11 || this.M.f51282e == 3) {
            P1(2);
        }
        d4 d4VarU = this.f52770s.u();
        d4 d4VarK = d4VarU;
        while (d4VarK != null && !bVar.equals(d4VarK.f51311h.f51822a)) {
            d4VarK = d4VarK.k();
        }
        if (z10 || d4VarU != d4VarK || (d4VarK != null && d4VarK.D(j10) < 0)) {
            E();
            if (d4VarK != null) {
                while (this.f52770s.u() != d4VarK) {
                    this.f52770s.b();
                }
                this.f52770s.N(d4VarK);
                d4VarK.B(1000000000000L);
                H();
                d4VarK.f51312i = true;
            }
        }
        C();
        if (this.G) {
            for (l5 l5Var : this.f52749a) {
                if (l5Var.y() && (l5Var.m() == 2 || l5Var.m() == 4)) {
                    this.H = true;
                    break;
                }
            }
        }
        if (d4VarK != null) {
            this.f52770s.N(d4VarK);
            if (!d4VarK.f51309f) {
                d4VarK.f51311h = d4VarK.f51311h.b(j10, -9223372036854775807L);
            } else if (d4VarK.f51310g) {
                if (this.G && this.E.f52390i && Y1(d4VarK, j10)) {
                    z12 = false;
                } else {
                    j10 = d4VarK.f51304a.j(j10);
                    d4VarK.f51304a.x(j10 - this.f52761m, this.f52762n);
                }
            }
            V0(j10, z12);
            o0();
        } else {
            this.f52770s.g();
            V0(j10, true);
        }
        a0(false);
        this.f52756h.n(2);
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i0() {
        if (this.f52776x) {
            return true;
        }
        return this.G && this.E.f52388g;
    }

    private void i1(e5 e5Var) throws ExoPlaybackException {
        if (e5Var.h() == -9223372036854775807L) {
            j1(e5Var);
            return;
        }
        if (this.M.f51278a.z()) {
            this.f52764p.add(new d(e5Var));
            return;
        }
        d dVar = new d(e5Var);
        androidx.media3.common.o4 o4Var = this.M.f51278a;
        if (!X0(dVar, o4Var, o4Var, this.f52767p2, this.f52775w2, this.f52759k, this.f52760l)) {
            e5Var.m(false);
        } else {
            this.f52764p.add(dVar);
            Collections.sort(this.f52764p);
        }
    }

    private void i2(int i10, int i11, List<androidx.media3.common.z0> list) throws Throwable {
        this.Q.b(1);
        c0(this.f52771t.G(i10, i11, list), false);
    }

    private static boolean j0(boolean z10, s0.b bVar, long j10, s0.b bVar2, o4.b bVar3, long j11) {
        if (!z10 && j10 == j11 && bVar.f53722a.equals(bVar2.f53722a)) {
            if (bVar.c() && bVar3.v(bVar.f53723b)) {
                return (bVar3.j(bVar.f53723b, bVar.f53724c) == 4 || bVar3.j(bVar.f53723b, bVar.f53724c) == 2) ? false : true;
            }
            if (bVar2.c() && bVar3.v(bVar2.f53723b)) {
                return true;
            }
        }
        return false;
    }

    private void j1(e5 e5Var) throws ExoPlaybackException {
        if (e5Var.e() != this.f52758j) {
            this.f52756h.e(15, e5Var).a();
            return;
        }
        B(e5Var);
        int i10 = this.M.f51282e;
        if (i10 == 3 || i10 == 2) {
            this.f52756h.n(2);
        }
    }

    private void j2() throws ExoPlaybackException {
        if (this.M.f51278a.z() || !this.f52771t.u()) {
            return;
        }
        boolean zW0 = w0();
        A0();
        B0();
        C0();
        y0();
        z0(zW0);
    }

    public static /* synthetic */ void k(r3 r3Var, androidx.media3.exoplayer.video.u uVar, long j10, long j11, androidx.media3.common.m0 m0Var, MediaFormat mediaFormat) {
        r3Var.getClass();
        uVar.j(j10, j11, m0Var, mediaFormat);
        r3Var.j(j10, j11, m0Var, mediaFormat);
    }

    private boolean k0(@androidx.annotation.q0 d4 d4Var) {
        return (d4Var == null || d4Var.r() || d4Var.l() == Long.MIN_VALUE) ? false : true;
    }

    private void k1(final e5 e5Var) {
        Looper looperE = e5Var.e();
        if (looperE.getThread().isAlive()) {
            this.f52768q.c(looperE, null).l(new Runnable() { // from class: androidx.media3.exoplayer.q3
                @Override // java.lang.Runnable
                public final void run() {
                    r3.o(this.f52710a, e5Var);
                }
            });
        } else {
            androidx.media3.common.util.c0.n("TAG", "Trying to send message on a dead thread.");
            e5Var.m(false);
        }
    }

    private static int k2(int i10, int i11) {
        if (i10 == -1) {
            return 2;
        }
        if (i11 == 2) {
            return 1;
        }
        return i11;
    }

    public static /* synthetic */ void l(r3 r3Var, long j10, androidx.media3.common.m0 m0Var) {
        if (r3Var.H) {
            r3Var.f52756h.c(37).a();
        }
    }

    private boolean l0(int i10, s0.b bVar) {
        if (this.f52770s.x() == null || !this.f52770s.x().f51311h.f51822a.equals(bVar)) {
            return false;
        }
        return this.f52749a[i10].v(this.f52770s.x());
    }

    private void l1(long j10) {
        for (l5 l5Var : this.f52749a) {
            l5Var.N(j10);
        }
    }

    private void l2() throws ExoPlaybackException {
        c5 c5Var = this.M;
        m2(c5Var.f51289l, c5Var.f51291n, c5Var.f51290m);
    }

    private boolean m0() {
        d4 d4VarU = this.f52770s.u();
        long j10 = d4VarU.f51311h.f51827f;
        if (d4VarU.f51309f) {
            return j10 == -9223372036854775807L || this.M.f51296s < j10 || !X1();
        }
        return false;
    }

    private void m2(boolean z10, int i10, int i11) throws ExoPlaybackException {
        n2(z10, this.B.o(z10, this.M.f51282e), i10, i11);
    }

    private static boolean n0(c5 c5Var, o4.b bVar) {
        s0.b bVar2 = c5Var.f51279b;
        androidx.media3.common.o4 o4Var = c5Var.f51278a;
        return o4Var.z() || o4Var.o(bVar2.f53722a, bVar).f48504f;
    }

    private void n1(androidx.media3.common.h hVar, boolean z10) throws ExoPlaybackException {
        this.f52752d.l(hVar);
        androidx.media3.common.audio.h hVar2 = this.B;
        if (!z10) {
            hVar = null;
        }
        hVar2.l(hVar);
        l2();
    }

    private void n2(boolean z10, int i10, int i11, int i12) throws ExoPlaybackException {
        boolean z11 = z10 && i10 != -1;
        int iK2 = k2(i10, i12);
        int iQ2 = q2(i10, i11, this.G);
        c5 c5Var = this.M;
        if (c5Var.f51289l == z11 && c5Var.f51291n == iQ2 && c5Var.f51290m == iK2) {
            return;
        }
        this.M = c5Var.e(z11, iK2, iQ2);
        r2(false, false);
        H0(z11);
        if (!X1()) {
            e2();
            o2();
            c5 c5Var2 = this.M;
            if (c5Var2.f51293p) {
                this.M = c5Var2.i(false);
            }
            this.f52770s.K(this.C2);
            return;
        }
        int i13 = this.M.f51282e;
        if (i13 == 3) {
            this.f52763o.g();
            b2();
            this.f52756h.n(2);
        } else if (i13 == 2) {
            this.f52756h.n(2);
        }
    }

    public static /* synthetic */ void o(r3 r3Var, e5 e5Var) {
        r3Var.getClass();
        try {
            r3Var.B(e5Var);
        } catch (ExoPlaybackException e10) {
            androidx.media3.common.util.c0.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    private void o0() {
        boolean zW1 = W1();
        this.Q1 = zW1;
        if (zW1) {
            d4 d4VarN = this.f52770s.n();
            d4VarN.getClass();
            w3.b bVar = new w3.b();
            bVar.f(d4VarN.C(this.C2));
            bVar.g(this.f52763o.d().f48274a);
            bVar.e(this.f52766p1);
            d4VarN.e(bVar.d());
        }
        f2();
    }

    private void o2() throws ExoPlaybackException {
        d4 d4VarU = this.f52770s.u();
        if (d4VarU == null) {
            return;
        }
        long jK = d4VarU.f51309f ? d4VarU.f51304a.k() : -9223372036854775807L;
        if (jK != -9223372036854775807L) {
            if (!d4VarU.s()) {
                this.f52770s.N(d4VarU);
                a0(false);
                o0();
            }
            V0(jK, true);
            if (jK != this.M.f51296s) {
                c5 c5Var = this.M;
                long j10 = jK;
                this.M = g0(c5Var.f51279b, j10, c5Var.f51280c, j10, true, 5);
            }
        } else {
            long jI = this.f52763o.i(d4VarU != this.f52770s.y());
            this.C2 = jI;
            long jC = d4VarU.C(jI);
            v0(this.M.f51296s, jC);
            if (this.f52763o.n()) {
                boolean z10 = !this.Q.f52798d;
                c5 c5Var2 = this.M;
                this.M = g0(c5Var2.f51279b, jC, c5Var2.f51280c, jC, z10, 6);
            } else {
                this.M.o(jC);
            }
        }
        this.M.f51294q = this.f52770s.n().j();
        this.M.f51295r = U();
        c5 c5Var3 = this.M;
        if (c5Var3.f51289l && c5Var3.f51282e == 3 && a2(c5Var3.f51278a, c5Var3.f51279b) && this.M.f51292o.f48274a == 1.0f) {
            float fB = this.f52772u.b(L(), this.M.f51295r);
            if (this.f52763o.d().f48274a != fB) {
                r1(this.M.f51292o.e(fB));
                e0(this.M.f51292o, this.f52763o.d().f48274a, false, false);
            }
        }
    }

    private void p0() {
        this.f52770s.I();
        d4 d4VarW = this.f52770s.w();
        if (d4VarW != null) {
            if ((!d4VarW.f51308e || d4VarW.f51309f) && !d4VarW.f51304a.a()) {
                if (this.f52754f.j(this.f52774w, this.M.f51278a, d4VarW.f51311h.f51822a, d4VarW.f51309f ? d4VarW.f51304a.d() : 0L)) {
                    if (!d4VarW.f51308e) {
                        d4VarW.v(this, d4VarW.f51311h.f51823b);
                        return;
                    }
                    w3.b bVar = new w3.b();
                    bVar.f(d4VarW.C(this.C2));
                    bVar.g(this.f52763o.d().f48274a);
                    bVar.e(this.f52766p1);
                    d4VarW.e(bVar.d());
                }
            }
        }
    }

    private void p1(boolean z10, @androidx.annotation.q0 androidx.media3.common.util.p pVar) {
        if (this.f52777x2 != z10) {
            this.f52777x2 = z10;
            if (!z10) {
                for (l5 l5Var : this.f52749a) {
                    l5Var.L();
                }
            }
        }
        if (pVar != null) {
            pVar.g();
        }
    }

    private void p2(androidx.media3.common.o4 o4Var, s0.b bVar, androidx.media3.common.o4 o4Var2, s0.b bVar2, long j10, boolean z10) throws ExoPlaybackException {
        if (!a2(o4Var, bVar)) {
            androidx.media3.common.l1 l1Var = bVar.c() ? androidx.media3.common.l1.f48271d : this.M.f51292o;
            if (this.f52763o.d().equals(l1Var)) {
                return;
            }
            r1(l1Var);
            e0(this.M.f51292o, l1Var.f48274a, false, false);
            return;
        }
        o4Var.w(o4Var.o(bVar.f53722a, this.f52760l).f48501c, this.f52759k);
        this.f52772u.a(this.f52759k.f48529j);
        if (j10 != -9223372036854775807L) {
            this.f52772u.e(O(o4Var, bVar.f53722a, j10));
            return;
        }
        if (!Objects.equals(!o4Var2.z() ? o4Var2.x(o4Var2.o(bVar2.f53722a, this.f52760l).f48501c, this.f52759k, 0L).f48520a : null, this.f52759k.f48520a) || z10) {
            this.f52772u.e(-9223372036854775807L);
        }
    }

    private void q0() throws ExoPlaybackException {
        for (l5 l5Var : this.f52749a) {
            l5Var.D();
        }
    }

    private void q1(androidx.media3.exoplayer.image.d dVar) throws ExoPlaybackException {
        for (l5 l5Var : this.f52749a) {
            l5Var.Q(dVar);
        }
    }

    private static int q2(int i10, int i11, boolean z10) {
        if (i10 == 0) {
            return 1;
        }
        return i11 == 1 ? z10 ? 4 : 0 : i11;
    }

    private void r0() {
        this.Q.c(this.M);
        if (this.Q.f52795a) {
            this.f52769r.a(this.Q);
            this.Q = new e(this.M);
        }
    }

    private void r1(androidx.media3.common.l1 l1Var) {
        this.f52756h.p(16);
        this.f52763o.c(l1Var);
    }

    private void r2(boolean z10, boolean z11) {
        this.f52765p0 = z10;
        this.f52766p1 = (!z10 || z11) ? -9223372036854775807L : this.f52768q.elapsedRealtime();
    }

    private void s0() throws ExoPlaybackException {
        d4 d4VarX = this.f52770s.x();
        if (d4VarX == null) {
            return;
        }
        androidx.media3.exoplayer.trackselection.f0 f0VarP = d4VarX.p();
        for (int i10 = 0; i10 < this.f52749a.length; i10++) {
            if (f0VarP.c(i10) && this.f52749a[i10].s() && !this.f52749a[i10].u()) {
                this.f52749a[i10].Y();
                G(d4VarX, i10, false, d4VarX.n());
            }
        }
        if (y()) {
            this.L2 = d4VarX.f51304a.k();
            if (d4VarX.s()) {
                return;
            }
            this.f52770s.N(d4VarX);
            a0(false);
            o0();
        }
    }

    private void s1(b bVar) throws Throwable {
        this.Q.b(1);
        if (bVar.f52785c != -1) {
            this.B2 = new h(new f5(bVar.f52783a, bVar.f52784b), bVar.f52785c, bVar.f52786d);
        }
        c0(this.f52771t.E(bVar.f52783a, bVar.f52784b), false);
    }

    private boolean s2() throws ExoPlaybackException {
        d4 d4VarY = this.f52770s.y();
        androidx.media3.exoplayer.trackselection.f0 f0VarP = d4VarY.p();
        boolean z10 = true;
        int i10 = 0;
        while (true) {
            l5[] l5VarArr = this.f52749a;
            if (i10 >= l5VarArr.length) {
                break;
            }
            int iH = l5VarArr[i10].h();
            int iJ = this.f52749a[i10].J(d4VarY, f0VarP, this.f52763o);
            if ((iJ & 2) != 0 && this.f52781z2) {
                u1(false);
            }
            this.A2 -= iH - this.f52749a[i10].h();
            z10 &= (iJ & 1) != 0;
            i10++;
        }
        if (z10) {
            for (int i11 = 0; i11 < this.f52749a.length; i11++) {
                if (f0VarP.c(i11) && !this.f52749a[i11].x(d4VarY)) {
                    G(d4VarY, i11, false, d4VarY.n());
                }
            }
        }
        return z10;
    }

    private void t0(int i10) throws ExoPlaybackException, IOException {
        l5 l5Var = this.f52749a[i10];
        try {
            d4 d4VarU = this.f52770s.u();
            d4VarU.getClass();
            l5Var.G(d4VarU);
        } catch (IOException | RuntimeException e10) {
            int iM = l5Var.m();
            if (iM != 3 && iM != 5) {
                throw e10;
            }
            androidx.media3.exoplayer.trackselection.f0 f0VarP = this.f52770s.u().p();
            androidx.media3.common.util.c0.e("ExoPlayerImplInternal", "Disabling track due to error: " + androidx.media3.common.m0.l(f0VarP.f53931c[i10].n()), e10);
            androidx.media3.exoplayer.trackselection.f0 f0Var = new androidx.media3.exoplayer.trackselection.f0((k5[]) f0VarP.f53930b.clone(), (androidx.media3.exoplayer.trackselection.v[]) f0VarP.f53931c.clone(), f0VarP.f53932d, f0VarP.f53933e);
            f0Var.f53930b[i10] = null;
            f0Var.f53931c[i10] = null;
            D(i10);
            this.f52770s.u().a(f0Var, this.M.f51296s, false);
        }
    }

    private void t2(float f10) {
        for (d4 d4VarU = this.f52770s.u(); d4VarU != null; d4VarU = d4VarU.k()) {
            for (androidx.media3.exoplayer.trackselection.v vVar : d4VarU.p().f53931c) {
                if (vVar != null) {
                    vVar.s(f10);
                }
            }
        }
    }

    private void u(b bVar, int i10) throws Throwable {
        this.Q.b(1);
        v4 v4Var = this.f52771t;
        if (i10 == -1) {
            i10 = v4Var.s();
        }
        c0(v4Var.f(i10, bVar.f52783a, bVar.f52784b), false);
    }

    private void u0(final int i10, final boolean z10) {
        boolean[] zArr = this.f52751c;
        if (zArr[i10] != z10) {
            zArr[i10] = z10;
            this.f52780z.l(new Runnable() { // from class: androidx.media3.exoplayer.m3
                @Override // java.lang.Runnable
                public final void run() {
                    r3 r3Var = this.f52161a;
                    int i11 = i10;
                    r3Var.f52778y.u0(i11, r3Var.f52749a[i11].m(), z10);
                }
            });
        }
    }

    private void u1(boolean z10) {
        if (z10 == this.f52781z2) {
            return;
        }
        this.f52781z2 = z10;
        if (z10 || !this.M.f51293p) {
            return;
        }
        this.f52756h.n(2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void v0(long j10, long j11) throws ExoPlaybackException {
        d dVar;
        if (this.f52764p.isEmpty() || this.M.f51279b.c()) {
            return;
        }
        if (this.F2) {
            j10--;
            this.F2 = false;
        }
        c5 c5Var = this.M;
        int i10 = c5Var.f51278a.i(c5Var.f51279b.f53722a);
        int iMin = Math.min(this.E2, this.f52764p.size());
        d dVar2 = iMin > 0 ? this.f52764p.get(iMin - 1) : null;
        while (dVar2 != null) {
            int i11 = dVar2.f52792b;
            if (i11 <= i10 && (i11 != i10 || dVar2.f52793c <= j10)) {
                break;
            }
            int i12 = iMin - 1;
            dVar2 = i12 > 0 ? this.f52764p.get(iMin - 2) : null;
            iMin = i12;
        }
        if (iMin < this.f52764p.size()) {
            dVar = this.f52764p.get(iMin);
            while (dVar != null && dVar.f52794d != null) {
                int i13 = dVar.f52792b;
                if (i13 >= i10 && (i13 != i10 || dVar.f52793c > j10)) {
                    break;
                }
                iMin++;
                if (iMin < this.f52764p.size()) {
                    dVar = this.f52764p.get(iMin);
                }
            }
            while (dVar != null && dVar.f52794d != null && dVar.f52792b == i10) {
                long j12 = dVar.f52793c;
                if (j12 <= j10 || j12 > j11) {
                    break;
                }
                try {
                    j1(dVar.f52791a);
                    if (dVar.f52791a.d() || dVar.f52791a.l()) {
                        this.f52764p.remove(iMin);
                    } else {
                        iMin++;
                    }
                    dVar = iMin < this.f52764p.size() ? this.f52764p.get(iMin) : null;
                } catch (Throwable th) {
                    if (dVar.f52791a.d() || dVar.f52791a.l()) {
                        this.f52764p.remove(iMin);
                    }
                    throw th;
                }
            }
            this.E2 = iMin;
            return;
        }
        dVar = null;
    }

    private void w() {
        androidx.media3.exoplayer.trackselection.f0 f0VarP = this.f52770s.u().p();
        for (int i10 = 0; i10 < this.f52749a.length; i10++) {
            if (f0VarP.c(i10)) {
                this.f52749a[i10].f();
            }
        }
    }

    private boolean w0() throws ExoPlaybackException {
        e4 e4VarT;
        this.f52770s.K(this.C2);
        boolean z10 = false;
        if (this.f52770s.U() && (e4VarT = this.f52770s.t(this.C2, this.M)) != null) {
            d4 d4VarH = this.f52770s.h(e4VarT);
            if (!d4VarH.f51308e) {
                d4VarH.v(this, e4VarT.f51823b);
            } else if (d4VarH.f51309f) {
                this.f52756h.e(8, d4VarH.f51304a).a();
            }
            if (this.f52770s.u() == d4VarH) {
                V0(e4VarT.f51823b, true);
            }
            a0(false);
            z10 = true;
        }
        if (!this.Q1) {
            o0();
            return z10;
        }
        this.Q1 = k0(this.f52770s.n());
        f2();
        return z10;
    }

    private void w1(boolean z10) throws ExoPlaybackException {
        this.Y = z10;
        U0();
        if (!this.Z || this.f52770s.y() == this.f52770s.u()) {
            return;
        }
        e1(true);
        a0(false);
    }

    private void x() throws ExoPlaybackException {
        for (l5 l5Var : this.f52749a) {
            l5Var.S(this.G ? this.E : null);
        }
    }

    private void x0() {
        d4 d4VarU;
        boolean z10;
        if (this.f52770s.u() == this.f52770s.y() && (d4VarU = this.f52770s.u()) != null) {
            androidx.media3.exoplayer.trackselection.f0 f0VarP = d4VarU.p();
            boolean z11 = false;
            int i10 = 0;
            boolean z12 = false;
            while (true) {
                if (i10 >= this.f52749a.length) {
                    z10 = true;
                    break;
                }
                if (f0VarP.c(i10)) {
                    if (this.f52749a[i10].m() != 1) {
                        z10 = false;
                        break;
                    } else if (f0VarP.f53930b[i10].f52112a != 0) {
                        z12 = true;
                    }
                }
                i10++;
            }
            if (z12 && z10) {
                z11 = true;
            }
            u1(z11);
        }
    }

    private boolean y() {
        if (this.A) {
            for (l5 l5Var : this.f52749a) {
                if (l5Var.u()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void y0() throws ExoPlaybackException {
        boolean z10;
        boolean z11 = false;
        while (V1()) {
            if (z11) {
                r0();
            }
            this.M2 = false;
            d4 d4VarB = this.f52770s.b();
            d4VarB.getClass();
            if (this.M.f51279b.f53722a.equals(d4VarB.f51311h.f51822a.f53722a)) {
                s0.b bVar = this.M.f51279b;
                if (bVar.f53723b == -1) {
                    s0.b bVar2 = d4VarB.f51311h.f51822a;
                    z10 = bVar2.f53723b == -1 && bVar.f53726e != bVar2.f53726e;
                }
            }
            e4 e4Var = d4VarB.f51311h;
            s0.b bVar3 = e4Var.f51822a;
            long j10 = e4Var.f51823b;
            this.M = g0(bVar3, j10, e4Var.f51825d, j10, !z10, 0);
            U0();
            o2();
            if (y() && d4VarB == this.f52770s.x()) {
                q0();
            }
            if (this.M.f51282e == 3) {
                b2();
            }
            w();
            z11 = true;
        }
    }

    private void y1(boolean z10, int i10, boolean z11, int i11) throws ExoPlaybackException {
        this.Q.b(z11 ? 1 : 0);
        m2(z10, i10, i11);
    }

    private void z() throws ExoPlaybackException {
        S0();
    }

    private void z0(boolean z10) {
        if (this.J2.f50302a == -9223372036854775807L) {
            return;
        }
        if (z10 || !this.M.f51278a.equals(this.K2)) {
            androidx.media3.common.o4 o4Var = this.M.f51278a;
            this.K2 = o4Var;
            this.f52770s.B(o4Var);
        }
        p0();
    }

    public void B1(ExoPlayer.c cVar) {
        this.f52756h.e(28, cVar).a();
    }

    public void D1(int i10) {
        this.f52756h.g(11, i10, 0).a();
    }

    public void F0(int i10, int i11, int i12, androidx.media3.exoplayer.source.s1 s1Var) {
        this.f52756h.e(19, new c(i10, i11, i12, s1Var)).a();
    }

    public void F1(boolean z10) {
        this.f52756h.e(36, Boolean.valueOf(z10)).a();
    }

    public void H1(n5 n5Var) {
        this.f52756h.e(38, n5Var).a();
    }

    public void J(long j10) {
        this.H2 = j10;
    }

    @Override // androidx.media3.exoplayer.source.r1.a
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public void m(androidx.media3.exoplayer.source.r0 r0Var) {
        this.f52756h.e(9, r0Var).a();
    }

    public void J1(o5 o5Var) {
        this.f52756h.e(5, o5Var).a();
    }

    public void K0() {
        this.f52756h.c(29).a();
    }

    public void L1(boolean z10) {
        this.f52756h.g(12, z10 ? 1 : 0, 0).a();
    }

    public boolean M0() {
        if (this.X || !this.f52758j.getThread().isAlive()) {
            return true;
        }
        this.X = true;
        androidx.media3.common.util.p pVar = new androidx.media3.common.util.p(this.f52768q);
        this.f52756h.e(7, pVar).a();
        return pVar.d(this.f52773v);
    }

    public void N1(androidx.media3.exoplayer.source.s1 s1Var) {
        this.f52756h.e(21, s1Var).a();
    }

    public void Q0(int i10, int i11, androidx.media3.exoplayer.source.s1 s1Var) {
        this.f52756h.j(20, i10, i11, s1Var).a();
    }

    public Looper R() {
        return this.f52758j;
    }

    public boolean R1(@androidx.annotation.q0 Object obj, long j10) {
        if (this.X || !this.f52758j.getThread().isAlive()) {
            return true;
        }
        androidx.media3.common.util.p pVar = new androidx.media3.common.util.p(this.f52768q);
        this.f52756h.e(30, new Pair(obj, pVar)).a();
        if (j10 != -9223372036854775807L) {
            return pVar.d(j10);
        }
        return true;
    }

    public void T1(float f10) {
        this.f52756h.e(32, Float.valueOf(f10)).a();
    }

    @Override // androidx.media3.exoplayer.trackselection.e0.b
    public void a(h5 h5Var) {
        this.f52756h.n(26);
    }

    @Override // androidx.media3.exoplayer.trackselection.e0.b
    public void b() {
        this.f52756h.n(10);
    }

    @Override // androidx.media3.exoplayer.v4.d
    public void c() {
        this.f52756h.p(2);
        this.f52756h.n(22);
    }

    public void c2() {
        this.f52756h.c(6).a();
    }

    @Override // androidx.media3.exoplayer.e5.a
    public void d(e5 e5Var) {
        if (!this.X && this.f52758j.getThread().isAlive()) {
            this.f52756h.e(14, e5Var).a();
        } else {
            androidx.media3.common.util.c0.n("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            e5Var.m(false);
        }
    }

    public void d1(androidx.media3.common.o4 o4Var, int i10, long j10) {
        this.f52756h.e(3, new h(o4Var, i10, j10)).a();
    }

    @Override // androidx.media3.common.audio.h.b
    public void e(float f10) {
        this.f52756h.n(34);
    }

    @Override // androidx.media3.common.audio.h.b
    public void f(int i10) {
        this.f52756h.g(33, i10, 0).a();
    }

    @Override // androidx.media3.exoplayer.source.r0.a
    public void h(androidx.media3.exoplayer.source.r0 r0Var) {
        this.f52756h.e(8, r0Var).a();
    }

    public void h2(int i10, int i11, List<androidx.media3.common.z0> list) {
        this.f52756h.j(27, i10, i11, list).a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i10;
        s0.b bVar;
        d4 d4VarY;
        int i11;
        try {
            switch (message.what) {
                case 1:
                    boolean z10 = message.arg1 != 0;
                    int i12 = message.arg2;
                    y1(z10, i12 >> 4, true, i12 & 15);
                    break;
                case 2:
                    F();
                    break;
                case 3:
                    f1((h) message.obj);
                    break;
                case 4:
                    A1((androidx.media3.common.l1) message.obj);
                    break;
                case 5:
                    K1((o5) message.obj);
                    break;
                case 6:
                    d2(false, true);
                    break;
                case 7:
                    N0((androidx.media3.common.util.p) message.obj);
                    return true;
                case 8:
                    d0((androidx.media3.exoplayer.source.r0) message.obj);
                    break;
                case 9:
                    Y((androidx.media3.exoplayer.source.r0) message.obj);
                    break;
                case 10:
                    R0();
                    break;
                case 11:
                    E1(message.arg1);
                    break;
                case 12:
                    M1(message.arg1 != 0);
                    break;
                case 13:
                    p1(message.arg1 != 0, (androidx.media3.common.util.p) message.obj);
                    break;
                case 14:
                    i1((e5) message.obj);
                    break;
                case 15:
                    k1((e5) message.obj);
                    break;
                case 16:
                    f0((androidx.media3.common.l1) message.obj, false);
                    break;
                case 17:
                    s1((b) message.obj);
                    break;
                case 18:
                    u((b) message.obj, message.arg1);
                    break;
                case 19:
                    E0((c) message.obj);
                    break;
                case 20:
                    P0(message.arg1, message.arg2, (androidx.media3.exoplayer.source.s1) message.obj);
                    break;
                case 21:
                    O1((androidx.media3.exoplayer.source.s1) message.obj);
                    break;
                case 22:
                    D0();
                    break;
                case 23:
                    w1(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    z();
                    break;
                case 26:
                    S0();
                    break;
                case 27:
                    i2(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    C1((ExoPlayer.c) message.obj);
                    break;
                case 29:
                    L0();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    S1(pair.first, (androidx.media3.common.util.p) pair.second);
                    break;
                case 31:
                    n1((androidx.media3.common.h) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    U1(((Float) message.obj).floatValue());
                    break;
                case 33:
                    W(message.arg1);
                    break;
                case 34:
                    X();
                    break;
                case 35:
                    Q1((androidx.media3.exoplayer.video.u) message.obj);
                    break;
                case 36:
                    G1(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.H = false;
                    h hVar = this.I;
                    if (hVar != null) {
                        f1(hVar);
                        this.I = null;
                    }
                    break;
                case 38:
                    I1((n5) message.obj);
                    break;
                case 39:
                    q1((androidx.media3.exoplayer.image.d) message.obj);
                    break;
            }
        } catch (ParserException e10) {
            int i13 = e10.f47524b;
            if (i13 == 1) {
                i11 = e10.f47523a ? 3001 : 3003;
            } else {
                if (i13 == 4) {
                    i11 = e10.f47523a ? 3002 : 3004;
                }
                Z(e10, i);
            }
            i = i11;
            Z(e10, i);
        } catch (DataSourceException e11) {
            Z(e11, e11.f49788a);
        } catch (ExoPlaybackException e12) {
            e = e12;
            if (e.P2 == 1 && (d4VarY = this.f52770s.y()) != null && e.U2 == null) {
                e = e.k(d4VarY.f51311h.f51822a);
            }
            if (e.P2 == 1 && (bVar = e.U2) != null && l0(e.R2, bVar)) {
                this.M2 = true;
                C();
                d4 d4VarX = this.f52770s.x();
                d4 d4VarU = this.f52770s.u();
                if (this.f52770s.u() != d4VarX) {
                    while (d4VarU != null && d4VarU.k() != d4VarX) {
                        d4VarU = d4VarU.k();
                    }
                }
                this.f52770s.N(d4VarU);
                if (this.M.f51282e != 4) {
                    o0();
                    this.f52756h.n(2);
                }
            } else {
                ExoPlaybackException exoPlaybackException = this.G2;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.G2;
                }
                if (e.P2 == 1 && this.f52770s.u() != this.f52770s.y()) {
                    while (this.f52770s.u() != this.f52770s.y()) {
                        this.f52770s.b();
                    }
                    d4 d4VarU2 = this.f52770s.u();
                    com.google.common.base.j0.E(d4VarU2);
                    r0();
                    e4 e4Var = d4VarU2.f51311h;
                    s0.b bVar2 = e4Var.f51822a;
                    long j10 = e4Var.f51823b;
                    this.M = g0(bVar2, j10, e4Var.f51825d, j10, true, 0);
                }
                if (e.V2 && (this.G2 == null || (i10 = e.f47555a) == 5004 || i10 == 5003)) {
                    androidx.media3.common.util.c0.o("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.G2 == null) {
                        this.G2 = e;
                    }
                    androidx.media3.common.util.x xVar = this.f52756h;
                    xVar.h(xVar.e(25, e));
                } else {
                    androidx.media3.common.util.c0.e("ExoPlayerImplInternal", "Playback error", e);
                    d2(true, false);
                    this.M = this.M.f(e);
                }
            }
        } catch (DrmSession.DrmSessionException e13) {
            Z(e13, e13.f51682a);
        } catch (BehindLiveWindowException e14) {
            Z(e14, 1002);
        } catch (IOException e15) {
            Z(e15, 2000);
        } catch (RuntimeException e16) {
            ExoPlaybackException exoPlaybackExceptionQ = ExoPlaybackException.q(e16, ((e16 instanceof IllegalStateException) || (e16 instanceof IllegalArgumentException)) ? 1004 : 1000);
            androidx.media3.common.util.c0.e("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionQ);
            d2(true, false);
            this.M = this.M.f(exoPlaybackExceptionQ);
        }
        r0();
        return true;
    }

    @Override // androidx.media3.exoplayer.video.u
    public void j(long j10, long j11, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 MediaFormat mediaFormat) {
        if (this.H) {
            this.f52756h.c(37).a();
        }
    }

    public void m1(androidx.media3.common.h hVar, boolean z10) {
        this.f52756h.j(31, z10 ? 1 : 0, 0, hVar).a();
    }

    public boolean o1(boolean z10) {
        if (this.X || !this.f52758j.getThread().isAlive()) {
            return true;
        }
        if (z10) {
            this.f52756h.g(13, 1, 0).a();
            return true;
        }
        androidx.media3.common.util.p pVar = new androidx.media3.common.util.p(this.f52768q);
        this.f52756h.j(13, 0, 0, pVar).a();
        return pVar.d(this.H2);
    }

    @Override // androidx.media3.exoplayer.i.a
    public void r(androidx.media3.common.l1 l1Var) {
        this.f52756h.e(16, l1Var).a();
    }

    public void t1(List<v4.c> list, int i10, long j10, androidx.media3.exoplayer.source.s1 s1Var) {
        this.f52756h.e(17, new b(list, s1Var, i10, j10, null)).a();
    }

    public void v(int i10, List<v4.c> list, androidx.media3.exoplayer.source.s1 s1Var) {
        this.f52756h.j(18, i10, 0, new b(list, s1Var, -1, -9223372036854775807L, null)).a();
    }

    public void v1(boolean z10) {
        this.f52756h.g(23, z10 ? 1 : 0, 0).a();
    }

    public void x1(boolean z10, int i10, int i11) {
        this.f52756h.g(1, z10 ? 1 : 0, i10 | (i11 << 4)).a();
    }

    public void z1(androidx.media3.common.l1 l1Var) {
        this.f52756h.e(4, l1Var).a();
    }
}