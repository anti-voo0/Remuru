package androidx.media3.exoplayer.drm;

import android.util.Pair;
import androidx.media3.common.util.h1;
import java.util.Map;

/* JADX INFO: compiled from: WidevineUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f51782a = "LicenseDurationRemaining";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f51783b = "PlaybackDurationRemaining";

    private w0() {
    }

    private static long a(Map<String, String> map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    @androidx.annotation.q0
    public static Pair<Long, Long> b(DrmSession drmSession) {
        Map<String, String> mapD = drmSession.d();
        if (mapD == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(a(mapD, "LicenseDurationRemaining")), Long.valueOf(a(mapD, "PlaybackDurationRemaining")));
    }
}