package com.airbnb.lottie.model;

/* JADX INFO: compiled from: Marker.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f70533d = "\r";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f70535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70536c;

    public h(String str, float f10, float f11) {
        this.f70534a = str;
        this.f70536c = f11;
        this.f70535b = f10;
    }

    public float a() {
        return this.f70536c;
    }

    public String b() {
        return this.f70534a;
    }

    public float c() {
        return this.f70535b;
    }

    public boolean d(String str) {
        if (this.f70534a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f70534a.endsWith("\r")) {
            String str2 = this.f70534a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}