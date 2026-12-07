package com.airbnb.lottie.model;

import android.graphics.Typeface;
import androidx.annotation.c1;
import androidx.annotation.q0;

/* JADX INFO: compiled from: Font.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f70423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f70424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f70425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private Typeface f70426e;

    public c(String str, String str2, String str3, float f10) {
        this.f70422a = str;
        this.f70423b = str2;
        this.f70424c = str3;
        this.f70425d = f10;
    }

    float a() {
        return this.f70425d;
    }

    public String b() {
        return this.f70422a;
    }

    public String c() {
        return this.f70423b;
    }

    public String d() {
        return this.f70424c;
    }

    @q0
    public Typeface e() {
        return this.f70426e;
    }

    public void f(@q0 Typeface typeface) {
        this.f70426e = typeface;
    }
}