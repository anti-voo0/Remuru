package com.bumptech.glide.load.engine.cache;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.m1;

/* JADX INFO: compiled from: MemorySizeCalculator.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f75211e = "MemorySizeCalculator";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m1
    static final int f75212f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f75213g = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f75214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f75215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f75216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f75217d;

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    public static final class a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @m1
        static final int f75218i = 2;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final int f75219j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final float f75220k = 0.4f;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final float f75221l = 0.33f;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final int f75222m = 4194304;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f75223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f75224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f75225c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f75227e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f75226d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f75228f = f75220k;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f75229g = f75221l;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f75230h = 4194304;

        public a(Context context) {
            this.f75227e = f75219j;
            this.f75223a = context;
            this.f75224b = (ActivityManager) context.getSystemService("activity");
            this.f75225c = new b(context.getResources().getDisplayMetrics());
            if (this.f75224b.isLowRamDevice()) {
                this.f75227e = 0.0f;
            }
        }

        public l a() {
            return new l(this);
        }

        @m1
        a b(ActivityManager activityManager) {
            this.f75224b = activityManager;
            return this;
        }

        public a c(int i10) {
            this.f75230h = i10;
            return this;
        }

        public a d(float f10) {
            com.bumptech.glide.util.k.a(f10 >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
            this.f75227e = f10;
            return this;
        }

        public a e(float f10) {
            com.bumptech.glide.util.k.a(f10 >= 0.0f && f10 <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.f75229g = f10;
            return this;
        }

        public a f(float f10) {
            com.bumptech.glide.util.k.a(f10 >= 0.0f && f10 <= 1.0f, "Size multiplier must be between 0 and 1");
            this.f75228f = f10;
            return this;
        }

        public a g(float f10) {
            com.bumptech.glide.util.k.a(f10 >= 0.0f, "Memory cache screens must be greater than or equal to 0");
            this.f75226d = f10;
            return this;
        }

        @m1
        a h(c cVar) {
            this.f75225c = cVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f75231a;

        b(DisplayMetrics displayMetrics) {
            this.f75231a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.engine.cache.l.c
        public int a() {
            return this.f75231a.heightPixels;
        }

        @Override // com.bumptech.glide.load.engine.cache.l.c
        public int b() {
            return this.f75231a.widthPixels;
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    interface c {
        int a();

        int b();
    }

    l(a aVar) {
        this.f75216c = aVar.f75223a;
        int i10 = aVar.f75224b.isLowRamDevice() ? aVar.f75230h / 2 : aVar.f75230h;
        this.f75217d = i10;
        int iC = c(aVar.f75224b, aVar.f75228f, aVar.f75229g);
        float fB = aVar.f75225c.b() * aVar.f75225c.a() * 4;
        int iRound = Math.round(aVar.f75227e * fB);
        int iRound2 = Math.round(fB * aVar.f75226d);
        int i11 = iC - i10;
        if (iRound2 + iRound <= i11) {
            this.f75215b = iRound2;
            this.f75214a = iRound;
        } else {
            float f10 = i11;
            float f11 = aVar.f75227e;
            float f12 = aVar.f75226d;
            float f13 = f10 / (f11 + f12);
            this.f75215b = Math.round(f12 * f13);
            this.f75214a = Math.round(f13 * aVar.f75227e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            f(this.f75215b);
            f(this.f75214a);
            f(i10);
            f(iC);
            aVar.f75224b.getMemoryClass();
            aVar.f75224b.isLowRamDevice();
        }
    }

    private static int c(ActivityManager activityManager, float f10, float f11) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (activityManager.isLowRamDevice()) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i10) {
        return Formatter.formatFileSize(this.f75216c, i10);
    }

    public int a() {
        return this.f75217d;
    }

    public int b() {
        return this.f75214a;
    }

    public int d() {
        return this.f75215b;
    }
}