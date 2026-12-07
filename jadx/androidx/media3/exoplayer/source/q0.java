package androidx.media3.exoplayer.source;

import android.annotation.SuppressLint;
import android.media.MediaParser;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.source.e1;
import com.google.common.collect.m6;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MediaParserExtractorAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@androidx.annotation.x0(30)
public final class q0 implements e1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final e1.a f53709e = new p0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.exoplayer.source.mediaparser.o f53710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.exoplayer.source.mediaparser.a f53711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MediaParser f53712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53713d;

    /* JADX INFO: compiled from: MediaParserExtractorAdapter.java */
    public static final class b implements e1.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Map<String, Object> f53714a = new HashMap();

        @Override // androidx.media3.exoplayer.source.e1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public q0 a(j4 j4Var) {
            return new q0(j4Var, f53714a);
        }

        public void c(boolean z10) {
            if (!z10) {
                Map<String, Object> map = f53714a;
                map.remove("android.media.mediaparser.adts.enableCbrSeeking");
                map.remove("android.media.mediaparser.amr.enableCbrSeeking");
                map.remove("android.media.mediaparser.mp3.enableCbrSeeking");
                return;
            }
            Map<String, Object> map2 = f53714a;
            Boolean bool = Boolean.TRUE;
            map2.put("android.media.mediaparser.adts.enableCbrSeeking", bool);
            map2.put("android.media.mediaparser.amr.enableCbrSeeking", bool);
            map2.put("android.media.mediaparser.mp3.enableCbrSeeking", bool);
        }
    }

    public static /* synthetic */ e1 g(j4 j4Var) {
        return new q0(j4Var, m6.r());
    }

    @Override // androidx.media3.exoplayer.source.e1
    public void a(long j10, long j11) {
        this.f53711b.b(j10);
        Pair pairI = this.f53710a.i(j11);
        l0.a(this.f53712c, j0.a(k0.a(j0.a(pairI.second)) == j10 ? pairI.second : pairI.first));
    }

    @Override // androidx.media3.exoplayer.source.e1
    public void b(androidx.media3.common.b0 b0Var, Uri uri, Map<String, List<String>> map, long j10, long j11, androidx.media3.extractor.u uVar) throws IOException {
        this.f53710a.m(uVar);
        this.f53711b.c(b0Var, j11);
        this.f53711b.b(j10);
        String strA = i0.a(this.f53712c);
        if ("android.media.mediaparser.UNKNOWN".equals(strA)) {
            h0.a(this.f53712c, this.f53711b);
            String strA2 = i0.a(this.f53712c);
            this.f53713d = strA2;
            this.f53710a.p(strA2);
            return;
        }
        if (strA.equals(this.f53713d)) {
            return;
        }
        String strA3 = i0.a(this.f53712c);
        this.f53713d = strA3;
        this.f53710a.p(strA3);
    }

    @Override // androidx.media3.exoplayer.source.e1
    public long c() {
        return this.f53711b.getPosition();
    }

    @Override // androidx.media3.exoplayer.source.e1
    @androidx.annotation.q0
    public String d() {
        if (i0.a(this.f53712c).equals("android.media.mediaparser.UNKNOWN")) {
            return null;
        }
        return i0.a(this.f53712c);
    }

    @Override // androidx.media3.exoplayer.source.e1
    public void e() {
        if ("android.media.mediaparser.Mp3Parser".equals(this.f53713d)) {
            this.f53710a.a();
        }
    }

    @Override // androidx.media3.exoplayer.source.e1
    public int f(androidx.media3.extractor.q0 q0Var) throws IOException {
        boolean zA = h0.a(this.f53712c, this.f53711b);
        long jA = this.f53711b.a();
        q0Var.f56481a = jA;
        if (zA) {
            return jA != -1 ? 1 : 0;
        }
        return -1;
    }

    @Override // androidx.media3.exoplayer.source.e1
    public void release() {
        o0.a(this.f53712c);
    }

    @Deprecated
    public q0(j4 j4Var) {
        this(j4Var, m6.r());
    }

    @SuppressLint({"WrongConstant"})
    private q0(j4 j4Var, Map<String, Object> map) {
        androidx.media3.exoplayer.source.mediaparser.o oVar = new androidx.media3.exoplayer.source.mediaparser.o();
        this.f53710a = oVar;
        this.f53711b = new androidx.media3.exoplayer.source.mediaparser.a();
        MediaParser mediaParserA = m0.a(oVar, new String[0]);
        this.f53712c = mediaParserA;
        Boolean bool = Boolean.TRUE;
        n0.a(mediaParserA, "android.media.mediaparser.eagerlyExposeTrackType", bool);
        n0.a(mediaParserA, "android.media.mediaparser.inBandCryptoInfo", bool);
        n0.a(mediaParserA, "android.media.mediaparser.includeSupplementalData", bool);
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            n0.a(this.f53712c, entry.getKey(), entry.getValue());
        }
        this.f53713d = "android.media.mediaparser.UNKNOWN";
        if (Build.VERSION.SDK_INT >= 31) {
            androidx.media3.exoplayer.source.mediaparser.c.a(this.f53712c, j4Var);
        }
    }
}