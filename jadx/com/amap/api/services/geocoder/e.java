package com.amap.api.services.geocoder;

/* JADX INFO: compiled from: RegeocodeResult.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f72054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RegeocodeAddress f72055b;

    public e(d dVar, RegeocodeAddress regeocodeAddress) {
        this.f72054a = dVar;
        this.f72055b = regeocodeAddress;
    }

    public RegeocodeAddress a() {
        return this.f72055b;
    }

    public d b() {
        return this.f72054a;
    }

    public void c(RegeocodeAddress regeocodeAddress) {
        this.f72055b = regeocodeAddress;
    }

    public void d(d dVar) {
        this.f72054a = dVar;
    }
}