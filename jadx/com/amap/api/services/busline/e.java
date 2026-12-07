package com.amap.api.services.busline;

import androidx.compose.foundation.layout.o9;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BusStationResult.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f71814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<BusStationItem> f71815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f71816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f71817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<com.amap.api.services.core.c> f71818e;

    private e(d dVar, int i10, List<com.amap.api.services.core.c> list, List<String> list2, ArrayList<BusStationItem> arrayList) {
        this.f71815b = new ArrayList<>();
        this.f71817d = new ArrayList();
        this.f71818e = new ArrayList();
        this.f71816c = dVar;
        int iD = dVar.d();
        int iA = o9.a(i10, iD, 1, iD);
        this.f71814a = iA > 30 ? 30 : iA;
        this.f71818e = list;
        this.f71817d = list2;
        this.f71815b = arrayList;
    }

    public static e a(d dVar, int i10, List<com.amap.api.services.core.c> list, List<String> list2, ArrayList<BusStationItem> arrayList) {
        return new e(dVar, i10, list, list2, arrayList);
    }

    public final List<BusStationItem> b() {
        return this.f71815b;
    }

    public final int c() {
        return this.f71814a;
    }

    public final d d() {
        return this.f71816c;
    }

    public final List<com.amap.api.services.core.c> e() {
        return this.f71818e;
    }

    public final List<String> f() {
        return this.f71817d;
    }
}