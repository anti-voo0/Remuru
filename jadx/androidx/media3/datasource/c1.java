package androidx.media3.datasource;

import android.text.TextUtils;
import com.google.common.collect.m6;
import java.net.CookieHandler;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: HttpUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f49888a = "HttpUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f49889b = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f49890c = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    private c1() {
    }

    @androidx.annotation.q0
    public static String a(long j10, long j11) {
        if (j10 == 0 && j11 == -1) {
            return null;
        }
        StringBuilder sbA = androidx.compose.runtime.snapshots.p0.a("bytes=", j10, "-");
        if (j11 != -1) {
            sbA.append((j10 + j11) - 1);
        }
        return sbA.toString();
    }

    public static long b(@androidx.annotation.q0 String str, @androidx.annotation.q0 String str2) {
        long j10;
        if (TextUtils.isEmpty(str)) {
            j10 = -1;
        } else {
            try {
                j10 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                androidx.media3.common.util.c0.d("HttpUtil", "Unexpected Content-Length [" + str + "]");
                j10 = -1;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j10;
        }
        Matcher matcher = f49889b.matcher(str2);
        if (!matcher.matches()) {
            return j10;
        }
        try {
            String strGroup = matcher.group(2);
            strGroup.getClass();
            long j11 = Long.parseLong(strGroup);
            String strGroup2 = matcher.group(1);
            strGroup2.getClass();
            long j12 = (j11 - Long.parseLong(strGroup2)) + 1;
            if (j10 < 0) {
                return j12;
            }
            if (j10 == j12) {
                return j10;
            }
            androidx.media3.common.util.c0.n("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + "]");
            return Math.max(j10, j12);
        } catch (NumberFormatException unused2) {
            androidx.media3.common.util.c0.d("HttpUtil", "Unexpected Content-Range [" + str2 + "]");
            return j10;
        }
    }

    public static String c(String str, Map<String, List<String>> map, @androidx.annotation.q0 CookieHandler cookieHandler) {
        List<String> list;
        if (cookieHandler == null) {
            return "";
        }
        Map<String, List<String>> mapR = m6.r();
        try {
            mapR = cookieHandler.get(new URI(str), map);
        } catch (Exception e10) {
            androidx.media3.common.util.c0.o("HttpUtil", "Failed to read cookies from CookieHandler", e10);
        }
        StringBuilder sb2 = new StringBuilder();
        if (mapR.containsKey("Cookie") && (list = mapR.get("Cookie")) != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append("; ");
            }
        }
        return b1.a(sb2.toString());
    }

    public static long d(@androidx.annotation.q0 String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f49890c.matcher(str);
        if (!matcher.matches()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static void e(String str, Map<String, List<String>> map, @androidx.annotation.q0 CookieHandler cookieHandler) {
        if (cookieHandler == null) {
            return;
        }
        try {
            cookieHandler.put(new URI(str), map);
        } catch (Exception e10) {
            androidx.media3.common.util.c0.o("HttpUtil", "Failed to store cookies in CookieHandler", e10);
        }
    }
}