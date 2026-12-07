package androidx.media3.exoplayer.source.mediaparser;

import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.metrics.LogSessionId;
import androidx.annotation.x0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.a4;
import androidx.media3.exoplayer.analytics.j4;

/* JADX INFO: compiled from: MediaParserUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f53373a = "android.media.mediaparser.inBandCryptoInfo";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f53374b = "android.media.mediaparser.includeSupplementalData";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f53375c = "android.media.mediaparser.eagerlyExposeTrackType";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f53376d = "android.media.mediaparser.exposeDummySeekMap";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f53377e = "android.media.mediaParser.exposeChunkIndexAsMediaFormat";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f53378f = "android.media.mediaParser.overrideInBandCaptionDeclarations";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f53379g = "android.media.mediaParser.exposeCaptionFormats";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f53380h = "android.media.mediaparser.ignoreTimestampOffset";

    /* JADX INFO: compiled from: MediaParserUtil.java */
    @x0(31)
    private static final class a {
        private a() {
        }

        public static void a(MediaParser mediaParser, j4 j4Var) {
            LogSessionId logSessionIdA = j4Var.a();
            if (a4.a(logSessionIdA, LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            mediaParser.setLogSessionId(logSessionIdA);
        }
    }

    private c() {
    }

    @x0(31)
    public static void a(MediaParser mediaParser, j4 j4Var) {
        a.a(mediaParser, j4Var);
    }

    public static MediaFormat b(m0 m0Var) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", m0Var.f48328p);
        int i10 = m0Var.M;
        if (i10 != -1) {
            mediaFormat.setInteger("caption-service-number", i10);
        }
        return mediaFormat;
    }
}