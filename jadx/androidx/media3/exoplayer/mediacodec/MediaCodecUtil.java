package androidx.media3.exoplayer.mediacodec;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@h1
@SuppressLint({"InlinedApi"})
public final class MediaCodecUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f52228a = "MediaCodecUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("MediaCodecUtil.class")
    private static final HashMap<b, List<w>> f52229b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f52230c = -1;

    public static class DecoderQueryException extends Exception {
        private DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f52231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f52232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f52233c;

        public b(String str, boolean z10, boolean z11) {
            this.f52231a = str;
            this.f52232b = z10;
            this.f52233c = z11;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && obj.getClass() == b.class) {
                b bVar = (b) obj;
                if (TextUtils.equals(this.f52231a, bVar.f52231a) && this.f52232b == bVar.f52232b && this.f52233c == bVar.f52233c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((androidx.compose.foundation.text.modifiers.k0.a(this.f52231a, 31, 31) + (this.f52232b ? 1231 : 1237)) * 31) + (this.f52233c ? 1231 : 1237);
        }
    }

    private interface c {
        boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        MediaCodecInfo b(int i10);

        boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        int d();

        boolean e();
    }

    private static final class d implements c {
        private d() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo b(int i10) {
            return MediaCodecList.getCodecInfoAt(i10);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public int d() {
            return MediaCodecList.getCodecCount();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean e() {
            return false;
        }

        d(a aVar) {
        }
    }

    private static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f52234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private MediaCodecInfo[] f52235b;

        public e(boolean z10, boolean z11, boolean z12) {
            this.f52234a = (z10 || z11 || z12) ? 1 : 0;
        }

        @xc.d({"mediaCodecInfos"})
        private void f() {
            if (this.f52235b == null) {
                this.f52235b = new MediaCodecList(this.f52234a).getCodecInfos();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public MediaCodecInfo b(int i10) {
            f();
            return this.f52235b[i10];
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean c(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public int d() {
            f();
            return this.f52235b.length;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.c
        public boolean e() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface f<T> {
        int a(T t10);
    }

    private MediaCodecUtil() {
    }

    @x0(29)
    private static boolean A(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    private static boolean B(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (androidx.media3.common.h1.r(str)) {
            return true;
        }
        String strG = com.google.common.base.c.g(mediaCodecInfo.getName());
        if (strG.startsWith("arc.")) {
            return false;
        }
        return strG.startsWith("omx.google.") || strG.startsWith("omx.ffmpeg.") || (strG.startsWith("omx.sec.") && strG.contains(".sw.")) || strG.equals("omx.qcom.video.decoder.hevcswvdec") || strG.startsWith("c2.android.") || strG.startsWith("c2.google.") || !(strG.startsWith("omx.") || strG.startsWith("c2."));
    }

    @x0(29)
    private static boolean C(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    private static boolean D(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isVendor();
        }
        String strG = com.google.common.base.c.g(mediaCodecInfo.getName());
        return (strG.startsWith("omx.google.") || strG.startsWith("c2.android.") || strG.startsWith("c2.google.")) ? false : true;
    }

    @x0(29)
    private static boolean E(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    public static int F() throws DecoderQueryException {
        if (f52230c == -1) {
            int iMax = 0;
            w wVarN = n("video/avc", false, false);
            if (wVarN != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrK = wVarN.k();
                int length = codecProfileLevelArrK.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(g(codecProfileLevelArrK[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, 345600);
            }
            f52230c = iMax;
        }
        return f52230c;
    }

    private static <T> void G(List<T> list, final f<T> fVar) {
        Collections.sort(list, new Comparator() { // from class: androidx.media3.exoplayer.mediacodec.o0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaCodecUtil.b(fVar, obj, obj2);
            }
        });
    }

    public static void H(String str, boolean z10, boolean z11) {
        try {
            o(str, z10, z11);
        } catch (DecoderQueryException e10) {
            androidx.media3.common.util.c0.e("MediaCodecUtil", "Codec warming failed", e10);
        }
    }

    public static /* synthetic */ int a(Context context, androidx.media3.common.m0 m0Var, w wVar) {
        return wVar.s(context, m0Var) ? 1 : 0;
    }

    public static /* synthetic */ int b(f fVar, Object obj, Object obj2) {
        return fVar.a(obj2) - fVar.a(obj);
    }

    public static /* synthetic */ int c(w wVar) {
        return (wVar.f52347i ? 2 : 0) + (!wVar.f52348j ? 1 : 0);
    }

    public static /* synthetic */ int d(Context context, androidx.media3.common.m0 m0Var, w wVar) {
        return wVar.r(context, m0Var) ? 1 : 0;
    }

    public static /* synthetic */ int e(w wVar) {
        String str = wVar.f52339a;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }

    private static void f(String str, List<w> list) {
        if ("audio/raw".equals(str)) {
            G(list, new q0());
        }
        if (Build.VERSION.SDK_INT >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(list.get(0).f52339a)) {
            return;
        }
        list.add(list.remove(0));
    }

    private static int g(int i10) {
        if (i10 == 1 || i10 == 2) {
            return 25344;
        }
        switch (i10) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case 2048:
            case 4096:
                return 2097152;
            case 8192:
                return 2228224;
            case 16384:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    @m1
    public static synchronized void h() {
        f52229b.clear();
    }

    @h1
    public static MediaCodecInfo.CodecProfileLevel i(int i10, int i11) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i10;
        codecProfileLevel.level = i11;
        return codecProfileLevel;
    }

    @androidx.annotation.q0
    public static String j(androidx.media3.common.m0 m0Var) {
        Pair pairZ;
        if ("audio/eac3-joc".equals(m0Var.f48328p)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(m0Var.f48328p) && (pairZ = androidx.media3.common.util.m.z(m0Var)) != null) {
            int iIntValue = ((Integer) pairZ.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                androidx.media3.common.a0 a0Var = m0Var.F;
                if (a0Var != null && a0Var.f47588c == 6 && a0Var.f47587b == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(m0Var.f48328p)) {
            return "video/hevc";
        }
        return null;
    }

    public static List<w> k(h0 h0Var, androidx.media3.common.m0 m0Var, boolean z10, boolean z11) throws DecoderQueryException {
        String strJ = j(m0Var);
        return strJ == null ? k6.I() : h0Var.b(strJ, z10, z11);
    }

    @androidx.annotation.q0
    private static String l(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    @androidx.annotation.q0
    @y5.l(imports = {"androidx.media3.common.util.CodecSpecificDataUtil"}, replacement = "CodecSpecificDataUtil.getCodecProfileAndLevel(format)")
    @Deprecated
    public static Pair<Integer, Integer> m(androidx.media3.common.m0 m0Var) {
        return androidx.media3.common.util.m.z(m0Var);
    }

    @androidx.annotation.q0
    public static w n(String str, boolean z10, boolean z11) throws DecoderQueryException {
        List<w> listO = o(str, z10, z11);
        if (listO.isEmpty()) {
            return null;
        }
        return listO.get(0);
    }

    public static synchronized List<w> o(String str, boolean z10, boolean z11) throws DecoderQueryException {
        try {
            b bVar = new b(str, z10, z11);
            HashMap<b, List<w>> map = f52229b;
            List<w> list = map.get(bVar);
            if (list != null) {
                return list;
            }
            ArrayList<w> arrayListP = p(bVar, new e(z10, z11, str.equals("video/mv-hevc")));
            if (z10) {
                arrayListP.isEmpty();
            }
            f(str, arrayListP);
            k6 k6VarZ = k6.z(arrayListP);
            map.put(bVar, k6VarZ);
            return k6VarZ;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ArrayList<w> p(b bVar, c cVar) throws DecoderQueryException {
        String strL;
        String str;
        int i10;
        c cVar2 = cVar;
        try {
            ArrayList<w> arrayList = new ArrayList<>();
            String str2 = bVar.f52231a;
            int iD = cVar2.d();
            boolean zE = cVar2.e();
            int i11 = 0;
            while (i11 < iD) {
                MediaCodecInfo mediaCodecInfoB = cVar2.b(i11);
                if (w(mediaCodecInfoB)) {
                    i10 = i11;
                } else {
                    int i12 = i11;
                    String name = mediaCodecInfoB.getName();
                    if (y(mediaCodecInfoB, name, zE, str2) && (strL = l(mediaCodecInfoB, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoB.getCapabilitiesForType(strL);
                            boolean zC = cVar2.c("tunneled-playback", strL, capabilitiesForType);
                            boolean zA = cVar2.a("tunneled-playback", strL, capabilitiesForType);
                            boolean z10 = bVar.f52233c;
                            if ((z10 || !zA) && (!z10 || zC)) {
                                boolean zC2 = cVar2.c("secure-playback", strL, capabilitiesForType);
                                boolean zA2 = cVar2.a("secure-playback", strL, capabilitiesForType);
                                boolean z11 = bVar.f52232b;
                                if ((z11 || !zA2) && (!z11 || zC2)) {
                                    try {
                                        boolean z12 = z(mediaCodecInfoB, str2);
                                        boolean zB = B(mediaCodecInfoB, str2);
                                        boolean zD = D(mediaCodecInfoB);
                                        try {
                                            if (zE) {
                                                if (bVar.f52232b != zC2) {
                                                }
                                                str = strL;
                                                i10 = i12;
                                                arrayList.add(w.G(name, str2, str, capabilitiesForType, z12, zB, zD, false, false));
                                            }
                                            arrayList.add(w.G(name, str2, str, capabilitiesForType, z12, zB, zD, false, false));
                                        } catch (Exception e10) {
                                            e = e10;
                                            androidx.media3.common.util.c0.d("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                            throw e;
                                        }
                                        if (zE || bVar.f52232b) {
                                            str = strL;
                                            i10 = i12;
                                            if (!zE && zC2) {
                                                try {
                                                    try {
                                                        arrayList.add(w.G(name + ".secure", str2, str, capabilitiesForType, z12, zB, zD, false, true));
                                                        return arrayList;
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        name = name;
                                                        androidx.media3.common.util.c0.d("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                                        throw e;
                                                    }
                                                } catch (Exception e12) {
                                                    e = e12;
                                                }
                                            }
                                        }
                                        str = strL;
                                        i10 = i12;
                                    } catch (Exception e13) {
                                        e = e13;
                                        str = strL;
                                    }
                                } else {
                                    i10 = i12;
                                }
                            }
                        } catch (Exception e14) {
                            e = e14;
                            str = strL;
                        }
                    } else {
                        i10 = i12;
                    }
                }
                i11 = i10 + 1;
                cVar2 = cVar;
            }
            return arrayList;
        } catch (Exception e15) {
            throw new DecoderQueryException(e15);
        }
    }

    @xc.m({"#2.sampleMimeType"})
    public static List<w> q(h0 h0Var, androidx.media3.common.m0 m0Var, boolean z10, boolean z11) throws DecoderQueryException {
        List<w> listB = h0Var.b(m0Var.f48328p, z10, z11);
        List<w> listK = k(h0Var, m0Var, z10, z11);
        k6.a aVar = new k6.a();
        aVar.l(listB);
        aVar.l(listK);
        return aVar.e();
    }

    @androidx.annotation.j
    public static List<w> r(final Context context, List<w> list, final androidx.media3.common.m0 m0Var) {
        ArrayList arrayList = new ArrayList(list);
        G(arrayList, new f() { // from class: androidx.media3.exoplayer.mediacodec.p0
            @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.f
            public final int a(Object obj) {
                return MediaCodecUtil.d(context, m0Var, (w) obj);
            }
        });
        return arrayList;
    }

    @androidx.annotation.j
    public static List<w> s(final Context context, List<w> list, final androidx.media3.common.m0 m0Var) {
        ArrayList arrayList = new ArrayList(list);
        G(arrayList, new f() { // from class: androidx.media3.exoplayer.mediacodec.n0
            @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.f
            public final int a(Object obj) {
                return MediaCodecUtil.a(context, m0Var, (w) obj);
            }
        });
        return arrayList;
    }

    @androidx.annotation.j
    public static List<w> t(List<w> list) {
        ArrayList arrayList = new ArrayList(list);
        G(arrayList, new m0());
        return k6.z(arrayList);
    }

    @androidx.annotation.q0
    public static w u() throws DecoderQueryException {
        return n("audio/raw", false, false);
    }

    @androidx.annotation.q0
    public static Pair<Integer, Integer> v(androidx.media3.common.m0 m0Var) {
        String strI = androidx.media3.container.h.i(m0Var.f48331s);
        if (strI == null) {
            return null;
        }
        return androidx.media3.common.util.m.D(strI, r1.z2(strI.trim(), "\\."), m0Var.F);
    }

    private static boolean w(MediaCodecInfo mediaCodecInfo) {
        return Build.VERSION.SDK_INT >= 29 && mediaCodecInfo.isAlias();
    }

    @x0(29)
    private static boolean x(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    private static boolean y(MediaCodecInfo mediaCodecInfo, String str, boolean z10, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        return z10 || !str.endsWith(".secure");
    }

    private static boolean z(MediaCodecInfo mediaCodecInfo, String str) {
        return Build.VERSION.SDK_INT >= 29 ? mediaCodecInfo.isHardwareAccelerated() : !B(mediaCodecInfo, str);
    }
}