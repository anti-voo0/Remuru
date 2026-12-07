package com.qiniu.android.http.dns;

/* JADX INFO: compiled from: DnsSource.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f93728a = "doh";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f93729b = "dns";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f93730c = "dnspod";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f93731d = "system";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f93732e = "customized";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f93733f = "none";

    private h() {
    }

    public static boolean a(String str) {
        return str != null && str.contains("customized");
    }

    public static boolean b(String str) {
        return str != null && str.contains("dnspod");
    }

    public static boolean c(String str) {
        return str != null && str.contains("doh");
    }

    public static boolean d(String str) {
        return str != null && str.contains("system");
    }

    public static boolean e(String str) {
        return str != null && str.contains("dns");
    }
}