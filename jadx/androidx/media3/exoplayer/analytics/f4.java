package androidx.media3.exoplayer.analytics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.b5;
import androidx.media3.common.m0;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.x4;
import androidx.media3.common.z0;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.UdpDataSource;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.analytics.b;
import androidx.media3.exoplayer.analytics.g4;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.source.s0;
import com.google.common.collect.k6;
import com.google.common.collect.mb;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MediaMetricsListener.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@androidx.annotation.x0(31)
public final class f4 implements androidx.media3.exoplayer.analytics.b, g4.a {

    @androidx.annotation.q0
    private PlaybackException C0;

    @androidx.annotation.q0
    private b D0;

    @androidx.annotation.q0
    private b E0;

    @androidx.annotation.q0
    private b F0;

    @androidx.annotation.q0
    private androidx.media3.common.m0 G0;

    @androidx.annotation.q0
    private androidx.media3.common.m0 H0;

    @androidx.annotation.q0
    private androidx.media3.common.m0 I0;
    private boolean J0;
    private int K0;
    private boolean L0;
    private int M0;
    private int N0;
    private int O0;
    private boolean P0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final Context f50459o0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final g4 f50461q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final PlaybackSession f50462r0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    @androidx.annotation.q0
    private String f50468x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    @androidx.annotation.q0
    private PlaybackMetrics.Builder f50469y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f50470z0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final Executor f50460p0 = androidx.media3.common.util.c.a();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final o4.d f50464t0 = new o4.d();

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final o4.b f50465u0 = new o4.b();

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final HashMap<String, Long> f50467w0 = new HashMap<>();

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final HashMap<String, Long> f50466v0 = new HashMap<>();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final long f50463s0 = SystemClock.elapsedRealtime();
    private int A0 = 0;
    private int B0 = 0;

    /* JADX INFO: compiled from: MediaMetricsListener.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f50471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f50472b;

        public a(int i10, int i11) {
            this.f50471a = i10;
            this.f50472b = i11;
        }
    }

    /* JADX INFO: compiled from: MediaMetricsListener.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.m0 f50473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f50474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f50475c;

        public b(androidx.media3.common.m0 m0Var, int i10, String str) {
            this.f50473a = m0Var;
            this.f50474b = i10;
            this.f50475c = str;
        }
    }

    private f4(Context context, PlaybackSession playbackSession) {
        this.f50459o0 = context.getApplicationContext();
        this.f50462r0 = playbackSession;
        y1 y1Var = new y1();
        this.f50461q0 = y1Var;
        y1Var.b(this);
    }

    @xc.e(expression = {"#1"}, result = true)
    private boolean K0(@androidx.annotation.q0 b bVar) {
        return bVar != null && bVar.f50475c.equals(this.f50461q0.d());
    }

    @androidx.annotation.q0
    public static f4 L0(Context context) {
        MediaMetricsManager mediaMetricsManagerA = a3.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new f4(context, b3.a(mediaMetricsManagerA));
    }

    private void M0() {
        PlaybackMetrics.Builder builder = this.f50469y0;
        if (builder != null && this.P0) {
            c3.a(builder, this.O0);
            d3.a(this.f50469y0, this.M0);
            e3.a(this.f50469y0, this.N0);
            Long l10 = this.f50466v0.get(this.f50468x0);
            f3.a(this.f50469y0, l10 == null ? 0L : l10.longValue());
            Long l11 = this.f50467w0.get(this.f50468x0);
            this.f50469y0.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.f50469y0.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.f50469y0.build();
            this.f50460p0.execute(new Runnable() { // from class: androidx.media3.exoplayer.analytics.d4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f50441a.f50462r0.reportPlaybackMetrics(playbackMetricsBuild);
                }
            });
        }
        this.f50469y0 = null;
        this.f50468x0 = null;
        this.O0 = 0;
        this.M0 = 0;
        this.N0 = 0;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.P0 = false;
    }

    @SuppressLint({"SwitchIntDef"})
    private static int N0(int i10) {
        switch (androidx.media3.common.util.r1.y0(i10)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    @androidx.annotation.q0
    private static DrmInitData O0(k6<x4.a> k6Var) {
        DrmInitData drmInitData;
        mb<x4.a> it = k6Var.iterator();
        while (it.hasNext()) {
            x4.a next = it.next();
            for (int i10 = 0; i10 < next.f49183a; i10++) {
                if (next.l(i10) && (drmInitData = next.e(i10).f48332t) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    private static int P0(DrmInitData drmInitData) {
        for (int i10 = 0; i10 < drmInitData.f47514d; i10++) {
            UUID uuid = drmInitData.k(i10).f47516b;
            if (uuid.equals(androidx.media3.common.z.f49306v2)) {
                return 3;
            }
            if (uuid.equals(androidx.media3.common.z.f49311w2)) {
                return 2;
            }
            if (uuid.equals(androidx.media3.common.z.f49301u2)) {
                return 6;
            }
        }
        return 1;
    }

    private static a Q0(PlaybackException playbackException, Context context, boolean z10) {
        int i10;
        boolean z11;
        if (playbackException.f47555a == 1001) {
            return new a(20, 0);
        }
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            z11 = exoPlaybackException.P2 == 1;
            i10 = exoPlaybackException.T2;
        } else {
            i10 = 0;
            z11 = false;
        }
        Throwable cause = playbackException.getCause();
        cause.getClass();
        if (!(cause instanceof IOException)) {
            if (z11 && (i10 == 0 || i10 == 1)) {
                return new a(35, 0);
            }
            if (z11 && i10 == 3) {
                return new a(15, 0);
            }
            if (z11 && i10 == 2) {
                return new a(23, 0);
            }
            if (cause instanceof MediaCodecRenderer.DecoderInitializationException) {
                return new a(13, androidx.media3.common.util.r1.z0(((MediaCodecRenderer.DecoderInitializationException) cause).f52218d));
            }
            if (cause instanceof MediaCodecDecoderException) {
                return new a(14, ((MediaCodecDecoderException) cause).f52170c);
            }
            if (cause instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (cause instanceof AudioSink.InitializationException) {
                return new a(17, ((AudioSink.InitializationException) cause).f50783a);
            }
            if (cause instanceof AudioSink.WriteException) {
                return new a(18, ((AudioSink.WriteException) cause).f50788a);
            }
            if (!(cause instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
            return new a(N0(errorCode), errorCode);
        }
        if (cause instanceof HttpDataSource.InvalidResponseCodeException) {
            return new a(5, ((HttpDataSource.InvalidResponseCodeException) cause).f49801h);
        }
        if ((cause instanceof HttpDataSource.InvalidContentTypeException) || (cause instanceof ParserException)) {
            return new a(z10 ? 10 : 11, 0);
        }
        boolean z12 = cause instanceof HttpDataSource.HttpDataSourceException;
        if (z12 || (cause instanceof UdpDataSource.UdpDataSourceException)) {
            if (androidx.media3.common.util.i0.e(context).g() == 1) {
                return new a(3, 0);
            }
            Throwable cause2 = cause.getCause();
            return cause2 instanceof UnknownHostException ? new a(6, 0) : cause2 instanceof SocketTimeoutException ? new a(7, 0) : (z12 && ((HttpDataSource.HttpDataSourceException) cause).f49799d == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (playbackException.f47555a == 1002) {
            return new a(21, 0);
        }
        if (cause instanceof DrmSession.DrmSessionException) {
            Throwable cause3 = cause.getCause();
            cause3.getClass();
            if (!(cause3 instanceof MediaDrm.MediaDrmStateException)) {
                return cause3 instanceof MediaDrmResetException ? new a(27, 0) : cause3 instanceof NotProvisionedException ? new a(24, 0) : cause3 instanceof DeniedByServerException ? new a(29, 0) : cause3 instanceof UnsupportedDrmException ? new a(23, 0) : cause3 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new a(28, 0) : new a(30, 0);
            }
            int iZ0 = androidx.media3.common.util.r1.z0(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
            return new a(N0(iZ0), iZ0);
        }
        if (!(cause instanceof FileDataSource.FileDataSourceException) || !(cause.getCause() instanceof FileNotFoundException)) {
            return new a(9, 0);
        }
        Throwable cause4 = cause.getCause();
        cause4.getClass();
        Throwable cause5 = cause4.getCause();
        return ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
    }

    private static Pair<String, String> R0(String str) {
        String[] strArrZ2 = androidx.media3.common.util.r1.z2(str, "-");
        return Pair.create(strArrZ2[0], strArrZ2.length >= 2 ? strArrZ2[1] : null);
    }

    private static int T0(Context context) {
        switch (androidx.media3.common.util.i0.e(context).g()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    private static int U0(androidx.media3.common.z0 z0Var) {
        z0.h hVar = z0Var.f49337b;
        if (hVar == null) {
            return 0;
        }
        int iI1 = androidx.media3.common.util.r1.i1(hVar.f49438a, hVar.f49439b);
        if (iI1 == 0) {
            return 3;
        }
        if (iI1 != 1) {
            return iI1 != 2 ? 1 : 4;
        }
        return 5;
    }

    private static int V0(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 1 : 4;
        }
        return 3;
    }

    private void W0(b.c cVar) {
        for (int i10 = 0; i10 < cVar.e(); i10++) {
            int iC = cVar.c(i10);
            b.C0437b c0437bD = cVar.d(iC);
            if (iC == 0) {
                this.f50461q0.g(c0437bD);
            } else if (iC == 11) {
                this.f50461q0.c(c0437bD, this.f50470z0);
            } else {
                this.f50461q0.a(c0437bD);
            }
        }
    }

    private void X0(long j10) {
        int iT0 = T0(this.f50459o0);
        if (iT0 != this.B0) {
            this.B0 = iT0;
            final NetworkEvent networkEventBuild = q3.a().setNetworkType(iT0).setTimeSinceCreatedMillis(j10 - this.f50463s0).build();
            this.f50460p0.execute(new Runnable() { // from class: androidx.media3.exoplayer.analytics.b4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f50424a.f50462r0.reportNetworkEvent(networkEventBuild);
                }
            });
        }
    }

    private void Y0(long j10) {
        PlaybackException playbackException = this.C0;
        if (playbackException == null) {
            return;
        }
        a aVarQ0 = Q0(playbackException, this.f50459o0, this.K0 == 4);
        final PlaybackErrorEvent playbackErrorEventBuild = s3.a().setTimeSinceCreatedMillis(j10 - this.f50463s0).setErrorCode(aVarQ0.f50471a).setSubErrorCode(aVarQ0.f50472b).setException(playbackException).build();
        this.f50460p0.execute(new Runnable() { // from class: androidx.media3.exoplayer.analytics.c4
            @Override // java.lang.Runnable
            public final void run() {
                this.f50431a.f50462r0.reportPlaybackErrorEvent(playbackErrorEventBuild);
            }
        });
        this.P0 = true;
        this.C0 = null;
    }

    private void Z0(androidx.media3.common.m1 m1Var, b.c cVar, long j10) {
        if (m1Var.getPlaybackState() != 2) {
            this.J0 = false;
        }
        if (m1Var.e() == null) {
            this.L0 = false;
        } else if (cVar.a(10)) {
            this.L0 = true;
        }
        int iH1 = h1(m1Var);
        if (this.A0 != iH1) {
            this.A0 = iH1;
            this.P0 = true;
            final PlaybackStateEvent playbackStateEventBuild = t3.a().setState(this.A0).setTimeSinceCreatedMillis(j10 - this.f50463s0).build();
            this.f50460p0.execute(new Runnable() { // from class: androidx.media3.exoplayer.analytics.e4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f50450a.f50462r0.reportPlaybackStateEvent(playbackStateEventBuild);
                }
            });
        }
    }

    private void a1(androidx.media3.common.m1 m1Var, b.c cVar, long j10) {
        if (cVar.a(2)) {
            x4 x4VarW = m1Var.W();
            boolean zE = x4VarW.e(2);
            boolean zE2 = x4VarW.e(1);
            boolean zE3 = x4VarW.e(3);
            if (zE || zE2 || zE3) {
                if (!zE) {
                    f1(j10, null, 0);
                }
                if (!zE2) {
                    b1(j10, null, 0);
                }
                if (!zE3) {
                    d1(j10, null, 0);
                }
            }
        }
        if (K0(this.D0)) {
            b bVar = this.D0;
            androidx.media3.common.m0 m0Var = bVar.f50473a;
            if (m0Var.f48336x != -1) {
                f1(j10, m0Var, bVar.f50474b);
                this.D0 = null;
            }
        }
        if (K0(this.E0)) {
            b bVar2 = this.E0;
            b1(j10, bVar2.f50473a, bVar2.f50474b);
            this.E0 = null;
        }
        if (K0(this.F0)) {
            b bVar3 = this.F0;
            d1(j10, bVar3.f50473a, bVar3.f50474b);
            this.F0 = null;
        }
    }

    private void b1(long j10, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i10) {
        if (Objects.equals(this.H0, m0Var)) {
            return;
        }
        if (this.H0 == null && i10 == 0) {
            i10 = 1;
        }
        this.H0 = m0Var;
        g1(0, j10, m0Var, i10);
    }

    private void c1(androidx.media3.common.m1 m1Var, b.c cVar) {
        DrmInitData drmInitDataO0;
        if (cVar.a(0)) {
            b.C0437b c0437bD = cVar.d(0);
            if (this.f50469y0 != null) {
                e1(c0437bD.f50409b, c0437bD.f50411d);
            }
        }
        if (cVar.a(2) && this.f50469y0 != null && (drmInitDataO0 = O0(m1Var.W().c())) != null) {
            PlaybackMetrics.Builder builder = this.f50469y0;
            androidx.media3.common.util.r1.o(builder);
            q2.a(builder).setDrmType(P0(drmInitDataO0));
        }
        if (cVar.a(1011)) {
            this.O0++;
        }
    }

    private void d1(long j10, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i10) {
        if (Objects.equals(this.I0, m0Var)) {
            return;
        }
        if (this.I0 == null && i10 == 0) {
            i10 = 1;
        }
        this.I0 = m0Var;
        g1(2, j10, m0Var, i10);
    }

    @xc.m({"metricsBuilder"})
    private void e1(o4 o4Var, @androidx.annotation.q0 s0.b bVar) {
        int i10;
        PlaybackMetrics.Builder builder = this.f50469y0;
        if (bVar == null || (i10 = o4Var.i(bVar.f53722a)) == -1) {
            return;
        }
        o4Var.n(i10, this.f50465u0, false);
        o4Var.w(this.f50465u0.f48501c, this.f50464t0);
        builder.setStreamType(U0(this.f50464t0.f48522c));
        o4.d dVar = this.f50464t0;
        if (dVar.f48532m != -9223372036854775807L && !dVar.f48530k && !dVar.f48528i && !dVar.j()) {
            builder.setMediaDurationMillis(androidx.media3.common.util.r1.Q2(this.f50464t0.f48532m));
        }
        builder.setPlaybackType(this.f50464t0.j() ? 2 : 1);
        this.P0 = true;
    }

    private void f1(long j10, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i10) {
        if (Objects.equals(this.G0, m0Var)) {
            return;
        }
        if (this.G0 == null && i10 == 0) {
            i10 = 1;
        }
        this.G0 = m0Var;
        g1(1, j10, m0Var, i10);
    }

    private void g1(int i10, long j10, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, int i11) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = p3.a(i10).setTimeSinceCreatedMillis(j10 - this.f50463s0);
        if (m0Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(V0(i11));
            String str = m0Var.f48327o;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = m0Var.f48328p;
            if (str2 != null) {
                a2.a(timeSinceCreatedMillis, str2);
            }
            String str3 = m0Var.f48323k;
            if (str3 != null) {
                b2.a(timeSinceCreatedMillis, str3);
            }
            int i12 = m0Var.f48322j;
            if (i12 != -1) {
                c2.a(timeSinceCreatedMillis, i12);
            }
            int i13 = m0Var.f48335w;
            if (i13 != -1) {
                d2.a(timeSinceCreatedMillis, i13);
            }
            int i14 = m0Var.f48336x;
            if (i14 != -1) {
                e2.a(timeSinceCreatedMillis, i14);
            }
            int i15 = m0Var.H;
            if (i15 != -1) {
                f2.a(timeSinceCreatedMillis, i15);
            }
            int i16 = m0Var.I;
            if (i16 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i16);
            }
            String str4 = m0Var.f48316d;
            if (str4 != null) {
                Pair<String, String> pairR0 = R0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairR0.first);
                Object obj = pairR0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = m0Var.A;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.P0 = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.f50460p0.execute(new Runnable() { // from class: androidx.media3.exoplayer.analytics.a4
            @Override // java.lang.Runnable
            public final void run() {
                this.f50366a.f50462r0.reportTrackChangeEvent(trackChangeEventBuild);
            }
        });
    }

    private int h1(androidx.media3.common.m1 m1Var) {
        int playbackState = m1Var.getPlaybackState();
        if (this.J0) {
            return 5;
        }
        if (this.L0) {
            return 13;
        }
        if (playbackState == 4) {
            return 11;
        }
        if (playbackState == 2) {
            int i10 = this.A0;
            if (i10 == 0 || i10 == 2 || i10 == 12) {
                return 2;
            }
            if (m1Var.p0()) {
                return m1Var.M1() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (playbackState == 3) {
            if (m1Var.p0()) {
                return m1Var.M1() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (playbackState != 1 || this.A0 == 0) {
            return this.A0;
        }
        return 12;
    }

    @Override // androidx.media3.exoplayer.analytics.g4.a
    public void B0(b.C0437b c0437b, String str) {
    }

    @Override // androidx.media3.exoplayer.analytics.g4.a
    public void D0(b.C0437b c0437b, String str) {
        s0.b bVar = c0437b.f50411d;
        if (bVar == null || !bVar.c()) {
            M0();
            this.f50468x0 = str;
            this.f50469y0 = u3.a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.10.1");
            e1(c0437b.f50409b, c0437b.f50411d);
        }
    }

    @Override // androidx.media3.exoplayer.analytics.g4.a
    public void G(b.C0437b c0437b, String str, boolean z10) {
        s0.b bVar = c0437b.f50411d;
        if ((bVar == null || !bVar.c()) && str.equals(this.f50468x0)) {
            M0();
        }
        this.f50466v0.remove(str);
        this.f50467w0.remove(str);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void H(b.C0437b c0437b, b5 b5Var) {
        b bVar = this.D0;
        if (bVar != null) {
            androidx.media3.common.m0 m0Var = bVar.f50473a;
            if (m0Var.f48336x == -1) {
                m0.b bVarB = m0Var.b();
                bVarB.H0(b5Var.f47842a);
                bVarB.i0(b5Var.f47843b);
                this.D0 = new b(bVarB.Q(), bVar.f50474b, bVar.f50475c);
            }
        }
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void K(b.C0437b c0437b, androidx.media3.exoplayer.source.g0 g0Var) {
        if (c0437b.f50411d == null) {
            return;
        }
        androidx.media3.common.m0 m0Var = g0Var.f53208c;
        m0Var.getClass();
        int i10 = g0Var.f53209d;
        g4 g4Var = this.f50461q0;
        o4 o4Var = c0437b.f50409b;
        s0.b bVar = c0437b.f50411d;
        bVar.getClass();
        b bVar2 = new b(m0Var, i10, g4Var.e(o4Var, bVar));
        int i11 = g0Var.f53207b;
        if (i11 != 0) {
            if (i11 == 1) {
                this.E0 = bVar2;
                return;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                this.F0 = bVar2;
                return;
            }
        }
        this.D0 = bVar2;
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void L(androidx.media3.common.m1 m1Var, b.c cVar) {
        if (cVar.e() == 0) {
            return;
        }
        W0(cVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c1(m1Var, cVar);
        Y0(jElapsedRealtime);
        a1(m1Var, cVar, jElapsedRealtime);
        X0(jElapsedRealtime);
        Z0(m1Var, cVar, jElapsedRealtime);
        if (cVar.a(1028)) {
            this.f50461q0.h(cVar.d(1028));
        }
    }

    public LogSessionId S0() {
        return this.f50462r0.getSessionId();
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void U(b.C0437b c0437b, PlaybackException playbackException) {
        this.C0 = playbackException;
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void W(b.C0437b c0437b, androidx.media3.exoplayer.e eVar) {
        this.M0 += eVar.f51814g;
        this.N0 += eVar.f51812e;
    }

    @Override // androidx.media3.exoplayer.analytics.g4.a
    public void a(b.C0437b c0437b, String str, String str2) {
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void d0(b.C0437b c0437b, m1.k kVar, m1.k kVar2, int i10) {
        if (i10 == 1) {
            this.J0 = true;
        }
        this.f50470z0 = i10;
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void f(b.C0437b c0437b, int i10, long j10, long j11) {
        s0.b bVar = c0437b.f50411d;
        if (bVar != null) {
            String strE = this.f50461q0.e(c0437b.f50409b, bVar);
            Long l10 = this.f50467w0.get(strE);
            Long l11 = this.f50466v0.get(strE);
            this.f50467w0.put(strE, Long.valueOf((l10 == null ? 0L : l10.longValue()) + j10));
            this.f50466v0.put(strE, Long.valueOf((l11 != null ? l11.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // androidx.media3.exoplayer.analytics.b
    public void h0(b.C0437b c0437b, androidx.media3.exoplayer.source.c0 c0Var, androidx.media3.exoplayer.source.g0 g0Var, IOException iOException, boolean z10) {
        this.K0 = g0Var.f53206a;
    }
}