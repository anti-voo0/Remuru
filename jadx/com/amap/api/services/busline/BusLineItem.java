package com.amap.api.services.busline;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.col.s.d3;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BusLineItem implements Parcelable {
    public static final Parcelable.Creator<BusLineItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f71774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<LatLonPoint> f71778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<LatLonPoint> f71779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f71780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f71781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f71782i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Date f71783j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Date f71784k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f71785l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f71786m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f71787n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<BusStationItem> f71788o;

    static class a implements Parcelable.Creator<BusLineItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusLineItem createFromParcel(Parcel parcel) {
            return new BusLineItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusLineItem[] newArray(int i10) {
            return null;
        }
    }

    public BusLineItem() {
        this.f71778e = new ArrayList();
        this.f71779f = new ArrayList();
        this.f71788o = new ArrayList();
    }

    public void A(Date date) {
        if (date == null) {
            this.f71784k = null;
        } else {
            this.f71784k = (Date) date.clone();
        }
    }

    public void B(String str) {
        this.f71781h = str;
    }

    public void C(String str) {
        this.f71782i = str;
    }

    public void D(float f10) {
        this.f71787n = f10;
    }

    public float a() {
        return this.f71786m;
    }

    public List<LatLonPoint> b() {
        return this.f71779f;
    }

    public String c() {
        return this.f71785l;
    }

    public String d() {
        return this.f71780g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f71775b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BusLineItem busLineItem = (BusLineItem) obj;
        String str = this.f71780g;
        if (str == null) {
            if (busLineItem.f71780g != null) {
                return false;
            }
        } else if (!str.equals(busLineItem.f71780g)) {
            return false;
        }
        return true;
    }

    public String f() {
        return this.f71776c;
    }

    public List<BusStationItem> g() {
        return this.f71788o;
    }

    public String h() {
        return this.f71777d;
    }

    public int hashCode() {
        String str = this.f71780g;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public List<LatLonPoint> i() {
        return this.f71778e;
    }

    public float j() {
        return this.f71774a;
    }

    public Date k() {
        Date date = this.f71783j;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public Date l() {
        Date date = this.f71784k;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public String m() {
        return this.f71781h;
    }

    public String n() {
        return this.f71782i;
    }

    public float o() {
        return this.f71787n;
    }

    public void p(float f10) {
        this.f71786m = f10;
    }

    public void q(List<LatLonPoint> list) {
        this.f71779f = list;
    }

    public void r(String str) {
        this.f71785l = str;
    }

    public void s(String str) {
        this.f71780g = str;
    }

    public void t(String str) {
        this.f71775b = str;
    }

    public String toString() {
        return this.f71775b + " " + d3.d(this.f71783j) + "-" + d3.d(this.f71784k);
    }

    public void u(String str) {
        this.f71776c = str;
    }

    public void v(List<BusStationItem> list) {
        this.f71788o = list;
    }

    public void w(String str) {
        this.f71777d = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f71774a);
        parcel.writeString(this.f71775b);
        parcel.writeString(this.f71776c);
        parcel.writeString(this.f71777d);
        parcel.writeList(this.f71778e);
        parcel.writeList(this.f71779f);
        parcel.writeString(this.f71780g);
        parcel.writeString(this.f71781h);
        parcel.writeString(this.f71782i);
        parcel.writeString(d3.d(this.f71783j));
        parcel.writeString(d3.d(this.f71784k));
        parcel.writeString(this.f71785l);
        parcel.writeFloat(this.f71786m);
        parcel.writeFloat(this.f71787n);
        parcel.writeList(this.f71788o);
    }

    public void x(List<LatLonPoint> list) {
        this.f71778e = list;
    }

    public void y(float f10) {
        this.f71774a = f10;
    }

    public void z(Date date) {
        if (date == null) {
            this.f71783j = null;
        } else {
            this.f71783j = (Date) date.clone();
        }
    }

    public BusLineItem(Parcel parcel) {
        this.f71778e = new ArrayList();
        this.f71779f = new ArrayList();
        this.f71788o = new ArrayList();
        this.f71774a = parcel.readFloat();
        this.f71775b = parcel.readString();
        this.f71776c = parcel.readString();
        this.f71777d = parcel.readString();
        this.f71778e = parcel.readArrayList(LatLonPoint.class.getClassLoader());
        this.f71779f = parcel.readArrayList(LatLonPoint.class.getClassLoader());
        this.f71780g = parcel.readString();
        this.f71781h = parcel.readString();
        this.f71782i = parcel.readString();
        this.f71783j = d3.m(parcel.readString());
        this.f71784k = d3.m(parcel.readString());
        this.f71785l = parcel.readString();
        this.f71786m = parcel.readFloat();
        this.f71787n = parcel.readFloat();
        this.f71788o = parcel.readArrayList(BusStationItem.class.getClassLoader());
    }
}