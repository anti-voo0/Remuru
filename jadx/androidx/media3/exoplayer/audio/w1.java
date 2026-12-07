package androidx.media3.exoplayer.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.m0;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.f0;
import androidx.media3.exoplayer.audio.o1;
import androidx.media3.exoplayer.h5;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.mediacodec.u;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.x3;
import com.google.common.collect.k6;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class w1 extends MediaCodecRenderer implements x3 {
    private final Context H3;
    private final f0.a I3;
    private final AudioSink J3;

    @androidx.annotation.q0
    private final androidx.media3.exoplayer.mediacodec.s K3;
    private int L3;
    private boolean M3;
    private boolean N3;

    @androidx.annotation.q0
    private androidx.media3.common.m0 O3;

    @androidx.annotation.q0
    private androidx.media3.common.m0 P3;
    private long Q3;
    private boolean R3;
    private boolean S3;
    private boolean T3;
    private boolean U3;
    private int V3;
    private boolean W3;
    private long X3;
    private static final String Z3 = "v-bits-per-sample";
    private static final String Y3 = "MediaCodecAudioRenderer";

    /* JADX INFO: compiled from: MediaCodecAudioRenderer.java */
    private final class b implements AudioSink.b {
        private b() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void a(long j10) {
            w1.this.U3 = true;
            w1.this.I3.z(j10);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void b(int i10) {
            if (Build.VERSION.SDK_INT >= 35 && w1.this.K3 != null) {
                w1.this.K3.e(i10);
            }
            w1.this.I3.q(i10);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void c(AudioSink.a aVar) {
            w1.this.I3.s(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void d(AudioSink.a aVar) {
            w1.this.I3.t(aVar);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void e(boolean z10) {
            w1.this.I3.A(z10);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void f(Exception exc) {
            androidx.media3.common.util.c0.e("MediaCodecAudioRenderer", "Audio sink error", exc);
            w1.this.I3.r(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void g() {
            w1.this.T3 = true;
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void h(int i10, long j10, long j11) {
            w1.this.I3.B(i10, j10, j11);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void i() {
            w1.this.l0();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void j() {
            h5.c cVarK1 = w1.this.k1();
            if (cVarK1 != null) {
                cVarK1.a();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void k() {
            w1.this.G2();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.b
        public void l() {
            h5.c cVarK1 = w1.this.k1();
            if (cVarK1 != null) {
                cVarK1.b();
            }
        }
    }

    public w1(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var) {
        this(context, h0Var, null, null);
    }

    private static boolean A2() {
        return false;
    }

    private int B2(androidx.media3.common.m0 m0Var) {
        q qVarY = this.J3.y(m0Var);
        if (!qVarY.f51125a) {
            return 0;
        }
        int i10 = qVarY.f51126b ? 1536 : 512;
        return qVarY.f51127c ? i10 | 2048 : i10;
    }

    private int C2(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var) {
        "OMX.google.raw.decoder".equals(wVar.f52339a);
        return m0Var.f48329q;
    }

    private static List<androidx.media3.exoplayer.mediacodec.w> E2(androidx.media3.exoplayer.mediacodec.h0 h0Var, androidx.media3.common.m0 m0Var, boolean z10, AudioSink audioSink) throws MediaCodecUtil.DecoderQueryException {
        androidx.media3.exoplayer.mediacodec.w wVarU;
        return m0Var.f48328p == null ? k6.I() : (!audioSink.a(m0Var) || (wVarU = MediaCodecUtil.u()) == null) ? MediaCodecUtil.q(h0Var, m0Var, z10, false) : k6.J(wVarU);
    }

    private void H2(int i10) {
        androidx.media3.exoplayer.mediacodec.s sVar;
        this.J3.o(i10);
        if (Build.VERSION.SDK_INT < 35 || (sVar = this.K3) == null) {
            return;
        }
        sVar.e(i10);
    }

    private void I2() {
        androidx.media3.exoplayer.mediacodec.u uVarS0 = S0();
        if (uVarS0 != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.V3));
            uVarS0.setParameters(bundle);
        }
    }

    private void J2() {
        long jD = this.J3.D(b());
        if (jD != Long.MIN_VALUE) {
            if (!this.R3) {
                jD = Math.max(this.Q3, jD);
            }
            this.Q3 = jD;
            this.R3 = false;
        }
    }

    private static boolean y2(String str) {
        return false;
    }

    private static boolean z2(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void A1(String str, u.a aVar, long j10, long j11) {
        this.I3.u(str, j10, j11);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void B1(androidx.media3.exoplayer.c cVar) {
        this.I3.p(cVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void C1(String str) {
        this.I3.v(str);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    @androidx.annotation.q0
    protected androidx.media3.exoplayer.f D1(s3 s3Var) throws ExoPlaybackException {
        androidx.media3.common.m0 m0Var = s3Var.f52820b;
        m0Var.getClass();
        this.O3 = m0Var;
        androidx.media3.exoplayer.f fVarD1 = super.D1(s3Var);
        this.I3.y(m0Var, fVarD1);
        return fVarD1;
    }

    protected int D2(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var, androidx.media3.common.m0[] m0VarArr) {
        int iC2 = C2(wVar, m0Var);
        if (m0VarArr.length == 1) {
            return iC2;
        }
        for (androidx.media3.common.m0 m0Var2 : m0VarArr) {
            if (wVar.e(m0Var, m0Var2).f51874d != 0) {
                "OMX.google.raw.decoder".equals(wVar.f52339a);
                iC2 = Math.max(iC2, m0Var2.f48329q);
            }
        }
        return iC2;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void E1(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 MediaFormat mediaFormat) throws ExoPlaybackException {
        int i10;
        androidx.media3.common.m0 m0Var2 = this.P3;
        int[] iArrA = null;
        if (m0Var2 != null) {
            m0Var = m0Var2;
        } else if (S0() != null) {
            mediaFormat.getClass();
            int integer = "audio/raw".equals(m0Var.f48328p) ? m0Var.J : mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : mediaFormat.containsKey("v-bits-per-sample") ? androidx.media3.common.util.r1.I0(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            m0.b bVar = new m0.b();
            bVar.A0("audio/raw");
            bVar.t0(integer);
            bVar.e0(m0Var.K);
            bVar.f0(m0Var.L);
            bVar.s0(m0Var.f48324l);
            bVar.a0(m0Var.f48325m);
            bVar.k0(m0Var.f48313a);
            bVar.m0(m0Var.f48314b);
            bVar.n0(m0Var.f48315c);
            bVar.o0(m0Var.f48316d);
            bVar.C0(m0Var.f48317e);
            bVar.y0(m0Var.f48318f);
            bVar.U(mediaFormat.getInteger("channel-count"));
            bVar.B0(mediaFormat.getInteger("sample-rate"));
            androidx.media3.common.m0 m0VarQ = bVar.Q();
            if (this.M3 && m0VarQ.H == 6 && (i10 = m0Var.H) < 6) {
                iArrA = new int[i10];
                for (int i11 = 0; i11 < m0Var.H; i11++) {
                    iArrA[i11] = i11;
                }
            } else if (this.N3) {
                iArrA = androidx.media3.extractor.d1.a(m0VarQ.H);
            }
            m0Var = m0VarQ;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                if (!r1() || W().f52112a == 0) {
                    this.J3.r(0);
                } else {
                    this.J3.r(W().f52112a);
                }
            }
            this.J3.u(m0Var, 0, iArrA);
        } catch (AudioSink.ConfigurationException e10) {
            throw T(e10, e10.f50782a, 5001);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void F1(long j10) {
        this.J3.E(j10);
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat F2(androidx.media3.common.m0 m0Var, String str, int i10, float f10) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", m0Var.H);
        mediaFormat.setInteger("sample-rate", m0Var.I);
        androidx.media3.common.util.g0.y(mediaFormat, m0Var.f48331s);
        androidx.media3.common.util.g0.t(mediaFormat, "max-input-size", i10);
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        if ("audio/ac4".equals(m0Var.f48328p)) {
            Pair pairZ = androidx.media3.common.util.m.z(m0Var);
            if (pairZ != null) {
                androidx.media3.common.util.g0.t(mediaFormat, "profile", ((Integer) pairZ.first).intValue());
                androidx.media3.common.util.g0.t(mediaFormat, "level", ((Integer) pairZ.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        int i11 = Build.VERSION.SDK_INT;
        if (this.J3.x(androidx.media3.common.util.r1.J0(4, m0Var.H, m0Var.I)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i11 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i11 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.V3));
        }
        if (Objects.equals(m0Var.f48328p, "audio/iamf")) {
            e eVarW = this.J3.w();
            if (eVarW == null) {
                androidx.media3.common.util.c0.n("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                int iC = v1.c(eVarW);
                int iBitCount = Integer.bitCount(iC);
                mediaFormat.setInteger("channel-mask", iC);
                mediaFormat.setInteger("max-output-channel-count", iBitCount);
            }
        }
        w0(mediaFormat);
        return mediaFormat;
    }

    @androidx.annotation.i
    protected void G2() {
        this.R3 = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void H1() {
        this.J3.F();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean K1(long j10, long j11, @androidx.annotation.q0 androidx.media3.exoplayer.mediacodec.u uVar, @androidx.annotation.q0 ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, androidx.media3.common.m0 m0Var) throws ExoPlaybackException {
        byteBuffer.getClass();
        this.X3 = -9223372036854775807L;
        if (this.P3 != null && (i11 & 2) != 0) {
            uVar.getClass();
            uVar.releaseOutputBuffer(i10, false);
            return true;
        }
        if (z10) {
            if (uVar != null) {
                uVar.releaseOutputBuffer(i10, false);
            }
            this.f52187d3.f51813f += i12;
            this.J3.F();
            return true;
        }
        try {
            if (!this.J3.B(byteBuffer, j12, i12)) {
                this.X3 = j12;
                return false;
            }
            if (uVar != null) {
                uVar.releaseOutputBuffer(i10, false);
            }
            this.f52187d3.f51812e += i12;
            return true;
        } catch (AudioSink.InitializationException e10) {
            throw U(e10, this.O3, e10.f50784b, (!r1() || W().f52112a == 0) ? 5001 : 5004);
        } catch (AudioSink.WriteException e11) {
            throw U(e11, m0Var, e11.f50789b, (!r1() || W().f52112a == 0) ? 5002 : 5003);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void P1() throws ExoPlaybackException {
        try {
            this.J3.C();
            if (c1() != -9223372036854775807L) {
                this.X3 = c1();
            }
        } catch (AudioSink.WriteException e10) {
            throw U(e10, e10.f50790c, e10.f50789b, r1() ? 5003 : 5002);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected float X0(float f10, androidx.media3.common.m0 m0Var, androidx.media3.common.m0[] m0VarArr) {
        int iMax = -1;
        for (androidx.media3.common.m0 m0Var2 : m0VarArr) {
            int i10 = m0Var2.I;
            if (i10 != -1) {
                iMax = Math.max(iMax, i10);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f10;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected List<androidx.media3.exoplayer.mediacodec.w> Z0(androidx.media3.exoplayer.mediacodec.h0 h0Var, androidx.media3.common.m0 m0Var, boolean z10) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.r(this.H3, E2(h0Var, m0Var, z10, this.J3), m0Var);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected long a1(long j10, long j11, boolean z10) {
        boolean z11 = this.J3.z() && this.X3 != -9223372036854775807L;
        if (!this.W3) {
            return (z11 || super.b()) ? 1000000L : 10000L;
        }
        long jP = this.J3.p();
        if (this.U3 && z11 && jP != -9223372036854775807L) {
            return Math.max(10000L, (long) ((Math.min(jP, this.X3 - j10) / (d() != null ? d().f48274a : 1.0f)) / 2.0f));
        }
        return 10000L;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.h5
    public boolean b() {
        return super.b() && this.J3.b();
    }

    @Override // androidx.media3.exoplayer.x3
    public void c(androidx.media3.common.l1 l1Var) {
        this.J3.c(l1Var);
    }

    @Override // androidx.media3.exoplayer.x3
    public androidx.media3.common.l1 d() {
        return this.J3.d();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected u.a f1(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 MediaCrypto mediaCrypto, float f10) {
        this.L3 = D2(wVar, m0Var, c0());
        String str = wVar.f52339a;
        this.M3 = false;
        this.N3 = z2(str);
        MediaFormat mediaFormatF2 = F2(m0Var, wVar.f52341c, this.L3, f10);
        this.P3 = (!"audio/raw".equals(wVar.f52340b) || "audio/raw".equals(m0Var.f48328p)) ? null : m0Var;
        return u.a.a(wVar, mediaFormatF2, m0Var, mediaCrypto, this.K3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void g0() {
        this.S3 = true;
        this.O3 = null;
        this.X3 = -9223372036854775807L;
        this.U3 = false;
        try {
            this.J3.flush();
            try {
                super.g0();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.g0();
                throw th;
            } finally {
            }
        }
    }

    @Override // androidx.media3.exoplayer.h5, androidx.media3.exoplayer.i5
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void h0(boolean z10, boolean z11) throws ExoPlaybackException {
        super.h0(z10, z11);
        this.I3.x(this.f52187d3);
        if (W().f52113b) {
            this.J3.v();
        } else {
            this.J3.s();
        }
        this.J3.e(b0());
        this.J3.h(V());
        this.J3.q(new b());
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.h5
    public boolean isReady() {
        return this.J3.z();
    }

    @Override // androidx.media3.exoplayer.x3
    public long j() {
        if (getState() == 2) {
            J2();
        }
        return this.Q3;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void j0(long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        super.j0(j10, z10, z11);
        this.J3.flush();
        this.Q3 = j10;
        this.X3 = -9223372036854775807L;
        this.T3 = false;
        this.U3 = false;
        this.R3 = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean j2(androidx.media3.common.m0 m0Var) {
        if (W().f52112a != 0) {
            int iB2 = B2(m0Var);
            if ((iB2 & 512) != 0) {
                if (W().f52112a == 2 || (iB2 & 1024) != 0) {
                    return true;
                }
                if (m0Var.K == 0 && m0Var.L == 0) {
                    return true;
                }
            }
        }
        return this.J3.a(m0Var);
    }

    @Override // androidx.media3.exoplayer.b
    protected void k0() {
        androidx.media3.exoplayer.mediacodec.s sVar;
        this.J3.release();
        if (Build.VERSION.SDK_INT < 35 || (sVar = this.K3) == null) {
            return;
        }
        sVar.c();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int k2(androidx.media3.exoplayer.mediacodec.h0 h0Var, androidx.media3.common.m0 m0Var) throws MediaCodecUtil.DecoderQueryException {
        int iB2;
        boolean z10;
        if (!androidx.media3.common.h1.r(m0Var.f48328p)) {
            return i5.l(0, 0, 0, 0);
        }
        boolean z11 = true;
        boolean z12 = m0Var.Q != 0;
        boolean zL2 = MediaCodecRenderer.l2(m0Var);
        int i10 = 8;
        if (!zL2 || (z12 && MediaCodecUtil.u() == null)) {
            iB2 = 0;
        } else {
            iB2 = B2(m0Var);
            if (this.J3.a(m0Var)) {
                return i5.l(4, 8, 32, iB2);
            }
        }
        if ("audio/raw".equals(m0Var.f48328p) && !this.J3.a(m0Var)) {
            return i5.l(1, 0, 0, 0);
        }
        if (!this.J3.a(androidx.media3.common.util.r1.J0(2, m0Var.H, m0Var.I))) {
            return i5.l(1, 0, 0, 0);
        }
        List<androidx.media3.exoplayer.mediacodec.w> listE2 = E2(h0Var, m0Var, false, this.J3);
        if (listE2.isEmpty()) {
            return i5.l(1, 0, 0, 0);
        }
        if (!zL2) {
            return i5.l(2, 0, 0, 0);
        }
        androidx.media3.exoplayer.mediacodec.w wVar = listE2.get(0);
        boolean zS = wVar.s(this.H3, m0Var);
        if (zS) {
            z10 = true;
            z11 = zS;
        } else {
            for (int i11 = 1; i11 < listE2.size(); i11++) {
                androidx.media3.exoplayer.mediacodec.w wVar2 = listE2.get(i11);
                if (wVar2.s(this.H3, m0Var)) {
                    z10 = false;
                    wVar = wVar2;
                    break;
                }
            }
            z10 = true;
            z11 = zS;
        }
        int i12 = z11 ? 4 : 3;
        if (z11 && wVar.v(m0Var)) {
            i10 = 16;
        }
        return i5.t(i12, i10, 32, wVar.f52346h ? 64 : 0, z10 ? 128 : 0, iB2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void l1(DecoderInputBuffer decoderInputBuffer) {
        androidx.media3.common.m0 m0Var;
        if (Build.VERSION.SDK_INT < 29 || (m0Var = decoderInputBuffer.f50210b) == null || !Objects.equals(m0Var.f48328p, "audio/opus") || !r1()) {
            return;
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f50215g;
        byteBuffer.getClass();
        androidx.media3.common.m0 m0Var2 = decoderInputBuffer.f50210b;
        m0Var2.getClass();
        int i10 = m0Var2.K;
        if (byteBuffer.remaining() == 8) {
            this.J3.k(i10, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void m0() {
        this.T3 = false;
        this.U3 = false;
        this.X3 = -9223372036854775807L;
        try {
            super.m0();
        } finally {
            if (this.S3) {
                this.S3 = false;
                this.J3.reset();
            }
        }
    }

    @Override // androidx.media3.exoplayer.x3
    public boolean n() {
        boolean z10 = this.T3;
        this.T3 = false;
        return z10;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void n0() {
        this.J3.play();
        this.W3 = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b, androidx.media3.exoplayer.e5.b
    public void o(int i10, @androidx.annotation.q0 Object obj) throws ExoPlaybackException {
        if (i10 == 2) {
            AudioSink audioSink = this.J3;
            obj.getClass();
            audioSink.g(((Float) obj).floatValue());
            return;
        }
        if (i10 == 3) {
            androidx.media3.common.h hVar = (androidx.media3.common.h) obj;
            AudioSink audioSink2 = this.J3;
            hVar.getClass();
            audioSink2.l(hVar);
            return;
        }
        if (i10 == 6) {
            androidx.media3.common.m mVar = (androidx.media3.common.m) obj;
            AudioSink audioSink3 = this.J3;
            mVar.getClass();
            audioSink3.n(mVar);
            return;
        }
        if (i10 == 12) {
            this.J3.i((AudioDeviceInfo) obj);
            return;
        }
        if (i10 == 16) {
            obj.getClass();
            this.V3 = ((Integer) obj).intValue();
            I2();
            return;
        }
        if (i10 == 9) {
            AudioSink audioSink4 = this.J3;
            obj.getClass();
            audioSink4.t(((Boolean) obj).booleanValue());
            return;
        }
        if (i10 == 10) {
            obj.getClass();
            H2(((Integer) obj).intValue());
            return;
        }
        if (i10 == 19) {
            AudioSink audioSink5 = this.J3;
            obj.getClass();
            audioSink5.j(((Integer) obj).intValue());
        } else {
            if (i10 != 20) {
                super.o(i10, obj);
                return;
            }
            AudioSink audioSink6 = this.J3;
            obj.getClass();
            audioSink6.A((AudioOutputProvider) obj);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void o0() {
        J2();
        this.W3 = false;
        this.J3.pause();
        this.U3 = false;
    }

    @Override // androidx.media3.exoplayer.b, androidx.media3.exoplayer.h5
    @androidx.annotation.q0
    public x3 z() {
        return this;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected androidx.media3.exoplayer.f z0(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var, androidx.media3.common.m0 m0Var2, boolean z10) {
        androidx.media3.exoplayer.f fVarE = wVar.e(m0Var, m0Var2);
        int i10 = fVarE.f51875e;
        if (s1(m0Var2)) {
            i10 |= 32768;
        }
        "OMX.google.raw.decoder".equals(wVar.f52339a);
        if (m0Var2.f48329q > this.L3) {
            i10 |= 64;
        }
        int i11 = i10;
        return new androidx.media3.exoplayer.f(wVar.f52339a, m0Var, m0Var2, i11 != 0 ? 0 : fVarE.f51874d, i11);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void z1(Exception exc) {
        androidx.media3.common.util.c0.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.I3.o(exc);
    }

    public w1(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 f0 f0Var) {
        this(context, h0Var, handler, f0Var, new o1.g(context).g());
    }

    @Deprecated
    public w1(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 f0 f0Var, e eVar, AudioProcessor... audioProcessorArr) {
        o1.g gVar = new o1.g();
        gVar.h((e) com.google.common.base.b0.a(eVar, e.f50850i));
        gVar.l(audioProcessorArr);
        this(context, h0Var, handler, f0Var, gVar.g());
    }

    public w1(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 f0 f0Var, AudioSink audioSink) {
        this(context, u.b.b(context), h0Var, false, handler, f0Var, audioSink);
    }

    public w1(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var, boolean z10, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 f0 f0Var, AudioSink audioSink) {
        this(context, u.b.b(context), h0Var, z10, handler, f0Var, audioSink);
    }

    public w1(Context context, u.b bVar, androidx.media3.exoplayer.mediacodec.h0 h0Var, boolean z10, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 f0 f0Var, AudioSink audioSink) {
        this(context, bVar, h0Var, z10, handler, f0Var, audioSink, Build.VERSION.SDK_INT >= 35 ? new androidx.media3.exoplayer.mediacodec.s() : null);
    }

    public w1(Context context, u.b bVar, androidx.media3.exoplayer.mediacodec.h0 h0Var, boolean z10, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 f0 f0Var, AudioSink audioSink, @androidx.annotation.q0 androidx.media3.exoplayer.mediacodec.s sVar) {
        super(context.getApplicationContext(), 1, bVar, h0Var, z10, 44100.0f);
        this.H3 = context.getApplicationContext();
        this.J3 = audioSink;
        this.K3 = sVar;
        this.V3 = -1000;
        this.I3 = new f0.a(handler, f0Var);
        this.X3 = -9223372036854775807L;
    }
}