package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class BusinessArea implements Parcelable {
    public static final Parcelable.Creator<BusinessArea> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLonPoint f71996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71997b;

    static class a implements Parcelable.Creator<BusinessArea> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusinessArea createFromParcel(Parcel parcel) {
            return new BusinessArea(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusinessArea[] newArray(int i10) {
            return new BusinessArea[i10];
        }
    }

    public BusinessArea() {
    }

    public LatLonPoint a() {
        return this.f71996a;
    }

    public String b() {
        return this.f71997b;
    }

    public void c(LatLonPoint latLonPoint) {
        this.f71996a = latLonPoint;
    }

    public void d(String str) {
        this.f71997b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f71996a, i10);
        parcel.writeString(this.f71997b);
    }

    public BusinessArea(Parcel parcel) {
        this.f71996a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f71997b = parcel.readString();
    }
}