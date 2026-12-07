package androidx.media3.exoplayer.video;

import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.common.b5;
import androidx.media3.common.util.b1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.video.r0;

/* JADX INFO: compiled from: DecoderVideoRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class b extends androidx.media3.exoplayer.b {
    private static final String B2 = "DecoderVideoRenderer";
    private static final int C2 = 0;
    private static final int D2 = 1;
    private static final int E2 = 2;

    @androidx.annotation.q0
    private DecoderInputBuffer A;
    protected androidx.media3.exoplayer.e A2;

    @androidx.annotation.q0
    private androidx.media3.decoder.i B;
    private int C;

    @androidx.annotation.q0
    private Object D;

    @androidx.annotation.q0
    private Surface E;

    @androidx.annotation.q0
    private t F;

    @androidx.annotation.q0
    private u G;

    @androidx.annotation.q0
    private DrmSession H;

    @androidx.annotation.q0
    private DrmSession I;
    private int L;
    private boolean M;
    private int Q;

    @androidx.annotation.q0
    private b5 Q1;
    private long X;
    private long Y;
    private boolean Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f54642p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f54643p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private long f54644p2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f54645s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f54646t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final r0.a f54647u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b1<androidx.media3.common.m0> f54648v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final DecoderInputBuffer f54649w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private int f54650w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.common.m0 f54651x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private int f54652x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.common.m0 f54653y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private int f54654y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> f54655z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private long f54656z2;

    protected b(long j10, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 r0 r0Var, int i10) {
        super(2);
        this.f54645s = j10;
        this.f54646t = i10;
        this.Y = -9223372036854775807L;
        this.f54648v = new b1<>();
        this.f54649w = DecoderInputBuffer.t();
        this.f54647u = new r0.a(handler, r0Var);
        this.L = 0;
        this.C = -1;
        this.Q = 0;
        this.A2 = new androidx.media3.exoplayer.e();
    }

    private boolean A0() {
        return this.C != -1;
    }

    private static boolean B0(long j10) {
        return j10 < -30000;
    }

    private static boolean C0(long j10) {
        return j10 < -500000;
    }

    private void D0(int i10) {
        this.Q = Math.min(this.Q, i10);
    }

    private void F0() throws ExoPlaybackException {
        androidx.media3.decoder.b bVarC;
        if (this.f54655z != null) {
            return;
        }
        V0(this.I);
        DrmSession drmSession = this.H;
        if (drmSession != null) {
            bVarC = drmSession.c();
            if (bVarC == null && this.H.getError() == null) {
                return;
            }
        } else {
            bVarC = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            androidx.media3.common.m0 m0Var = this.f54651x;
            m0Var.getClass();
            androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> dVarV0 = v0(m0Var, bVarC);
            this.f54655z = dVarV0;
            dVarV0.c(Z());
            W0(this.C);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            r0.a aVar = this.f54647u;
            androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> dVar = this.f54655z;
            dVar.getClass();
            aVar.l(dVar.getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.A2.f51808a++;
        } catch (DecoderException e10) {
            androidx.media3.common.util.c0.e("DecoderVideoRenderer", "Video codec error", e10);
            this.f54647u.t(e10);
            throw T(e10, this.f54651x, 4001);
        } catch (OutOfMemoryError e11) {
            throw T(e11, this.f54651x, 4001);
        }
    }

    private void G0() {
        if (this.f54650w2 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f54647u.o(this.f54650w2, jElapsedRealtime - this.f54644p2);
            this.f54650w2 = 0;
            this.f54644p2 = jElapsedRealtime;
        }
    }

    private void H0() {
        if (this.Q != 3) {
            this.Q = 3;
            Object obj = this.D;
            if (obj != null) {
                this.f54647u.r(obj);
            }
        }
    }

    private void I0(int i10, int i11) {
        b5 b5Var = this.Q1;
        if (b5Var != null && b5Var.f47842a == i10 && b5Var.f47843b == i11) {
            return;
        }
        b5 b5Var2 = new b5(i10, i11);
        this.Q1 = b5Var2;
        this.f54647u.v(b5Var2);
    }

    private void J0() {
        Object obj;
        if (this.Q != 3 || (obj = this.D) == null) {
            return;
        }
        this.f54647u.r(obj);
    }

    private void K0() {
        b5 b5Var = this.Q1;
        if (b5Var != null) {
            this.f54647u.v(b5Var);
        }
    }

    private void M0() {
        K0();
        D0(1);
        if (getState() == 2) {
            X0();
        }
    }

    private void N0() {
        this.Q1 = null;
        D0(1);
    }

    private void O0() {
        K0();
        J0();
    }

    private boolean R0(long j10, long j11) throws ExoPlaybackException, DecoderException {
        if (this.X == -9223372036854775807L) {
            this.X = j10;
        }
        androidx.media3.decoder.i iVar = this.B;
        iVar.getClass();
        long j12 = iVar.f50233b;
        long j13 = j12 - j10;
        if (!A0()) {
            if (!B0(j13)) {
                return false;
            }
            e1(iVar);
            return true;
        }
        androidx.media3.common.m0 m0Var = (androidx.media3.common.m0) this.f54648v.j(j12);
        if (m0Var != null) {
            this.f54653y = m0Var;
        } else if (this.f54653y == null) {
            this.f54653y = (androidx.media3.common.m0) this.f54648v.i();
        }
        long jD0 = j12 - d0();
        if (c1(j13)) {
            androidx.media3.common.m0 m0Var2 = this.f54653y;
            m0Var2.getClass();
            T0(iVar, jD0, m0Var2);
            return true;
        }
        if (getState() != 2 || j10 == this.X) {
            return false;
        }
        if (a1(j13, j11) && E0(j10)) {
            return false;
        }
        if (b1(j13, j11)) {
            x0(iVar);
            return true;
        }
        if (j13 >= 30000) {
            return false;
        }
        androidx.media3.common.m0 m0Var3 = this.f54653y;
        m0Var3.getClass();
        T0(iVar, jD0, m0Var3);
        return true;
    }

    private void V0(@androidx.annotation.q0 DrmSession drmSession) {
        DrmSession.b(this.H, drmSession);
        this.H = drmSession;
    }

    private void X0() {
        this.Y = this.f54645s > 0 ? SystemClock.elapsedRealtime() + this.f54645s : -9223372036854775807L;
    }

    private void Z0(@androidx.annotation.q0 DrmSession drmSession) {
        DrmSession.b(this.I, drmSession);
        this.I = drmSession;
    }

    private boolean c1(long j10) {
        boolean z10 = getState() == 2;
        int i10 = this.Q;
        if (i10 == 0) {
            return z10;
        }
        if (i10 != 1) {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            long jN1 = r1.N1(SystemClock.elapsedRealtime()) - this.f54656z2;
            if (!z10 || !d1(j10, jN1)) {
                return false;
            }
        }
        return true;
    }

    private boolean w0(long j10, long j11) throws ExoPlaybackException, DecoderException {
        if (this.B == null) {
            androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> dVar = this.f54655z;
            dVar.getClass();
            androidx.media3.decoder.i iVar = (androidx.media3.decoder.i) dVar.a();
            this.B = iVar;
            if (iVar == null) {
                return false;
            }
            androidx.media3.exoplayer.e eVar = this.A2;
            int i10 = eVar.f51813f;
            int i11 = iVar.f50234c;
            eVar.f51813f = i10 + i11;
            this.f54654y2 -= i11;
        }
        if (!this.B.j()) {
            boolean zR0 = R0(j10, j11);
            if (zR0) {
                androidx.media3.decoder.i iVar2 = this.B;
                iVar2.getClass();
                P0(iVar2.f50233b);
                this.B = null;
            }
            return zR0;
        }
        if (this.L == 2) {
            S0();
            F0();
            return false;
        }
        this.B.p();
        this.B = null;
        this.f54643p1 = true;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean y0() throws ExoPlaybackException, DecoderException {
        androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> dVar = this.f54655z;
        if (dVar != null && this.L != 2 && !this.f54642p0) {
            if (this.A == null) {
                DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) dVar.d();
                this.A = decoderInputBuffer;
                if (decoderInputBuffer != null) {
                    DecoderInputBuffer decoderInputBuffer2 = this.A;
                    decoderInputBuffer2.getClass();
                    if (this.L == 1) {
                        decoderInputBuffer2.o(4);
                        androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> dVar2 = this.f54655z;
                        dVar2.getClass();
                        dVar2.b(decoderInputBuffer2);
                        this.A = null;
                        this.L = 2;
                        return false;
                    }
                    s3 s3VarX = X();
                    int iR0 = r0(s3VarX, decoderInputBuffer2, 0);
                    if (iR0 == -5) {
                        L0(s3VarX);
                        return true;
                    }
                    if (iR0 == -4) {
                        if (decoderInputBuffer2.j()) {
                            this.f54642p0 = true;
                            androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> dVar3 = this.f54655z;
                            dVar3.getClass();
                            dVar3.b(decoderInputBuffer2);
                            this.A = null;
                            return false;
                        }
                        if (this.Z) {
                            b1<androidx.media3.common.m0> b1Var = this.f54648v;
                            long j10 = decoderInputBuffer2.f50214f;
                            androidx.media3.common.m0 m0Var = this.f54651x;
                            m0Var.getClass();
                            b1Var.a(j10, m0Var);
                            this.Z = false;
                        }
                        decoderInputBuffer2.r();
                        decoderInputBuffer2.f50210b = this.f54651x;
                        androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> dVar4 = this.f54655z;
                        dVar4.getClass();
                        dVar4.b(decoderInputBuffer2);
                        this.f54654y2++;
                        this.M = true;
                        this.A2.f51810c++;
                        this.A = null;
                        return true;
                    }
                    if (iR0 != -3) {
                        throw new IllegalStateException();
                    }
                }
            }
        }
        return false;
    }

    protected boolean E0(long j10) throws ExoPlaybackException {
        int iT0 = t0(j10);
        if (iT0 == 0) {
            return false;
        }
        this.A2.f51817j++;
        f1(iT0, this.f54654y2);
        z0();
        return true;
    }

    @Override // androidx.media3.exoplayer.h5
    public void F() {
        if (this.Q == 0) {
            this.Q = 1;
        }
    }

    @androidx.annotation.i
    protected void L0(s3 s3Var) throws ExoPlaybackException {
        androidx.media3.exoplayer.f fVarU0;
        this.Z = true;
        androidx.media3.common.m0 m0Var = s3Var.f52820b;
        m0Var.getClass();
        Z0(s3Var.f52819a);
        androidx.media3.common.m0 m0Var2 = this.f54651x;
        this.f54651x = m0Var;
        androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> dVar = this.f54655z;
        if (dVar == null) {
            F0();
            r0.a aVar = this.f54647u;
            androidx.media3.common.m0 m0Var3 = this.f54651x;
            m0Var3.getClass();
            aVar.q(m0Var3, null);
            return;
        }
        if (this.I != this.H) {
            String name = dVar.getName();
            m0Var2.getClass();
            fVarU0 = new androidx.media3.exoplayer.f(name, m0Var2, m0Var, 0, 128);
        } else {
            String name2 = dVar.getName();
            m0Var2.getClass();
            fVarU0 = u0(name2, m0Var2, m0Var);
        }
        if (fVarU0.f51874d == 0) {
            if (this.M) {
                this.L = 1;
            } else {
                S0();
                F0();
            }
        }
        r0.a aVar2 = this.f54647u;
        androidx.media3.common.m0 m0Var4 = this.f54651x;
        m0Var4.getClass();
        aVar2.q(m0Var4, fVarU0);
    }

    @androidx.annotation.i
    protected void P0(long j10) {
        this.f54654y2--;
    }

    protected void Q0(DecoderInputBuffer decoderInputBuffer) {
    }

    @androidx.annotation.i
    protected void S0() {
        this.A = null;
        this.B = null;
        this.L = 0;
        this.M = false;
        this.f54654y2 = 0;
        androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> dVar = this.f54655z;
        if (dVar != null) {
            this.A2.f51809b++;
            dVar.release();
            this.f54647u.m(this.f54655z.getName());
            this.f54655z = null;
        }
        V0(null);
    }

    protected void T0(androidx.media3.decoder.i iVar, long j10, androidx.media3.common.m0 m0Var) throws DecoderException {
        u uVar = this.G;
        if (uVar != null) {
            uVar.j(j10, V().nanoTime(), m0Var, null);
        }
        this.f54656z2 = r1.N1(SystemClock.elapsedRealtime());
        int i10 = iVar.f50258f;
        boolean z10 = i10 == 1 && this.E != null;
        boolean z11 = i10 == 0 && this.F != null;
        if (!z11 && !z10) {
            x0(iVar);
            return;
        }
        I0(iVar.f50260h, iVar.f50261i);
        if (z11) {
            t tVar = this.F;
            tVar.getClass();
            tVar.a(iVar);
        } else {
            Surface surface = this.E;
            surface.getClass();
            U0(iVar, surface);
        }
        this.f54652x2 = 0;
        this.A2.f51812e++;
        H0();
    }

    protected abstract void U0(androidx.media3.decoder.i iVar, Surface surface) throws DecoderException;

    protected abstract void W0(int i10);

    protected final void Y0(@androidx.annotation.q0 Object obj) {
        if (obj instanceof Surface) {
            this.E = (Surface) obj;
            this.F = null;
            this.C = 1;
        } else if (obj instanceof t) {
            this.E = null;
            this.F = (t) obj;
            this.C = 0;
        } else {
            this.E = null;
            this.F = null;
            this.C = -1;
            obj = null;
        }
        if (this.D == obj) {
            if (obj != null) {
                O0();
                return;
            }
            return;
        }
        this.D = obj;
        if (obj == null) {
            N0();
            return;
        }
        if (this.f54655z != null) {
            W0(this.C);
        }
        M0();
    }

    protected boolean a1(long j10, long j11) {
        return C0(j10);
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean b() {
        return this.f54643p1;
    }

    protected boolean b1(long j10, long j11) {
        return B0(j10);
    }

    protected boolean d1(long j10, long j11) {
        return B0(j10) && j11 > 100000;
    }

    protected void e1(androidx.media3.decoder.i iVar) {
        this.A2.f51813f++;
        iVar.p();
    }

    @Override // androidx.media3.exoplayer.h5
    public void f(long j10, long j11) throws ExoPlaybackException {
        if (this.f54643p1) {
            return;
        }
        if (this.f54651x == null) {
            s3 s3VarX = X();
            this.f54649w.f();
            int iR0 = r0(s3VarX, this.f54649w, 2);
            if (iR0 != -5) {
                if (iR0 == -4) {
                    com.google.common.base.j0.g0(this.f54649w.j());
                    this.f54642p0 = true;
                    this.f54643p1 = true;
                    return;
                }
                return;
            }
            L0(s3VarX);
        }
        F0();
        if (this.f54655z != null) {
            try {
                Trace.beginSection("drainAndFeed");
                while (w0(j10, j11)) {
                }
                while (y0()) {
                }
                Trace.endSection();
                synchronized (this.A2) {
                }
            } catch (DecoderException e10) {
                androidx.media3.common.util.c0.e("DecoderVideoRenderer", "Video codec error", e10);
                this.f54647u.t(e10);
                throw T(e10, this.f54651x, 4003);
            }
        }
    }

    protected void f1(int i10, int i11) {
        androidx.media3.exoplayer.e eVar = this.A2;
        eVar.f51815h += i10;
        int i12 = i10 + i11;
        eVar.f51814g += i12;
        this.f54650w2 += i12;
        int i13 = this.f54652x2 + i12;
        this.f54652x2 = i13;
        eVar.f51816i = Math.max(i13, eVar.f51816i);
        int i14 = this.f54646t;
        if (i14 <= 0 || this.f54650w2 < i14) {
            return;
        }
        G0();
    }

    @Override // androidx.media3.exoplayer.b
    protected void g0() {
        this.f54651x = null;
        this.Q1 = null;
        D0(0);
        try {
            Z0(null);
            S0();
        } finally {
            this.f54647u.n(this.A2);
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void h0(boolean z10, boolean z11) throws ExoPlaybackException {
        androidx.media3.exoplayer.e eVar = new androidx.media3.exoplayer.e();
        this.A2 = eVar;
        this.f54647u.p(eVar);
        this.Q = z11 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean isReady() {
        if (this.f54651x != null && ((f0() || this.B != null) && (this.Q == 3 || !A0()))) {
            this.Y = -9223372036854775807L;
            return true;
        }
        if (this.Y == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.Y) {
            return true;
        }
        this.Y = -9223372036854775807L;
        return false;
    }

    @Override // androidx.media3.exoplayer.b
    protected void j0(long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        this.f54642p0 = false;
        this.f54643p1 = false;
        D0(1);
        this.X = -9223372036854775807L;
        this.f54652x2 = 0;
        if (this.f54655z != null) {
            z0();
        }
        if (z10) {
            X0();
        } else {
            this.Y = -9223372036854775807L;
        }
        if (this.f54648v.l() > 0) {
            this.Z = true;
        }
        this.f54648v.c();
    }

    @Override // androidx.media3.exoplayer.b
    protected void n0() {
        this.f54650w2 = 0;
        this.f54644p2 = SystemClock.elapsedRealtime();
        this.f54656z2 = r1.N1(SystemClock.elapsedRealtime());
    }

    @Override // androidx.media3.exoplayer.b, androidx.media3.exoplayer.e5.b
    public void o(int i10, @androidx.annotation.q0 Object obj) throws ExoPlaybackException {
        if (i10 == 1) {
            Y0(obj);
        } else if (i10 == 7) {
            this.G = (u) obj;
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void o0() {
        this.Y = -9223372036854775807L;
        G0();
    }

    @Override // androidx.media3.exoplayer.b
    protected void p0(androidx.media3.common.m0[] m0VarArr, long j10, long j11, s0.b bVar) throws ExoPlaybackException {
    }

    protected androidx.media3.exoplayer.f u0(String str, androidx.media3.common.m0 m0Var, androidx.media3.common.m0 m0Var2) {
        return new androidx.media3.exoplayer.f(str, m0Var, m0Var2, 0, 1);
    }

    protected abstract androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> v0(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.decoder.b bVar) throws DecoderException;

    protected void x0(androidx.media3.decoder.i iVar) {
        f1(0, 1);
        iVar.p();
    }

    @androidx.annotation.i
    protected void z0() throws ExoPlaybackException {
        this.f54654y2 = 0;
        if (this.L != 0) {
            S0();
            F0();
            return;
        }
        this.A = null;
        androidx.media3.decoder.i iVar = this.B;
        if (iVar != null) {
            iVar.p();
            this.B = null;
        }
        androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.i, ? extends DecoderException> dVar = this.f54655z;
        dVar.getClass();
        dVar.flush();
        dVar.c(Z());
        this.M = false;
    }
}