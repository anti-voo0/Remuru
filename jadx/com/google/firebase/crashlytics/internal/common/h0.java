package com.google.firebase.crashlytics.internal.common;

import android.content.Context;

/* JADX INFO: compiled from: InstallerPackageNameProvider.java */
/* JADX INFO: loaded from: classes5.dex */
class h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f88485b = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f88486a;

    h0() {
    }

    private static String b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    synchronized String a(Context context) {
        try {
            if (this.f88486a == null) {
                this.f88486a = b(context);
            }
        } finally {
        }
        return "".equals(this.f88486a) ? null : this.f88486a;
    }
}