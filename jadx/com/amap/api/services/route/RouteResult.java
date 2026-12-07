package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class RouteResult implements Parcelable {
    public static final Parcelable.Creator<RouteResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLonPoint f72271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLonPoint f72272b;

    static class a implements Parcelable.Creator<RouteResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteResult createFromParcel(Parcel parcel) {
            return new RouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RouteResult[] newArray(int i10) {
            return new RouteResult[i10];
        }
    }

    public RouteResult(Parcel parcel) {
        this.f72271a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f72272b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public LatLonPoint a() {
        return this.f72271a;
    }

    public LatLonPoint b() {
        return this.f72272b;
    }

    public void c(LatLonPoint latLonPoint) {
        this.f72271a = latLonPoint;
    }

    public void d(LatLonPoint latLonPoint) {
        this.f72272b = latLonPoint;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f72271a, i10);
        parcel.writeParcelable(this.f72272b, i10);
    }

    public RouteResult() {
    }
}