package com.qiniu.android.collect;

import com.qiniu.android.utils.z;

/* JADX INFO: compiled from: ReportConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f93421h = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f93424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f93425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f93426e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f93428g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f93422a = com.qiniu.android.common.c.f93521b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f93423b = com.qiniu.android.common.c.f93526g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f93427f = "uplog.qbox.me";

    private a() {
        String str = com.qiniu.android.common.c.f93523d;
        if (str != null) {
            this.f93426e = str;
        } else {
            this.f93426e = z.q() + "/report";
        }
        this.f93425d = com.qiniu.android.common.c.f93524e;
        this.f93424c = com.qiniu.android.common.c.f93525f;
        this.f93428g = 10;
    }

    public static a a() {
        return f93421h;
    }
}