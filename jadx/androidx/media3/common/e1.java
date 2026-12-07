package androidx.media3.common;

import java.util.HashSet;

/* JADX INFO: compiled from: MediaLibraryInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f47872d = 1010001300;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f47873e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f47874f = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f47869a = "AndroidXMedia3";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f47870b = "1.10.1";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f47871c = "AndroidXMedia3/1.10.1";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final HashSet<String> f47875g = new HashSet<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f47876h = "media3.common";

    private e1() {
    }

    public static synchronized void a(String str) {
        if (f47875g.add(str)) {
            f47876h += ", " + str;
        }
    }

    public static synchronized String b() {
        return f47876h;
    }
}