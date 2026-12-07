package com.qiniu.android.common;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f93520a = "uplog.qbox.me";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f93521b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f93522c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f93523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f93524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f93525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static double f93526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f93527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f93528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f93529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Deprecated
    public static String f93530k;

    static {
        try {
            f93523d = com.qiniu.android.utils.g.a().getCacheDir().getAbsolutePath();
        } catch (Throwable th) {
            th.fillInStackTrace();
        }
        f93524e = 4194304;
        f93525f = 16384;
        f93526g = 0.5d;
        f93527h = "uc.qiniuapi.com";
        f93528i = "kodo-config.qiniuapi.com";
        f93529j = "uc.qbox.me";
        f93530k = "api.qiniu.com";
    }

    private c() {
    }

    public static void a() {
        f93525f = 16384;
        f93526g = 10.0d;
    }

    public static String[] b() {
        return new String[]{f93527h, f93528i, f93529j};
    }

    public static void c() {
        f93525f = 1024;
        f93526g = 2.0d;
    }

    public static void d() {
        f93525f = 153600;
        f93526g = 300.0d;
    }
}