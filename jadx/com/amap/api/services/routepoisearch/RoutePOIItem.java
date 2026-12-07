package com.amap.api.services.routepoisearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class RoutePOIItem implements Parcelable {
    public static final Parcelable.Creator<RoutePOIItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLonPoint f72429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f72430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f72431e;

    static class a implements Parcelable.Creator<RoutePOIItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RoutePOIItem createFromParcel(Parcel parcel) {
            return new RoutePOIItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RoutePOIItem[] newArray(int i10) {
            return new RoutePOIItem[i10];
        }
    }

    public RoutePOIItem() {
    }

    public float a() {
        return this.f72430d;
    }

    public float b() {
        return this.f72431e;
    }

    public String c() {
        return this.f72427a;
    }

    public LatLonPoint d() {
        return this.f72429c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72428b;
    }

    public void f(float f10) {
        this.f72430d = f10;
    }

    public void g(float f10) {
        this.f72431e = f10;
    }

    public void h(String str) {
        this.f72427a = str;
    }

    public void i(LatLonPoint latLonPoint) {
        this.f72429c = latLonPoint;
    }

    public void j(String str) {
        this.f72428b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72427a);
        parcel.writeString(this.f72428b);
        parcel.writeParcelable(this.f72429c, i10);
        parcel.writeFloat(this.f72430d);
        parcel.writeFloat(this.f72431e);
    }

    protected RoutePOIItem(Parcel parcel) {
        this.f72427a = parcel.readString();
        this.f72428b = parcel.readString();
        this.f72429c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f72430d = parcel.readFloat();
        this.f72431e = parcel.readFloat();
    }
}