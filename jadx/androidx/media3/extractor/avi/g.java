package androidx.media3.extractor.avi;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: StreamFormatChunk.java */
/* JADX INFO: loaded from: classes3.dex */
final class g implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f55187b = "StreamFormatChunk";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f55188a;

    public g(m0 m0Var) {
        this.f55188a = m0Var;
    }

    @q0
    private static String a(int i10) {
        switch (i10) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    @q0
    private static String b(int i10) {
        if (i10 == 1) {
            return "audio/raw";
        }
        if (i10 == 85) {
            return "audio/mpeg";
        }
        if (i10 == 255) {
            return "audio/mp4a-latm";
        }
        if (i10 == 8192) {
            return "audio/ac3";
        }
        if (i10 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    @q0
    private static a c(s0 s0Var) {
        s0Var.l0(4);
        int iF = s0Var.F();
        int iF2 = s0Var.F();
        s0Var.l0(4);
        int iF3 = s0Var.F();
        String strA = a(iF3);
        if (strA == null) {
            androidx.media3.common.audio.g.a("Ignoring track with unsupported compression ", iF3, "StreamFormatChunk");
            return null;
        }
        m0.b bVar = new m0.b();
        bVar.H0(iF);
        bVar.i0(iF2);
        bVar.A0(strA);
        return new g(bVar.Q());
    }

    @q0
    public static a d(int i10, s0 s0Var) {
        if (i10 == 2) {
            return c(s0Var);
        }
        if (i10 == 1) {
            return e(s0Var);
        }
        c0.n("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + r1.W0(i10));
        return null;
    }

    @q0
    private static a e(s0 s0Var) {
        int iM = s0Var.M();
        String strB = b(iM);
        if (strB == null) {
            androidx.media3.common.audio.g.a("Ignoring track with unsupported format tag ", iM, "StreamFormatChunk");
            return null;
        }
        int iM2 = s0Var.M();
        int iF = s0Var.F();
        s0Var.l0(6);
        int iH0 = r1.H0(s0Var.M());
        int iM3 = s0Var.a() > 0 ? s0Var.M() : 0;
        m0.b bVar = new m0.b();
        bVar.A0(strB);
        bVar.U(iM2);
        bVar.B0(iF);
        if (strB.equals("audio/raw") && iH0 != 0) {
            bVar.t0(iH0);
        }
        if (strB.equals("audio/mp4a-latm") && iM3 > 0) {
            byte[] bArr = new byte[iM3];
            s0Var.w(bArr, 0, iM3);
            bVar.l0(k6.J(bArr));
        }
        return new g(bVar.Q());
    }

    @Override // androidx.media3.extractor.avi.a
    public int getType() {
        return b.D;
    }
}