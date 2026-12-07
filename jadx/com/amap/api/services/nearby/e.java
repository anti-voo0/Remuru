package com.amap.api.services.nearby;

import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: compiled from: UploadInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f72088a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLonPoint f72090c;

    public int a() {
        return this.f72088a;
    }

    public LatLonPoint b() {
        return this.f72090c;
    }

    public String c() {
        return this.f72089b;
    }

    public void d(int i10) {
        if (i10 == 0 || i10 == 1) {
            this.f72088a = i10;
        } else {
            this.f72088a = 1;
        }
    }

    public void e(LatLonPoint latLonPoint) {
        this.f72090c = latLonPoint;
    }

    public void f(String str) {
        this.f72089b = str;
    }
}