package androidx.media3.exoplayer.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Trace;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.x0;
import androidx.media3.common.b5;
import androidx.media3.common.m0;
import androidx.media3.common.o4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.v0;
import androidx.media3.common.z4;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.h5;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.mediacodec.u;
import androidx.media3.exoplayer.n5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.video.VideoSink;
import androidx.media3.exoplayer.video.m;
import androidx.media3.exoplayer.video.r0;
import androidx.media3.exoplayer.video.v;
import com.google.common.collect.k6;
import com.google.common.util.concurrent.a2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.io.encoding.Base64;

/* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class k extends MediaCodecRenderer implements v.c {
    public static final long D4 = 15000;
    private static final float K4 = 1.5f;
    private static final long L4 = Long.MAX_VALUE;
    private static final int M4 = 2097152;
    private static final long N4 = -30000;
    private static final long O4 = -500000;
    private static final long P4 = 100000;
    private static final int Q4 = 0;
    private static final float R4 = 0.01f;
    private static boolean S4;
    private static boolean T4;
    private boolean A4;
    private int B4;
    private long C4;
    private final Context H3;
    private final boolean I3;
    private final r0.a J3;
    private final int K3;
    private final boolean L3;
    private final v M3;
    private final v.b N3;

    @androidx.annotation.q0
    private final androidx.media3.exoplayer.video.a O3;
    private final long P3;

    @androidx.annotation.q0
    private final w Q3;
    private final PriorityQueue<Long> R3;
    private final boolean S3;
    private final boolean T3;
    private e U3;
    private boolean V3;
    private boolean W3;
    private VideoSink X3;
    private boolean Y3;
    private int Z3;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    private List<androidx.media3.common.f0> f54714a4;

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    @androidx.annotation.q0
    private Surface f54715b4;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    @androidx.annotation.q0
    private PlaceholderSurface f54716c4;

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    private v0 f54717d4;

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    private boolean f54718e4;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    private int f54719f4;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    private int f54720g4;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    private long f54721h4;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    private int f54722i4;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    private int f54723j4;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    private int f54724k4;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    @androidx.annotation.q0
    private n5 f54725l4;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private long f54726m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f54727n4;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private long f54728o4;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private int f54729p4;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private long f54730q4;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private b5 f54731r4;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    @androidx.annotation.q0
    private b5 f54732s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private int f54733t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private boolean f54734u4;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private int f54735v4;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    @androidx.annotation.q0
    f f54736w4;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    @androidx.annotation.q0
    private u f54737x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private long f54738y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private long f54739z4;
    private static final String I4 = "crop-top";
    private static final String H4 = "crop-bottom";
    private static final String G4 = "crop-right";
    private static final String F4 = "crop-left";
    private static final String E4 = "MediaCodecVideoRenderer";
    private static final int[] J4 = {1920, g4.b.f96924g, 1440, 1280, 960, 854, 640, 540, g4.b.f96925h};

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    class a implements VideoSink.c {
        a() {
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.c
        public void a(b5 b5Var) {
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.c
        public void b(VideoSink.VideoSinkException videoSinkException) {
            k kVar = k.this;
            kVar.Z1(kVar.T(videoSinkException, videoSinkException.f54636a, 7001));
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.c
        public void j() {
            if (k.this.f54715b4 != null) {
                k.this.F3(0, 1);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.c
        public void k() {
            h5.c cVarK1 = k.this.k1();
            if (cVarK1 != null) {
                cVarK1.b();
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.c
        public void onFirstFrameRendered() {
            if (k.this.f54715b4 != null) {
                k.this.h3();
            }
        }
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    class b implements VideoSink.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.media3.exoplayer.mediacodec.u f54741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f54742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f54743c;

        b(androidx.media3.exoplayer.mediacodec.u uVar, int i10, long j10) {
            this.f54741a = uVar;
            this.f54742b = i10;
            this.f54743c = j10;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.d
        public void a() {
            k.this.H2(this.f54741a, this.f54742b, this.f54743c);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.d
        public void b(long j10) {
            k.this.o3(this.f54741a, this.f54742b, this.f54743c, j10);
        }
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    @x0(26)
    private static final class c {
        private c() {
        }

        public static boolean a(Context context) {
            Display.HdrCapabilities hdrCapabilities;
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !display.isHdr() || (hdrCapabilities = display.getHdrCapabilities()) == null) {
                return false;
            }
            for (int i10 : hdrCapabilities.getSupportedHdrTypes()) {
                if (i10 == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f54745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f54746b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private u.b f54748d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f54749e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f54750f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.q0
        private Handler f54751g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.annotation.q0
        private r0 f54752h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f54753i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @androidx.annotation.q0
        private VideoSink f54755k;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f54758n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f54759o;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.media3.exoplayer.mediacodec.h0 f54747c = androidx.media3.exoplayer.mediacodec.h0.f52261a;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f54754j = 30.0f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f54756l = true;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f54757m = 15000;

        public d(Context context) {
            this.f54745a = context;
            this.f54748d = u.b.b(context);
        }

        @y5.a
        public d A(androidx.media3.exoplayer.mediacodec.h0 h0Var) {
            this.f54747c = h0Var;
            return this;
        }

        @y5.a
        public d B(@androidx.annotation.q0 VideoSink videoSink) {
            this.f54755k = videoSink;
            return this;
        }

        public k o() {
            com.google.common.base.j0.g0(!this.f54746b);
            Handler handler = this.f54751g;
            com.google.common.base.j0.g0((handler == null && this.f54752h == null) || !(handler == null || this.f54752h == null));
            this.f54746b = true;
            return new k(this);
        }

        @androidx.media3.common.util.u
        @x0(34)
        @y5.a
        public d p(boolean z10) {
            this.f54758n = z10;
            return this;
        }

        @androidx.media3.common.util.u
        @y5.a
        public d q(long j10) {
            this.f54757m = j10;
            return this;
        }

        @androidx.media3.common.util.u
        @y5.a
        public d r(boolean z10) {
            this.f54756l = z10;
            return this;
        }

        @y5.a
        public d s(long j10) {
            this.f54749e = j10;
            return this;
        }

        @y5.a
        public d t(float f10) {
            this.f54754j = f10;
            return this;
        }

        @y5.a
        public d u(u.b bVar) {
            this.f54748d = bVar;
            return this;
        }

        @y5.a
        public d v(boolean z10) {
            this.f54750f = z10;
            return this;
        }

        @androidx.media3.common.util.u
        @y5.a
        public d w(boolean z10) {
            this.f54759o = z10;
            return this;
        }

        @y5.a
        public d x(@androidx.annotation.q0 Handler handler) {
            this.f54751g = handler;
            return this;
        }

        @y5.a
        public d y(@androidx.annotation.q0 r0 r0Var) {
            this.f54752h = r0Var;
            return this;
        }

        @y5.a
        public d z(int i10) {
            this.f54753i = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    protected static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f54760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f54761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f54762c;

        public e(int i10, int i11, int i12) {
            this.f54760a = i10;
            this.f54761b = i11;
            this.f54762c = i12;
        }
    }

    /* JADX INFO: compiled from: MediaCodecVideoRenderer.java */
    private final class f implements u.d, Handler.Callback {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f54763c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f54764a;

        public f(androidx.media3.exoplayer.mediacodec.u uVar) {
            Handler handlerK = r1.K(this);
            this.f54764a = handlerK;
            uVar.h(this, handlerK);
        }

        private void b(long j10) {
            k kVar = k.this;
            if (this != kVar.f54736w4 || kVar.S0() == null) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                k.y2(k.this);
                return;
            }
            try {
                k.this.i3(j10);
            } catch (ExoPlaybackException e10) {
                k.this.Z1(e10);
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.u.d
        public void a(androidx.media3.exoplayer.mediacodec.u uVar, long j10, long j11) {
            if (Build.VERSION.SDK_INT >= 30) {
                b(j10);
            } else {
                this.f54764a.sendMessageAtFrontOfQueue(Message.obtain(this.f54764a, 0, (int) (j10 >> 32), (int) j10));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            b(r1.M2(message.arg1, message.arg2));
            return true;
        }
    }

    @Deprecated
    public k(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var) {
        d dVar = new d(context);
        dVar.A(h0Var);
        this(dVar);
    }

    @xc.m({"videoSink"})
    private void C2() {
        this.X3.v(new a(), a2.c());
        u uVar = this.f54737x4;
        if (uVar != null) {
            this.X3.h(uVar);
        }
        if (this.f54715b4 != null && !this.f54717d4.equals(v0.f49064c)) {
            this.X3.o(this.f54715b4, this.f54717d4);
        }
        this.X3.t(this.f54720g4);
        this.X3.r(i1());
        List<androidx.media3.common.f0> list = this.f54714a4;
        if (list != null) {
            this.X3.q(list);
        }
    }

    public static int C3(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var, androidx.media3.common.m0 m0Var) throws MediaCodecUtil.DecoderQueryException {
        return D3(context, h0Var, m0Var);
    }

    private static int D3(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var, androidx.media3.common.m0 m0Var) throws MediaCodecUtil.DecoderQueryException {
        boolean z10;
        int i10 = 0;
        if (!androidx.media3.common.h1.w(m0Var.f48328p)) {
            return i5.l(0, 0, 0, 0);
        }
        boolean z11 = m0Var.f48332t != null;
        List<androidx.media3.exoplayer.mediacodec.w> listO2 = O2(context, h0Var, m0Var, z11, false);
        if (z11 && listO2.isEmpty()) {
            listO2 = O2(context, h0Var, m0Var, false, false);
        }
        if (listO2.isEmpty()) {
            return i5.l(1, 0, 0, 0);
        }
        if (!MediaCodecRenderer.l2(m0Var)) {
            return i5.l(2, 0, 0, 0);
        }
        androidx.media3.exoplayer.mediacodec.w wVar = listO2.get(0);
        boolean zS = wVar.s(context, m0Var);
        if (zS) {
            z10 = true;
        } else {
            for (int i11 = 1; i11 < listO2.size(); i11++) {
                androidx.media3.exoplayer.mediacodec.w wVar2 = listO2.get(i11);
                if (wVar2.s(context, m0Var)) {
                    z10 = false;
                    zS = true;
                    wVar = wVar2;
                    break;
                }
            }
            z10 = true;
        }
        int i12 = zS ? 4 : 3;
        int i13 = wVar.v(m0Var) ? 16 : 8;
        int i14 = wVar.f52346h ? 64 : 0;
        int i15 = z10 ? 128 : 0;
        if ("video/dolby-vision".equals(m0Var.f48328p) && !c.a(context)) {
            i15 = 256;
        }
        int i16 = i15;
        if (zS) {
            List<androidx.media3.exoplayer.mediacodec.w> listO22 = O2(context, h0Var, m0Var, z11, true);
            if (!listO22.isEmpty()) {
                androidx.media3.exoplayer.mediacodec.w wVar3 = (androidx.media3.exoplayer.mediacodec.w) ((ArrayList) MediaCodecUtil.r(context, listO22, m0Var)).get(0);
                if (wVar3.s(context, m0Var) && wVar3.v(m0Var)) {
                    i10 = 32;
                }
            }
        }
        return i5.t(i12, i13, i10, i14, i16, 0);
    }

    private static void E2(int i10, long j10, long j11, boolean z10, boolean z11, v.b bVar, long j12) {
        if (i10 == 5) {
            return;
        }
        StringBuilder sbA = androidx.compose.runtime.snapshots.p0.a("video, release output, pts=", j10, ", pos=");
        sbA.append(j11);
        sbA.append(", early=");
        sbA.append(bVar.f());
        String string = sbA.toString();
        if (z10) {
            string = androidx.camera.core.k.a(string, ", decode-only");
        }
        if (z11) {
            string = androidx.camera.core.k.a(string, ", last-buffer");
        }
        if (i10 == 0) {
            string = androidx.camera.core.k.a(string, ", release immediately");
        } else if (i10 == 1) {
            long jG = bVar.g();
            StringBuilder sbA2 = androidx.camera.core.processing.util.e.a(string, ", release=");
            sbA2.append(jG / 1000);
            string = sbA2.toString();
            if (j12 != 0) {
                string = android.support.v4.media.session.b.a(androidx.camera.core.processing.util.e.a(string, " (+"), (jG - j12) / 1000, ")");
            }
        } else if (i10 == 2) {
            string = androidx.camera.core.k.a(string, ", drop");
        } else if (i10 == 3) {
            string = androidx.camera.core.k.a(string, ", skip");
        } else if (i10 == 4) {
            string = androidx.camera.core.k.a(string, ", ignore");
        }
        androidx.media3.common.util.c0.b("MCRdebug", string);
    }

    private void E3() {
        androidx.media3.exoplayer.mediacodec.u uVarS0 = S0();
        if (uVarS0 != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f54733t4));
            uVarS0.setParameters(bundle);
        }
    }

    private static boolean G2() {
        return "NVIDIA".equals(Build.MANUFACTURER);
    }

    private void G3(long j10) {
        int i10 = 0;
        while (true) {
            Long lPeek = this.R3.peek();
            if (lPeek == null || lPeek.longValue() >= j10) {
                break;
            }
            i10++;
            this.R3.poll();
        }
        F3(i10, 0);
    }

    private void H3(s0.b bVar) {
        o4 o4VarE0 = e0();
        if (o4VarE0.z()) {
            this.f54739z4 = -9223372036854775807L;
            return;
        }
        int i10 = o4VarE0.i(bVar.f53722a);
        if (i10 == -1) {
            this.f54739z4 = -9223372036854775807L;
        } else {
            this.f54739z4 = o4VarE0.n(i10, new o4.b(), false).f48502d;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static boolean I2() {
        String str;
        byte b10 = 26;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 28) {
            String str2 = Build.DEVICE;
            str2.getClass();
            switch (str2) {
            }
            return true;
        }
        if (i10 <= 27 && "HWEML".equals(Build.DEVICE)) {
            return true;
        }
        str = Build.MODEL;
        str.getClass();
        switch (str) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                break;
            default:
                if (i10 <= 26) {
                    String str3 = Build.DEVICE;
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b10 = !str3.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            b10 = !str3.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 1;
                            break;
                        case -2144781160:
                            b10 = !str3.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 2;
                            break;
                        case -2097309513:
                            b10 = !str3.equals("K50a40") ? (byte) -1 : (byte) 3;
                            break;
                        case -2022874474:
                            b10 = !str3.equals("CP8676_I02") ? (byte) -1 : (byte) 4;
                            break;
                        case -1978993182:
                            b10 = !str3.equals("NX541J") ? (byte) -1 : (byte) 5;
                            break;
                        case -1978990237:
                            b10 = !str3.equals("NX573J") ? (byte) -1 : (byte) 6;
                            break;
                        case -1936688988:
                            b10 = !str3.equals("PGN528") ? (byte) -1 : (byte) 7;
                            break;
                        case -1936688066:
                            b10 = !str3.equals("PGN610") ? (byte) -1 : (byte) 8;
                            break;
                        case -1936688065:
                            b10 = !str3.equals("PGN611") ? (byte) -1 : (byte) 9;
                            break;
                        case -1931988508:
                            b10 = !str3.equals("AquaPowerM") ? (byte) -1 : (byte) 10;
                            break;
                        case -1885099851:
                            b10 = !str3.equals("RAIJIN") ? (byte) -1 : com.google.common.base.c.f81822m;
                            break;
                        case -1696512866:
                            b10 = !str3.equals("XT1663") ? (byte) -1 : com.google.common.base.c.f81823n;
                            break;
                        case -1680025915:
                            b10 = !str3.equals("ComioS1") ? (byte) -1 : (byte) 13;
                            break;
                        case -1615810839:
                            b10 = !str3.equals("Phantom6") ? (byte) -1 : com.google.common.base.c.f81825p;
                            break;
                        case -1600724499:
                            b10 = !str3.equals("pacificrim") ? (byte) -1 : com.google.common.base.c.f81826q;
                            break;
                        case -1554255044:
                            b10 = !str3.equals("vernee_M5") ? (byte) -1 : com.google.common.base.c.f81827r;
                            break;
                        case -1481772737:
                            b10 = !str3.equals("panell_dl") ? (byte) -1 : (byte) 17;
                            break;
                        case -1481772730:
                            b10 = !str3.equals("panell_ds") ? (byte) -1 : com.google.common.base.c.f81830u;
                            break;
                        case -1481772729:
                            b10 = !str3.equals("panell_dt") ? (byte) -1 : (byte) 19;
                            break;
                        case -1320080169:
                            b10 = !str3.equals("GiONEE_GBL7319") ? (byte) -1 : com.google.common.base.c.f81833x;
                            break;
                        case -1217592143:
                            b10 = !str3.equals("BRAVIA_ATV2") ? (byte) -1 : com.google.common.base.c.f81834y;
                            break;
                        case -1180384755:
                            b10 = !str3.equals("iris60") ? (byte) -1 : com.google.common.base.c.f81835z;
                            break;
                        case -1139198265:
                            b10 = !str3.equals("Slate_Pro") ? (byte) -1 : com.google.common.base.c.A;
                            break;
                        case -1052835013:
                            b10 = !str3.equals("namath") ? (byte) -1 : com.google.common.base.c.B;
                            break;
                        case -993250464:
                            b10 = !str3.equals("A10-70F") ? (byte) -1 : com.google.common.base.c.C;
                            break;
                        case -993250458:
                            if (!str3.equals("A10-70L")) {
                                b10 = -1;
                            }
                            break;
                        case -965403638:
                            b10 = !str3.equals("s905x018") ? (byte) -1 : (byte) 27;
                            break;
                        case -958336948:
                            b10 = !str3.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 28;
                            break;
                        case -879245230:
                            b10 = !str3.equals("tcl_eu") ? (byte) -1 : com.google.common.base.c.G;
                            break;
                        case -842500323:
                            b10 = !str3.equals("nicklaus_f") ? (byte) -1 : com.google.common.base.c.H;
                            break;
                        case -821392978:
                            b10 = !str3.equals("A7000-a") ? (byte) -1 : com.google.common.base.c.I;
                            break;
                        case -797483286:
                            b10 = !str3.equals("SVP-DTV15") ? (byte) -1 : (byte) 32;
                            break;
                        case -794946968:
                            b10 = !str3.equals("watson") ? (byte) -1 : (byte) 33;
                            break;
                        case -788334647:
                            b10 = !str3.equals("whyred") ? (byte) -1 : (byte) 34;
                            break;
                        case -782144577:
                            b10 = !str3.equals("OnePlus5T") ? (byte) -1 : (byte) 35;
                            break;
                        case -575125681:
                            b10 = !str3.equals("GiONEE_CBL7513") ? (byte) -1 : (byte) 36;
                            break;
                        case -521118391:
                            b10 = !str3.equals("GIONEE_GBL7360") ? (byte) -1 : (byte) 37;
                            break;
                        case -430914369:
                            b10 = !str3.equals("Pixi4-7_3G") ? (byte) -1 : (byte) 38;
                            break;
                        case -290434366:
                            b10 = !str3.equals("taido_row") ? (byte) -1 : (byte) 39;
                            break;
                        case -282781963:
                            b10 = !str3.equals("BLACK-1X") ? (byte) -1 : (byte) 40;
                            break;
                        case -277133239:
                            b10 = !str3.equals("Z12_PRO") ? (byte) -1 : (byte) 41;
                            break;
                        case -173639913:
                            b10 = !str3.equals("ELUGA_A3_Pro") ? (byte) -1 : (byte) 42;
                            break;
                        case -56598463:
                            b10 = !str3.equals("woods_fn") ? (byte) -1 : (byte) 43;
                            break;
                        case 2126:
                            b10 = !str3.equals("C1") ? (byte) -1 : (byte) 44;
                            break;
                        case 2564:
                            b10 = !str3.equals("Q5") ? (byte) -1 : (byte) 45;
                            break;
                        case 2715:
                            b10 = !str3.equals("V1") ? (byte) -1 : (byte) 46;
                            break;
                        case 2719:
                            b10 = !str3.equals("V5") ? (byte) -1 : (byte) 47;
                            break;
                        case 3091:
                            b10 = !str3.equals("b5") ? (byte) -1 : (byte) 48;
                            break;
                        case 3483:
                            b10 = !str3.equals("mh") ? (byte) -1 : (byte) 49;
                            break;
                        case 73405:
                            b10 = !str3.equals("JGZ") ? (byte) -1 : (byte) 50;
                            break;
                        case 75537:
                            b10 = !str3.equals("M04") ? (byte) -1 : (byte) 51;
                            break;
                        case 75739:
                            b10 = !str3.equals("M5c") ? (byte) -1 : (byte) 52;
                            break;
                        case 76779:
                            b10 = !str3.equals("MX6") ? (byte) -1 : (byte) 53;
                            break;
                        case 78669:
                            b10 = !str3.equals("P85") ? (byte) -1 : (byte) 54;
                            break;
                        case 79305:
                            b10 = !str3.equals("PLE") ? (byte) -1 : (byte) 55;
                            break;
                        case 80618:
                            b10 = !str3.equals("QX1") ? (byte) -1 : (byte) 56;
                            break;
                        case 88274:
                            b10 = !str3.equals("Z80") ? (byte) -1 : (byte) 57;
                            break;
                        case 98846:
                            b10 = !str3.equals("cv1") ? (byte) -1 : (byte) 58;
                            break;
                        case 98848:
                            b10 = !str3.equals("cv3") ? (byte) -1 : (byte) 59;
                            break;
                        case 99329:
                            b10 = !str3.equals("deb") ? (byte) -1 : (byte) 60;
                            break;
                        case 101481:
                            b10 = !str3.equals("flo") ? (byte) -1 : Base64.f108130k;
                            break;
                        case 1513190:
                            b10 = !str3.equals("1601") ? (byte) -1 : (byte) 62;
                            break;
                        case 1514184:
                            b10 = !str3.equals("1713") ? (byte) -1 : okio.h1.f115764a;
                            break;
                        case 1514185:
                            b10 = !str3.equals("1714") ? (byte) -1 : com.google.common.primitives.t.f84657a;
                            break;
                        case 2133089:
                            b10 = !str3.equals("F01H") ? (byte) -1 : (byte) 65;
                            break;
                        case 2133091:
                            b10 = !str3.equals("F01J") ? (byte) -1 : (byte) 66;
                            break;
                        case 2133120:
                            b10 = !str3.equals("F02H") ? (byte) -1 : (byte) 67;
                            break;
                        case 2133151:
                            b10 = !str3.equals("F03H") ? (byte) -1 : (byte) 68;
                            break;
                        case 2133182:
                            b10 = !str3.equals("F04H") ? (byte) -1 : (byte) 69;
                            break;
                        case 2133184:
                            b10 = !str3.equals("F04J") ? (byte) -1 : (byte) 70;
                            break;
                        case 2436959:
                            b10 = !str3.equals("P681") ? (byte) -1 : (byte) 71;
                            break;
                        case 2463773:
                            b10 = !str3.equals("Q350") ? (byte) -1 : (byte) 72;
                            break;
                        case 2464648:
                            b10 = !str3.equals("Q427") ? (byte) -1 : (byte) 73;
                            break;
                        case 2689555:
                            b10 = !str3.equals("XE2X") ? (byte) -1 : (byte) 74;
                            break;
                        case 3154429:
                            b10 = !str3.equals("fugu") ? (byte) -1 : (byte) 75;
                            break;
                        case 3284551:
                            b10 = !str3.equals("kate") ? (byte) -1 : (byte) 76;
                            break;
                        case 3351335:
                            b10 = !str3.equals("mido") ? (byte) -1 : (byte) 77;
                            break;
                        case 3386211:
                            b10 = !str3.equals("p212") ? (byte) -1 : (byte) 78;
                            break;
                        case 41325051:
                            b10 = !str3.equals("MEIZU_M5") ? (byte) -1 : (byte) 79;
                            break;
                        case 51349633:
                            b10 = !str3.equals("601LV") ? (byte) -1 : (byte) 80;
                            break;
                        case 51350594:
                            b10 = !str3.equals("602LV") ? (byte) -1 : (byte) 81;
                            break;
                        case 55178625:
                            b10 = !str3.equals("Aura_Note_2") ? (byte) -1 : (byte) 82;
                            break;
                        case 61542055:
                            b10 = !str3.equals("A1601") ? (byte) -1 : (byte) 83;
                            break;
                        case 65355429:
                            b10 = !str3.equals("E5643") ? (byte) -1 : (byte) 84;
                            break;
                        case 66214468:
                            b10 = !str3.equals("F3111") ? (byte) -1 : (byte) 85;
                            break;
                        case 66214470:
                            b10 = !str3.equals("F3113") ? (byte) -1 : (byte) 86;
                            break;
                        case 66214473:
                            b10 = !str3.equals("F3116") ? (byte) -1 : (byte) 87;
                            break;
                        case 66215429:
                            b10 = !str3.equals("F3211") ? (byte) -1 : (byte) 88;
                            break;
                        case 66215431:
                            b10 = !str3.equals("F3213") ? (byte) -1 : (byte) 89;
                            break;
                        case 66215433:
                            b10 = !str3.equals("F3215") ? (byte) -1 : (byte) 90;
                            break;
                        case 66216390:
                            b10 = !str3.equals("F3311") ? (byte) -1 : (byte) 91;
                            break;
                        case 76402249:
                            b10 = !str3.equals("PRO7S") ? (byte) -1 : (byte) 92;
                            break;
                        case 76404105:
                            b10 = !str3.equals("Q4260") ? (byte) -1 : (byte) 93;
                            break;
                        case 76404911:
                            b10 = !str3.equals("Q4310") ? (byte) -1 : (byte) 94;
                            break;
                        case 80963634:
                            b10 = !str3.equals("V23GB") ? (byte) -1 : (byte) 95;
                            break;
                        case 82882791:
                            b10 = !str3.equals("X3_HK") ? (byte) -1 : (byte) 96;
                            break;
                        case 98715550:
                            b10 = !str3.equals("i9031") ? (byte) -1 : (byte) 97;
                            break;
                        case 101370885:
                            b10 = !str3.equals("l5460") ? (byte) -1 : (byte) 98;
                            break;
                        case 102844228:
                            b10 = !str3.equals("le_x6") ? (byte) -1 : (byte) 99;
                            break;
                        case 165221241:
                            b10 = !str3.equals("A2016a40") ? (byte) -1 : (byte) 100;
                            break;
                        case 182191441:
                            b10 = !str3.equals("CPY83_I00") ? (byte) -1 : (byte) 101;
                            break;
                        case 245388979:
                            b10 = !str3.equals("marino_f") ? (byte) -1 : (byte) 102;
                            break;
                        case 287431619:
                            b10 = !str3.equals("griffin") ? (byte) -1 : (byte) 103;
                            break;
                        case 307593612:
                            b10 = !str3.equals("A7010a48") ? (byte) -1 : (byte) 104;
                            break;
                        case 308517133:
                            b10 = !str3.equals("A7020a48") ? (byte) -1 : (byte) 105;
                            break;
                        case 316215098:
                            b10 = !str3.equals("TB3-730F") ? (byte) -1 : (byte) 106;
                            break;
                        case 316215116:
                            b10 = !str3.equals("TB3-730X") ? (byte) -1 : (byte) 107;
                            break;
                        case 316246811:
                            b10 = !str3.equals("TB3-850F") ? (byte) -1 : (byte) 108;
                            break;
                        case 316246818:
                            b10 = !str3.equals("TB3-850M") ? (byte) -1 : (byte) 109;
                            break;
                        case 407160593:
                            b10 = !str3.equals("Pixi5-10_4G") ? (byte) -1 : (byte) 110;
                            break;
                        case 507412548:
                            b10 = !str3.equals("QM16XE_U") ? (byte) -1 : (byte) 111;
                            break;
                        case 793982701:
                            b10 = !str3.equals("GIONEE_WBL5708") ? (byte) -1 : (byte) 112;
                            break;
                        case 794038622:
                            b10 = !str3.equals("GIONEE_WBL7365") ? (byte) -1 : (byte) 113;
                            break;
                        case 794040393:
                            b10 = !str3.equals("GIONEE_WBL7519") ? (byte) -1 : (byte) 114;
                            break;
                        case 835649806:
                            b10 = !str3.equals("manning") ? (byte) -1 : (byte) 115;
                            break;
                        case 917340916:
                            b10 = !str3.equals("A7000plus") ? (byte) -1 : (byte) 116;
                            break;
                        case 958008161:
                            b10 = !str3.equals("j2xlteins") ? (byte) -1 : (byte) 117;
                            break;
                        case 1060579533:
                            b10 = !str3.equals("panell_d") ? (byte) -1 : (byte) 118;
                            break;
                        case 1150207623:
                            b10 = !str3.equals("LS-5017") ? (byte) -1 : (byte) 119;
                            break;
                        case 1176899427:
                            b10 = !str3.equals("itel_S41") ? (byte) -1 : (byte) 120;
                            break;
                        case 1280332038:
                            b10 = !str3.equals("hwALE-H") ? (byte) -1 : (byte) 121;
                            break;
                        case 1306947716:
                            b10 = !str3.equals("EverStar_S") ? (byte) -1 : (byte) 122;
                            break;
                        case 1349174697:
                            b10 = !str3.equals("htc_e56ml_dtul") ? (byte) -1 : (byte) 123;
                            break;
                        case 1522194893:
                            b10 = !str3.equals("woods_f") ? (byte) -1 : (byte) 124;
                            break;
                        case 1691543273:
                            b10 = !str3.equals("CPH1609") ? (byte) -1 : (byte) 125;
                            break;
                        case 1691544261:
                            b10 = !str3.equals("CPH1715") ? (byte) -1 : (byte) 126;
                            break;
                        case 1709443163:
                            b10 = !str3.equals("iball8735_9806") ? (byte) -1 : (byte) 127;
                            break;
                        case 1865889110:
                            b10 = !str3.equals("santoni") ? (byte) -1 : (byte) 128;
                            break;
                        case 1906253259:
                            b10 = !str3.equals("PB2-670M") ? (byte) -1 : (byte) 129;
                            break;
                        case 1977196784:
                            b10 = !str3.equals("Infinix-X572") ? (byte) -1 : (byte) 130;
                            break;
                        case 2006372676:
                            b10 = !str3.equals("BRAVIA_ATV3_4K") ? (byte) -1 : (byte) 131;
                            break;
                        case 2019281702:
                            b10 = !str3.equals("DM-01K") ? (byte) -1 : (byte) 132;
                            break;
                        case 2029784656:
                            b10 = !str3.equals("HWBLN-H") ? (byte) -1 : (byte) 133;
                            break;
                        case 2030379515:
                            b10 = !str3.equals("HWCAM-H") ? (byte) -1 : (byte) 134;
                            break;
                        case 2033393791:
                            b10 = !str3.equals("ASUS_X00AD_2") ? (byte) -1 : (byte) 135;
                            break;
                        case 2047190025:
                            b10 = !str3.equals("ELUGA_Note") ? (byte) -1 : (byte) 136;
                            break;
                        case 2047252157:
                            b10 = !str3.equals("ELUGA_Prim") ? (byte) -1 : (byte) 137;
                            break;
                        case 2048319463:
                            b10 = !str3.equals("HWVNS-H") ? (byte) -1 : (byte) 138;
                            break;
                        case 2048855701:
                            b10 = !str3.equals("HWWAS-H") ? (byte) -1 : (byte) 139;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        default:
                            str.getClass();
                            if (!str.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case org.objectweb.asm.w.f117752x /* 59 */:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case org.objectweb.asm.d0.f117360p /* 68 */:
                        case org.objectweb.asm.d0.f117361q /* 69 */:
                        case org.objectweb.asm.d0.f117362r /* 70 */:
                        case 71:
                        case 72:
                        case org.objectweb.asm.d0.f117365u /* 73 */:
                        case org.objectweb.asm.d0.f117366v /* 74 */:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case org.objectweb.asm.w.f117724r1 /* 79 */:
                        case 80:
                        case org.objectweb.asm.w.f117734t1 /* 81 */:
                        case org.objectweb.asm.w.f117739u1 /* 82 */:
                        case org.objectweb.asm.w.f117744v1 /* 83 */:
                        case org.objectweb.asm.w.f117749w1 /* 84 */:
                        case org.objectweb.asm.w.f117754x1 /* 85 */:
                        case org.objectweb.asm.w.f117759y1 /* 86 */:
                        case org.objectweb.asm.w.f117764z1 /* 87 */:
                        case 88:
                        case 89:
                        case 90:
                        case org.objectweb.asm.w.D1 /* 91 */:
                        case org.objectweb.asm.w.E1 /* 92 */:
                        case org.objectweb.asm.w.F1 /* 93 */:
                        case org.objectweb.asm.w.G1 /* 94 */:
                        case org.objectweb.asm.w.H1 /* 95 */:
                        case 96:
                        case org.objectweb.asm.w.J1 /* 97 */:
                        case org.objectweb.asm.w.K1 /* 98 */:
                        case org.objectweb.asm.w.L1 /* 99 */:
                        case 100:
                        case 101:
                        case 102:
                        case org.objectweb.asm.w.P1 /* 103 */:
                        case 104:
                        case 105:
                        case org.objectweb.asm.w.S1 /* 106 */:
                        case org.objectweb.asm.w.T1 /* 107 */:
                        case 108:
                        case 109:
                        case org.objectweb.asm.w.W1 /* 110 */:
                        case org.objectweb.asm.w.X1 /* 111 */:
                        case org.objectweb.asm.w.Y1 /* 112 */:
                        case org.objectweb.asm.w.Z1 /* 113 */:
                        case org.objectweb.asm.w.f117640a2 /* 114 */:
                        case org.objectweb.asm.w.f117645b2 /* 115 */:
                        case 116:
                        case org.objectweb.asm.w.f117655d2 /* 117 */:
                        case org.objectweb.asm.w.f117660e2 /* 118 */:
                        case org.objectweb.asm.w.f117665f2 /* 119 */:
                        case 120:
                        case org.objectweb.asm.w.f117675h2 /* 121 */:
                        case 122:
                        case org.objectweb.asm.w.f117685j2 /* 123 */:
                        case org.objectweb.asm.w.f117690k2 /* 124 */:
                        case 125:
                        case 126:
                        case 127:
                        case 128:
                        case 129:
                        case 130:
                        case 131:
                        case 132:
                        case 133:
                        case 134:
                        case 135:
                        case 136:
                        case org.objectweb.asm.w.f117755x2 /* 137 */:
                        case 138:
                        case 139:
                            return true;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int L2(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var) {
        int i10 = m0Var.f48335w;
        int i11 = m0Var.f48336x;
        if (i10 == -1 || i11 == -1) {
            return -1;
        }
        String str = m0Var.f48328p;
        str.getClass();
        if ("video/dolby-vision".equals(str)) {
            Pair pairZ = androidx.media3.common.util.m.z(m0Var);
            if (pairZ == null) {
                str = "video/hevc";
            } else {
                int iIntValue = ((Integer) pairZ.first).intValue();
                if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                    str = "video/avc";
                } else if (iIntValue == 1024) {
                    str = "video/av01";
                }
            }
        }
        switch (str) {
            case "video/3gpp":
            case "video/av01":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                return Q2(i10 * i11, 2);
            case "video/hevc":
                return Math.max(2097152, Q2(i10 * i11, 2));
            case "video/avc":
                String str2 = Build.MODEL;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Build.MANUFACTURER) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && wVar.f52345g)))) {
                    return -1;
                }
                return Q2(r1.q(i11, 16) * r1.q(i10, 16) * 256, 2);
            case "video/x-vnd.on2.vp9":
                return Q2(i10 * i11, 4);
            default:
                return -1;
        }
    }

    @androidx.annotation.q0
    private static Point M2(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var) {
        int i10 = m0Var.f48336x;
        int i11 = m0Var.f48335w;
        boolean z10 = i10 > i11;
        int i12 = z10 ? i10 : i11;
        if (z10) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : J4) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            int i15 = z10 ? i14 : i13;
            if (!z10) {
                i13 = i14;
            }
            Point pointC = wVar.c(i15, i13);
            float f11 = m0Var.A;
            if (pointC != null && wVar.y(pointC.x, pointC.y, f11)) {
                return pointC;
            }
        }
        return null;
    }

    private static List<androidx.media3.exoplayer.mediacodec.w> O2(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var, androidx.media3.common.m0 m0Var, boolean z10, boolean z11) throws MediaCodecUtil.DecoderQueryException {
        String str = m0Var.f48328p;
        if (str == null) {
            return k6.I();
        }
        if ("video/dolby-vision".equals(str) && !c.a(context)) {
            List<androidx.media3.exoplayer.mediacodec.w> listK = MediaCodecUtil.k(h0Var, m0Var, z10, z11);
            if (!listK.isEmpty()) {
                return listK;
            }
        }
        return MediaCodecUtil.q(h0Var, m0Var, z10, z11);
    }

    protected static int P2(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var) {
        if (m0Var.f48329q == -1) {
            return L2(wVar, m0Var);
        }
        int size = m0Var.f48331s.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += ((byte[]) m0Var.f48331s.get(i10)).length;
        }
        return m0Var.f48329q + length;
    }

    private static int Q2(int i10, int i11) {
        return (i10 * 3) / (i11 * 2);
    }

    @androidx.annotation.q0
    private Surface T2(androidx.media3.exoplayer.mediacodec.w wVar) {
        VideoSink videoSink = this.X3;
        if (videoSink != null) {
            return videoSink.c();
        }
        Surface surface = this.f54715b4;
        if (surface != null) {
            return surface;
        }
        if (z3(wVar)) {
            return null;
        }
        com.google.common.base.j0.g0(A3(wVar));
        PlaceholderSurface placeholderSurface = this.f54716c4;
        if (placeholderSurface != null && placeholderSurface.f54602a != wVar.f52345g) {
            l3();
        }
        if (this.f54716c4 == null) {
            this.f54716c4 = PlaceholderSurface.c(this.H3, wVar.f52345g);
        }
        return this.f54716c4;
    }

    private boolean U2(androidx.media3.exoplayer.mediacodec.w wVar) {
        if (this.X3 != null) {
            return true;
        }
        Surface surface = this.f54715b4;
        return (surface != null && surface.isValid()) || z3(wVar) || A3(wVar);
    }

    private boolean V2(DecoderInputBuffer decoderInputBuffer) {
        return decoderInputBuffer.f50214f < Z();
    }

    private boolean W2(DecoderInputBuffer decoderInputBuffer) {
        if (i() || decoderInputBuffer.m() || this.f54739z4 == -9223372036854775807L) {
            return true;
        }
        return this.f54739z4 - (decoderInputBuffer.f50214f - g1()) <= P4;
    }

    private void Y2() {
        if (this.f54722i4 > 0) {
            long jElapsedRealtime = V().elapsedRealtime();
            this.J3.o(this.f54722i4, jElapsedRealtime - this.f54721h4);
            this.f54722i4 = 0;
            this.f54721h4 = jElapsedRealtime;
        }
    }

    private void Z2() {
        if (!this.M3.h() || this.f54715b4 == null) {
            return;
        }
        h3();
    }

    private void a3() {
        int i10 = this.f54729p4;
        if (i10 != 0) {
            this.J3.s(this.f54728o4, i10);
            this.f54728o4 = 0L;
            this.f54729p4 = 0;
        }
    }

    private void b3(b5 b5Var) {
        if (b5Var.equals(b5.f47838h) || b5Var.equals(this.f54732s4)) {
            return;
        }
        this.f54732s4 = b5Var;
        this.J3.v(b5Var);
    }

    private void c3() {
        Surface surface = this.f54715b4;
        if (surface == null || !this.f54718e4) {
            return;
        }
        this.J3.r(surface);
    }

    private void d3() {
        b5 b5Var = this.f54732s4;
        if (b5Var != null) {
            this.J3.v(b5Var);
        }
    }

    private void e3(MediaFormat mediaFormat) {
        if (this.X3 == null || r1.q1(this.H3)) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    private void f3() {
        androidx.media3.exoplayer.mediacodec.u uVarS0;
        if (this.f54734u4 && (uVarS0 = S0()) != null) {
            this.f54736w4 = new f(uVarS0);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                uVarS0.setParameters(bundle);
            }
        }
    }

    private void g3(long j10, long j11, androidx.media3.common.m0 m0Var) {
        u uVar = this.f54737x4;
        if (uVar != null) {
            uVar.j(j10, j11, m0Var, Y0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @xc.m({"displaySurface"})
    public void h3() {
        this.J3.r(this.f54715b4);
        this.f54718e4 = true;
    }

    private void j3() {
        Y1();
    }

    private void k3(androidx.media3.exoplayer.mediacodec.u uVar, int i10, long j10, androidx.media3.common.m0 m0Var) {
        k kVar;
        long jG = this.N3.g();
        long jF = this.N3.f();
        if (jG == this.f54730q4) {
            B3(uVar, i10, j10);
            kVar = this;
        } else {
            kVar = this;
            kVar.g3(j10, jG, m0Var);
            kVar.o3(uVar, i10, j10, jG);
            jG = jG;
        }
        I3(jF);
        kVar.f54730q4 = jG;
    }

    private void l3() {
        PlaceholderSurface placeholderSurface = this.f54716c4;
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.f54716c4 = null;
        }
    }

    private void n3(androidx.media3.exoplayer.mediacodec.u uVar, int i10, long j10, long j11) {
        o3(uVar, i10, j10, j11);
    }

    @x0(29)
    private static void p3(androidx.media3.exoplayer.mediacodec.u uVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        uVar.setParameters(bundle);
    }

    private void q3(@androidx.annotation.q0 Object obj) throws ExoPlaybackException {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.f54715b4 == surface) {
            if (surface != null) {
                d3();
                c3();
                return;
            }
            return;
        }
        this.f54715b4 = surface;
        if (this.X3 == null) {
            this.M3.p(surface);
        }
        this.f54718e4 = false;
        int state = getState();
        androidx.media3.exoplayer.mediacodec.u uVarS0 = S0();
        if (uVarS0 != null && this.X3 == null) {
            androidx.media3.exoplayer.mediacodec.w wVarU0 = U0();
            wVarU0.getClass();
            if (!U2(wVarU0) || this.V3) {
                O1();
                w1();
            } else {
                r3(uVarS0, T2(wVarU0));
            }
        }
        if (surface != null) {
            d3();
        } else {
            this.f54732s4 = null;
            VideoSink videoSink = this.X3;
            if (videoSink != null) {
                videoSink.A();
            }
        }
        if (state == 2) {
            VideoSink videoSink2 = this.X3;
            if (videoSink2 != null) {
                videoSink2.C(true);
            } else {
                this.M3.f(true);
            }
        }
        f3();
    }

    private void r3(androidx.media3.exoplayer.mediacodec.u uVar, @androidx.annotation.q0 Surface surface) {
        if (surface != null) {
            s3(uVar, surface);
        } else {
            if (Build.VERSION.SDK_INT < 35) {
                throw new IllegalStateException();
            }
            F2(uVar);
        }
    }

    private boolean u3(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var, androidx.media3.common.m0 m0Var2, boolean z10) {
        int i10;
        if (this.f54720g4 != Integer.MIN_VALUE && (i10 = Build.VERSION.SDK_INT) < 31 && (i10 != 30 || Build.MODEL.startsWith("MiTV"))) {
            float f10 = m0Var.A;
            if (f10 != -1.0f) {
                float f11 = m0Var2.A;
                if (f11 == -1.0f || (wVar.f52345g && z10)) {
                    return false;
                }
                if (Math.abs((Math.max(f11, f10) / Math.min(m0Var2.A, m0Var.A)) - Math.round(r5)) > 0.01f) {
                    return true;
                }
            }
        }
        return false;
    }

    static void w2(k kVar, androidx.media3.exoplayer.mediacodec.u uVar, int i10, long j10, long j11) {
        kVar.o3(uVar, i10, j10, j11);
    }

    static void y2(k kVar) {
        kVar.Y1();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void A1(String str, u.a aVar, long j10, long j11) {
        this.J3.l(str, j10, j11);
        this.V3 = B2(str);
        androidx.media3.exoplayer.mediacodec.w wVarU0 = U0();
        wVarU0.getClass();
        this.W3 = wVarU0.t();
        f3();
    }

    protected void A2(VideoSink videoSink, int i10, androidx.media3.common.m0 m0Var, int i11) {
        List<androidx.media3.common.f0> listI = this.f54714a4;
        if (listI == null) {
            listI = k6.I();
        }
        videoSink.w(i10, m0Var, h1(), i11, listI);
    }

    protected boolean A3(androidx.media3.exoplayer.mediacodec.w wVar) {
        if (this.f54734u4 || B2(wVar.f52339a)) {
            return false;
        }
        return !wVar.f52345g || PlaceholderSurface.b(this.H3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void B1(androidx.media3.exoplayer.c cVar) {
        this.J3.u(cVar);
    }

    protected boolean B2(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (k.class) {
            try {
                if (!S4) {
                    T4 = I2();
                    S4 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return T4;
    }

    protected void B3(androidx.media3.exoplayer.mediacodec.u uVar, int i10, long j10) {
        Trace.beginSection("skipVideoBuffer");
        uVar.releaseOutputBuffer(i10, false);
        Trace.endSection();
        this.f52187d3.f51813f++;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void C1(String str) {
        this.J3.m(str);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    @androidx.annotation.q0
    protected androidx.media3.exoplayer.f D1(s3 s3Var) throws ExoPlaybackException {
        androidx.media3.exoplayer.f fVarD1 = super.D1(s3Var);
        r0.a aVar = this.J3;
        androidx.media3.common.m0 m0Var = s3Var.f52820b;
        m0Var.getClass();
        aVar.q(m0Var, fVarD1);
        w wVar = this.Q3;
        if (wVar != null) {
            wVar.d();
        }
        return fVarD1;
    }

    protected m D2(Context context, v vVar) {
        m.b bVar = new m.b(context, vVar);
        bVar.k(true);
        long j10 = this.P3;
        bVar.i(j10 != -9223372036854775807L ? -j10 : -9223372036854775807L);
        bVar.j(V());
        return bVar.h();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void E1(androidx.media3.common.m0 m0Var, @androidx.annotation.q0 MediaFormat mediaFormat) {
        int integer;
        int i10;
        androidx.media3.exoplayer.mediacodec.u uVarS0 = S0();
        if (uVarS0 != null) {
            uVarS0.i(this.f54719f4);
        }
        if (this.f54734u4) {
            i10 = m0Var.f48335w;
            integer = m0Var.f48336x;
        } else {
            mediaFormat.getClass();
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i10 = integer2;
        }
        float f10 = m0Var.C;
        int i11 = m0Var.B;
        if (i11 == 90 || i11 == 270) {
            f10 = 1.0f / f10;
            int i12 = integer;
            integer = i10;
            i10 = i12;
        }
        this.f54731r4 = new b5(i10, integer, f10);
        VideoSink videoSink = this.X3;
        if (videoSink == null || !this.A4) {
            this.M3.o(m0Var.A);
        } else {
            m0.b bVarB = m0Var.b();
            bVarB.H0(i10);
            bVarB.i0(integer);
            bVarB.v0(f10);
            A2(videoSink, 1, bVarB.Q(), this.Z3);
            this.Z3 = 2;
        }
        this.A4 = false;
    }

    @Override // androidx.media3.exoplayer.h5
    public void F() {
        VideoSink videoSink = this.X3;
        if (videoSink == null) {
            this.M3.a();
            return;
        }
        int i10 = this.Z3;
        if (i10 == 0 || i10 == 1) {
            this.Z3 = 0;
        } else {
            videoSink.n();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected MediaCodecDecoderException F0(Throwable th, @androidx.annotation.q0 androidx.media3.exoplayer.mediacodec.w wVar) {
        return new MediaCodecVideoDecoderException(th, wVar, this.f54715b4);
    }

    @x0(35)
    protected void F2(androidx.media3.exoplayer.mediacodec.u uVar) {
        uVar.j();
    }

    protected void F3(int i10, int i11) {
        androidx.media3.exoplayer.e eVar = this.f52187d3;
        eVar.f51815h += i10;
        int i12 = i10 + i11;
        eVar.f51814g += i12;
        this.f54722i4 += i12;
        int i13 = this.f54723j4 + i12;
        this.f54723j4 = i13;
        eVar.f51816i = Math.max(i13, eVar.f51816i);
        int i14 = this.K3;
        if (i14 <= 0 || this.f54722i4 < i14) {
            return;
        }
        Y2();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    @androidx.annotation.i
    protected void G1(long j10) {
        super.G1(j10);
        if (this.f54734u4) {
            return;
        }
        this.f54724k4--;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void H1() {
        VideoSink videoSink = this.X3;
        if (videoSink != null) {
            videoSink.l();
            if (this.f54738y4 == -9223372036854775807L) {
                this.f54738y4 = h1();
            }
            this.X3.y(K2());
        } else {
            this.M3.k(2);
        }
        this.A4 = true;
        f3();
    }

    protected void H2(androidx.media3.exoplayer.mediacodec.u uVar, int i10, long j10) {
        Trace.beginSection("dropVideoBuffer");
        uVar.releaseOutputBuffer(i10, false);
        Trace.endSection();
        F3(0, 1);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    @androidx.annotation.i
    protected void I1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        ByteBuffer byteBuffer;
        if (this.O3 != null) {
            androidx.media3.exoplayer.mediacodec.w wVarU0 = U0();
            wVarU0.getClass();
            if (wVarU0.f52340b.equals("video/av01") && decoderInputBuffer.l() && (byteBuffer = decoderInputBuffer.f50212d) != null) {
                this.O3.c(byteBuffer);
            }
        }
        this.B4 = 0;
        int iT0 = T0(decoderInputBuffer);
        if ((Build.VERSION.SDK_INT < 34 || (iT0 & 32) == 0) && !this.f54734u4) {
            this.f54724k4++;
        }
    }

    protected void I3(long j10) {
        this.f52187d3.a(j10);
        this.f54728o4 += j10;
        this.f54729p4++;
    }

    @androidx.media3.common.util.u
    protected void J2() {
        this.M3.c();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean K1(long j10, long j11, @androidx.annotation.q0 androidx.media3.exoplayer.mediacodec.u uVar, @androidx.annotation.q0 ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, androidx.media3.common.m0 m0Var) throws ExoPlaybackException {
        uVar.getClass();
        long jG1 = j12 - g1();
        G3(j12);
        VideoSink videoSink = this.X3;
        if (videoSink != null) {
            if (!z10 || z11) {
                return videoSink.x(j12, new b(uVar, i10, jG1));
            }
            B3(uVar, i10, jG1);
            return true;
        }
        long j13 = j12;
        int iD = this.M3.d(j13, j10, j11, h1(), z10, z11, this.N3);
        w wVar = this.Q3;
        if (wVar != null && iD != 5 && iD != 4) {
            wVar.b(j13, this.N3.f());
        }
        if (iD != 5) {
            j13 = -9223372036854775807L;
        }
        this.C4 = j13;
        if (iD == 0) {
            long jNanoTime = V().nanoTime();
            g3(jG1, jNanoTime, m0Var);
            o3(uVar, i10, jG1, jNanoTime);
            I3(this.N3.f());
            return true;
        }
        if (iD == 1) {
            k3(uVar, i10, jG1, m0Var);
            return true;
        }
        if (iD == 2) {
            H2(uVar, i10, jG1);
            I3(this.N3.f());
            return true;
        }
        if (iD == 3) {
            B3(uVar, i10, jG1);
            I3(this.N3.f());
            return true;
        }
        if (iD == 4 || iD == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(iD));
    }

    protected long K2() {
        return -this.f54738y4;
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean L(long j10) {
        if (b1() == -9223372036854775807L || j10 < this.f54726m4) {
            return false;
        }
        long jE1 = e1();
        return jE1 == -9223372036854775807L || j10 > jE1;
    }

    @Override // androidx.media3.exoplayer.video.v.c
    public boolean M(long j10, long j11, long j12, boolean z10, boolean z11) throws ExoPlaybackException {
        if (this.X3 != null && this.I3) {
            j11 -= K2();
        }
        return v3(j10, j12, z10) && X2(j11, z11);
    }

    protected e N2(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var, androidx.media3.common.m0[] m0VarArr) {
        int iL2;
        int iMax = m0Var.f48335w;
        int iMax2 = m0Var.f48336x;
        int iP2 = P2(wVar, m0Var);
        if (m0VarArr.length == 1) {
            if (iP2 != -1 && (iL2 = L2(wVar, m0Var)) != -1) {
                iP2 = Math.min((int) (iP2 * K4), iL2);
            }
            return new e(iMax, iMax2, iP2);
        }
        int length = m0VarArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            androidx.media3.common.m0 m0VarQ = m0VarArr[i10];
            if (m0Var.F != null && m0VarQ.F == null) {
                m0.b bVarB = m0VarQ.b();
                bVarB.W(m0Var.F);
                m0VarQ = bVarB.Q();
            }
            if (wVar.e(m0Var, m0VarQ).f51874d != 0) {
                int i11 = m0VarQ.f48335w;
                z10 |= i11 == -1 || m0VarQ.f48336x == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, m0VarQ.f48336x);
                iP2 = Math.max(iP2, P2(wVar, m0VarQ));
            }
        }
        if (z10) {
            androidx.media3.common.util.c0.n("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointM2 = M2(wVar, m0Var);
            if (pointM2 != null) {
                iMax = Math.max(iMax, pointM2.x);
                iMax2 = Math.max(iMax2, pointM2.y);
                m0.b bVarB2 = m0Var.b();
                bVarB2.H0(iMax);
                bVarB2.i0(iMax2);
                iP2 = Math.max(iP2, L2(wVar, bVarB2.Q()));
                androidx.media3.common.util.c0.n("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new e(iMax, iMax2, iP2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void P1() {
        VideoSink videoSink = this.X3;
        if (videoSink != null) {
            videoSink.l();
        } else if (c1() != -9223372036854775807L) {
            this.C4 = c1();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.h5
    public void R(float f10, float f11) throws ExoPlaybackException {
        super.R(f10, f11);
        VideoSink videoSink = this.X3;
        if (videoSink != null) {
            videoSink.r(f10);
        } else {
            this.M3.q(f10);
        }
        w wVar = this.Q3;
        if (wVar != null) {
            wVar.e(f10);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    @androidx.annotation.i
    protected void R1() {
        super.R1();
        this.R3.clear();
        this.f54724k4 = 0;
        this.B4 = 0;
        this.f54727n4 = false;
        this.C4 = -9223372036854775807L;
        androidx.media3.exoplayer.video.a aVar = this.O3;
        if (aVar != null) {
            aVar.d();
        }
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat R2(androidx.media3.common.m0 m0Var, String str, e eVar, float f10, boolean z10, int i10) {
        Pair pairZ;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", m0Var.f48335w);
        mediaFormat.setInteger("height", m0Var.f48336x);
        androidx.media3.common.util.g0.y(mediaFormat, m0Var.f48331s);
        androidx.media3.common.util.g0.s(mediaFormat, "frame-rate", m0Var.A);
        androidx.media3.common.util.g0.t(mediaFormat, "rotation-degrees", m0Var.B);
        androidx.media3.common.util.g0.r(mediaFormat, m0Var.F);
        if ("video/dolby-vision".equals(m0Var.f48328p) && (pairZ = androidx.media3.common.util.m.z(m0Var)) != null) {
            androidx.media3.common.util.g0.t(mediaFormat, "profile", ((Integer) pairZ.first).intValue());
        }
        mediaFormat.setInteger("max-width", eVar.f54760a);
        mediaFormat.setInteger("max-height", eVar.f54761b);
        androidx.media3.common.util.g0.t(mediaFormat, "max-input-size", eVar.f54762c);
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i10);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f54733t4));
        }
        w0(mediaFormat);
        return mediaFormat;
    }

    @androidx.annotation.q0
    protected Surface S2() {
        return this.f54715b4;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int T0(DecoderInputBuffer decoderInputBuffer) {
        n5 n5Var;
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.S3 || (((n5Var = this.f54725l4) != null && n5Var.f52389h) || this.f54734u4)) && V2(decoderInputBuffer) && !W2(decoderInputBuffer)) ? 32 : 0;
        }
        return 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected float X0(float f10, androidx.media3.common.m0 m0Var, androidx.media3.common.m0[] m0VarArr) {
        androidx.media3.exoplayer.mediacodec.w wVarU0;
        float fMax = -1.0f;
        for (androidx.media3.common.m0 m0Var2 : m0VarArr) {
            float f11 = m0Var2.A;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        float f12 = fMax == -1.0f ? -1.0f : fMax * f10;
        if (this.f54725l4 == null || (wVarU0 = U0()) == null) {
            return f12;
        }
        float fI = wVarU0.i(m0Var.f48335w, m0Var.f48336x);
        return f12 != -1.0f ? Math.max(f12, fI) : fI;
    }

    protected boolean X2(long j10, boolean z10) throws ExoPlaybackException {
        int iT0 = t0(j10);
        if (iT0 == 0) {
            return false;
        }
        this.f54726m4 = j10;
        if (z10) {
            androidx.media3.exoplayer.e eVar = this.f52187d3;
            int i10 = eVar.f51811d + iT0;
            eVar.f51811d = i10;
            eVar.f51813f += this.f54724k4;
            eVar.f51811d = this.R3.size() + i10;
        } else {
            this.f52187d3.f51817j++;
            F3(this.R3.size() + iT0, this.f54724k4);
        }
        P0();
        VideoSink videoSink = this.X3;
        if (videoSink != null) {
            videoSink.B(false);
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected List<androidx.media3.exoplayer.mediacodec.w> Z0(androidx.media3.exoplayer.mediacodec.h0 h0Var, androidx.media3.common.m0 m0Var, boolean z10) throws MediaCodecUtil.DecoderQueryException {
        Context context = this.H3;
        return MediaCodecUtil.r(context, O2(context, h0Var, m0Var, z10, this.f54734u4), m0Var);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected long a1(long j10, long j11, boolean z10) {
        if (!this.T3 || !z10) {
            return super.a1(j10, j11, z10);
        }
        if (getState() != 2) {
            if (isReady() || b()) {
                return 1000000L;
            }
        } else if (this.C4 != -9223372036854775807L && this.X3 == null) {
            if (b()) {
                return Math.max(10000L, (long) (((this.C4 - j10) / i1()) / 2.0f));
            }
            try {
                if (this.M3.d(this.C4, j10, j11, h1(), false, false, this.N3) != 5) {
                    return 0L;
                }
                return Math.max(0L, ((r1.N1(V().elapsedRealtime()) - j11) + this.N3.f()) - 25000);
            } catch (ExoPlaybackException unused) {
                androidx.media3.common.util.c0.n("MediaCodecVideoRenderer", "Error while evaluating frame release action");
            }
        }
        return 10000L;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.h5
    public boolean b() {
        if (!super.b()) {
            return false;
        }
        VideoSink videoSink = this.X3;
        return videoSink == null || videoSink.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean d2(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        boolean z10 = false;
        if (!W2(decoderInputBuffer)) {
            boolean zV2 = V2(decoderInputBuffer);
            w wVar = this.Q3;
            if (wVar != null) {
                long jC = wVar.c(decoderInputBuffer.f50214f);
                boolean z11 = jC != -9223372036854775807L && jC < this.P3;
                if ((zV2 || z11) && !decoderInputBuffer.i()) {
                    if (!decoderInputBuffer.n()) {
                        if (this.O3 != null) {
                            androidx.media3.exoplayer.mediacodec.w wVarU0 = U0();
                            wVarU0.getClass();
                            if (wVarU0.f52340b.equals("video/av01") && (byteBuffer = decoderInputBuffer.f50212d) != null) {
                                boolean z12 = zV2 || this.B4 <= 0;
                                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                                byteBufferAsReadOnlyBuffer.flip();
                                int iE = this.O3.e(byteBufferAsReadOnlyBuffer, z12);
                                if (iE == 0) {
                                    decoderInputBuffer.f();
                                } else if (iE != byteBufferAsReadOnlyBuffer.limit()) {
                                    e eVar = this.U3;
                                    eVar.getClass();
                                    if (eVar.f54762c + iE < byteBufferAsReadOnlyBuffer.capacity() && !decoderInputBuffer.s()) {
                                        ByteBuffer byteBuffer2 = decoderInputBuffer.f50212d;
                                        byteBuffer2.getClass();
                                        byteBuffer2.position(iE);
                                    }
                                }
                            }
                        }
                        if (z10) {
                            if (zV2) {
                                this.f52187d3.f51811d++;
                                return z10;
                            }
                            this.R3.add(Long.valueOf(decoderInputBuffer.f50214f));
                            this.B4++;
                        }
                        return z10;
                    }
                    decoderInputBuffer.f();
                    z10 = true;
                    if (z10) {
                    }
                    return z10;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean e2() {
        boolean z10;
        androidx.media3.common.m0 m0VarV0 = V0();
        long j10 = this.f54739z4;
        if (j10 != -9223372036854775807L) {
            z10 = j1() + (j10 + 1) > Long.MAX_VALUE - (g1() + this.f54739z4);
        }
        n5 n5Var = this.f54725l4;
        return n5Var == null || !n5Var.f52387f || this.f54727n4 || this.f54734u4 || (m0VarV0 != null && m0VarV0.f48330r > 0) || z10 || c1() != -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.h5
    @androidx.annotation.i
    public void f(long j10, long j11) throws ExoPlaybackException {
        VideoSink videoSink = this.X3;
        if (videoSink != null) {
            try {
                videoSink.f(j10, j11);
            } catch (VideoSink.VideoSinkException e10) {
                throw T(e10, e10.f54636a, 7001);
            }
        }
        super.f(j10, j11);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected u.a f1(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 MediaCrypto mediaCrypto, float f10) {
        String str = wVar.f52341c;
        e eVarN2 = N2(wVar, m0Var, c0());
        this.U3 = eVarN2;
        MediaFormat mediaFormatR2 = R2(m0Var, str, eVarN2, f10, this.L3, this.f54734u4 ? this.f54735v4 : 0);
        Surface surfaceT2 = T2(wVar);
        e3(mediaFormatR2);
        return u.a.b(wVar, mediaFormatR2, m0Var, surfaceT2, mediaCrypto);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected boolean f2(androidx.media3.exoplayer.mediacodec.w wVar) {
        return U2(wVar);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void g0() {
        this.f54732s4 = null;
        this.f54739z4 = -9223372036854775807L;
        f3();
        this.f54718e4 = false;
        this.f54736w4 = null;
        this.f54727n4 = true;
        this.C4 = -9223372036854775807L;
        try {
            super.g0();
        } finally {
            this.J3.n(this.f52187d3);
            this.J3.v(b5.f47838h);
        }
    }

    @Override // androidx.media3.exoplayer.h5, androidx.media3.exoplayer.i5
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void h0(boolean z10, boolean z11) throws ExoPlaybackException {
        super.h0(z10, z11);
        boolean z12 = W().f52113b;
        com.google.common.base.j0.g0((z12 && this.f54735v4 == 0) ? false : true);
        if (this.f54734u4 != z12) {
            this.f54734u4 = z12;
            O1();
        }
        this.J3.p(this.f52187d3);
        if (!this.Y3) {
            if (this.f54714a4 != null && this.X3 == null) {
                m mVarD2 = D2(this.H3, this.M3);
                mVarD2.f0(1);
                this.X3 = mVarD2.M(0);
            }
            this.Y3 = true;
        }
        if (this.X3 == null) {
            this.M3.n(V());
            this.M3.k(!z11 ? 1 : 0);
        } else {
            C2();
            this.Z3 = !z11 ? 1 : 0;
            M0();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected final boolean h2() {
        androidx.media3.exoplayer.mediacodec.w wVarU0 = U0();
        if (this.X3 == null || wVarU0 == null || !(wVarU0.f52339a.equals("c2.mtk.avc.decoder") || wVarU0.f52339a.equals("c2.mtk.hevc.decoder"))) {
            return super.h2();
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.b
    protected void i0() {
    }

    protected void i3(long j10) throws ExoPlaybackException {
        q2(j10);
        b3(this.f54731r4);
        this.f52187d3.f51812e++;
        Z2();
        G1(j10);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.h5
    public boolean isReady() {
        boolean zV1 = v1();
        VideoSink videoSink = this.X3;
        if (videoSink != null) {
            return videoSink.z(zV1);
        }
        if (zV1 && (S0() == null || this.f54734u4)) {
            return true;
        }
        return this.M3.e(zV1);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void j0(long j10, boolean z10, boolean z11) throws ExoPlaybackException {
        VideoSink videoSink = this.X3;
        if (videoSink != null && !z10) {
            videoSink.B(true);
        }
        if (z11) {
            this.f54726m4 = j10;
        }
        super.j0(j10, z10, z11);
        if (this.X3 == null) {
            this.M3.l();
        }
        w wVar = this.Q3;
        if (wVar != null) {
            wVar.d();
        }
        if (z10) {
            VideoSink videoSink2 = this.X3;
            if (videoSink2 != null) {
                videoSink2.C(false);
            } else {
                this.M3.f(false);
            }
        }
        f3();
        this.f54723j4 = 0;
        this.C4 = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.b
    protected void k0() {
        VideoSink videoSink = this.X3;
        if (videoSink == null || !this.I3) {
            return;
        }
        videoSink.release();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected int k2(androidx.media3.exoplayer.mediacodec.h0 h0Var, androidx.media3.common.m0 m0Var) throws MediaCodecUtil.DecoderQueryException {
        return D3(this.H3, h0Var, m0Var);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    @TargetApi(29)
    protected void l1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (this.W3) {
            ByteBuffer byteBuffer = decoderInputBuffer.f50215g;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4) {
                    if (b12 == 0 || b12 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        androidx.media3.exoplayer.mediacodec.u uVarS0 = S0();
                        uVarS0.getClass();
                        p3(uVarS0, bArr);
                    }
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void m0() {
        try {
            super.m0();
        } finally {
            this.Y3 = false;
            this.f54738y4 = -9223372036854775807L;
            this.C4 = -9223372036854775807L;
            l3();
        }
    }

    @Deprecated
    protected void m3(androidx.media3.exoplayer.mediacodec.u uVar, int i10, long j10) {
        Trace.beginSection("releaseOutputBuffer");
        uVar.releaseOutputBuffer(i10, true);
        Trace.endSection();
        this.f52187d3.f51812e++;
        this.f54723j4 = 0;
        if (this.X3 == null) {
            b3(this.f54731r4);
            Z2();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void n0() {
        this.f54722i4 = 0;
        this.f54721h4 = V().elapsedRealtime();
        this.f54728o4 = 0L;
        this.f54729p4 = 0;
        VideoSink videoSink = this.X3;
        if (videoSink != null) {
            videoSink.s();
        } else {
            this.M3.i();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b, androidx.media3.exoplayer.e5.b
    public void o(int i10, @androidx.annotation.q0 Object obj) throws ExoPlaybackException {
        if (i10 == 1) {
            q3(obj);
            return;
        }
        if (i10 == 7) {
            obj.getClass();
            u uVar = (u) obj;
            this.f54737x4 = uVar;
            VideoSink videoSink = this.X3;
            if (videoSink != null) {
                videoSink.h(uVar);
                return;
            }
            return;
        }
        if (i10 == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.f54735v4 != iIntValue) {
                this.f54735v4 = iIntValue;
                if (this.f54734u4) {
                    O1();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 4) {
            obj.getClass();
            this.f54719f4 = ((Integer) obj).intValue();
            androidx.media3.exoplayer.mediacodec.u uVarS0 = S0();
            if (uVarS0 != null) {
                uVarS0.i(this.f54719f4);
                return;
            }
            return;
        }
        if (i10 == 5) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.f54720g4 = iIntValue2;
            VideoSink videoSink2 = this.X3;
            if (videoSink2 != null) {
                videoSink2.t(iIntValue2);
                return;
            } else {
                this.M3.m(iIntValue2);
                return;
            }
        }
        if (i10 == 13) {
            obj.getClass();
            t3((List) obj);
            return;
        }
        if (i10 == 14) {
            obj.getClass();
            v0 v0Var = (v0) obj;
            if (v0Var.c() == 0 || v0Var.b() == 0) {
                return;
            }
            this.f54717d4 = v0Var;
            VideoSink videoSink3 = this.X3;
            if (videoSink3 != null) {
                Surface surface = this.f54715b4;
                surface.getClass();
                videoSink3.o(surface, v0Var);
                return;
            }
            return;
        }
        switch (i10) {
            case 16:
                obj.getClass();
                this.f54733t4 = ((Integer) obj).intValue();
                E3();
                break;
            case 17:
                Surface surface2 = this.f54715b4;
                q3(null);
                obj.getClass();
                ((k) obj).o(1, surface2);
                break;
            case 18:
                n5 n5Var = this.f54725l4;
                boolean z10 = n5Var != null && n5Var.f52385d;
                n5 n5Var2 = (n5) obj;
                this.f54725l4 = n5Var2;
                if (z10 != (n5Var2 != null && n5Var2.f52385d)) {
                    m2();
                }
                break;
            default:
                super.o(i10, obj);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void o0() {
        Y2();
        a3();
        VideoSink videoSink = this.X3;
        if (videoSink != null) {
            videoSink.p();
        } else {
            this.M3.j();
        }
        w wVar = this.Q3;
        if (wVar != null) {
            wVar.d();
        }
    }

    protected void o3(androidx.media3.exoplayer.mediacodec.u uVar, int i10, long j10, long j11) {
        Trace.beginSection("releaseOutputBuffer");
        uVar.e(i10, j11);
        Trace.endSection();
        this.f52187d3.f51812e++;
        this.f54723j4 = 0;
        if (this.X3 == null) {
            b3(this.f54731r4);
            Z2();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.b
    protected void p0(androidx.media3.common.m0[] m0VarArr, long j10, long j11, s0.b bVar) throws ExoPlaybackException {
        super.p0(m0VarArr, j10, j11, bVar);
        H3(bVar);
        w wVar = this.Q3;
        if (wVar != null) {
            wVar.d();
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void q0(o4 o4Var) {
        s0.b bVarA0 = a0();
        if (bVarA0 != null) {
            H3(bVarA0);
        }
    }

    @Override // androidx.media3.exoplayer.video.v.c
    public boolean r(long j10, long j11) {
        return x3(j10, j11);
    }

    protected void s3(androidx.media3.exoplayer.mediacodec.u uVar, Surface surface) {
        uVar.l(surface);
    }

    public void t3(List<androidx.media3.common.f0> list) {
        if (list.equals(z4.f49490h)) {
            VideoSink videoSink = this.X3;
            if (videoSink == null || !videoSink.b0()) {
                return;
            }
            this.X3.e();
            return;
        }
        this.f54714a4 = list;
        VideoSink videoSink2 = this.X3;
        if (videoSink2 != null) {
            videoSink2.q(list);
        }
    }

    protected boolean v3(long j10, long j11, boolean z10) {
        return j10 < O4 && !z10;
    }

    protected boolean w3(long j10, long j11, boolean z10) {
        return j10 < N4 && !z10;
    }

    @Override // androidx.media3.exoplayer.video.v.c
    public boolean x(long j10, long j11, boolean z10) {
        return w3(j10, j11, z10);
    }

    protected boolean x3(long j10, long j11) {
        return j10 < N4 && j11 > P4;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    @androidx.annotation.i
    protected boolean y1(androidx.media3.common.m0 m0Var) throws ExoPlaybackException {
        VideoSink videoSink = this.X3;
        if (videoSink == null || videoSink.b0()) {
            return true;
        }
        try {
            return this.X3.m(m0Var);
        } catch (VideoSink.VideoSinkException e10) {
            throw T(e10, m0Var, 7000);
        }
    }

    protected boolean y3() {
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected androidx.media3.exoplayer.f z0(androidx.media3.exoplayer.mediacodec.w wVar, androidx.media3.common.m0 m0Var, androidx.media3.common.m0 m0Var2, boolean z10) {
        androidx.media3.exoplayer.f fVarE = wVar.e(m0Var, m0Var2);
        int i10 = fVarE.f51875e;
        e eVar = this.U3;
        eVar.getClass();
        if (m0Var2.f48335w > eVar.f54760a || m0Var2.f48336x > eVar.f54761b) {
            i10 |= 256;
        }
        if (P2(wVar, m0Var2) > eVar.f54762c) {
            i10 |= 64;
        }
        if (u3(wVar, m0Var, m0Var2, z10)) {
            i10 |= 65536;
        }
        int i11 = i10;
        return new androidx.media3.exoplayer.f(wVar.f52339a, m0Var, m0Var2, i11 != 0 ? 0 : fVarE.f51874d, i11);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    protected void z1(Exception exc) {
        androidx.media3.common.util.c0.e("MediaCodecVideoRenderer", "Video codec error", exc);
        this.J3.t(exc);
    }

    protected boolean z3(androidx.media3.exoplayer.mediacodec.w wVar) {
        return Build.VERSION.SDK_INT >= 35 && wVar.f52349k;
    }

    @Deprecated
    public k(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var, long j10) {
        d dVar = new d(context);
        dVar.A(h0Var);
        dVar.s(j10);
        this(dVar);
    }

    @Deprecated
    public k(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var, long j10, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 r0 r0Var, int i10) {
        d dVar = new d(context);
        dVar.A(h0Var);
        dVar.s(j10);
        dVar.x(handler);
        dVar.y(r0Var);
        dVar.z(i10);
        this(dVar);
    }

    @Deprecated
    public k(Context context, androidx.media3.exoplayer.mediacodec.h0 h0Var, long j10, boolean z10, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 r0 r0Var, int i10) {
        d dVar = new d(context);
        dVar.A(h0Var);
        dVar.s(j10);
        dVar.v(z10);
        dVar.x(handler);
        dVar.y(r0Var);
        dVar.z(i10);
        this(dVar);
    }

    @Deprecated
    public k(Context context, u.b bVar, androidx.media3.exoplayer.mediacodec.h0 h0Var, long j10, boolean z10, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 r0 r0Var, int i10) {
        d dVar = new d(context);
        dVar.A(h0Var);
        dVar.u(bVar);
        dVar.s(j10);
        dVar.v(z10);
        dVar.x(handler);
        dVar.y(r0Var);
        dVar.z(i10);
        this(dVar);
    }

    @Deprecated
    public k(Context context, u.b bVar, androidx.media3.exoplayer.mediacodec.h0 h0Var, long j10, boolean z10, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 r0 r0Var, int i10, float f10) {
        d dVar = new d(context);
        dVar.A(h0Var);
        dVar.u(bVar);
        dVar.s(j10);
        dVar.v(z10);
        dVar.x(handler);
        dVar.y(r0Var);
        dVar.z(i10);
        dVar.t(f10);
        this(dVar);
    }

    @Deprecated
    public k(Context context, u.b bVar, androidx.media3.exoplayer.mediacodec.h0 h0Var, long j10, boolean z10, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 r0 r0Var, int i10, float f10, @androidx.annotation.q0 VideoSink videoSink) {
        d dVar = new d(context);
        dVar.A(h0Var);
        dVar.u(bVar);
        dVar.s(j10);
        dVar.v(z10);
        dVar.x(handler);
        dVar.y(r0Var);
        dVar.z(i10);
        dVar.t(f10);
        dVar.B(videoSink);
        this(dVar);
    }

    protected k(d dVar) {
        super(dVar.f54745a.getApplicationContext(), 2, dVar.f54748d, dVar.f54747c, dVar.f54750f, dVar.f54754j);
        Context applicationContext = dVar.f54745a.getApplicationContext();
        this.H3 = applicationContext;
        this.K3 = dVar.f54753i;
        this.X3 = dVar.f54755k;
        this.J3 = new r0.a(dVar.f54751g, dVar.f54752h);
        this.I3 = this.X3 == null;
        this.M3 = new v(applicationContext, this, dVar.f54749e);
        this.N3 = new v.b();
        this.L3 = G2();
        this.f54717d4 = v0.f49064c;
        this.f54719f4 = 1;
        this.f54720g4 = 0;
        this.f54731r4 = b5.f47838h;
        this.f54735v4 = 0;
        this.f54732s4 = null;
        this.f54733t4 = -1000;
        this.f54738y4 = -9223372036854775807L;
        this.f54739z4 = -9223372036854775807L;
        this.O3 = dVar.f54756l ? new androidx.media3.exoplayer.video.a() : null;
        this.R3 = new PriorityQueue<>();
        if (dVar.f54757m != -9223372036854775807L) {
            this.P3 = -dVar.f54757m;
            this.Q3 = new w(1.0f);
        } else {
            this.P3 = -9223372036854775807L;
            this.Q3 = null;
        }
        this.S3 = dVar.f54758n;
        this.T3 = dVar.f54759o;
        this.C4 = -9223372036854775807L;
        this.f54725l4 = null;
    }
}