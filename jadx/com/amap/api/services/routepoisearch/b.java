package com.amap.api.services.routepoisearch;

import com.amap.api.col.s.d3;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.routepoisearch.a;
import java.util.List;

/* JADX INFO: compiled from: RoutePOISearchQuery.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLonPoint f72443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLonPoint f72444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f72445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a.b f72446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f72447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<LatLonPoint> f72448f;

    public b(LatLonPoint latLonPoint, LatLonPoint latLonPoint2, int i10, a.b bVar, int i11) {
        this.f72443a = latLonPoint;
        this.f72444b = latLonPoint2;
        this.f72445c = i10;
        this.f72446d = bVar;
        this.f72447e = i11;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e10) {
            d3.h(e10, "RoutePOISearchQuery", "RoutePOISearchQueryclone");
        }
        List<LatLonPoint> list = this.f72448f;
        return (list == null || list.size() <= 0) ? new b(this.f72443a, this.f72444b, this.f72445c, this.f72446d, this.f72447e) : new b(this.f72448f, this.f72446d, this.f72447e);
    }

    public LatLonPoint b() {
        return this.f72443a;
    }

    public int c() {
        return this.f72445c;
    }

    public List<LatLonPoint> d() {
        return this.f72448f;
    }

    public int e() {
        return this.f72447e;
    }

    public a.b f() {
        return this.f72446d;
    }

    public LatLonPoint g() {
        return this.f72444b;
    }

    public b(List<LatLonPoint> list, a.b bVar, int i10) {
        this.f72448f = list;
        this.f72446d = bVar;
        this.f72447e = i10;
    }
}