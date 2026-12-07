package com.google.android.material.internal;

import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.o0;
import java.util.Locale;

/* JADX INFO: compiled from: ManufacturerUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f79640a = "lge";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f79641b = "samsung";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f79642c = "meizu";

    private l() {
    }

    @o0
    private static String a() {
        String str = Build.MANUFACTURER;
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    public static boolean b() {
        return c() || e();
    }

    public static boolean c() {
        return a().equals("lge");
    }

    public static boolean d() {
        return a().equals("meizu");
    }

    public static boolean e() {
        return a().equals("samsung");
    }
}