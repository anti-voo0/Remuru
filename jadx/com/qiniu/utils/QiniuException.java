package com.qiniu.utils;

/* JADX INFO: loaded from: classes5.dex */
public class QiniuException extends Exception {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f94574d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f94575e = -2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f94576f = -3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f94577g = -4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f94578h = -5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f94579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f94580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Exception f94581c;

    public QiniuException(int i10, String str, String str2) {
        super(str2);
        this.f94581c = null;
        this.f94579a = i10;
        this.f94580b = str;
    }

    public static QiniuException a(String str, Exception exc) {
        return new QiniuException(-1, str, exc);
    }

    public static QiniuException b(String str) {
        return new QiniuException(-4, "", str);
    }

    public QiniuException(int i10, String str, Exception exc) {
        super(str);
        this.f94579a = i10;
        this.f94581c = exc;
        this.f94580b = "";
    }
}