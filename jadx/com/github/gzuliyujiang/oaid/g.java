package com.github.gzuliyujiang.oaid;

/* JADX INFO: compiled from: OAIDLog.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f77168a = "OAID";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f77169b;

    private g() {
    }

    public static void a() {
        f77169b = true;
    }

    public static void b(Object log) {
        if (f77169b) {
            if (log == null) {
                log = "<null>";
            }
            log.toString();
        }
    }
}