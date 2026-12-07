package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.m1;
import java.io.File;

/* JADX INFO: compiled from: HardwareConfigState.java */
/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m1
    static final int f75767f = 128;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f75768g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final File f75769h = new File("/proc/self/fd");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f75770i = 50;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f75771j = 700;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f75772k = 20000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile v f75773l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f75775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f75776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private int f75777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private boolean f75778e = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f75774a = d();

    @m1
    v() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f75775b = 20000;
            this.f75776c = 0;
        } else {
            this.f75775b = 700;
            this.f75776c = 128;
        }
    }

    public static v a() {
        if (f75773l == null) {
            synchronized (v.class) {
                try {
                    if (f75773l == null) {
                        f75773l = new v();
                    }
                } finally {
                }
            }
        }
        return f75773l;
    }

    private synchronized boolean b() {
        try {
            boolean z10 = true;
            int i10 = this.f75777d + 1;
            this.f75777d = i10;
            if (i10 >= 50) {
                this.f75777d = 0;
                if (f75769h.list().length >= this.f75775b) {
                    z10 = false;
                }
                this.f75778e = z10;
                if (!z10) {
                    Log.isLoggable("Downsampler", 5);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f75778e;
    }

    private static boolean d() {
        String str = Build.MODEL;
        if (str == null || str.length() < 7) {
            return true;
        }
        String strSubstring = str.substring(0, 7);
        strSubstring.getClass();
        switch (strSubstring) {
            case "SM-A520":
            case "SM-G930":
            case "SM-G935":
            case "SM-G960":
            case "SM-G965":
            case "SM-J720":
            case "SM-N935":
                if (Build.VERSION.SDK_INT != 26) {
                }
                break;
        }
        return true;
    }

    public boolean c(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        return z10 && this.f75774a && !z11 && i10 >= (i12 = this.f75776c) && i11 >= i12 && b();
    }

    @TargetApi(26)
    boolean e(int i10, int i11, BitmapFactory.Options options, boolean z10, boolean z11) {
        boolean zC = c(i10, i11, z10, z11);
        if (zC) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zC;
    }
}