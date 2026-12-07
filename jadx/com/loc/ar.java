package com.loc;

import android.os.Build;

/* JADX INFO: compiled from: Rom.java */
/* JADX INFO: loaded from: classes5.dex */
public enum ar {
    MIUI(y.c("IeGlhb21p")),
    Flyme(y.c("IbWVpenU")),
    RH(y.c("IaHVhd2Vp")),
    ColorOS(y.c("Ib3Bwbw")),
    FuntouchOS(y.c("Idml2bw")),
    SmartisanOS(y.c("Mc21hcnRpc2Fu")),
    AmigoOS(y.c("IYW1pZ28")),
    EUI(y.c("IbGV0dg")),
    Sense(y.c("EaHRj")),
    LG(y.c("EbGdl")),
    Google(y.c("IZ29vZ2xl")),
    NubiaUI(y.c("IbnViaWE")),
    Other("");


    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f91581n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f91582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f91583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f91584q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f91585r = Build.MANUFACTURER;

    ar(String str) {
        this.f91581n = str;
    }

    public final String a() {
        return this.f91581n;
    }

    public final String b() {
        return this.f91583p;
    }

    @Override // java.lang.Enum
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ROM{name='");
        sb2.append(name());
        sb2.append("',versionCode=");
        sb2.append(this.f91582o);
        sb2.append(", versionName='");
        sb2.append(this.f91584q);
        sb2.append("',ma=");
        sb2.append(this.f91581n);
        sb2.append("',manufacturer=");
        return android.support.v4.media.c.a(sb2, this.f91585r, "'}");
    }

    public final void a(int i10) {
        this.f91582o = i10;
    }

    public final void b(String str) {
        this.f91584q = str;
    }

    public final void a(String str) {
        this.f91583p = str;
    }
}