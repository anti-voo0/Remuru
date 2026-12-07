package androidx.media3.common;

import android.net.Uri;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FileTypes.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f48124a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f48126b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f48128c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f48130d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f48132e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f48134f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f48136g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f48138h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f48140i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f48142j = 8;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f48144k = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f48146l = 10;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f48148m = 11;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f48149n = 12;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f48150o = 13;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f48151p = 14;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f48152q = 15;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f48153r = 16;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f48154s = 17;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f48155t = 18;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f48156u = 19;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f48157v = 20;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f48158w = 21;
    private static final String A = ".ac4";
    private static final String B = ".adts";
    private static final String C = ".aac";
    private static final String D = ".amr";

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final String f48147l0 = ".avif";
    private static final String E = ".flac";
    private static final String F = ".flv";

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final String f48143j0 = ".heic";
    private static final String G = ".mid";
    private static final String H = ".midi";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final String f48139h0 = ".bmp";
    private static final String I = ".smf";
    private static final String J = ".mk";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final String f48135f0 = ".png";
    private static final String K = ".webm";
    private static final String L = ".og";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final String f48131d0 = ".jpeg";
    private static final String M = ".opus";
    private static final String N = ".mp3";

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final String f48127b0 = ".webvtt";
    private static final String O = ".mp4";
    private static final String P = ".m4";
    private static final String Q = ".mp4";
    private static final String R = ".cmf";
    private static final String S = ".ps";
    private static final String T = ".mpeg";
    private static final String U = ".mpg";
    private static final String V = ".m2p";
    private static final String W = ".ts";
    private static final String X = ".ts";
    private static final String Y = ".wav";
    private static final String Z = ".wave";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final String f48145k0 = ".heif";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String f48141i0 = ".dib";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final String f48137g0 = ".webp";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final String f48133e0 = ".avi";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final String f48129c0 = ".jpg";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final String f48125a0 = ".vtt";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.m1
    static final String f48159x = "Content-Type";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f48160y = ".ac3";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f48161z = ".ec3";

    /* JADX INFO: compiled from: FileTypes.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private h0() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:134:0x021e A[PHI: r23
      0x021e: PHI (r23v32 int) = 
      (r23v1 int)
      (r23v2 int)
      (r23v3 int)
      (r23v4 int)
      (r23v5 int)
      (r23v6 int)
      (r23v7 int)
      (r23v8 int)
      (r23v9 int)
      (r23v10 int)
      (r23v11 int)
      (r23v12 int)
      (r23v13 int)
      (r23v14 int)
      (r23v15 int)
      (r23v16 int)
      (r23v17 int)
      (r23v18 int)
      (r23v19 int)
      (r23v20 int)
      (r23v21 int)
      (r23v22 int)
      (r23v23 int)
      (r23v24 int)
      (r23v25 int)
      (r23v26 int)
      (r23v27 int)
      (r23v28 int)
      (r23v29 int)
      (r23v30 int)
      (r23v31 int)
      (r23v33 int)
     binds: [B:133:0x021c, B:129:0x020e, B:125:0x0201, B:121:0x01f3, B:117:0x01e5, B:113:0x01d7, B:109:0x01ca, B:105:0x01bb, B:101:0x01ac, B:97:0x019d, B:93:0x018e, B:89:0x017f, B:85:0x0170, B:81:0x0161, B:77:0x0152, B:73:0x0143, B:69:0x0134, B:65:0x0125, B:61:0x0116, B:57:0x0107, B:53:0x00f7, B:49:0x00e7, B:45:0x00d7, B:41:0x00c7, B:37:0x00b7, B:33:0x00a7, B:29:0x0097, B:25:0x0087, B:21:0x0077, B:17:0x0067, B:13:0x0057, B:9:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(@androidx.annotation.q0 String str) {
        int i10;
        byte b10;
        if (str == null) {
            return -1;
        }
        String strX = h1.x(str);
        strX.getClass();
        switch (strX.hashCode()) {
            case -2123537834:
                i10 = 20;
                b10 = !strX.equals("audio/eac3-joc") ? (byte) -1 : (byte) 0;
                break;
            case -1662384011:
                i10 = 20;
                if (strX.equals("video/mp2p")) {
                    b10 = 1;
                    break;
                }
                break;
            case -1662384007:
                i10 = 20;
                if (strX.equals("video/mp2t")) {
                    b10 = 2;
                    break;
                }
                break;
            case -1662095187:
                i10 = 20;
                if (strX.equals("video/webm")) {
                    b10 = 3;
                    break;
                }
                break;
            case -1606874997:
                i10 = 20;
                if (strX.equals("audio/amr-wb")) {
                    b10 = 4;
                    break;
                }
                break;
            case -1487656890:
                i10 = 20;
                if (strX.equals("image/avif")) {
                    b10 = 5;
                    break;
                }
                break;
            case -1487464693:
                i10 = 20;
                if (strX.equals("image/heic")) {
                    b10 = 6;
                    break;
                }
                break;
            case -1487464690:
                i10 = 20;
                if (strX.equals("image/heif")) {
                    b10 = 7;
                    break;
                }
                break;
            case -1487394660:
                i10 = 20;
                if (strX.equals("image/jpeg")) {
                    b10 = 8;
                    break;
                }
                break;
            case -1487018032:
                i10 = 20;
                if (strX.equals("image/webp")) {
                    b10 = 9;
                    break;
                }
                break;
            case -1248337486:
                i10 = 20;
                if (strX.equals("application/mp4")) {
                    b10 = 10;
                    break;
                }
                break;
            case -1079884372:
                i10 = 20;
                if (strX.equals("video/x-msvideo")) {
                    b10 = 11;
                    break;
                }
                break;
            case -1004728940:
                i10 = 20;
                if (strX.equals("text/vtt")) {
                    b10 = 12;
                    break;
                }
                break;
            case -879272239:
                i10 = 20;
                if (strX.equals("image/bmp")) {
                    b10 = 13;
                    break;
                }
                break;
            case -879258763:
                i10 = 20;
                if (strX.equals("image/png")) {
                    b10 = 14;
                    break;
                }
                break;
            case -387023398:
                i10 = 20;
                if (strX.equals("audio/x-matroska")) {
                    b10 = 15;
                    break;
                }
                break;
            case -43467528:
                i10 = 20;
                if (strX.equals("application/webm")) {
                    b10 = 16;
                    break;
                }
                break;
            case 13915911:
                i10 = 20;
                if (strX.equals("video/x-flv")) {
                    b10 = 17;
                    break;
                }
                break;
            case 187078296:
                i10 = 20;
                if (strX.equals("audio/ac3")) {
                    b10 = 18;
                    break;
                }
                break;
            case 187078297:
                i10 = 20;
                if (strX.equals("audio/ac4")) {
                    b10 = 19;
                    break;
                }
                break;
            case 187078669:
                i10 = 20;
                if (strX.equals("audio/amr")) {
                    b10 = 20;
                    break;
                }
                break;
            case 187090232:
                i10 = 20;
                if (strX.equals("audio/mp4")) {
                    b10 = 21;
                    break;
                }
                break;
            case 187091926:
                i10 = 20;
                if (strX.equals("audio/ogg")) {
                    b10 = com.google.common.base.c.f81835z;
                    break;
                }
                break;
            case 187099443:
                i10 = 20;
                if (strX.equals("audio/wav")) {
                    b10 = com.google.common.base.c.A;
                    break;
                }
                break;
            case 1331848029:
                i10 = 20;
                if (strX.equals("video/mp4")) {
                    b10 = com.google.common.base.c.B;
                    break;
                }
                break;
            case 1503095341:
                i10 = 20;
                if (strX.equals("audio/3gpp")) {
                    b10 = com.google.common.base.c.C;
                    break;
                }
                break;
            case 1504578661:
                i10 = 20;
                if (strX.equals("audio/eac3")) {
                    b10 = 26;
                    break;
                }
                break;
            case 1504619009:
                i10 = 20;
                if (strX.equals("audio/flac")) {
                    b10 = 27;
                    break;
                }
                break;
            case 1504824762:
                i10 = 20;
                if (strX.equals("audio/midi")) {
                    b10 = com.google.common.base.c.F;
                    break;
                }
                break;
            case 1504831518:
                i10 = 20;
                if (strX.equals("audio/mpeg")) {
                    b10 = com.google.common.base.c.G;
                    break;
                }
                break;
            case 1505118770:
                i10 = 20;
                if (strX.equals("audio/webm")) {
                    b10 = com.google.common.base.c.H;
                    break;
                }
                break;
            case 2039520277:
                i10 = 20;
                if (strX.equals("video/x-matroska")) {
                    b10 = com.google.common.base.c.I;
                    break;
                }
                break;
            default:
                b10 = -1;
                i10 = 20;
                break;
        }
        switch (b10) {
        }
        return -1;
    }

    public static int b(Map<String, List<String>> map) {
        List<String> list = map.get("Content-Type");
        return a((list == null || list.isEmpty()) ? null : list.get(0));
    }

    public static int c(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }
}