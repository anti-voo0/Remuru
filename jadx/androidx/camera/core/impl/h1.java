package androidx.camera.core.impl;

import android.os.Build;

/* JADX INFO: compiled from: DeviceProperties.java */
/* JADX INFO: loaded from: classes.dex */
@r5.c
public abstract class h1 {
    @androidx.annotation.o0
    public static h1 a() {
        return new f(Build.MANUFACTURER, Build.MODEL, Build.VERSION.SDK_INT);
    }

    @androidx.annotation.o0
    public static h1 b(@androidx.annotation.o0 String str, @androidx.annotation.o0 String str2, int i10) {
        return new f(str, str2, i10);
    }

    @androidx.annotation.o0
    public abstract String c();

    @androidx.annotation.o0
    public abstract String d();

    public abstract int e();
}