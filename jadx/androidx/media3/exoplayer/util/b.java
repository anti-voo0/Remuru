package androidx.media3.exoplayer.util;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.o3;
import androidx.compose.material3.ob;
import androidx.fragment.app.v0;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.b5;
import androidx.media3.common.g1;
import androidx.media3.common.l1;
import androidx.media3.common.m0;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.x4;
import androidx.media3.common.z0;
import androidx.media3.exoplayer.analytics.b;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.n0;
import androidx.media3.exoplayer.source.g0;
import androidx.media3.exoplayer.trackselection.y;
import com.google.common.base.a0;
import com.google.common.collect.k6;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: EventLogger.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements androidx.media3.exoplayer.analytics.b {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final int f54456t0 = 3;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final NumberFormat f54458v0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final String f54459o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final o4.d f54460p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final o4.b f54461q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final long f54462r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final String f54455s0 = "EventLogger";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final a0 f54457u0 = a0.p(", ");

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        f54458v0 = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public b() {
        this("EventLogger");
    }

    private static String B0(AudioSink.a aVar) {
        ArrayList arrayList = new ArrayList();
        if (aVar.f50791a != -1) {
            arrayList.add("enc=" + G(aVar.f50791a));
        }
        arrayList.add("channelConf=" + a(aVar.f50793c));
        arrayList.add("sampleRate=" + aVar.f50792b);
        arrayList.add("bufferSize=" + aVar.f50796f);
        if (aVar.f50794d) {
            arrayList.add("tunneling");
        }
        if (aVar.f50795e) {
            arrayList.add("offload");
        }
        a0 a0Var = f54457u0;
        a0Var.getClass();
        return a0Var.m(arrayList.iterator());
    }

    private static String D0(int i10) {
        switch (i10) {
            case 0:
                return "AUTO_TRANSITION";
            case 1:
                return "SEEK";
            case 2:
                return "SEEK_ADJUSTMENT";
            case 3:
                return "SKIP";
            case 4:
                return "REMOVE";
            case 5:
                return "INTERNAL";
            case 6:
                return "SILENCE_SKIP";
            default:
                return "?";
        }
    }

    private String F0(b.C0437b c0437b, String str, @q0 String str2, @q0 Throwable th) {
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, " [");
        sbA.append(G0(c0437b));
        String string = sbA.toString();
        if (th instanceof PlaybackException) {
            StringBuilder sbA2 = androidx.camera.core.processing.util.e.a(string, ", errorCode=");
            sbA2.append(PlaybackException.h(((PlaybackException) th).f47555a));
            string = sbA2.toString();
        }
        if (str2 != null) {
            string = androidx.camera.core.impl.utils.i.a(string, ", ", str2);
        }
        String strG = c0.g(th);
        if (!TextUtils.isEmpty(strG)) {
            StringBuilder sbA3 = androidx.camera.core.processing.util.e.a(string, "\n  ");
            sbA3.append(strG.replace("\n", "\n  "));
            sbA3.append('\n');
            string = sbA3.toString();
        }
        return androidx.camera.core.k.a(string, "]");
    }

    private static String G(int i10) {
        if (i10 == 30) {
            return "dts-uhd-p2";
        }
        if (i10 == 268435456) {
            return "pcm-16be";
        }
        if (i10 == 1073741824) {
            return "aac-er-bsac";
        }
        if (i10 == 1342177280) {
            return "pcm-24be";
        }
        if (i10 == 1610612736) {
            return "pcm-32be";
        }
        switch (i10) {
            case 2:
                return "pcm-16";
            case 3:
                return "pcm-8";
            case 4:
                return "pcm-float";
            case 5:
                return "ac3";
            case 6:
                return "eac3";
            case 7:
                return "dts";
            case 8:
                return "dts-hd";
            case 9:
                return "mp3";
            case 10:
                return "aac-lc";
            case 11:
                return "aac-he-v1";
            case 12:
                return "aac-he-v2";
            default:
                switch (i10) {
                    case 14:
                        return "truehd";
                    case 15:
                        return "aac-eld";
                    case 16:
                        return "aac-xhe";
                    case 17:
                        return "ac4";
                    case 18:
                        return "eac3-joc";
                    default:
                        switch (i10) {
                            case 20:
                                return "opus";
                            case 21:
                                return "pcm-24";
                            case 22:
                                return "pcm-32";
                            default:
                                return String.valueOf(i10);
                        }
                }
        }
    }

    private String G0(b.C0437b c0437b) {
        String string = "window=" + c0437b.f50410c;
        if (c0437b.f50411d != null) {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(string, ", period=");
            sbA.append(c0437b.f50409b.i(c0437b.f50411d.f53722a));
            string = sbA.toString();
            if (c0437b.f50411d.c()) {
                StringBuilder sbA2 = androidx.camera.core.processing.util.e.a(string, ", adGroup=");
                sbA2.append(c0437b.f50411d.f53723b);
                StringBuilder sbA3 = androidx.camera.core.processing.util.e.a(sbA2.toString(), ", ad=");
                sbA3.append(c0437b.f50411d.f53724c);
                string = sbA3.toString();
            }
        }
        StringBuilder sb2 = new StringBuilder("eventTime=");
        sb2.append(M0(c0437b.f50408a - this.f54462r0));
        sb2.append(", mediaPos=");
        return v0.a(sb2, M0(c0437b.f50412e), ", ", string);
    }

    private static String H0(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? "?" : "PLAYLIST_CHANGED" : "SEEK" : "AUTO" : "REPEAT";
    }

    private static String I0(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "?" : "END_OF_MEDIA_ITEM" : "REMOTE" : "AUDIO_BECOMING_NOISY" : "AUDIO_FOCUS_LOSS" : "USER_REQUEST";
    }

    private static String J0(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 3 ? i10 != 4 ? "?" : "SCRUBBING" : "UNSUITABLE_AUDIO_OUTPUT" : "TRANSIENT_AUDIO_FOCUS_LOSS" : "NONE";
    }

    private static String K0(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? "?" : "ALL" : "ONE" : "OFF";
    }

    private static String L0(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "?" : "ENDED" : "READY" : "BUFFERING" : "IDLE";
    }

    private static String M0(long j10) {
        return j10 == -9223372036854775807L ? "?" : f54458v0.format(j10 / 1000.0f);
    }

    private static String N0(int i10) {
        return i10 != 0 ? i10 != 1 ? "?" : "SOURCE_UPDATE" : "PLAYLIST_CHANGED";
    }

    private static String O0(boolean z10) {
        return z10 ? "[X]" : "[ ]";
    }

    private void P0(b.C0437b c0437b, String str) {
        R0(F0(c0437b, str, null, null));
    }

    private void Q0(b.C0437b c0437b, String str, String str2) {
        R0(F0(c0437b, str, str2, null));
    }

    private void S0(b.C0437b c0437b, String str, String str2, @q0 Throwable th) {
        U0(F0(c0437b, str, str2, th));
    }

    private void T0(b.C0437b c0437b, String str, @q0 Throwable th) {
        U0(F0(c0437b, str, null, th));
    }

    private void V0(b.C0437b c0437b, String str, Exception exc) {
        S0(c0437b, "internalError", str, exc);
    }

    private void W0(g1 g1Var, String str) {
        for (int i10 = 0; i10 < g1Var.j(); i10++) {
            StringBuilder sbA = ob.a(str);
            sbA.append(g1Var.e(i10));
            R0(sbA.toString());
        }
    }

    private static String a(int i10) {
        switch (i10) {
            case 4:
                return "mono";
            case 12:
                return "stereo";
            case 204:
                return "quad";
            case 252:
                return "5.1";
            case 6396:
                return "7.1";
            case 737532:
                return "5.1.4";
            case 743676:
                return "7.1.4";
            case 3145980:
                return "5.1.2";
            case 3152124:
                return "7.1.2";
            case 202070268:
                return "9.1.4";
            case 205215996:
                return "9.1.6";
            default:
                return androidx.camera.core.processing.util.d.a(i10, new StringBuilder("0x"));
        }
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void A(b.C0437b c0437b, g0 g0Var) {
        Q0(c0437b, "upstreamDiscarded", m0.l(g0Var.f53208c));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void C(b.C0437b c0437b, int i10, long j10) {
        Q0(c0437b, "droppedFrames", Integer.toString(i10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void E(b.C0437b c0437b) {
        P0(c0437b, "drmKeysRestored");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void E0(b.C0437b c0437b, m0 m0Var, @q0 androidx.media3.exoplayer.f fVar) {
        Q0(c0437b, "videoInputFormat", m0.l(m0Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void F(b.C0437b c0437b, x4 x4Var) {
        g1 g1Var;
        R0("tracks [" + G0(c0437b));
        k6 k6VarC = x4Var.c();
        for (int i10 = 0; i10 < k6VarC.size(); i10++) {
            x4.a aVar = (x4.a) k6VarC.get(i10);
            R0("  group [ id=" + aVar.d().f48571b);
            for (int i11 = 0; i11 < aVar.f49183a; i11++) {
                String strO0 = O0(aVar.l(i11));
                String strA0 = r1.A0(aVar.f(i11));
                StringBuilder sbA = androidx.constraintlayout.widget.f.a("    ", strO0, " Track:", i11, ", ");
                sbA.append(m0.l(aVar.e(i11)));
                sbA.append(", supported=");
                sbA.append(strA0);
                R0(sbA.toString());
            }
            R0("  ]");
        }
        boolean z10 = false;
        for (int i12 = 0; !z10 && i12 < k6VarC.size(); i12++) {
            x4.a aVar2 = (x4.a) k6VarC.get(i12);
            for (int i13 = 0; !z10 && i13 < aVar2.f49183a; i13++) {
                if (aVar2.l(i13) && (g1Var = aVar2.e(i13).f48324l) != null && g1Var.j() > 0) {
                    R0("  Metadata [");
                    W0(g1Var, "    ");
                    R0("  ]");
                    z10 = true;
                }
            }
        }
        R0("]");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void H(b.C0437b c0437b, b5 b5Var) {
        StringBuilder sb2 = new StringBuilder("w=" + b5Var.f47842a + ", h=" + b5Var.f47843b);
        if (b5Var.f47845d != 1.0f) {
            sb2.append(", par=");
            sb2.append(b5Var.f47845d);
        }
        Q0(c0437b, "videoSize", sb2.toString());
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void K(b.C0437b c0437b, g0 g0Var) {
        Q0(c0437b, "downstreamFormat", m0.l(g0Var.f53208c));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void O(b.C0437b c0437b, Object obj, long j10) {
        Q0(c0437b, "renderedFirstFrame", String.valueOf(obj));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void P(b.C0437b c0437b, boolean z10) {
        Q0(c0437b, "loading", Boolean.toString(z10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void R(b.C0437b c0437b, g1 g1Var) {
        R0("metadata [" + G0(c0437b));
        W0(g1Var, "  ");
        R0("]");
    }

    @h1
    protected void R0(String str) {
        c0.b(this.f54459o0, str);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void T(b.C0437b c0437b, boolean z10) {
        Q0(c0437b, "skipSilenceEnabled", Boolean.toString(z10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void U(b.C0437b c0437b, PlaybackException playbackException) {
        T0(c0437b, "playerFailed", playbackException);
    }

    @h1
    protected void U0(String str) {
        c0.d(this.f54459o0, str);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void W(b.C0437b c0437b, androidx.media3.exoplayer.e eVar) {
        P0(c0437b, "videoDisabled");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void Y(b.C0437b c0437b, n0 n0Var) {
        P0(c0437b, "drmKeysLoaded");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void Z(b.C0437b c0437b, androidx.media3.common.h hVar) {
        Q0(c0437b, "audioAttributes", hVar.f48108a + "," + hVar.f48109b + "," + hVar.f48110c + "," + hVar.f48111d);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void a0(b.C0437b c0437b, int i10) {
        int iP = c0437b.f50409b.p();
        int iY = c0437b.f50409b.y();
        StringBuilder sb2 = new StringBuilder("timeline [");
        androidx.compose.runtime.composer.gapbuffer.changelist.l.a(sb2, G0(c0437b), ", periodCount=", iP, ", windowCount=");
        sb2.append(iY);
        sb2.append(", reason=");
        sb2.append(N0(i10));
        R0(sb2.toString());
        for (int i11 = 0; i11 < Math.min(iP, 3); i11++) {
            c0437b.f50409b.n(i11, this.f54461q0, false);
            R0(android.support.v4.media.c.a(new StringBuilder("  period ["), M0(r1.Q2(this.f54461q0.f48502d)), "]"));
        }
        if (iP > 3) {
            R0("  ...");
        }
        for (int i12 = 0; i12 < Math.min(iY, 3); i12++) {
            c0437b.f50409b.w(i12, this.f54460p0);
            StringBuilder sb3 = new StringBuilder("  window [");
            sb3.append(M0(r1.Q2(this.f54460p0.f48532m)));
            sb3.append(", seekable=");
            sb3.append(this.f54460p0.f48527h);
            sb3.append(", dynamic=");
            R0(androidx.appcompat.app.h.a(sb3, this.f54460p0.f48528i, "]"));
        }
        if (iY > 3) {
            R0("  ...");
        }
        R0("]");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void b(b.C0437b c0437b, boolean z10) {
        Q0(c0437b, "isPlaying", Boolean.toString(z10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void b0(b.C0437b c0437b, androidx.media3.exoplayer.e eVar) {
        P0(c0437b, "audioDisabled");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void d(b.C0437b c0437b, boolean z10, int i10) {
        Q0(c0437b, "playWhenReady", z10 + ", " + I0(i10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void d0(b.C0437b c0437b, m1.k kVar, m1.k kVar2, int i10) {
        Q0(c0437b, "positionDiscontinuity", "reason=" + D0(i10) + ", PositionInfo:old [" + kVar + "], PositionInfo:new [" + kVar2 + "]");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void e(b.C0437b c0437b) {
        P0(c0437b, "drmSessionReleased");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void e0(b.C0437b c0437b, androidx.media3.exoplayer.e eVar) {
        P0(c0437b, "videoEnabled");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void g0(b.C0437b c0437b, float f10) {
        Q0(c0437b, "volume", Float.toString(f10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void h0(b.C0437b c0437b, androidx.media3.exoplayer.source.c0 c0Var, g0 g0Var, IOException iOException, boolean z10) {
        V0(c0437b, "loadError", iOException);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void i(b.C0437b c0437b, String str, long j10, long j11) {
        Q0(c0437b, "audioDecoderInitialized", str);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void i0(b.C0437b c0437b, long j10) {
        Q0(c0437b, "audioPositionAdvancing", "since " + M0((SystemClock.elapsedRealtime() + (j10 - System.currentTimeMillis())) - this.f54462r0));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void j0(b.C0437b c0437b, int i10, long j10, long j11) {
        S0(c0437b, "audioTrackUnderrun", i10 + ", " + j10 + ", " + j11, null);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void k(b.C0437b c0437b, Exception exc) {
        V0(c0437b, "drmSessionManagerError", exc);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void l(b.C0437b c0437b, @q0 z0 z0Var, int i10) {
        StringBuilder sb2 = new StringBuilder("mediaItem [");
        sb2.append(G0(c0437b));
        sb2.append(", reason=");
        R0(android.support.v4.media.c.a(sb2, H0(i10), "]"));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void l0(b.C0437b c0437b, AudioSink.a aVar) {
        Q0(c0437b, "audioTrackInit", B0(aVar));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void m(b.C0437b c0437b, androidx.media3.exoplayer.e eVar) {
        P0(c0437b, "audioEnabled");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void m0(b.C0437b c0437b, String str) {
        Q0(c0437b, "audioDecoderReleased", str);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void n(b.C0437b c0437b, int i10, int i11) {
        Q0(c0437b, "surfaceSize", androidx.compose.foundation.text.input.j.a("w=", i10, ", h=", i11));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void n0(b.C0437b c0437b, String str) {
        Q0(c0437b, "videoDecoderReleased", str);
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void o0(b.C0437b c0437b) {
        P0(c0437b, "drmKeysRemoved");
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void p(b.C0437b c0437b, int i10) {
        Q0(c0437b, "drmSessionAcquired", android.support.v4.media.a.a("state=", i10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void q(b.C0437b c0437b, int i10) {
        Q0(c0437b, "droppedSeeksWhileScrubbing", Integer.toString(i10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void q0(b.C0437b c0437b, int i10, int i11, boolean z10) {
        StringBuilder sbA = o3.a("rendererIndex=", i10, ", ");
        sbA.append(r1.W0(i11));
        sbA.append(", ");
        sbA.append(z10);
        Q0(c0437b, "rendererReady", sbA.toString());
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void t(b.C0437b c0437b, boolean z10) {
        Q0(c0437b, "shuffleModeEnabled", Boolean.toString(z10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void u(b.C0437b c0437b, int i10) {
        Q0(c0437b, "state", L0(i10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void v(b.C0437b c0437b, int i10) {
        Q0(c0437b, "audioSessionId", Integer.toString(i10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void w(b.C0437b c0437b, m0 m0Var, @q0 androidx.media3.exoplayer.f fVar) {
        Q0(c0437b, "audioInputFormat", m0.l(m0Var));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void x(b.C0437b c0437b, l1 l1Var) {
        Q0(c0437b, "playbackParameters", l1Var.toString());
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void x0(b.C0437b c0437b, int i10) {
        Q0(c0437b, "repeatMode", K0(i10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void y(b.C0437b c0437b, AudioSink.a aVar) {
        Q0(c0437b, "audioTrackReleased", B0(aVar));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void z(b.C0437b c0437b, int i10) {
        Q0(c0437b, "playbackSuppressionReason", J0(i10));
    }

    @Override // androidx.media3.exoplayer.analytics.b
    @h1
    public void z0(b.C0437b c0437b, String str, long j10, long j11) {
        Q0(c0437b, "videoDecoderInitialized", str);
    }

    public b(String str) {
        this.f54459o0 = str;
        this.f54460p0 = new o4.d();
        this.f54461q0 = new o4.b();
        this.f54462r0 = SystemClock.elapsedRealtime();
    }

    @h1
    @Deprecated
    public b(@q0 y yVar) {
        this("EventLogger");
    }

    @h1
    @Deprecated
    public b(@q0 y yVar, String str) {
        this(str);
    }
}