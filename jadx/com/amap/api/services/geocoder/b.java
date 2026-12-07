package com.amap.api.services.geocoder;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GeocodeResult.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f72041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<GeocodeAddress> f72042b;

    public b(a aVar, List<GeocodeAddress> list) {
        new ArrayList();
        this.f72041a = aVar;
        this.f72042b = list;
    }

    public List<GeocodeAddress> a() {
        return this.f72042b;
    }

    public a b() {
        return this.f72041a;
    }

    public void c(List<GeocodeAddress> list) {
        this.f72042b = list;
    }

    public void d(a aVar) {
        this.f72041a = aVar;
    }
}