package com.qiniu.android.http.request;

import java.net.InetAddress;

/* JADX INFO: compiled from: IUploadServer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f93851a = "http_version_1";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f93852b = "http_version_2";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f93853c = "http_version_3";

    protected e() {
    }

    public abstract String a();

    public abstract String b();

    public InetAddress c() {
        String strD = d();
        String strA = a();
        if (a() == null || strD == null || strD.length() == 0) {
            return null;
        }
        try {
            return InetAddress.getByAddress(strA, InetAddress.getByName(strD).getAddress());
        } catch (Exception unused) {
            return null;
        }
    }

    public abstract String d();

    public abstract Long e();

    public abstract String f();

    public abstract String g();

    public boolean h() {
        String strB = b();
        if (strB == null) {
            return false;
        }
        return strB.equals(f93852b);
    }

    public boolean i() {
        String strB = b();
        if (strB == null) {
            return false;
        }
        return strB.equals(f93853c);
    }
}