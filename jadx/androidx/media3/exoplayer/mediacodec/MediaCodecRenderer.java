package androidx.media3.exoplayer.mediacodec;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import androidx.annotation.x0;
import androidx.media3.common.m0;
import androidx.media3.common.util.b1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.a4;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.audio.x1;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.h5;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.mediacodec.u;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.s0;
import com.google.common.collect.mb;
import com.google.common.collect.y6;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class MediaCodecRenderer extends androidx.media3.exoplayer.b {
    private static final int A3 = 2;
    private static final int B3 = 3;
    private static final int C3 = 0;
    private static final int D3 = 1;
    private static final int E3 = 2;
    private static final int G3 = 32;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    protected static final boolean f52171n3 = false;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    protected static final float f52173p3 = -1.0f;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    private static final long f52175r3 = 1000;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    private static final int f52176s3 = 0;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private static final int f52177t3 = 1;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private static final int f52178u3 = 2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private static final int f52179v3 = 0;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    private static final int f52180w3 = 1;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    private static final int f52181x3 = 2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    private static final int f52182y3 = 0;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    private static final int f52183z3 = 1;
    private final l A;
    private boolean A2;
    private final MediaCodec.BufferInfo B;
    private boolean B2;
    private final ArrayDeque<d> C;
    private boolean C2;
    private final x1 D;
    private boolean D2;
    private final AtomicInteger E;
    private boolean E2;

    @androidx.annotation.q0
    private androidx.media3.common.m0 F;
    private long F2;
    private androidx.media3.common.m0 G;
    private boolean G2;

    @androidx.annotation.q0
    private DrmSession H;
    private long H2;

    @androidx.annotation.q0
    private DrmSession I;
    private int I2;
    private int J2;

    @androidx.annotation.q0
    private ByteBuffer K2;
    private h5.c L;
    private boolean L2;

    @androidx.annotation.q0
    private MediaCrypto M;
    private boolean M2;
    private boolean N2;
    private boolean O2;
    private boolean P2;
    private long Q;
    private boolean Q1;
    private boolean Q2;
    private int R2;
    private int S2;
    private int T2;
    private boolean U2;
    private boolean V2;
    private boolean W2;
    private float X;
    private long X2;
    private float Y;
    private boolean Y2;

    @androidx.annotation.q0
    private u Z;
    private boolean Z2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private boolean f52184a3;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private boolean f52185b3;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    @androidx.annotation.q0
    private ExoPlaybackException f52186c3;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    protected androidx.media3.exoplayer.e f52187d3;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private d f52188e3;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private long f52189f3;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private boolean f52190g3;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private boolean f52191h3;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private boolean f52192i3;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private long f52193j3;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private androidx.media3.exoplayer.c f52194k3;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private androidx.media3.exoplayer.c f52195l3;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private y6<String> f52196m3;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.common.m0 f52197p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @androidx.annotation.q0
    private MediaFormat f52198p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private float f52199p2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Context f52200s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final u.b f52201t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final h0 f52202u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f52203v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final float f52204w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @androidx.annotation.q0
    private ArrayDeque<w> f52205w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final DecoderInputBuffer f52206x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @androidx.annotation.q0
    private DecoderInitializationException f52207x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final DecoderInputBuffer f52208y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @androidx.annotation.q0
    private w f52209y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final DecoderInputBuffer f52210z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private int f52211z2;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    private static final String f52174q3 = "MediaCodecRenderer";

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    protected static final String f52172o3 = "MCRdebug";
    private static final byte[] F3 = {0, 0, 1, 103, 66, -64, com.google.common.base.c.f81822m, -38, 37, -112, 0, 0, 1, 104, -50, com.google.common.base.c.f81826q, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, com.google.common.base.c.B, -96, 0, 47, -65, com.google.common.base.c.F, 49, -61, 39, 93, 120};

    @x0(31)
    private static final class b {
        private b() {
        }

        public static void a(u.a aVar, j4 j4Var) {
            LogSessionId logSessionIdA = j4Var.a();
            if (a4.a(logSessionIdA, LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f52331b.setString("log-session-id", logSessionIdA.getStringId());
        }
    }

    private final class c implements u.c {
        private c() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.u.c
        public void a() {
            if (MediaCodecRenderer.this.L != null) {
                MediaCodecRenderer.this.L.b();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.u.c
        public void b() {
            if (MediaCodecRenderer.this.L != null) {
                MediaCodecRenderer.this.L.b();
            }
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final d f52221g = new d(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f52222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f52223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f52224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b1<androidx.media3.common.m0> f52225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f52226e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f52227f;

        private d(long j10, long j11, long j12) {
            this.f52222a = j10;
            this.f52223b = j11;
            this.f52224c = j12;
            this.f52225d = new b1<>();
            this.f52227f = -9223372036854775807L;
        }
    }

    public MediaCodecRenderer(Context context, int i10, u.b bVar, h0 h0Var, boolean z10, float f10) {
        super(i10);
        this.f52200s = context.getApplicationContext();
        this.f52201t = bVar;
        h0Var.getClass();
        this.f52202u = h0Var;
        this.f52203v = z10;
        this.f52204w = f10;
        this.E = new AtomicInteger();
        this.f52206x = DecoderInputBuffer.t();
        this.f52208y = new DecoderInputBuffer(0, 0);
        this.f52210z = new DecoderInputBuffer(2, 0);
        l lVar = new l();
        this.A = lVar;
        this.B = new MediaCodec.BufferInfo();
        this.X = 1.0f;
        this.Y = 1.0f;
        this.Q = -9223372036854775807L;
        this.C = new ArrayDeque<>();
        this.f52188e3 = d.f52221g;
        lVar.q(0);
        lVar.f50212d.order(ByteOrder.nativeOrder());
        this.D = new x1();
        this.f52199p2 = -1.0f;
        this.f52211z2 = 0;
        this.R2 = 0;
        this.I2 = -1;
        this.J2 = -1;
        this.H2 = -9223372036854775807L;
        this.X2 = -9223372036854775807L;
        this.f52189f3 = -9223372036854775807L;
        this.F2 = -9223372036854775807L;
        this.S2 = 0;
        this.T2 = 0;
        this.f52187d3 = new androidx.media3.exoplayer.e();
        this.f52192i3 = false;
        this.f52193j3 = 0L;
        this.f52196m3 = y6.J();
        androidx.media3.exoplayer.c cVar = androidx.media3.exoplayer.c.f51271b;
        this.f52194k3 = cVar;
        this.f52195l3 = cVar;
    }

    @x0(29)
    private void A0(MediaFormat mediaFormat) {
        if (this.f52196m3.isEmpty()) {
            return;
        }
        androidx.media3.exoplayer.c cVarA = androidx.media3.exoplayer.c.d(mediaFormat, this.f52196m3).a();
        if (cVarA.equals(this.f52195l3)) {
            return;
        }
        this.f52195l3 = cVarA;
        B1(cVarA);
    }

    private int B0(String str) {
        return 0;
    }

    private static boolean C0(String str) {
        return false;
    }

    private static boolean D0(w wVar) {
        String str = wVar.f52339a;
        if (Build.VERSION.SDK_INT > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && wVar.f52345g;
        }
        return true;
    }

    private static boolean E0(String str) {
        return Build.VERSION.SDK_INT == 29 && "c2.android.aac.decoder".equals(str);
    }

    private void G0() {
        this.N2 = false;
        Q1();
    }

    private boolean H0() {
        if (this.U2) {
            this.S2 = 1;
            if (this.B2) {
                this.T2 = 3;
                return false;
            }
            this.T2 = 1;
        }
        return true;
    }

    private void I0() throws ExoPlaybackException {
        if (!this.U2) {
            N1();
        } else {
            this.S2 = 1;
            this.T2 = 3;
        }
    }

    private boolean J0() throws ExoPlaybackException {
        if (this.U2) {
            this.S2 = 1;
            if (this.B2) {
                this.T2 = 3;
                return false;
            }
            this.T2 = 2;
        } else {
            p2();
        }
        return true;
    }

    private void J1() throws ExoPlaybackException {
        int i10 = this.T2;
        if (i10 == 1) {
            O0();
            return;
        }
        if (i10 == 2) {
            O0();
            p2();
        } else if (i10 == 3) {
            N1();
        } else {
            this.Z2 = true;
            P1();
        }
    }

    private boolean K0(long j10, long j11) throws ExoPlaybackException {
        u uVar = this.Z;
        uVar.getClass();
        if (!m1()) {
            int iF = uVar.f(this.B);
            if (iF < 0) {
                if (iF == -2) {
                    L1();
                    return true;
                }
                if (this.E2 && (this.Y2 || this.S2 == 2)) {
                    J1();
                }
                long j12 = this.F2;
                if (j12 != -9223372036854775807L && j12 + 100 < V().currentTimeMillis()) {
                    J1();
                }
                return false;
            }
            MediaCodec.BufferInfo bufferInfo = this.B;
            bufferInfo.presentationTimeUs -= this.f52193j3;
            if (this.D2) {
                this.D2 = false;
                uVar.releaseOutputBuffer(iF, false);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                J1();
                return false;
            }
            this.J2 = iF;
            ByteBuffer outputBuffer = uVar.getOutputBuffer(iF);
            this.K2 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.B.offset);
                ByteBuffer byteBuffer = this.K2;
                MediaCodec.BufferInfo bufferInfo2 = this.B;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            q2(this.B.presentationTimeUs);
        }
        this.L2 = this.f52192i3 || this.B.presentationTimeUs < Z();
        boolean z10 = this.f52188e3.f52227f != -9223372036854775807L && this.f52188e3.f52227f <= this.B.presentationTimeUs;
        this.M2 = z10;
        ByteBuffer byteBuffer2 = this.K2;
        int i10 = this.J2;
        MediaCodec.BufferInfo bufferInfo3 = this.B;
        int i11 = bufferInfo3.flags;
        long j13 = bufferInfo3.presentationTimeUs;
        boolean z11 = this.L2;
        androidx.media3.common.m0 m0Var = this.G;
        m0Var.getClass();
        if (K1(j10, j11, uVar, byteBuffer2, i10, i11, 1, j13, z11, z10, m0Var)) {
            G1(this.B.presentationTimeUs);
            boolean z12 = (this.B.flags & 4) != 0;
            if (!z12 && this.V2 && this.M2) {
                this.F2 = V().currentTimeMillis();
            }
            V1();
            if (!z12) {
                return true;
            }
            J1();
        }
        return false;
    }

    private boolean L0(w wVar, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 DrmSession drmSession, @androidx.annotation.q0 DrmSession drmSession2) throws ExoPlaybackException {
        androidx.media3.decoder.b bVarC;
        androidx.media3.decoder.b bVarC2;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 != null && drmSession != null && (bVarC = drmSession2.c()) != null && (bVarC2 = drmSession.c()) != null && bVarC.getClass().equals(bVarC2.getClass())) {
            if (!(bVarC instanceof androidx.media3.exoplayer.drm.y)) {
                return false;
            }
            if (!drmSession2.f().equals(drmSession.f())) {
                return true;
            }
            UUID uuid = androidx.media3.common.z.f49311w2;
            if (!uuid.equals(drmSession.f()) && !uuid.equals(drmSession2.f())) {
                if (!wVar.f52345g) {
                    if (drmSession2.getState() != 2) {
                        if (drmSession2.getState() == 3 || drmSession2.getState() == 4) {
                            String str = m0Var.f48328p;
                            str.getClass();
                            if (drmSession2.i(str)) {
                            }
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    private void L1() {
        this.W2 = true;
        u uVar = this.Z;
        uVar.getClass();
        MediaFormat outputFormat = uVar.getOutputFormat();
        if (this.f52211z2 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.D2 = true;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            A0(outputFormat);
        }
        this.f52198p1 = outputFormat;
        this.Q1 = true;
    }

    private boolean M1(int i10) throws ExoPlaybackException {
        s3 s3VarX = X();
        this.f52206x.f();
        int iR0 = r0(s3VarX, this.f52206x, i10 | 4);
        if (iR0 == -5) {
            D1(s3VarX);
            return true;
        }
        if (iR0 != -4 || !this.f52206x.j()) {
            return false;
        }
        this.Y2 = true;
        J1();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean N0() throws ExoPlaybackException {
        u uVar = this.Z;
        if (uVar != null && this.S2 != 2 && !this.Y2) {
            uVar.getClass();
            if (this.I2 < 0) {
                int iM = uVar.m();
                this.I2 = iM;
                if (iM >= 0) {
                    this.f52208y.f50212d = uVar.getInputBuffer(iM);
                    this.f52208y.f();
                    if (this.S2 != 1) {
                        if (!this.E2) {
                            this.V2 = true;
                            uVar.queueInputBuffer(this.I2, 0, 0, 0L, 4);
                            U1();
                        }
                        this.S2 = 2;
                        return false;
                    }
                    if (this.C2) {
                        this.C2 = false;
                        ByteBuffer byteBuffer = this.f52208y.f50212d;
                        byteBuffer.getClass();
                        byte[] bArr = F3;
                        byteBuffer.put(bArr);
                        uVar.queueInputBuffer(this.I2, 0, bArr.length, 0L, 0);
                        U1();
                        this.U2 = true;
                        return true;
                    }
                    if (this.R2 == 1) {
                        int i10 = 0;
                        while (true) {
                            androidx.media3.common.m0 m0Var = this.f52197p0;
                            m0Var.getClass();
                            if (i10 >= m0Var.f48331s.size()) {
                                break;
                            }
                            byte[] bArr2 = (byte[]) this.f52197p0.f48331s.get(i10);
                            ByteBuffer byteBuffer2 = this.f52208y.f50212d;
                            byteBuffer2.getClass();
                            byteBuffer2.put(bArr2);
                            i10++;
                        }
                        this.R2 = 2;
                    }
                    ByteBuffer byteBuffer3 = this.f52208y.f50212d;
                    byteBuffer3.getClass();
                    int iPosition = byteBuffer3.position();
                    final s3 s3VarX = X();
                    try {
                        uVar.d(new Runnable() { // from class: androidx.media3.exoplayer.mediacodec.d0
                            @Override // java.lang.Runnable
                            public final void run() {
                                MediaCodecRenderer mediaCodecRenderer = this.f52242a;
                                mediaCodecRenderer.E.set(mediaCodecRenderer.r0(s3VarX, mediaCodecRenderer.f52208y, 0));
                            }
                        });
                        int i11 = this.E.get();
                        if (i11 == -3) {
                            if (i()) {
                                d1().f52227f = this.X2;
                                return false;
                            }
                        } else {
                            if (i11 == -5) {
                                if (this.R2 == 2) {
                                    this.f52208y.f();
                                    this.R2 = 1;
                                }
                                D1(s3VarX);
                                return true;
                            }
                            if (!this.f52208y.j()) {
                                if (this.U2 || this.f52208y.l()) {
                                    DecoderInputBuffer decoderInputBuffer = this.f52208y;
                                    long j10 = decoderInputBuffer.f50214f;
                                    if (!d2(decoderInputBuffer)) {
                                        boolean zS = this.f52208y.s();
                                        if (zS) {
                                            this.f52208y.f50211c.b(iPosition);
                                        }
                                        if (this.f52184a3) {
                                            d dVarD1 = d1();
                                            b1 b1Var = dVarD1.f52225d;
                                            androidx.media3.common.m0 m0Var2 = this.F;
                                            m0Var2.getClass();
                                            b1Var.a(j10, m0Var2);
                                            dVarD1.f52226e = true;
                                            this.f52184a3 = false;
                                        }
                                        this.X2 = Math.max(this.X2, j10);
                                        if (i() || this.f52208y.m()) {
                                            d1().f52227f = this.X2;
                                        }
                                        this.f52208y.r();
                                        if (this.f52208y.i()) {
                                            l1(this.f52208y);
                                        }
                                        if (this.f52192i3) {
                                            long j11 = this.X2;
                                            if (j10 <= j11) {
                                                this.f52193j3 = (j11 - j10) + 1 + this.f52193j3;
                                            }
                                            this.X2 = j10;
                                            this.f52192i3 = false;
                                        }
                                        I1(this.f52208y);
                                        int iT0 = T0(this.f52208y);
                                        long j12 = j10 + this.f52193j3;
                                        if (zS) {
                                            uVar.a(this.I2, 0, this.f52208y.f50211c, j12, iT0);
                                        } else {
                                            int i12 = this.I2;
                                            ByteBuffer byteBuffer4 = this.f52208y.f50212d;
                                            byteBuffer4.getClass();
                                            uVar.queueInputBuffer(i12, 0, byteBuffer4.limit(), j12, iT0);
                                        }
                                        U1();
                                        this.U2 = true;
                                        this.R2 = 0;
                                        this.f52187d3.f51810c++;
                                        return true;
                                    }
                                } else {
                                    this.f52208y.f();
                                    if (this.R2 == 2) {
                                        this.R2 = 1;
                                        return true;
                                    }
                                }
                                return true;
                            }
                            d1().f52227f = this.X2;
                            if (this.R2 == 2) {
                                this.f52208y.f();
                                this.R2 = 1;
                            }
                            this.Y2 = true;
                            if (!this.U2) {
                                J1();
                                return false;
                            }
                            if (!this.E2) {
                                this.V2 = true;
                                uVar.queueInputBuffer(this.I2, 0, 0, 0L, 4);
                                U1();
                                return false;
                            }
                        }
                    } catch (DecoderInputBuffer.InsufficientCapacityException e10) {
                        z1(e10);
                        M1(0);
                        O0();
                        return true;
                    }
                }
            } else if (this.S2 != 1) {
            }
        }
        return false;
    }

    private void N1() throws ExoPlaybackException {
        O1();
        w1();
    }

    private void O0() {
        try {
            u uVar = this.Z;
            uVar.getClass();
            uVar.flush();
        } finally {
            R1();
        }
    }

    private boolean Q0() {
        if (this.Z == null) {
            return false;
        }
        if (h2()) {
            O1();
            return true;
        }
        if (e2()) {
            O0();
        } else {
            this.f52192i3 = true;
        }
        return false;
    }

    private void Q1() {
        T1();
        this.P2 = false;
        this.A.f();
        this.f52210z.f();
        this.O2 = false;
        this.D.d();
    }

    private List<w> R0(boolean z10) throws MediaCodecUtil.DecoderQueryException {
        androidx.media3.common.m0 m0Var = this.F;
        m0Var.getClass();
        List<w> listZ0 = Z0(this.f52202u, m0Var, z10);
        if (!((ArrayList) listZ0).isEmpty() || !z10) {
            return listZ0;
        }
        List<w> listZ02 = Z0(this.f52202u, m0Var, false);
        if (!((ArrayList) listZ02).isEmpty()) {
            androidx.media3.common.util.c0.n("MediaCodecRenderer", "Drm session requires secure decoder for " + m0Var.f48328p + ", but no secure decoder available. Trying to proceed with " + listZ02 + ".");
        }
        return listZ02;
    }

    private void T1() {
        this.X2 = -9223372036854775807L;
        d1().f52227f = -9223372036854775807L;
        this.f52189f3 = -9223372036854775807L;
    }

    private void U1() {
        this.I2 = -1;
        this.f52208y.f50212d = null;
    }

    private void V1() {
        this.J2 = -1;
        this.K2 = null;
    }

    private void W1(@androidx.annotation.q0 DrmSession drmSession) {
        DrmSession.b(this.H, drmSession);
        this.H = drmSession;
    }

    private void X1(d dVar) {
        this.f52188e3 = dVar;
        if (dVar.f52224c != -9223372036854775807L) {
            this.f52190g3 = true;
            F1(dVar.f52224c);
        }
    }

    private void b2(@androidx.annotation.q0 DrmSession drmSession) {
        DrmSession.b(this.I, drmSession);
        this.I = drmSession;
    }

    private boolean c2(long j10) {
        return this.Q == -9223372036854775807L || V().elapsedRealtime() - j10 < this.Q;
    }

    private d d1() {
        return !this.C.isEmpty() ? this.C.getLast() : this.f52188e3;
    }

    protected static boolean l2(androidx.media3.common.m0 m0Var) {
        int i10 = m0Var.Q;
        return i10 == 0 || i10 == 2;
    }

    private boolean m1() {
        return this.J2 >= 0;
    }

    private boolean n1() {
        if (!this.A.A()) {
            return true;
        }
        long jZ = Z();
        return t1(jZ, this.A.y()) == t1(jZ, this.f52210z.f50214f);
    }

    private boolean n2(@androidx.annotation.q0 androidx.media3.common.m0 m0Var) throws ExoPlaybackException {
        if (this.Z != null && this.T2 != 3 && getState() != 0) {
            float f10 = this.Y;
            m0Var.getClass();
            float fX0 = X0(f10, m0Var, c0());
            float f11 = this.f52199p2;
            if (f11 == fX0) {
                return true;
            }
            if (fX0 == -1.0f) {
                I0();
                return false;
            }
            if (f11 == -1.0f && fX0 <= this.f52204w) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fX0);
            u uVar = this.Z;
            uVar.getClass();
            uVar.setParameters(bundle);
            this.f52199p2 = fX0;
        }
        return true;
    }

    private void o1(androidx.media3.common.m0 m0Var) {
        G0();
        String str = m0Var.f48328p;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.A.B(32);
        } else {
            this.A.B(1);
        }
        this.N2 = true;
    }

    @x0(29)
    private void o2(y6<String> y6Var) {
        if (this.f52196m3.equals(y6Var)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            HashSet hashSet = new HashSet(y6Var);
            HashSet hashSet2 = new HashSet();
            mb<String> it = this.f52196m3.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (!hashSet.remove(next)) {
                    hashSet2.add(next);
                }
            }
            u uVar = this.Z;
            if (uVar != null) {
                if (!hashSet2.isEmpty()) {
                    uVar.k(new ArrayList(hashSet2));
                }
                if (!hashSet.isEmpty()) {
                    uVar.b(new ArrayList(hashSet));
                }
            }
        }
        this.f52196m3 = y6Var;
    }

    private void p1(w wVar, @androidx.annotation.q0 MediaCrypto mediaCrypto) throws Exception {
        this.f52209y2 = wVar;
        androidx.media3.common.m0 m0Var = this.F;
        m0Var.getClass();
        String str = wVar.f52339a;
        float fX0 = X0(this.Y, m0Var, c0());
        if (fX0 <= this.f52204w) {
            fX0 = -1.0f;
        }
        long jElapsedRealtime = V().elapsedRealtime();
        u.a aVarF1 = f1(wVar, m0Var, mediaCrypto, fX0);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            b.a(aVarF1, b0());
        }
        try {
            Trace.beginSection("createCodec:" + str);
            u uVarA = this.f52201t.a(aVarF1);
            this.Z = uVarA;
            this.G2 = uVarA.g(new c());
            Trace.endSection();
            long jElapsedRealtime2 = V().elapsedRealtime();
            if (!wVar.s(this.f52200s, m0Var)) {
                androidx.media3.common.util.c0.n("MediaCodecRenderer", String.format(Locale.US, "Format exceeds selected codec's capabilities [%s, %s]", androidx.media3.common.m0.l(m0Var), str));
            }
            this.f52199p2 = fX0;
            this.f52197p0 = m0Var;
            this.f52211z2 = 0;
            this.A2 = E0(str);
            this.B2 = false;
            this.E2 = D0(wVar);
            u uVar = this.Z;
            uVar.getClass();
            if (uVar.c()) {
                this.Q2 = true;
                this.R2 = 1;
                this.C2 = this.f52211z2 != 0;
            }
            if (getState() == 2) {
                this.H2 = V().elapsedRealtime() + 1000;
            }
            this.f52187d3.f51808a++;
            long j10 = jElapsedRealtime2 - jElapsedRealtime;
            if (i10 >= 31 && !this.f52196m3.isEmpty()) {
                u uVar2 = this.Z;
                uVar2.getClass();
                uVar2.b(new ArrayList(this.f52196m3));
            }
            A1(str, aVarF1, jElapsedRealtime2, j10);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    private void p2() throws ExoPlaybackException {
        DrmSession drmSession = this.I;
        drmSession.getClass();
        androidx.media3.decoder.b bVarC = drmSession.c();
        if (bVarC instanceof androidx.media3.exoplayer.drm.y) {
            try {
                MediaCrypto mediaCrypto = this.M;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(((androidx.media3.exoplayer.drm.y) bVarC).f51806b);
            } catch (MediaCryptoException e10) {
                throw T(e10, this.F, 6006);
            }
        }
        W1(this.I);
        this.S2 = 0;
        this.T2 = 0;
    }

    @xc.m({"this.codecDrmSession"})
    private boolean q1() throws ExoPlaybackException {
        com.google.common.base.j0.g0(this.M == null);
        DrmSession drmSession = this.H;
        androidx.media3.decoder.b bVarC = drmSession.c();
        if (androidx.media3.exoplayer.drm.y.f51804d && (bVarC instanceof androidx.media3.exoplayer.drm.y)) {
            int state = drmSession.getState();
            if (state == 1) {
                DrmSession.DrmSessionException error = drmSession.getError();
                error.getClass();
                throw T(error, this.F, error.f51682a);
            }
            if (state != 4) {
                return false;
            }
        }
        if (bVarC == null) {
            return drmSession.getError() != null;
        }
        if (bVarC instanceof androidx.media3.exoplayer.drm.y) {
            androidx.media3.exoplayer.drm.y yVar = (androidx.media3.exoplayer.drm.y) bVarC;
            try {
                this.M = new MediaCrypto(yVar.f51805a, yVar.f51806b);
            } catch (MediaCryptoException e10) {
                throw T(e10, this.F, 6006);
            }
        }
        return true;
    }

    private boolean t1(long j10, long j11) {
        if (j11 >= j10) {
            return false;
        }
        androidx.media3.common.m0 m0Var = this.G;
        return (m0Var != null && Objects.equals(m0Var.f48328p, "audio/opus") && androidx.media3.container.j.g(j10, j11)) ? false : true;
    }

    private static boolean u1(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    private void x0() throws ExoPlaybackException {
        com.google.common.base.j0.g0(!this.Y2);
        s3 s3VarX = X();
        this.f52210z.f();
        do {
            this.f52210z.f();
            int iR0 = r0(s3VarX, this.f52210z, 0);
            if (iR0 == -5) {
                D1(s3VarX);
                return;
            }
            if (iR0 == -4) {
                if (!this.f52210z.j()) {
                    this.X2 = Math.max(this.X2, this.f52210z.f50214f);
                    if (i() || this.f52208y.m()) {
                        d1().f52227f = this.X2;
                    }
                    if (this.f52184a3) {
                        androidx.media3.common.m0 m0Var = this.F;
                        m0Var.getClass();
                        this.G = m0Var;
                        if (Objects.equals(m0Var.f48328p, "audio/opus") && !this.G.f48331s.isEmpty()) {
                            int iF = androidx.media3.container.j.f((byte[]) this.G.f48331s.get(0));
                            m0.b bVarB = this.G.b();
                            bVarB.e0(iF);
                            this.G = bVarB.Q();
                        }
                        E1(this.G, null);
                        this.f52184a3 = false;
                    }
                    this.f52210z.r();
                    androidx.media3.common.m0 m0Var2 = this.G;
                    if (m0Var2 != null && Objects.equals(m0Var2.f48328p, "audio/opus")) {
                        if (this.f52210z.i()) {
                            DecoderInputBuffer decoderInputBuffer = this.f52210z;
                            decoderInputBuffer.f50210b = this.G;
                            l1(decoderInputBuffer);
                        }
                        if (androidx.media3.container.j.g(Z(), this.f52210z.f50214f)) {
                            this.D.a(this.f52210z, this.G.f48331s);
                        }
                    }
                    if (!n1()) {
                        break;
                    }
                } else {
                    this.Y2 = true;
                    d1().f52227f = this.X2;
                    return;
                }
            } else {
                if (iR0 != -3) {
                    throw new IllegalStateException();
                }
                if (i()) {
                    d1().f52227f = this.X2;
                    return;
                }
                return;
            }
        } while (this.A.v(this.f52210z));
        this.O2 = true;
    }

    private void x1(@androidx.annotation.q0 MediaCrypto mediaCrypto, boolean z10) throws DecoderInitializationException, ExoPlaybackException {
        androidx.media3.common.m0 m0Var = this.F;
        m0Var.getClass();
        if (this.f52205w2 == null) {
            try {
                List<w> listR0 = R0(z10);
                ArrayDeque<w> arrayDeque = new ArrayDeque<>();
                this.f52205w2 = arrayDeque;
                if (this.f52203v) {
                    arrayDeque.addAll(listR0);
                } else {
                    ArrayList arrayList = (ArrayList) listR0;
                    if (!arrayList.isEmpty()) {
                        this.f52205w2.add((w) arrayList.get(0));
                    }
                }
                this.f52207x2 = null;
            } catch (MediaCodecUtil.DecoderQueryException e10) {
                throw new DecoderInitializationException(m0Var, e10, z10, -49998);
            }
        }
        if (this.f52205w2.isEmpty()) {
            throw new DecoderInitializationException(m0Var, (Throwable) null, z10, -49999);
        }
        ArrayDeque<w> arrayDeque2 = this.f52205w2;
        arrayDeque2.getClass();
        while (this.Z == null) {
            w wVarPeekFirst = arrayDeque2.peekFirst();
            wVarPeekFirst.getClass();
            if (!y1(m0Var) || !f2(wVarPeekFirst)) {
                return;
            }
            try {
                p1(wVarPeekFirst, mediaCrypto);
            } catch (Exception e11) {
                androidx.media3.common.util.c0.o("MediaCodecRenderer", "Failed to initialize decoder: " + wVarPeekFirst, e11);
                arrayDeque2.removeFirst();
                DecoderInitializationException decoderInitializationException = new DecoderInitializationException(m0Var, e11, z10, wVarPeekFirst);
                z1(decoderInitializationException);
                if (this.f52207x2 == null) {
                    this.f52207x2 = decoderInitializationException;
                } else {
                    this.f52207x2 = this.f52207x2.c(decoderInitializationException);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.f52207x2;
                }
            }
        }
        this.f52205w2 = null;
    }

    private boolean y0(long j10, long j11) throws ExoPlaybackException {
        boolean z10;
        com.google.common.base.j0.g0(!this.Z2);
        if (this.A.A()) {
            l lVar = this.A;
            ByteBuffer byteBuffer = lVar.f50212d;
            int i10 = this.J2;
            int iZ = lVar.z();
            long j12 = this.A.f50214f;
            boolean zT1 = t1(Z(), this.A.y());
            boolean zJ = this.A.j();
            androidx.media3.common.m0 m0Var = this.G;
            m0Var.getClass();
            z10 = false;
            if (!K1(j10, j11, null, byteBuffer, i10, 0, iZ, j12, zT1, zJ, m0Var)) {
                return false;
            }
            G1(this.A.y());
            this.A.f();
        } else {
            z10 = false;
        }
        if (this.Y2) {
            this.Z2 = true;
            return z10;
        }
        if (this.O2) {
            com.google.common.base.j0.g0(this.A.v(this.f52210z));
            this.O2 = z10;
        }
        if (this.P2) {
            if (this.A.A()) {
                return true;
            }
            G0();
            this.P2 = z10;
            w1();
            if (!this.N2) {
                return z10;
            }
        }
        x0();
        if (this.A.A()) {
            this.A.r();
        }
        if (this.A.A() || this.Y2 || this.P2) {
            return true;
        }
        return z10;
    }

    protected void A1(String str, u.a aVar, long j10, long j11) {
    }

    protected abstract void B1(androidx.media3.exoplayer.c cVar);

    protected void C1(String str) {
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    @androidx.annotation.q0
    @androidx.annotation.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected androidx.media3.exoplayer.f D1(s3 s3Var) throws ExoPlaybackException {
        int i10;
        boolean z10 = true;
        this.f52184a3 = true;
        androidx.media3.common.m0 m0VarQ = s3Var.f52820b;
        m0VarQ.getClass();
        String str = m0VarQ.f48328p;
        if (str == null) {
            throw T(new IllegalArgumentException("Sample MIME type is null."), m0VarQ, 4005);
        }
        if ((str.equals("video/av01") || Objects.equals(m0VarQ.f48328p, "video/x-vnd.on2.vp9") || (Objects.equals(m0VarQ.f48328p, "video/dolby-vision") && Objects.equals(androidx.media3.common.util.m.A(m0VarQ), "video/av01"))) && !m0VarQ.f48331s.isEmpty()) {
            m0.b bVarB = m0VarQ.b();
            bVarB.l0(null);
            m0VarQ = bVarB.Q();
        }
        androidx.media3.common.m0 m0Var = m0VarQ;
        b2(s3Var.f52819a);
        this.F = m0Var;
        if (this.N2) {
            this.P2 = true;
            return null;
        }
        u uVar = this.Z;
        if (uVar == null) {
            this.f52205w2 = null;
            w1();
            return null;
        }
        w wVar = this.f52209y2;
        wVar.getClass();
        androidx.media3.common.m0 m0Var2 = this.f52197p0;
        m0Var2.getClass();
        if (L0(wVar, m0Var, this.H, this.I)) {
            I0();
            return new androidx.media3.exoplayer.f(wVar.f52339a, m0Var2, m0Var, 0, 128);
        }
        boolean z11 = this.I != this.H;
        androidx.media3.exoplayer.f fVarZ0 = z0(wVar, m0Var2, m0Var, d1().f52226e);
        int i11 = fVarZ0.f51874d;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (n2(m0Var)) {
                        this.f52197p0 = m0Var;
                        if (!z11 || J0()) {
                        }
                    } else {
                        i10 = 16;
                    }
                } else if (n2(m0Var)) {
                    this.Q2 = true;
                    this.R2 = 1;
                    int i12 = this.f52211z2;
                    if (i12 != 2 && (i12 != 1 || m0Var.f48335w != m0Var2.f48335w || m0Var.f48336x != m0Var2.f48336x)) {
                        z10 = false;
                    }
                    this.C2 = z10;
                    this.f52197p0 = m0Var;
                    if (!z11 || J0()) {
                    }
                }
            } else if (n2(m0Var)) {
                this.f52197p0 = m0Var;
                if (!z11 ? H0() : J0()) {
                }
            }
            return (fVarZ0.f51874d != 0 || (this.Z == uVar && this.T2 != 3)) ? fVarZ0 : new androidx.media3.exoplayer.f(wVar.f52339a, m0Var2, m0Var, 0, i10);
        }
        I0();
        i10 = 0;
        if (fVarZ0.f51874d != 0) {
        }
    }

    protected void E1(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 MediaFormat mediaFormat) throws ExoPlaybackException {
    }

    protected MediaCodecDecoderException F0(Throwable th, @androidx.annotation.q0 w wVar) {
        return new MediaCodecDecoderException(th, wVar);
    }

    protected void F1(long j10) {
    }

    @androidx.annotation.i
    protected void G1(long j10) {
        this.f52189f3 = j10;
        while (!this.C.isEmpty() && j10 >= this.C.peek().f52222a) {
            d dVarPoll = this.C.poll();
            dVarPoll.getClass();
            X1(dVarPoll);
            H1();
        }
    }

    protected void H1() {
    }

    protected void I1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
    }

    protected abstract boolean K1(long j10, long j11, @androidx.annotation.q0 u uVar, @androidx.annotation.q0 ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, androidx.media3.common.m0 m0Var) throws ExoPlaybackException;

    @androidx.media3.common.util.u
    public void M0() {
        this.f52191h3 = true;
    }

    @Override // androidx.media3.exoplayer.h5
    public final long N(long j10, long j11) {
        return a1(j10, j11, this.G2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void O1() {
        try {
            u uVar = this.Z;
            if (uVar != null) {
                uVar.release();
                this.f52187d3.f51809b++;
                w wVar = this.f52209y2;
                wVar.getClass();
                C1(wVar.f52339a);
            }
            this.Z = null;
            try {
                MediaCrypto mediaCrypto = this.M;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.Z = null;
            try {
                MediaCrypto mediaCrypto2 = this.M;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    protected final boolean P0() throws ExoPlaybackException {
        boolean zQ0 = Q0();
        if (zQ0) {
            w1();
        }
        return zQ0;
    }

    protected void P1() throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.h5
    public void R(float f10, float f11) throws ExoPlaybackException {
        this.X = f10;
        this.Y = f11;
        n2(this.f52197p0);
    }

    @androidx.annotation.i
    protected void R1() {
        U1();
        V1();
        T1();
        this.H2 = -9223372036854775807L;
        this.V2 = false;
        this.F2 = -9223372036854775807L;
        this.U2 = false;
        this.C2 = false;
        this.D2 = false;
        this.L2 = false;
        this.M2 = false;
        this.S2 = 0;
        this.T2 = 0;
        this.R2 = this.Q2 ? 1 : 0;
        this.f52192i3 = false;
        this.f52193j3 = 0L;
    }

    @Override // androidx.media3.exoplayer.b, androidx.media3.exoplayer.i5
    public final int S() {
        return 8;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @androidx.annotation.q0
    public final u S0() {
        return this.Z;
    }

    @androidx.annotation.i
    protected void S1() {
        R1();
        this.f52186c3 = null;
        this.f52205w2 = null;
        this.f52209y2 = null;
        this.f52197p0 = null;
        this.f52198p1 = null;
        this.Q1 = false;
        this.W2 = false;
        this.f52199p2 = -1.0f;
        this.f52211z2 = 0;
        this.A2 = false;
        this.B2 = false;
        this.E2 = false;
        this.G2 = false;
        this.Q2 = false;
        this.R2 = 0;
    }

    protected int T0(DecoderInputBuffer decoderInputBuffer) {
        return 0;
    }

    @androidx.annotation.q0
    protected final w U0() {
        return this.f52209y2;
    }

    @androidx.annotation.q0
    protected final androidx.media3.common.m0 V0() {
        return this.f52197p0;
    }

    protected float W0() {
        return this.f52199p2;
    }

    protected float X0(float f10, androidx.media3.common.m0 m0Var, androidx.media3.common.m0[] m0VarArr) {
        return -1.0f;
    }

    @androidx.annotation.q0
    protected final MediaFormat Y0() {
        return this.f52198p1;
    }

    protected final void Y1() {
        this.f52185b3 = true;
    }

    protected abstract List<w> Z0(h0 h0Var, androidx.media3.common.m0 m0Var, boolean z10) throws MediaCodecUtil.DecoderQueryException;

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Z1(ExoPlaybackException exoPlaybackException) {
        this.f52186c3 = exoPlaybackException;
    }

    @Override // androidx.media3.exoplayer.i5
    public final int a(androidx.media3.common.m0 m0Var) throws ExoPlaybackException {
        try {
            return k2(this.f52202u, m0Var);
        } catch (MediaCodecUtil.DecoderQueryException e10) {
            throw T(e10, m0Var, 4002);
        }
    }

    protected long a1(long j10, long j11, boolean z10) {
        return super.N(j10, j11);
    }

    public void a2(long j10) {
        this.Q = j10;
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean b() {
        return this.Z2;
    }

    protected long b1() {
        return this.X2;
    }

    protected long c1() {
        return this.f52188e3.f52227f;
    }

    protected boolean d2(DecoderInputBuffer decoderInputBuffer) {
        return false;
    }

    protected final long e1() {
        return this.f52189f3;
    }

    protected boolean e2() {
        return true;
    }

    @Override // androidx.media3.exoplayer.h5
    public void f(long j10, long j11) throws ExoPlaybackException {
        boolean z10 = false;
        if (this.f52185b3) {
            this.f52185b3 = false;
            J1();
        }
        ExoPlaybackException exoPlaybackException = this.f52186c3;
        if (exoPlaybackException != null) {
            this.f52186c3 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.Z2) {
                P1();
                return;
            }
            if (this.F != null || M1(2)) {
                w1();
                if (this.N2) {
                    Trace.beginSection("bypassRender");
                    while (y0(j10, j11)) {
                    }
                    Trace.endSection();
                } else if (this.Z != null) {
                    long jElapsedRealtime = V().elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (K0(j10, j11) && c2(jElapsedRealtime)) {
                    }
                    while (N0() && c2(jElapsedRealtime)) {
                    }
                    Trace.endSection();
                } else {
                    this.f52187d3.f51811d += t0(j10);
                    M1(1);
                }
                synchronized (this.f52187d3) {
                }
            }
        } catch (MediaCodec.CryptoException e10) {
            throw T(e10, this.F, r1.y0(e10.getErrorCode()));
        } catch (IllegalStateException e11) {
            if (!u1(e11)) {
                throw e11;
            }
            z1(e11);
            if ((e11 instanceof MediaCodec.CodecException) && ((MediaCodec.CodecException) e11).isRecoverable()) {
                z10 = true;
            }
            if (z10) {
                O1();
            }
            MediaCodecDecoderException mediaCodecDecoderExceptionF0 = F0(e11, this.f52209y2);
            throw U(mediaCodecDecoderExceptionF0, this.F, z10, mediaCodecDecoderExceptionF0.f52170c == 1101 ? 4006 : 4003);
        }
    }

    protected abstract u.a f1(w wVar, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 MediaCrypto mediaCrypto, float f10);

    protected boolean f2(w wVar) {
        return true;
    }

    @Override // androidx.media3.exoplayer.b
    protected void g0() {
        this.F = null;
        X1(d.f52221g);
        this.C.clear();
        if (this.N2) {
            G0();
        } else {
            Q0();
        }
    }

    protected final long g1() {
        return this.f52188e3.f52224c;
    }

    protected boolean g2() {
        return false;
    }

    @Override // androidx.media3.exoplayer.b
    protected void h0(boolean z10, boolean z11) throws ExoPlaybackException {
        this.f52187d3 = new androidx.media3.exoplayer.e();
    }

    protected final long h1() {
        return this.f52188e3.f52223b;
    }

    protected boolean h2() {
        int i10 = this.T2;
        if (i10 == 3 || ((this.A2 && !this.W2) || (this.B2 && this.V2))) {
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        try {
            p2();
            return false;
        } catch (ExoPlaybackException e10) {
            androidx.media3.common.util.c0.o("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e10);
            return true;
        }
    }

    protected float i1() {
        return this.X;
    }

    protected boolean i2(DecoderInputBuffer decoderInputBuffer) {
        return false;
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean isReady() {
        return v1();
    }

    @Override // androidx.media3.exoplayer.b
    protected void j0(long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        if (!this.C.isEmpty()) {
            this.f52188e3 = this.C.getLast();
        }
        this.C.clear();
        if (z11) {
            this.Y2 = false;
            this.Z2 = false;
            this.f52185b3 = false;
            if (this.N2) {
                Q1();
            } else {
                P0();
            }
            if (this.f52188e3.f52225d.l() > 0) {
                this.f52184a3 = true;
            }
            this.f52188e3.f52225d.c();
            this.f52188e3.f52226e = false;
        }
    }

    protected long j1() {
        return this.f52193j3;
    }

    protected boolean j2(androidx.media3.common.m0 m0Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @androidx.annotation.q0
    public final h5.c k1() {
        return this.L;
    }

    protected abstract int k2(h0 h0Var, androidx.media3.common.m0 m0Var) throws MediaCodecUtil.DecoderQueryException;

    protected void l1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
    }

    @Override // androidx.media3.exoplayer.b
    protected void m0() {
        try {
            G0();
            O1();
        } finally {
            b2(null);
        }
    }

    protected final boolean m2() throws ExoPlaybackException {
        return n2(this.f52197p0);
    }

    @Override // androidx.media3.exoplayer.b
    protected void n0() {
    }

    @Override // androidx.media3.exoplayer.b, androidx.media3.exoplayer.e5.b
    public void o(int i10, @androidx.annotation.q0 Object obj) throws ExoPlaybackException {
        if (i10 == 11) {
            h5.c cVar = (h5.c) obj;
            cVar.getClass();
            this.L = cVar;
            return;
        }
        if (i10 != 21) {
            if (i10 == 22 && Build.VERSION.SDK_INT >= 29) {
                obj.getClass();
                o2((y6) obj);
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            androidx.media3.exoplayer.c cVar2 = (androidx.media3.exoplayer.c) obj;
            this.f52194k3 = cVar2;
            u uVar = this.Z;
            if (uVar != null) {
                uVar.setParameters(cVar2.g());
            }
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void o0() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // androidx.media3.exoplayer.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void p0(androidx.media3.common.m0[] m0VarArr, long j10, long j11, s0.b bVar) throws ExoPlaybackException {
        if (this.f52188e3.f52224c == -9223372036854775807L) {
            X1(new d(-9223372036854775807L, j10, j11));
            if (this.f52191h3) {
                H1();
                return;
            }
            return;
        }
        if (this.C.isEmpty()) {
            long j12 = this.X2;
            if (j12 != -9223372036854775807L) {
                long j13 = this.f52189f3;
                if (j13 != -9223372036854775807L) {
                }
            }
            X1(new d(-9223372036854775807L, j10, j11));
            if (this.f52188e3.f52224c != -9223372036854775807L) {
                H1();
                return;
            }
            return;
        }
        this.C.add(new d(this.X2, j10, j11));
    }

    protected final void q2(long j10) throws ExoPlaybackException {
        androidx.media3.common.m0 m0Var = (androidx.media3.common.m0) this.f52188e3.f52225d.j(j10);
        if (m0Var == null && this.f52190g3 && this.f52198p1 != null) {
            m0Var = (androidx.media3.common.m0) this.f52188e3.f52225d.i();
        }
        if (m0Var != null) {
            this.G = m0Var;
        } else if (!this.Q1 || this.G == null) {
            return;
        }
        androidx.media3.common.m0 m0Var2 = this.G;
        m0Var2.getClass();
        E1(m0Var2, this.f52198p1);
        this.Q1 = false;
        this.f52190g3 = false;
    }

    protected final boolean r1() {
        return this.N2;
    }

    protected final boolean s1(androidx.media3.common.m0 m0Var) {
        return this.I == null && j2(m0Var);
    }

    protected final boolean v1() {
        if (this.F == null) {
            return false;
        }
        if (f0() || m1()) {
            return true;
        }
        return this.H2 != -9223372036854775807L && V().elapsedRealtime() < this.H2;
    }

    protected final void w0(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f52194k3.b(mediaFormat);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void w1() throws ExoPlaybackException {
        androidx.media3.common.m0 m0Var;
        boolean z10;
        if (this.Z != null || this.N2 || (m0Var = this.F) == null) {
            return;
        }
        if (s1(m0Var)) {
            o1(m0Var);
            return;
        }
        W1(this.I);
        if (this.H == null || q1()) {
            try {
                DrmSession drmSession = this.H;
                if (drmSession == null || !(drmSession.getState() == 3 || this.H.getState() == 4)) {
                    z10 = false;
                    x1(this.M, z10);
                } else {
                    DrmSession drmSession2 = this.H;
                    String str = m0Var.f48328p;
                    str.getClass();
                    if (drmSession2.i(str)) {
                        z10 = true;
                    }
                    x1(this.M, z10);
                }
            } catch (DecoderInitializationException e10) {
                throw T(e10, m0Var, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.M;
        if (mediaCrypto == null || this.Z != null) {
            return;
        }
        mediaCrypto.release();
        this.M = null;
    }

    protected boolean y1(androidx.media3.common.m0 m0Var) throws ExoPlaybackException {
        return true;
    }

    protected androidx.media3.exoplayer.f z0(w wVar, androidx.media3.common.m0 m0Var, androidx.media3.common.m0 m0Var2, boolean z10) {
        return new androidx.media3.exoplayer.f(wVar.f52339a, m0Var, m0Var2, 0, 1);
    }

    protected void z1(Exception exc) {
    }

    public static class DecoderInitializationException extends Exception {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f52212f = -50000;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f52213g = -49999;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f52214h = -49998;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f52215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f52216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public final w f52217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f52218d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        public final DecoderInitializationException f52219e;

        public DecoderInitializationException(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 Throwable th, boolean z10, int i10) {
            this("Decoder init failed: [" + i10 + "], " + m0Var, th, m0Var.f48328p, z10, null, b(i10), null);
        }

        private static String b(int i10) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i10 < 0 ? "neg_" : "") + Math.abs(i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.annotation.j
        public DecoderInitializationException c(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.f52215a, this.f52216b, this.f52217c, this.f52218d, decoderInitializationException);
        }

        public DecoderInitializationException(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 Throwable th, boolean z10, w wVar) {
            this("Decoder init failed: " + wVar.f52339a + ", " + m0Var, th, m0Var.f48328p, z10, wVar, th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null, null);
        }

        private DecoderInitializationException(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th, @androidx.annotation.q0 String str2, boolean z10, @androidx.annotation.q0 w wVar, @androidx.annotation.q0 String str3, @androidx.annotation.q0 DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.f52215a = str2;
            this.f52216b = z10;
            this.f52217c = wVar;
            this.f52218d = str3;
            this.f52219e = decoderInitializationException;
        }
    }
}