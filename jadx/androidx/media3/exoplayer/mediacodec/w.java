package androidx.media3.exoplayer.mediacodec;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.annotation.m1;
import androidx.camera.camera2.internal.i1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.util.Objects;

/* JADX INFO: compiled from: MediaCodecInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class w {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f52337p = "MediaCodecInfo";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f52338q = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f52340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    public final MediaCodecInfo.CodecCapabilities f52342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f52343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f52344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f52345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f52346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f52347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f52348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f52349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f52350l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f52351m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f52352n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f52353o;

    @m1
    w(String str, String str2, String str3, @androidx.annotation.q0 MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        str.getClass();
        this.f52339a = str;
        this.f52340b = str2;
        this.f52341c = str3;
        this.f52342d = codecCapabilities;
        this.f52346h = z10;
        this.f52347i = z11;
        this.f52348j = z12;
        this.f52343e = z13;
        this.f52344f = z14;
        this.f52345g = z15;
        this.f52349k = z16;
        this.f52350l = androidx.media3.common.h1.w(str2);
        this.f52353o = -3.4028235E38f;
        this.f52351m = -1;
        this.f52352n = -1;
    }

    private void A(String str) {
        StringBuilder sbA = androidx.appcompat.view.g.a("NoSupport [", str, "] [");
        sbA.append(this.f52339a);
        sbA.append(", ");
        sbA.append(this.f52340b);
        sbA.append("] [");
        sbA.append(r1.f48987e);
        sbA.append("]");
        androidx.media3.common.util.c0.b("MediaCodecInfo", sbA.toString());
    }

    private static boolean B(String str) {
        return "audio/opus".equals(str);
    }

    private static boolean C(String str) {
        return Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean D() {
        String str = Build.MANUFACTURER;
        return str.equals("Xiaomi") || str.equals("OPPO") || str.equals("realme") || str.equals("motorola") || str.equals("LENOVO");
    }

    private static boolean E(String str, int i10) {
        if (!"video/hevc".equals(str) || 2 != i10) {
            return false;
        }
        String str2 = Build.DEVICE;
        return "sailfish".equals(str2) || "marlin".equals(str2);
    }

    private static boolean F(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Build.DEVICE)) ? false : true;
    }

    public static w G(String str, String str2, String str3, @androidx.annotation.q0 MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return new w(str, str2, str3, codecCapabilities, z10, z11, z12, (z13 || codecCapabilities == null || !codecCapabilities.isFeatureSupported("adaptive-playback")) ? false : true, codecCapabilities != null && codecCapabilities.isFeatureSupported("tunneled-playback"), z14 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback")), q(codecCapabilities));
    }

    private static int a(String str, String str2, int i10) {
        if (i10 > 1 || i10 > 0 || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2)) {
            return i10;
        }
        int i11 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
        StringBuilder sbA = androidx.constraintlayout.widget.f.a("AssumedMaxChannelAdjustment: ", str, ", [", i10, " to ");
        sbA.append(i11);
        sbA.append("]");
        androidx.media3.common.util.c0.n("MediaCodecInfo", sbA.toString());
        return i11;
    }

    private static Point b(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(r1.q(i10, widthAlignment) * widthAlignment, r1.q(i11, heightAlignment) * heightAlignment);
    }

    private static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        Point pointB = b(videoCapabilities, i10, i11);
        int i12 = pointB.x;
        int i13 = pointB.y;
        if (d10 == -1.0d || d10 < 1.0d) {
            return videoCapabilities.isSizeSupported(i12, i13);
        }
        double dFloor = Math.floor(d10);
        if (!videoCapabilities.areSizeAndRateSupported(i12, i13, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i12, i13);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    private float f(int i10, int i11) {
        float f10 = 1024.0f;
        if (y(i10, i11, 1024.0f)) {
            return 1024.0f;
        }
        float f11 = 0.0f;
        while (true) {
            float f12 = f10 - f11;
            if (Math.abs(f12) <= 5.0f) {
                return f11;
            }
            float f13 = (f12 / 2.0f) + f11;
            if (y(i10, i11, f13)) {
                f11 = f13;
            } else {
                f10 = f13;
            }
        }
    }

    private static MediaCodecInfo.CodecProfileLevel[] g(Context context, @androidx.annotation.q0 MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        int i10 = ((codecCapabilities == null || (audioCapabilities = codecCapabilities.getAudioCapabilities()) == null) ? 2 : audioCapabilities.getMaxInputChannelCount()) > 18 ? 16 : 8;
        return r1.m1(context) ? new MediaCodecInfo.CodecProfileLevel[]{MediaCodecUtil.i(1026, i10)} : new MediaCodecInfo.CodecProfileLevel[]{MediaCodecUtil.i(257, i10), MediaCodecUtil.i(513, i10), MediaCodecUtil.i(514, i10), MediaCodecUtil.i(1026, i10), MediaCodecUtil.i(1028, i10)};
    }

    private static MediaCodecInfo.CodecProfileLevel[] h(@androidx.annotation.q0 MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        return new MediaCodecInfo.CodecProfileLevel[]{MediaCodecUtil.i(1, iIntValue >= 180000000 ? 1024 : iIntValue >= 120000000 ? 512 : iIntValue >= 60000000 ? 256 : iIntValue >= 30000000 ? 128 : iIntValue >= 18000000 ? 64 : iIntValue >= 12000000 ? 32 : iIntValue >= 7200000 ? 16 : iIntValue >= 3600000 ? 8 : iIntValue >= 1800000 ? 4 : iIntValue >= 800000 ? 2 : 1)};
    }

    private static boolean l(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean o(Context context, androidx.media3.common.m0 m0Var, boolean z10) {
        int i10 = 2;
        Pair<Integer, Integer> pairZ = androidx.media3.common.util.m.z(m0Var);
        String str = m0Var.f48328p;
        if (str != null && str.equals("video/mv-hevc")) {
            String strX = androidx.media3.common.h1.x(this.f52341c);
            if (strX.equals("video/mv-hevc")) {
                return true;
            }
            if (strX.equals("video/hevc")) {
                pairZ = MediaCodecUtil.v(m0Var);
            }
        }
        if (pairZ == null) {
            return true;
        }
        int iIntValue = ((Integer) pairZ.first).intValue();
        int iIntValue2 = ((Integer) pairZ.second).intValue();
        if ("video/dolby-vision".equals(m0Var.f48328p)) {
            String str2 = this.f52340b;
            str2.getClass();
            switch (str2) {
                case "video/avc":
                    i10 = 8;
                case "video/av01":
                case "video/hevc":
                    iIntValue2 = 0;
                    break;
                default:
                    i10 = iIntValue;
                    break;
            }
        }
        if (!this.f52350l && !this.f52340b.equals("audio/ac4") && i10 != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrK = k();
        if (this.f52340b.equals("audio/ac4") && codecProfileLevelArrK.length == 0) {
            codecProfileLevelArrK = g(context, this.f52342d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrK) {
            if (codecProfileLevel.profile == i10 && ((codecProfileLevel.level >= iIntValue2 || !z10) && !E(this.f52340b, i10))) {
                return true;
            }
        }
        A("codec.profileLevel, " + m0Var.f48323k + ", " + this.f52341c);
        return false;
    }

    private boolean p(androidx.media3.common.m0 m0Var) {
        return (Objects.equals(m0Var.f48328p, "audio/flac") && m0Var.J == 22 && Build.VERSION.SDK_INT < 34 && this.f52339a.equals("c2.android.flac.decoder")) ? false : true;
    }

    private static boolean q(@androidx.annotation.q0 MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Build.VERSION.SDK_INT >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface") && !D();
    }

    private boolean u(androidx.media3.common.m0 m0Var) {
        return this.f52340b.equals(m0Var.f48328p) || this.f52340b.equals(MediaCodecUtil.j(m0Var));
    }

    private static boolean w(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean x(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void z(String str) {
        StringBuilder sbA = androidx.appcompat.view.g.a("AssumedSupport [", str, "] [");
        sbA.append(this.f52339a);
        sbA.append(", ");
        sbA.append(this.f52340b);
        sbA.append("] [");
        sbA.append(r1.f48987e);
        sbA.append("]");
        androidx.media3.common.util.c0.b("MediaCodecInfo", sbA.toString());
    }

    @androidx.annotation.q0
    public Point c(int i10, int i11) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52342d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return b(videoCapabilities, i10, i11);
    }

    public androidx.media3.exoplayer.f e(androidx.media3.common.m0 m0Var, androidx.media3.common.m0 m0Var2) {
        androidx.media3.common.m0 m0Var3;
        androidx.media3.common.m0 m0Var4;
        int i10;
        int i11 = !Objects.equals(m0Var.f48328p, m0Var2.f48328p) ? 8 : 0;
        if (this.f52350l) {
            if (m0Var.B != m0Var2.B) {
                i11 |= 1024;
            }
            boolean z10 = (m0Var.f48335w == m0Var2.f48335w && m0Var.f48336x == m0Var2.f48336x) ? false : true;
            if (!this.f52343e && z10) {
                i11 |= 512;
            }
            if ((!androidx.media3.common.a0.l(m0Var.F) || !androidx.media3.common.a0.l(m0Var2.F)) && !Objects.equals(m0Var.F, m0Var2.F)) {
                i11 |= 2048;
            }
            if (C(this.f52339a) && !m0Var.h(m0Var2)) {
                i11 |= 2;
            }
            int i12 = m0Var.f48337y;
            if (i12 != -1 && (i10 = m0Var.f48338z) != -1 && i12 == m0Var2.f48337y && i10 == m0Var2.f48338z && z10) {
                i11 |= 2;
            }
            if (i11 == 0 && Objects.equals(m0Var2.f48328p, "video/dolby-vision")) {
                Pair pairZ = androidx.media3.common.util.m.z(m0Var);
                Pair pairZ2 = androidx.media3.common.util.m.z(m0Var2);
                if (pairZ == null || pairZ2 == null || !((Integer) pairZ.first).equals(pairZ2.first)) {
                    i11 |= 2;
                }
            }
            if (i11 == 0) {
                return new androidx.media3.exoplayer.f(this.f52339a, m0Var, m0Var2, m0Var.h(m0Var2) ? 3 : 2, 0);
            }
            m0Var3 = m0Var;
            m0Var4 = m0Var2;
        } else {
            m0Var3 = m0Var;
            m0Var4 = m0Var2;
            if (m0Var3.H != m0Var4.H) {
                i11 |= 4096;
            }
            if (m0Var3.I != m0Var4.I) {
                i11 |= 8192;
            }
            if (m0Var3.J != m0Var4.J) {
                i11 |= 16384;
            }
            if (i11 == 0 && (this.f52340b.equals("audio/mp4a-latm") || this.f52340b.equals("audio/ac4"))) {
                Pair pairZ3 = androidx.media3.common.util.m.z(m0Var3);
                Pair pairZ4 = androidx.media3.common.util.m.z(m0Var4);
                if (pairZ3 != null && pairZ4 != null) {
                    int iIntValue = ((Integer) pairZ3.first).intValue();
                    int iIntValue2 = ((Integer) pairZ4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new androidx.media3.exoplayer.f(this.f52339a, m0Var3, m0Var4, 3, 0);
                    }
                    if (this.f52340b.equals("audio/ac4") && pairZ3.equals(pairZ4)) {
                        return new androidx.media3.exoplayer.f(this.f52339a, m0Var3, m0Var4, 3, 0);
                    }
                }
            }
            if (i11 == 0 && (this.f52340b.equals("audio/eac3-joc") || this.f52340b.equals("audio/eac3"))) {
                return new androidx.media3.exoplayer.f(this.f52339a, m0Var3, m0Var4, 3, 0);
            }
            if (!m0Var3.h(m0Var4)) {
                i11 |= 32;
            }
            if ("audio/opus".equals(this.f52340b)) {
                i11 |= 2;
            }
            if (i11 == 0) {
                return new androidx.media3.exoplayer.f(this.f52339a, m0Var3, m0Var4, 1, 0);
            }
        }
        return new androidx.media3.exoplayer.f(this.f52339a, m0Var3, m0Var4, 0, i11);
    }

    public float i(int i10, int i11) {
        if (!this.f52350l) {
            return -3.4028235E38f;
        }
        float f10 = this.f52353o;
        if (f10 != -3.4028235E38f && this.f52351m == i10 && this.f52352n == i11) {
            return f10;
        }
        float f11 = f(i10, i11);
        this.f52353o = f11;
        this.f52351m = i10;
        this.f52352n = i11;
        return f11;
    }

    public int j() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52342d;
        if (codecCapabilities == null) {
            return -1;
        }
        return codecCapabilities.getMaxSupportedInstances();
    }

    public MediaCodecInfo.CodecProfileLevel[] k() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52342d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean m(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52342d;
        if (codecCapabilities == null) {
            A("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            A("channelCount.aCaps");
            return false;
        }
        if (a(this.f52339a, this.f52340b, audioCapabilities.getMaxInputChannelCount()) >= i10) {
            return true;
        }
        A(android.support.v4.media.a.a("channelCount.support, ", i10));
        return false;
    }

    public boolean n(int i10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52342d;
        if (codecCapabilities == null) {
            A("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            A("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i10)) {
            return true;
        }
        A(android.support.v4.media.a.a("sampleRate.support, ", i10));
        return false;
    }

    public boolean r(Context context, androidx.media3.common.m0 m0Var) {
        return u(m0Var) && o(context, m0Var, false) && p(m0Var);
    }

    public boolean s(Context context, androidx.media3.common.m0 m0Var) {
        int i10;
        int i11;
        if (!u(m0Var) || !o(context, m0Var, true) || !p(m0Var)) {
            return false;
        }
        if (!this.f52350l) {
            int i12 = m0Var.I;
            return (i12 == -1 || n(i12)) && ((i10 = m0Var.H) == -1 || m(i10));
        }
        int i13 = m0Var.f48335w;
        if (i13 <= 0 || (i11 = m0Var.f48336x) <= 0) {
            return true;
        }
        return y(i13, i11, m0Var.A);
    }

    public boolean t() {
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(this.f52340b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : k()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public String toString() {
        return this.f52339a;
    }

    public boolean v(androidx.media3.common.m0 m0Var) {
        if (this.f52350l) {
            return this.f52343e;
        }
        Pair pairZ = androidx.media3.common.util.m.z(m0Var);
        return pairZ != null && ((Integer) pairZ.first).intValue() == 42;
    }

    public boolean y(int i10, int i11, double d10) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f52342d;
        if (codecCapabilities == null) {
            A("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            A("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int iC = c0.c(videoCapabilities, i10, i11, d10);
            if (iC == 2) {
                return true;
            }
            if (iC == 1) {
                StringBuilder sbA = i1.a("sizeAndRate.cover, ", i10, "x", i11, "@");
                sbA.append(d10);
                A(sbA.toString());
                return false;
            }
        }
        if (!d(videoCapabilities, i10, i11, d10)) {
            if (i10 >= i11 || !F(this.f52339a) || !d(videoCapabilities, i11, i10, d10)) {
                StringBuilder sbA2 = i1.a("sizeAndRate.support, ", i10, "x", i11, "@");
                sbA2.append(d10);
                A(sbA2.toString());
                return false;
            }
            StringBuilder sbA3 = i1.a("sizeAndRate.rotated, ", i10, "x", i11, "@");
            sbA3.append(d10);
            z(sbA3.toString());
        }
        return true;
    }
}