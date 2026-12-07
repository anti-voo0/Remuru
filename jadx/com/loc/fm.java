package com.loc;

import com.amap.api.location.AMapLocation;

/* JADX INFO: compiled from: LastLocationInfo.java */
/* JADX INFO: loaded from: classes5.dex */
@bb(a = "c")
public class fm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @bc(a = "a2", b = 6)
    private String f92365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @bc(a = "a3", b = 5)
    private long f92366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @bc(a = "a4", b = 6)
    private String f92367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AMapLocation f92368d;

    public final AMapLocation a() {
        return this.f92368d;
    }

    public final String b() {
        return this.f92367c;
    }

    public final String c() {
        return this.f92365a;
    }

    public final long d() {
        return this.f92366b;
    }

    public final void a(long j10) {
        this.f92366b = j10;
    }

    public final void b(String str) {
        this.f92365a = str;
    }

    public final void a(AMapLocation aMapLocation) {
        this.f92368d = aMapLocation;
    }

    public final void a(String str) {
        this.f92367c = str;
    }
}