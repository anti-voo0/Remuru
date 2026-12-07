package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodecInfo;
import android.os.Build;
import androidx.annotation.x0;
import androidx.media3.common.m0;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.List;

/* JADX INFO: compiled from: MediaCodecPerformancePointCoverageProvider.java */
/* JADX INFO: loaded from: classes3.dex */
final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f52236a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f52237b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f52238c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f52239d = 2;

    /* JADX INFO: compiled from: MediaCodecPerformancePointCoverageProvider.java */
    @x0(29)
    private static final class a {
        private a() {
        }

        public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            b0.a();
            int iC = c(supportedPerformancePoints, a0.a(i10, i11, (int) d10));
            if (iC == 1 && c0.f52236a == null) {
                Boolean unused = c0.f52236a = Boolean.valueOf(d());
                if (c0.f52236a.booleanValue()) {
                    return 0;
                }
            }
            return iC;
        }

        private static int b(boolean z10) {
            MediaCodecInfo.VideoCapabilities videoCapabilities;
            List supportedPerformancePoints;
            try {
                m0.b bVar = new m0.b();
                bVar.A0("video/avc");
                androidx.media3.common.m0 m0VarQ = bVar.Q();
                if (m0VarQ.f48328p != null) {
                    List listQ = MediaCodecUtil.q(h0.f52261a, m0VarQ, z10, false);
                    for (int i10 = 0; i10 < listQ.size(); i10++) {
                        if (((w) listQ.get(i10)).f52342d != null && (videoCapabilities = ((w) listQ.get(i10)).f52342d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            b0.a();
                            return c(supportedPerformancePoints, a0.a(1280, 720, 60));
                        }
                    }
                }
            } catch (MediaCodecUtil.DecoderQueryException unused) {
            }
            return 0;
        }

        private static int c(List<MediaCodecInfo.VideoCapabilities.PerformancePoint> list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (y.a(list.get(i10)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        private static boolean d() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 37) {
                return false;
            }
            int iB = b(true);
            return i10 >= 35 ? iB == 1 : b(false) != 2 || iB == 1;
        }
    }

    private c0() {
    }

    public static int c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        if (Build.VERSION.SDK_INT < 29) {
            return 0;
        }
        Boolean bool = f52236a;
        if (bool == null || !bool.booleanValue()) {
            return a.a(videoCapabilities, i10, i11, d10);
        }
        return 0;
    }
}