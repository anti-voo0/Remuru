package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RouteRailwayItem extends Railway implements Parcelable {
    public static final Parcelable.Creator<RouteRailwayItem> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f72264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RailwayStationItem f72266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RailwayStationItem f72267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<RailwayStationItem> f72268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<Railway> f72269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<RailwaySpace> f72270k;

    static class a implements Parcelable.Creator<RouteRailwayItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteRailwayItem createFromParcel(Parcel parcel) {
            return new RouteRailwayItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RouteRailwayItem[] newArray(int i10) {
            return new RouteRailwayItem[i10];
        }
    }

    public RouteRailwayItem() {
        this.f72268i = new ArrayList();
        this.f72269j = new ArrayList();
        this.f72270k = new ArrayList();
    }

    @Override // com.amap.api.services.route.Railway, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<Railway> e() {
        return this.f72269j;
    }

    public RailwayStationItem f() {
        return this.f72267h;
    }

    public RailwayStationItem g() {
        return this.f72266g;
    }

    public float h() {
        return this.f72264e;
    }

    public List<RailwaySpace> i() {
        return this.f72270k;
    }

    public String j() {
        return this.f72262c;
    }

    public String k() {
        return this.f72263d;
    }

    public String l() {
        return this.f72265f;
    }

    public List<RailwayStationItem> m() {
        return this.f72268i;
    }

    public void n(List<Railway> list) {
        this.f72269j = list;
    }

    public void o(RailwayStationItem railwayStationItem) {
        this.f72267h = railwayStationItem;
    }

    public void p(RailwayStationItem railwayStationItem) {
        this.f72266g = railwayStationItem;
    }

    public void q(float f10) {
        this.f72264e = f10;
    }

    public void r(List<RailwaySpace> list) {
        this.f72270k = list;
    }

    public void s(String str) {
        this.f72262c = str;
    }

    public void t(String str) {
        this.f72263d = str;
    }

    public void u(String str) {
        this.f72265f = str;
    }

    public void v(List<RailwayStationItem> list) {
        this.f72268i = list;
    }

    @Override // com.amap.api.services.route.Railway, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.f72262c);
        parcel.writeString(this.f72263d);
        parcel.writeFloat(this.f72264e);
        parcel.writeString(this.f72265f);
        parcel.writeParcelable(this.f72266g, i10);
        parcel.writeParcelable(this.f72267h, i10);
        parcel.writeTypedList(this.f72268i);
        parcel.writeTypedList(this.f72269j);
        parcel.writeTypedList(this.f72270k);
    }

    protected RouteRailwayItem(Parcel parcel) {
        super(parcel);
        this.f72268i = new ArrayList();
        this.f72269j = new ArrayList();
        this.f72270k = new ArrayList();
        this.f72262c = parcel.readString();
        this.f72263d = parcel.readString();
        this.f72264e = parcel.readFloat();
        this.f72265f = parcel.readString();
        this.f72266g = (RailwayStationItem) parcel.readParcelable(RailwayStationItem.class.getClassLoader());
        this.f72267h = (RailwayStationItem) parcel.readParcelable(RailwayStationItem.class.getClassLoader());
        this.f72268i = parcel.createTypedArrayList(RailwayStationItem.CREATOR);
        this.f72269j = parcel.createTypedArrayList(Railway.CREATOR);
        this.f72270k = parcel.createTypedArrayList(RailwaySpace.CREATOR);
    }
}