package com.amap.api.services.busline;

import androidx.compose.foundation.layout.o9;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BusLineResult.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f71802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<BusLineItem> f71803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f71804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f71805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<com.amap.api.services.core.c> f71806e;

    private b(a aVar, int i10, List<com.amap.api.services.core.c> list, List<String> list2, ArrayList<BusLineItem> arrayList) {
        this.f71803b = new ArrayList<>();
        this.f71805d = new ArrayList();
        this.f71806e = new ArrayList();
        this.f71804c = aVar;
        int iF = aVar.f();
        int iA = o9.a(i10, iF, 1, iF);
        this.f71802a = iA > 30 ? 30 : iA;
        this.f71806e = list;
        this.f71805d = list2;
        this.f71803b = arrayList;
    }

    public static b a(a aVar, int i10, List<com.amap.api.services.core.c> list, List<String> list2, ArrayList<BusLineItem> arrayList) {
        return new b(aVar, i10, list, list2, arrayList);
    }

    public final List<BusLineItem> b() {
        return this.f71803b;
    }

    public final int c() {
        return this.f71802a;
    }

    public final a d() {
        return this.f71804c;
    }

    public final List<com.amap.api.services.core.c> e() {
        return this.f71806e;
    }

    public final List<String> f() {
        return this.f71805d;
    }
}