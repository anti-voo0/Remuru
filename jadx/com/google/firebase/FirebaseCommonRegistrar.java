package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f88066a = "fire-android";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f88067b = "fire-core";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88068c = "device-name";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f88069d = "device-model";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f88070e = "device-brand";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f88071f = "android-target-sdk";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f88072g = "android-min-sdk";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f88073h = "android-platform";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f88074i = "android-installer";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f88075j = "kotlin";

    public static /* synthetic */ String a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? e(installerPackageName) : "";
    }

    public static /* synthetic */ String b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    public static /* synthetic */ String c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    public static /* synthetic */ String d(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
    }

    private static String e(String str) {
        return str.replace(StringUtil.SPACE, '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<com.google.firebase.components.c<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.firebase.platforminfo.c.c());
        arrayList.add(com.google.firebase.heartbeatinfo.g.g());
        arrayList.add(com.google.firebase.platforminfo.h.b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(com.google.firebase.platforminfo.h.b("fire-core", "21.0.0"));
        arrayList.add(com.google.firebase.platforminfo.h.b("device-name", e(Build.PRODUCT)));
        arrayList.add(com.google.firebase.platforminfo.h.b("device-model", e(Build.DEVICE)));
        arrayList.add(com.google.firebase.platforminfo.h.b("device-brand", e(Build.BRAND)));
        arrayList.add(com.google.firebase.platforminfo.h.c("android-target-sdk", new i()));
        arrayList.add(com.google.firebase.platforminfo.h.c("android-min-sdk", new j()));
        arrayList.add(com.google.firebase.platforminfo.h.c("android-platform", new k()));
        arrayList.add(com.google.firebase.platforminfo.h.c("android-installer", new l()));
        String strA = com.google.firebase.platforminfo.e.a();
        if (strA != null) {
            arrayList.add(com.google.firebase.platforminfo.h.b("kotlin", strA));
        }
        return arrayList;
    }
}