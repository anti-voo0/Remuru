package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.m0;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.decoder.d;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.f0;
import androidx.media3.exoplayer.audio.o1;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.x3;

/* JADX INFO: compiled from: DecoderAudioRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class h1<T extends androidx.media3.decoder.d<DecoderInputBuffer, ? extends androidx.media3.decoder.h, ? extends DecoderException>> extends androidx.media3.exoplayer.b implements x3 {
    private static final int A2 = 1;
    private static final int B2 = 2;
    private static final int C2 = 10;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final String f50969y2 = "DecoderAudioRenderer";

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private static final int f50970z2 = 0;

    @androidx.annotation.q0
    private T A;

    @androidx.annotation.q0
    private DecoderInputBuffer B;

    @androidx.annotation.q0
    private androidx.media3.decoder.h C;

    @androidx.annotation.q0
    private DrmSession D;

    @androidx.annotation.q0
    private DrmSession E;
    private int F;
    private boolean G;
    private boolean H;
    private long I;
    private boolean L;
    private boolean M;
    private boolean Q;
    private boolean Q1;
    private long X;
    private final long[] Y;
    private int Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f50971p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f50972p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private long f50973p2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f0.a f50974s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final AudioSink f50975t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final DecoderInputBuffer f50976u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private androidx.media3.exoplayer.e f50977v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private androidx.media3.common.m0 f50978w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private long f50979w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f50980x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private long f50981x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f50982y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f50983z;

    /* JADX INFO: compiled from: DecoderAudioRenderer.java */
    private final class b implements AudioSink.b {
        private b() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void a(long j10) {
            h1.this.f50972p1 = true;
            h1.this.f50974s.z(j10);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void b(int i10) {
            h1.this.f50974s.q(i10);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void c(AudioSink.a aVar) {
            h1.this.f50974s.s(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void d(AudioSink.a aVar) {
            h1.this.f50974s.t(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void e(boolean z10) {
            h1.this.f50974s.A(z10);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void f(Exception exc) {
            androidx.media3.common.util.c0.e("DecoderAudioRenderer", "Audio sink error", exc);
            h1.this.f50974s.r(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void g() {
            h1.this.f50971p0 = true;
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void h(int i10, long j10, long j11) {
            h1.this.f50974s.B(i10, j10, j11);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void i() {
            h1.this.l0();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void k() {
            h1.this.J0();
        }
    }

    public h1() {
        this(null, null, null, new AudioProcessor[0]);
    }

    private boolean A0() throws ExoPlaybackException, DecoderException, AudioSink.WriteException, AudioSink.InitializationException, AudioSink.ConfigurationException {
        if (this.C == null) {
            androidx.media3.decoder.h hVar = (androidx.media3.decoder.h) this.A.a();
            this.C = hVar;
            if (hVar == null) {
                return false;
            }
            int i10 = hVar.f50234c;
            if (i10 > 0) {
                this.f50977v.f51813f += i10;
                this.f50975t.F();
            }
            if (this.C.k()) {
                L0();
            }
        }
        if (this.C.j()) {
            if (this.F == 2) {
                M0();
                H0();
                this.H = true;
                return false;
            }
            this.C.p();
            this.C = null;
            try {
                K0();
                return false;
            } catch (AudioSink.WriteException e10) {
                throw U(e10, e10.f50790c, e10.f50789b, 5002);
            }
        }
        this.f50981x2 = -9223372036854775807L;
        if (this.H) {
            m0.b bVarB = E0(this.A).b();
            bVarB.e0(this.f50980x);
            bVarB.f0(this.f50982y);
            bVarB.s0(this.f50978w.f48324l);
            bVarB.a0(this.f50978w.f48325m);
            bVarB.k0(this.f50978w.f48313a);
            bVarB.m0(this.f50978w.f48314b);
            bVarB.n0(this.f50978w.f48315c);
            bVarB.o0(this.f50978w.f48316d);
            bVarB.C0(this.f50978w.f48317e);
            bVarB.y0(this.f50978w.f48318f);
            this.f50975t.u(bVarB.Q(), 0, null);
            this.H = false;
        }
        AudioSink audioSink = this.f50975t;
        androidx.media3.decoder.h hVar2 = this.C;
        if (!audioSink.B(hVar2.f50252f, hVar2.f50233b, 1)) {
            this.f50981x2 = this.C.f50233b;
            return false;
        }
        this.f50977v.f51812e++;
        this.C.p();
        this.C = null;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean B0() throws ExoPlaybackException, DecoderException {
        T t10 = this.A;
        if (t10 != null && this.F != 2 && !this.M) {
            if (this.B == null) {
                DecoderInputBuffer decoderInputBuffer = (DecoderInputBuffer) t10.d();
                this.B = decoderInputBuffer;
                if (decoderInputBuffer != null) {
                    if (this.F == 1) {
                        this.B.o(4);
                        this.A.b(this.B);
                        this.B = null;
                        this.F = 2;
                        return false;
                    }
                    s3 s3VarX = X();
                    int iR0 = r0(s3VarX, this.B, 0);
                    if (iR0 == -5) {
                        I0(s3VarX);
                        return true;
                    }
                    if (iR0 == -4) {
                        if (this.B.j()) {
                            this.M = true;
                            this.f50979w2 = this.f50973p2;
                            this.A.b(this.B);
                            this.B = null;
                            return false;
                        }
                        if (!this.f50983z) {
                            this.f50983z = true;
                            this.B.e(134217728);
                        }
                        this.f50973p2 = this.B.f50214f;
                        if (i() || this.B.m()) {
                            this.f50979w2 = this.f50973p2;
                        }
                        this.B.r();
                        DecoderInputBuffer decoderInputBuffer2 = this.B;
                        decoderInputBuffer2.f50210b = this.f50978w;
                        this.A.b(decoderInputBuffer2);
                        this.G = true;
                        this.f50977v.f51810c++;
                        this.B = null;
                        return true;
                    }
                    if (iR0 != -3) {
                        throw new IllegalStateException();
                    }
                    if (i()) {
                        this.f50979w2 = this.f50973p2;
                        return false;
                    }
                }
            }
        }
        return false;
    }

    private void C0() throws ExoPlaybackException {
        if (this.F != 0) {
            M0();
            H0();
            return;
        }
        this.B = null;
        androidx.media3.decoder.h hVar = this.C;
        if (hVar != null) {
            hVar.p();
            this.C = null;
        }
        T t10 = this.A;
        t10.getClass();
        t10.flush();
        t10.c(Z());
        this.G = false;
    }

    private void H0() throws ExoPlaybackException {
        androidx.media3.decoder.b bVarC;
        if (this.A != null) {
            return;
        }
        N0(this.E);
        DrmSession drmSession = this.D;
        if (drmSession != null) {
            bVarC = drmSession.c();
            if (bVarC == null && this.D.getError() == null) {
                return;
            }
        } else {
            bVarC = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Trace.beginSection("createAudioDecoder");
            T t10 = (T) z0(this.f50978w, bVarC);
            this.A = t10;
            t10.c(Z());
            Trace.endSection();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f50974s.u(this.A.getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.f50977v.f51808a++;
        } catch (DecoderException e10) {
            androidx.media3.common.util.c0.e("DecoderAudioRenderer", "Audio codec error", e10);
            this.f50974s.o(e10);
            throw T(e10, this.f50978w, 4001);
        } catch (OutOfMemoryError e11) {
            throw T(e11, this.f50978w, 4001);
        }
    }

    private void I0(s3 s3Var) throws ExoPlaybackException {
        androidx.media3.common.m0 m0Var = s3Var.f52820b;
        m0Var.getClass();
        P0(s3Var.f52819a);
        androidx.media3.common.m0 m0Var2 = this.f50978w;
        this.f50978w = m0Var;
        this.f50980x = m0Var.K;
        this.f50982y = m0Var.L;
        T t10 = this.A;
        if (t10 == null) {
            H0();
            this.f50974s.y(this.f50978w, null);
            return;
        }
        androidx.media3.exoplayer.f fVar = this.E != this.D ? new androidx.media3.exoplayer.f(t10.getName(), m0Var2, m0Var, 0, 128) : y0(t10.getName(), m0Var2, m0Var);
        if (fVar.f51874d == 0) {
            if (this.G) {
                this.F = 1;
            } else {
                M0();
                H0();
                this.H = true;
            }
        }
        this.f50974s.y(this.f50978w, fVar);
    }

    private void K0() throws AudioSink.WriteException {
        this.Q = true;
        this.f50975t.C();
        this.f50981x2 = this.f50979w2;
    }

    private void L0() {
        this.f50975t.F();
        if (this.Z != 0) {
            O0(this.Y[0]);
            int i10 = this.Z - 1;
            this.Z = i10;
            long[] jArr = this.Y;
            System.arraycopy(jArr, 1, jArr, 0, i10);
        }
    }

    private void M0() {
        this.B = null;
        this.C = null;
        this.F = 0;
        this.G = false;
        this.f50973p2 = -9223372036854775807L;
        this.f50979w2 = -9223372036854775807L;
        T t10 = this.A;
        if (t10 != null) {
            this.f50977v.f51809b++;
            t10.release();
            this.f50974s.v(this.A.getName());
            this.A = null;
        }
        N0(null);
    }

    private void N0(@androidx.annotation.q0 DrmSession drmSession) {
        DrmSession.b(this.D, drmSession);
        this.D = drmSession;
    }

    private void O0(long j10) {
        this.X = j10;
        if (j10 != -9223372036854775807L) {
            this.f50975t.E(j10);
        }
    }

    private void P0(@androidx.annotation.q0 DrmSession drmSession) {
        DrmSession.b(this.E, drmSession);
        this.E = drmSession;
    }

    private void S0() {
        long jD = this.f50975t.D(b());
        if (jD != Long.MIN_VALUE) {
            if (!this.L) {
                jD = Math.max(this.I, jD);
            }
            this.I = jD;
            this.L = false;
        }
    }

    @androidx.annotation.q0
    @y5.g
    protected int[] D0(T t10) {
        return null;
    }

    @y5.g
    protected abstract androidx.media3.common.m0 E0(T t10);

    protected final int F0(androidx.media3.common.m0 m0Var) {
        return this.f50975t.x(m0Var);
    }

    protected final boolean G0() {
        if (this.f50978w != null) {
            return f0() || this.C != null;
        }
        return false;
    }

    @androidx.annotation.i
    @y5.g
    protected void J0() {
        this.L = true;
    }

    @Override // androidx.media3.exoplayer.h5
    public long N(long j10, long j11) {
        boolean z10 = this.f50975t.z() && this.f50981x2 != -9223372036854775807L;
        if (!this.Q1) {
            return (z10 || this.Q) ? 1000000L : 10000L;
        }
        long jP = this.f50975t.p();
        if (this.f50972p1 && z10 && jP != -9223372036854775807L) {
            return Math.max(10000L, (long) ((Math.min(jP, this.f50981x2 - j10) / (d() != null ? d().f48274a : 1.0f)) / 2.0f));
        }
        return 10000L;
    }

    protected final boolean Q0(androidx.media3.common.m0 m0Var) {
        return this.f50975t.a(m0Var);
    }

    @y5.g
    protected abstract int R0(androidx.media3.common.m0 m0Var);

    @Override // androidx.media3.exoplayer.i5
    public final int a(androidx.media3.common.m0 m0Var) {
        if (!androidx.media3.common.h1.r(m0Var.f48328p)) {
            return i5.l(0, 0, 0, 0);
        }
        int iR0 = R0(m0Var);
        return iR0 <= 2 ? i5.l(iR0, 0, 0, 0) : i5.w(iR0, 8, 32);
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean b() {
        return this.Q && this.f50975t.b();
    }

    @Override // androidx.media3.exoplayer.x3
    public void c(androidx.media3.common.l1 l1Var) {
        this.f50975t.c(l1Var);
    }

    @Override // androidx.media3.exoplayer.x3
    public androidx.media3.common.l1 d() {
        return this.f50975t.d();
    }

    @Override // androidx.media3.exoplayer.h5
    public void f(long j10, long j11) throws ExoPlaybackException {
        if (this.Q) {
            try {
                this.f50975t.C();
                this.f50981x2 = this.f50979w2;
                return;
            } catch (AudioSink.WriteException e10) {
                throw U(e10, e10.f50790c, e10.f50789b, 5002);
            }
        }
        if (this.f50978w == null) {
            s3 s3VarX = X();
            this.f50976u.f();
            int iR0 = r0(s3VarX, this.f50976u, 2);
            if (iR0 != -5) {
                if (iR0 == -4) {
                    com.google.common.base.j0.g0(this.f50976u.j());
                    this.M = true;
                    try {
                        K0();
                        return;
                    } catch (AudioSink.WriteException e11) {
                        throw T(e11, null, 5002);
                    }
                }
                return;
            }
            I0(s3VarX);
        }
        H0();
        if (this.A != null) {
            try {
                Trace.beginSection("drainAndFeed");
                while (A0()) {
                }
                while (B0()) {
                }
                Trace.endSection();
                synchronized (this.f50977v) {
                }
            } catch (DecoderException e12) {
                androidx.media3.common.util.c0.e("DecoderAudioRenderer", "Audio codec error", e12);
                this.f50974s.o(e12);
                throw T(e12, this.f50978w, 4003);
            } catch (AudioSink.ConfigurationException e13) {
                throw T(e13, e13.f50782a, 5001);
            } catch (AudioSink.InitializationException e14) {
                throw U(e14, e14.f50785c, e14.f50784b, 5001);
            } catch (AudioSink.WriteException e15) {
                throw U(e15, e15.f50790c, e15.f50789b, 5002);
            }
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void g0() {
        this.f50978w = null;
        this.H = true;
        O0(-9223372036854775807L);
        this.f50971p0 = false;
        this.f50972p1 = false;
        this.f50981x2 = -9223372036854775807L;
        try {
            P0(null);
            M0();
            this.f50975t.reset();
        } finally {
            this.f50974s.w(this.f50977v);
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void h0(boolean z10, boolean z11) throws ExoPlaybackException {
        androidx.media3.exoplayer.e eVar = new androidx.media3.exoplayer.e();
        this.f50977v = eVar;
        this.f50974s.x(eVar);
        if (W().f52113b) {
            this.f50975t.v();
        } else {
            this.f50975t.s();
        }
        this.f50975t.e(b0());
        this.f50975t.h(V());
        this.f50975t.q(new b());
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean isReady() {
        return this.f50975t.z();
    }

    @Override // androidx.media3.exoplayer.x3
    public long j() {
        if (getState() == 2) {
            S0();
        }
        return this.I;
    }

    @Override // androidx.media3.exoplayer.b
    protected void j0(long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        this.f50975t.flush();
        this.I = j10;
        this.f50981x2 = -9223372036854775807L;
        this.f50971p0 = false;
        this.f50972p1 = false;
        this.L = true;
        this.M = false;
        this.Q = false;
        if (this.A != null) {
            C0();
        }
    }

    @Override // androidx.media3.exoplayer.x3
    public boolean n() {
        boolean z10 = this.f50971p0;
        this.f50971p0 = false;
        return z10;
    }

    @Override // androidx.media3.exoplayer.b
    protected void n0() {
        this.f50975t.play();
        this.Q1 = true;
    }

    @Override // androidx.media3.exoplayer.b, androidx.media3.exoplayer.e5.b
    public void o(int i10, @androidx.annotation.q0 Object obj) throws ExoPlaybackException {
        if (i10 == 2) {
            this.f50975t.g(((Float) obj).floatValue());
            return;
        }
        if (i10 == 3) {
            this.f50975t.l((androidx.media3.common.h) obj);
            return;
        }
        if (i10 == 6) {
            this.f50975t.n((androidx.media3.common.m) obj);
            return;
        }
        if (i10 == 12) {
            this.f50975t.i((AudioDeviceInfo) obj);
            return;
        }
        if (i10 == 9) {
            this.f50975t.t(((Boolean) obj).booleanValue());
            return;
        }
        if (i10 == 10) {
            this.f50975t.o(((Integer) obj).intValue());
            return;
        }
        if (i10 == 19) {
            AudioSink audioSink = this.f50975t;
            obj.getClass();
            audioSink.j(((Integer) obj).intValue());
        } else {
            if (i10 != 20) {
                return;
            }
            AudioSink audioSink2 = this.f50975t;
            obj.getClass();
            audioSink2.A((AudioOutputProvider) obj);
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void o0() {
        S0();
        this.f50975t.pause();
        this.Q1 = false;
        this.f50972p1 = false;
    }

    @Override // androidx.media3.exoplayer.b
    protected void p0(androidx.media3.common.m0[] m0VarArr, long j10, long j11, s0.b bVar) throws ExoPlaybackException {
        this.f50983z = false;
        if (this.X == -9223372036854775807L) {
            O0(j11);
            return;
        }
        int i10 = this.Z;
        if (i10 == this.Y.length) {
            androidx.media3.common.util.c0.n("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + this.Y[this.Z - 1]);
        } else {
            this.Z = i10 + 1;
        }
        this.Y[this.Z - 1] = j11;
    }

    @y5.g
    protected androidx.media3.exoplayer.f y0(String str, androidx.media3.common.m0 m0Var, androidx.media3.common.m0 m0Var2) {
        return new androidx.media3.exoplayer.f(str, m0Var, m0Var2, 0, 1);
    }

    @Override // androidx.media3.exoplayer.b, androidx.media3.exoplayer.h5
    @androidx.annotation.q0
    public x3 z() {
        return this;
    }

    @y5.g
    protected abstract T z0(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.decoder.b bVar) throws DecoderException;

    public h1(@androidx.annotation.q0 Handler handler, @androidx.annotation.q0 f0 f0Var, AudioProcessor... audioProcessorArr) {
        this(handler, f0Var, null, audioProcessorArr);
    }

    public h1(@androidx.annotation.q0 Handler handler, @androidx.annotation.q0 f0 f0Var, e eVar, AudioProcessor... audioProcessorArr) {
        o1.g gVar = new o1.g();
        gVar.h((e) com.google.common.base.b0.a(eVar, e.f50850i));
        gVar.l(audioProcessorArr);
        this(handler, f0Var, gVar.g());
    }

    public h1(@androidx.annotation.q0 Handler handler, @androidx.annotation.q0 f0 f0Var, AudioSink audioSink) {
        super(1);
        this.f50974s = new f0.a(handler, f0Var);
        this.f50975t = audioSink;
        this.f50976u = DecoderInputBuffer.t();
        this.F = 0;
        this.H = true;
        O0(-9223372036854775807L);
        this.Y = new long[10];
        this.f50973p2 = -9223372036854775807L;
        this.f50979w2 = -9223372036854775807L;
        this.f50981x2 = -9223372036854775807L;
    }
}