package com.amap.api.services.weather;

import com.amap.api.col.s.d3;

/* JADX INFO: compiled from: WeatherSearchQuery.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f72480c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f72481d = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f72483b;

    public d(String str, int i10) {
        this.f72482a = str;
        this.f72483b = i10;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e10) {
            d3.h(e10, "WeatherSearchQuery", "clone");
        }
        return new d(this.f72482a, this.f72483b);
    }

    public String b() {
        return this.f72482a;
    }

    public int c() {
        return this.f72483b;
    }

    public d() {
        this.f72483b = 1;
    }
}