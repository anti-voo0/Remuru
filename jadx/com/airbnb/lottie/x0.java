package com.airbnb.lottie;

import android.graphics.Bitmap;
import androidx.annotation.c1;

/* JADX INFO: compiled from: LottieImageAsset.java */
/* JADX INFO: loaded from: classes3.dex */
public class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f70885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f70886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f70887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f70888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f70889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private Bitmap f70890f;

    @androidx.annotation.c1({c1.a.LIBRARY})
    public x0(int i10, int i11, String str, String str2, String str3) {
        this.f70885a = i10;
        this.f70886b = i11;
        this.f70887c = str;
        this.f70888d = str2;
        this.f70889e = str3;
    }

    @androidx.annotation.q0
    public Bitmap a() {
        return this.f70890f;
    }

    public String b() {
        return this.f70889e;
    }

    public String c() {
        return this.f70888d;
    }

    public int d() {
        return this.f70886b;
    }

    public String e() {
        return this.f70887c;
    }

    public int f() {
        return this.f70885a;
    }

    public boolean g() {
        if (this.f70890f == null) {
            return this.f70888d.startsWith("data:") && this.f70888d.indexOf("base64,") > 0;
        }
        return true;
    }

    public void h(@androidx.annotation.q0 Bitmap bitmap) {
        this.f70890f = bitmap;
    }
}