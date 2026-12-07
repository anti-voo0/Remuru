package com.amap.api.services.help;

import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: compiled from: InputtipsQuery.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f72067c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72068d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LatLonPoint f72069e;

    public b(String str, String str2) {
        this.f72065a = str;
        this.f72066b = str2;
    }

    public String a() {
        return this.f72066b;
    }

    public boolean b() {
        return this.f72067c;
    }

    public String c() {
        return this.f72065a;
    }

    public LatLonPoint d() {
        return this.f72069e;
    }

    public String e() {
        return this.f72068d;
    }

    public void f(boolean z10) {
        this.f72067c = z10;
    }

    public void g(LatLonPoint latLonPoint) {
        this.f72069e = latLonPoint;
    }

    public void h(String str) {
        this.f72068d = str;
    }
}