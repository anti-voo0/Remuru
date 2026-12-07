package com.amap.api.services.geocoder;

import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: compiled from: RegeocodeQuery.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLonPoint f72048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f72049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72050c = "autonavi";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72051d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72052e = "distance";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72053f = "base";

    public d(LatLonPoint latLonPoint, float f10, String str) {
        this.f72048a = latLonPoint;
        this.f72049b = f10;
        h(str);
    }

    public String a() {
        return this.f72053f;
    }

    public String b() {
        return this.f72050c;
    }

    public String c() {
        return this.f72052e;
    }

    public String d() {
        return this.f72051d;
    }

    public LatLonPoint e() {
        return this.f72048a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f72050c;
        if (str == null) {
            if (dVar.f72050c != null) {
                return false;
            }
        } else if (!str.equals(dVar.f72050c)) {
            return false;
        }
        LatLonPoint latLonPoint = this.f72048a;
        if (latLonPoint == null) {
            if (dVar.f72048a != null) {
                return false;
            }
        } else if (!latLonPoint.equals(dVar.f72048a)) {
            return false;
        }
        if (Float.floatToIntBits(this.f72049b) != Float.floatToIntBits(dVar.f72049b) || !this.f72052e.equals(dVar.f72052e)) {
            return false;
        }
        String str2 = this.f72053f;
        if (str2 == null) {
            if (dVar.f72053f != null) {
                return false;
            }
        } else if (!str2.equals(dVar.f72053f)) {
            return false;
        }
        return true;
    }

    public float f() {
        return this.f72049b;
    }

    public void g(String str) {
        this.f72053f = str;
    }

    public void h(String str) {
        if (str != null) {
            if (str.equals("autonavi") || str.equals("gps")) {
                this.f72050c = str;
            }
        }
    }

    public int hashCode() {
        String str = this.f72050c;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        LatLonPoint latLonPoint = this.f72048a;
        return Float.floatToIntBits(this.f72049b) + ((iHashCode + (latLonPoint != null ? latLonPoint.hashCode() : 0)) * 31);
    }

    public void i(String str) {
        this.f72052e = str;
    }

    public void j(String str) {
        this.f72051d = str;
    }

    public void k(LatLonPoint latLonPoint) {
        this.f72048a = latLonPoint;
    }

    public void l(float f10) {
        this.f72049b = f10;
    }
}