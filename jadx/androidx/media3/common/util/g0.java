package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.media.MediaFormat;
import android.os.Build;
import androidx.media3.common.a0;
import androidx.media3.common.m0;
import com.google.common.collect.k6;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MediaFormatUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f48893a = "exo-pixel-width-height-ratio-float";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f48894b = "exo-pcm-encoding-int";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f48895c = "max-bitrate";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f48896d = 1073741824;

    private g0() {
    }

    @SuppressLint({"InlinedApi"})
    public static androidx.media3.common.m0 a(MediaFormat mediaFormat) {
        m0.b bVar = new m0.b();
        bVar.A0(mediaFormat.getString("mime"));
        bVar.o0(mediaFormat.getString("language"));
        bVar.u0(mediaFormat.containsKey("max-bitrate") ? mediaFormat.getInteger("max-bitrate") : -1);
        bVar.T(mediaFormat.containsKey("bitrate") ? mediaFormat.getInteger("bitrate") : -1);
        bVar.V(d(mediaFormat));
        bVar.g0(g(mediaFormat, "frame-rate", -1.0f));
        bVar.H0(mediaFormat.containsKey("width") ? mediaFormat.getInteger("width") : -1);
        bVar.i0(mediaFormat.containsKey("height") ? mediaFormat.getInteger("height") : -1);
        bVar.v0(i(mediaFormat, 1.0f));
        bVar.p0(mediaFormat.containsKey("max-input-size") ? mediaFormat.getInteger("max-input-size") : -1);
        int i10 = 0;
        bVar.z0(mediaFormat.containsKey("rotation-degrees") ? mediaFormat.getInteger("rotation-degrees") : 0);
        bVar.W(e(mediaFormat));
        bVar.B0(mediaFormat.containsKey("sample-rate") ? mediaFormat.getInteger("sample-rate") : -1);
        bVar.U(mediaFormat.containsKey("channel-count") ? mediaFormat.getInteger("channel-count") : -1);
        bVar.t0(mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : -1);
        k6.a aVar = new k6.a();
        while (true) {
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-" + i10);
            if (byteBuffer == null) {
                break;
            }
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            byteBuffer.rewind();
            aVar.j(bArr);
            i10++;
        }
        bVar.l0(aVar.e());
        if (mediaFormat.containsKey("track-id")) {
            bVar.j0(mediaFormat.getInteger("track-id"));
        }
        return bVar.Q();
    }

    @SuppressLint({"InlinedApi"})
    public static MediaFormat b(androidx.media3.common.m0 m0Var) {
        MediaFormat mediaFormat = new MediaFormat();
        t(mediaFormat, "bitrate", m0Var.f48322j);
        t(mediaFormat, "max-bitrate", m0Var.f48321i);
        t(mediaFormat, "channel-count", m0Var.H);
        int iD0 = r1.d0(m0Var.H);
        if (iD0 != 0) {
            mediaFormat.setInteger("channel-mask", iD0);
        }
        r(mediaFormat, m0Var.F);
        w(mediaFormat, "mime", m0Var.f48328p);
        w(mediaFormat, "codecs-string", m0Var.f48323k);
        s(mediaFormat, "frame-rate", m0Var.A);
        t(mediaFormat, "width", m0Var.f48335w);
        t(mediaFormat, "height", m0Var.f48336x);
        y(mediaFormat, m0Var.f48331s);
        u(mediaFormat, m0Var.J);
        w(mediaFormat, "language", m0Var.f48316d);
        t(mediaFormat, "max-input-size", m0Var.f48329q);
        t(mediaFormat, "sample-rate", m0Var.I);
        t(mediaFormat, "caption-service-number", m0Var.M);
        mediaFormat.setInteger("rotation-degrees", m0Var.B);
        int i10 = m0Var.f48317e;
        x(mediaFormat, "is-autoselect", i10 & 4);
        x(mediaFormat, "is-default", i10 & 1);
        x(mediaFormat, "is-forced-subtitle", i10 & 2);
        mediaFormat.setInteger("encoder-delay", m0Var.K);
        mediaFormat.setInteger("encoder-padding", m0Var.L);
        v(mediaFormat, m0Var.C);
        String str = m0Var.f48313a;
        if (str != null) {
            try {
                mediaFormat.setInteger("track-id", Integer.parseInt(str));
            } catch (NumberFormatException unused) {
            }
        }
        return mediaFormat;
    }

    public static byte[] c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    @androidx.annotation.q0
    @SuppressLint({"InlinedApi"})
    private static String d(MediaFormat mediaFormat) {
        if (Objects.equals(mediaFormat.getString("mime"), "video/3gpp") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            return m.k(mediaFormat.getInteger("profile"), mediaFormat.getInteger("level"));
        }
        if (Objects.equals(mediaFormat.getString("mime"), "video/dolby-vision") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            return m.i(m.q(mediaFormat.getInteger("profile")), m.p(mediaFormat.getInteger("level")));
        }
        if (mediaFormat.containsKey("codecs-string")) {
            return mediaFormat.getString("codecs-string");
        }
        return null;
    }

    @androidx.annotation.q0
    public static androidx.media3.common.a0 e(MediaFormat mediaFormat) {
        byte[] bArr;
        int iH = h(mediaFormat, "color-standard", -1);
        int integer = mediaFormat.containsKey("color-range") ? mediaFormat.getInteger("color-range") : -1;
        int integer2 = mediaFormat.containsKey("color-transfer") ? mediaFormat.getInteger("color-transfer") : -1;
        ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
        if (byteBuffer != null) {
            bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
        } else {
            bArr = null;
        }
        if (!n(iH)) {
            iH = -1;
        }
        if (!m(integer)) {
            integer = -1;
        }
        if (!o(integer2)) {
            integer2 = -1;
        }
        if (iH == -1 && integer == -1 && integer2 == -1 && bArr == null) {
            return null;
        }
        a0.b bVar = new a0.b();
        bVar.d(iH);
        bVar.c(integer);
        bVar.e(integer2);
        bVar.f(bArr);
        return bVar.a();
    }

    public static float f(MediaFormat mediaFormat, String str, float f10) {
        return mediaFormat.containsKey(str) ? mediaFormat.getFloat(str) : f10;
    }

    public static float g(MediaFormat mediaFormat, String str, float f10) {
        if (!mediaFormat.containsKey(str)) {
            return f10;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return f0.a(mediaFormat, str) == 3 ? mediaFormat.getFloat(str) : mediaFormat.getInteger(str);
        }
        try {
            return mediaFormat.getFloat(str);
        } catch (ClassCastException unused) {
            return mediaFormat.getInteger(str);
        }
    }

    public static int h(MediaFormat mediaFormat, String str, int i10) {
        return mediaFormat.containsKey(str) ? mediaFormat.getInteger(str) : i10;
    }

    @SuppressLint({"InlinedApi"})
    private static float i(MediaFormat mediaFormat, float f10) {
        return (mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) ? mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height") : f10;
    }

    @androidx.annotation.q0
    public static String j(MediaFormat mediaFormat, String str, @androidx.annotation.q0 String str2) {
        return mediaFormat.containsKey(str) ? mediaFormat.getString(str) : str2;
    }

    @androidx.annotation.q0
    public static Integer k(MediaFormat mediaFormat) {
        if (mediaFormat.containsKey("time-lapse-enable") && mediaFormat.getInteger("time-lapse-enable") > 0 && mediaFormat.containsKey("time-lapse-fps")) {
            return Integer.valueOf(mediaFormat.getInteger("time-lapse-fps"));
        }
        return null;
    }

    public static boolean l(MediaFormat mediaFormat) {
        return androidx.media3.common.h1.r(mediaFormat.getString("mime"));
    }

    private static boolean m(int i10) {
        return i10 == 2 || i10 == 1 || i10 == -1;
    }

    private static boolean n(int i10) {
        return i10 == 2 || i10 == 1 || i10 == 6 || i10 == -1;
    }

    private static boolean o(int i10) {
        return i10 == 1 || i10 == 3 || i10 == 2 || i10 == 6 || i10 == 7 || i10 == -1;
    }

    public static boolean p(MediaFormat mediaFormat) {
        return androidx.media3.common.h1.w(mediaFormat.getString("mime"));
    }

    public static void q(MediaFormat mediaFormat, String str, @androidx.annotation.q0 byte[] bArr) {
        if (bArr != null) {
            mediaFormat.setByteBuffer(str, ByteBuffer.wrap(bArr));
        }
    }

    public static void r(MediaFormat mediaFormat, @androidx.annotation.q0 androidx.media3.common.a0 a0Var) {
        if (a0Var != null) {
            t(mediaFormat, "color-transfer", a0Var.f47588c);
            t(mediaFormat, "color-standard", a0Var.f47586a);
            t(mediaFormat, "color-range", a0Var.f47587b);
            q(mediaFormat, "hdr-static-info", a0Var.f47589d);
        }
    }

    public static void s(MediaFormat mediaFormat, String str, float f10) {
        if (f10 != -1.0f) {
            mediaFormat.setFloat(str, f10);
        }
    }

    public static void t(MediaFormat mediaFormat, String str, int i10) {
        if (i10 != -1) {
            mediaFormat.setInteger(str, i10);
        }
    }

    @SuppressLint({"InlinedApi"})
    private static void u(MediaFormat mediaFormat, int i10) {
        int i11;
        if (i10 == -1) {
            return;
        }
        t(mediaFormat, "exo-pcm-encoding-int", i10);
        if (i10 != 0) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    i11 = 4;
                    if (i10 != 4) {
                        i11 = 21;
                        if (i10 != 21) {
                            i11 = 22;
                            if (i10 != 22) {
                                return;
                            }
                        }
                    }
                }
            }
        } else {
            i11 = 0;
        }
        mediaFormat.setInteger("pcm-encoding", i11);
    }

    @SuppressLint({"InlinedApi"})
    private static void v(MediaFormat mediaFormat, float f10) {
        int i10;
        mediaFormat.setFloat("exo-pixel-width-height-ratio-float", f10);
        int i11 = 1073741824;
        if (f10 < 1.0f) {
            i11 = (int) (f10 * 1073741824);
            i10 = 1073741824;
        } else if (f10 > 1.0f) {
            i10 = (int) (1073741824 / f10);
        } else {
            i11 = 1;
            i10 = 1;
        }
        mediaFormat.setInteger("sar-width", i11);
        mediaFormat.setInteger("sar-height", i10);
    }

    public static void w(MediaFormat mediaFormat, String str, @androidx.annotation.q0 String str2) {
        if (str2 != null) {
            mediaFormat.setString(str, str2);
        }
    }

    private static void x(MediaFormat mediaFormat, String str, int i10) {
        mediaFormat.setInteger(str, i10 != 0 ? 1 : 0);
    }

    public static void y(MediaFormat mediaFormat, List<byte[]> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            mediaFormat.setByteBuffer(android.support.v4.media.a.a("csd-", i10), ByteBuffer.wrap(list.get(i10)));
        }
    }
}