package com.qiniu.android.dns;

/* JADX INFO: compiled from: NetworkInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f93628c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f93629d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f93630e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f93631f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f93632g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f93633h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f93634i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f93635j = 999;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f93636k = new e(a.NO_NETWORK, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final e f93637l = new e(a.WIFI, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f93638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f93639b;

    /* JADX INFO: compiled from: NetworkInfo.java */
    public enum a {
        NO_NETWORK,
        WIFI,
        MOBILE
    }

    public e(a aVar, int i10) {
        this.f93639b = aVar;
        this.f93638a = i10;
    }
}