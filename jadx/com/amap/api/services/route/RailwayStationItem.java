package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class RailwayStationItem implements Parcelable {
    public static final Parcelable.Creator<RailwayStationItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLonPoint f72235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f72238f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f72239g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f72240h;

    static class a implements Parcelable.Creator<RailwayStationItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RailwayStationItem createFromParcel(Parcel parcel) {
            return new RailwayStationItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RailwayStationItem[] newArray(int i10) {
            return new RailwayStationItem[i10];
        }
    }

    public RailwayStationItem() {
        this.f72238f = false;
        this.f72239g = false;
    }

    public String a() {
        return this.f72236d;
    }

    public String b() {
        return this.f72233a;
    }

    public LatLonPoint c() {
        return this.f72235c;
    }

    public String d() {
        return this.f72234b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72237e;
    }

    public float f() {
        return this.f72240h;
    }

    public boolean g() {
        return this.f72239g;
    }

    public boolean h() {
        return this.f72238f;
    }

    public void i(String str) {
        this.f72236d = str;
    }

    public void j(String str) {
        this.f72233a = str;
    }

    public void k(LatLonPoint latLonPoint) {
        this.f72235c = latLonPoint;
    }

    public void l(String str) {
        this.f72234b = str;
    }

    public void m(String str) {
        this.f72237e = str;
    }

    public void n(float f10) {
        this.f72240h = f10;
    }

    public void o(boolean z10) {
        this.f72239g = z10;
    }

    public void p(boolean z10) {
        this.f72238f = z10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72233a);
        parcel.writeString(this.f72234b);
        parcel.writeParcelable(this.f72235c, i10);
        parcel.writeString(this.f72236d);
        parcel.writeString(this.f72237e);
        parcel.writeBooleanArray(new boolean[]{this.f72238f, this.f72239g});
        parcel.writeFloat(this.f72240h);
    }

    protected RailwayStationItem(Parcel parcel) {
        this.f72238f = false;
        this.f72239g = false;
        this.f72233a = parcel.readString();
        this.f72234b = parcel.readString();
        this.f72235c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f72236d = parcel.readString();
        this.f72237e = parcel.readString();
        boolean[] zArr = new boolean[2];
        parcel.readBooleanArray(zArr);
        this.f72238f = zArr[0];
        this.f72239g = zArr[1];
        this.f72240h = parcel.readFloat();
    }
}