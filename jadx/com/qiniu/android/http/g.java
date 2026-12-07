package com.qiniu.android.http;

import com.qiniu.android.utils.z;
import java.nio.charset.Charset;
import java.util.Random;

/* JADX INFO: compiled from: UserAgent.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f93769c = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f93770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f93771b;

    private g() {
        String strA = a();
        this.f93770a = strA;
        this.f93771b = c(strA);
    }

    private static String a() {
        return System.currentTimeMillis() + "" + new Random().nextInt(999);
    }

    static String c(String str) {
        return String.format("QiniuAndroid%s/%s (%s; %s; %s", z.o() ? "_Debug" : "", "8.8.0", z.u(), z.t(), str);
    }

    public static g d() {
        return f93769c;
    }

    public String b(String str) {
        String strTrim = ("" + str).trim();
        if (strTrim.length() > 15) {
            strTrim = strTrim.substring(0, Math.min(16, strTrim.length()));
        }
        return new String(androidx.fragment.app.c.a(new StringBuilder(), this.f93771b, "; ", strTrim, ")").getBytes(Charset.forName("ISO-8859-1")));
    }
}