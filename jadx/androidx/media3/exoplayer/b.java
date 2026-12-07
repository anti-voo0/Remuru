package androidx.media3.exoplayer;

import androidx.media3.common.m0;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.source.s0;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: BaseRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class b implements h5, i5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f51214b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private k5 f51216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f51217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.media3.exoplayer.analytics.j4 f51218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.media3.common.util.k f51219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f51220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.exoplayer.source.q1 f51221i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.common.m0[] f51222j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f51223k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f51224l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f51226n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f51227o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private s0.b f51229q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private i5.f f51230r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f51213a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s3 f51215c = new s3();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f51225m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private androidx.media3.common.o4 f51228p = androidx.media3.common.o4.f48490a;

    public b(int i10) {
        this.f51214b = i10;
    }

    private void s0(long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        this.f51226n = false;
        this.f51224l = j10;
        this.f51225m = j10;
        if (!z11) {
            z11 = t0(j10) != 0;
        }
        j0(j10, z10, z11);
    }

    @Override // androidx.media3.exoplayer.i5
    public final void B() {
        synchronized (this.f51213a) {
            this.f51230r = null;
        }
    }

    @Override // androidx.media3.exoplayer.h5
    public final void E(int i10, androidx.media3.exoplayer.analytics.j4 j4Var, androidx.media3.common.util.k kVar) {
        this.f51217e = i10;
        this.f51218f = j4Var;
        this.f51219g = kVar;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void G() {
        this.f51226n = true;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void K() throws IOException {
        androidx.media3.exoplayer.source.q1 q1Var = this.f51221i;
        q1Var.getClass();
        q1Var.b();
    }

    @Override // androidx.media3.exoplayer.h5
    public final void O(androidx.media3.common.o4 o4Var) {
        if (Objects.equals(this.f51228p, o4Var)) {
            return;
        }
        this.f51228p = o4Var;
        q0(o4Var);
    }

    @Override // androidx.media3.exoplayer.h5
    public final i5 P() {
        return this;
    }

    @Override // androidx.media3.exoplayer.i5
    public final void Q(i5.f fVar) {
        synchronized (this.f51213a) {
            this.f51230r = fVar;
        }
    }

    @Override // androidx.media3.exoplayer.i5
    public int S() throws ExoPlaybackException {
        return 0;
    }

    protected final ExoPlaybackException T(Throwable th, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i10) {
        return U(th, m0Var, false, i10);
    }

    protected final ExoPlaybackException U(Throwable th, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, boolean z10, int i10) {
        int iA;
        if (m0Var == null || this.f51227o) {
            iA = 4;
        } else {
            this.f51227o = true;
            try {
                iA = a(m0Var) & 7;
            } catch (ExoPlaybackException unused) {
                iA = 4;
            } finally {
                this.f51227o = false;
            }
        }
        return ExoPlaybackException.m(th, getName(), this.f51217e, m0Var, iA, this.f51229q, z10, i10);
    }

    protected final androidx.media3.common.util.k V() {
        androidx.media3.common.util.k kVar = this.f51219g;
        kVar.getClass();
        return kVar;
    }

    protected final k5 W() {
        k5 k5Var = this.f51216d;
        k5Var.getClass();
        return k5Var;
    }

    protected final s3 X() {
        this.f51215c.a();
        return this.f51215c;
    }

    protected final int Y() {
        return this.f51217e;
    }

    protected final long Z() {
        return this.f51224l;
    }

    @androidx.annotation.q0
    protected final s0.b a0() {
        return this.f51229q;
    }

    protected final androidx.media3.exoplayer.analytics.j4 b0() {
        androidx.media3.exoplayer.analytics.j4 j4Var = this.f51218f;
        j4Var.getClass();
        return j4Var;
    }

    protected final androidx.media3.common.m0[] c0() {
        androidx.media3.common.m0[] m0VarArr = this.f51222j;
        m0VarArr.getClass();
        return m0VarArr;
    }

    protected final long d0() {
        return this.f51223k;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void e() {
        com.google.common.base.j0.g0(this.f51220h == 1);
        this.f51215c.a();
        this.f51220h = 0;
        this.f51221i = null;
        this.f51222j = null;
        this.f51226n = false;
        g0();
        this.f51229q = null;
    }

    protected final androidx.media3.common.o4 e0() {
        return this.f51228p;
    }

    protected final boolean f0() {
        if (i()) {
            return this.f51226n;
        }
        androidx.media3.exoplayer.source.q1 q1Var = this.f51221i;
        q1Var.getClass();
        return q1Var.isReady();
    }

    @Override // androidx.media3.exoplayer.h5
    @androidx.annotation.q0
    public final androidx.media3.exoplayer.source.q1 g() {
        return this.f51221i;
    }

    protected void g0() {
    }

    @Override // androidx.media3.exoplayer.h5
    public final int getState() {
        return this.f51220h;
    }

    @Override // androidx.media3.exoplayer.h5, androidx.media3.exoplayer.i5
    public final int h() {
        return this.f51214b;
    }

    protected void h0(boolean z10, boolean z11) throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.h5
    public final boolean i() {
        return this.f51225m == Long.MIN_VALUE;
    }

    protected void i0() {
    }

    protected void j0(long j10, boolean z10, boolean z11) throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.h5
    public final void k(k5 k5Var, androidx.media3.common.m0[] m0VarArr, androidx.media3.exoplayer.source.q1 q1Var, long j10, boolean z10, boolean z11, long j11, long j12, s0.b bVar) throws ExoPlaybackException {
        com.google.common.base.j0.g0(this.f51220h == 0);
        this.f51216d = k5Var;
        this.f51229q = bVar;
        this.f51220h = 1;
        h0(z10, z11);
        p(m0VarArr, q1Var, j11, j12, bVar);
        s0(j11, z10, true);
    }

    protected void k0() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void l0() {
        i5.f fVar;
        synchronized (this.f51213a) {
            fVar = this.f51230r;
        }
        if (fVar != null) {
            fVar.a(this);
        }
    }

    protected void m0() {
    }

    protected void n0() throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.e5.b
    public void o(int i10, @androidx.annotation.q0 Object obj) throws ExoPlaybackException {
    }

    protected void o0() {
    }

    @Override // androidx.media3.exoplayer.h5
    public final void p(androidx.media3.common.m0[] m0VarArr, androidx.media3.exoplayer.source.q1 q1Var, long j10, long j11, s0.b bVar) throws ExoPlaybackException {
        com.google.common.base.j0.g0(!this.f51226n);
        this.f51221i = q1Var;
        this.f51229q = bVar;
        if (this.f51225m == Long.MIN_VALUE) {
            this.f51225m = j10;
        }
        this.f51222j = m0VarArr;
        this.f51223k = j11;
        p0(m0VarArr, j10, j11, bVar);
    }

    protected void p0(androidx.media3.common.m0[] m0VarArr, long j10, long j11, s0.b bVar) throws ExoPlaybackException {
    }

    protected void q0(androidx.media3.common.o4 o4Var) {
    }

    protected final int r0(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        androidx.media3.exoplayer.source.q1 q1Var = this.f51221i;
        q1Var.getClass();
        int iO = q1Var.o(s3Var, decoderInputBuffer, i10);
        if (iO == -4) {
            if (decoderInputBuffer.j()) {
                this.f51225m = Long.MIN_VALUE;
                return this.f51226n ? -4 : -3;
            }
            long j10 = decoderInputBuffer.f50214f + this.f51223k;
            decoderInputBuffer.f50214f = j10;
            this.f51225m = Math.max(this.f51225m, j10);
            return iO;
        }
        if (iO == -5) {
            androidx.media3.common.m0 m0Var = s3Var.f52820b;
            m0Var.getClass();
            if (m0Var.f48333u != Long.MAX_VALUE) {
                m0.b bVarB = m0Var.b();
                bVarB.E0(m0Var.f48333u + this.f51223k);
                s3Var.f52820b = bVarB.Q();
            }
        }
        return iO;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void release() {
        com.google.common.base.j0.g0(this.f51220h == 0);
        k0();
    }

    @Override // androidx.media3.exoplayer.h5
    public final void reset() {
        com.google.common.base.j0.g0(this.f51220h == 0);
        this.f51215c.a();
        m0();
    }

    @Override // androidx.media3.exoplayer.h5
    public final boolean s() {
        return this.f51226n;
    }

    @Override // androidx.media3.exoplayer.h5
    public final void start() throws ExoPlaybackException {
        com.google.common.base.j0.g0(this.f51220h == 1);
        this.f51220h = 2;
        n0();
    }

    @Override // androidx.media3.exoplayer.h5
    public final void stop() {
        com.google.common.base.j0.g0(this.f51220h == 2);
        this.f51220h = 1;
        o0();
    }

    protected int t0(long j10) {
        androidx.media3.exoplayer.source.q1 q1Var = this.f51221i;
        q1Var.getClass();
        return q1Var.r(j10 - this.f51223k);
    }

    @Override // androidx.media3.exoplayer.h5
    public final void v(long j10, boolean z10) throws ExoPlaybackException {
        s0(j10, false, z10);
    }

    @Override // androidx.media3.exoplayer.h5
    public final long y() {
        return this.f51225m;
    }

    @Override // androidx.media3.exoplayer.h5
    @androidx.annotation.q0
    public x3 z() {
        return null;
    }
}