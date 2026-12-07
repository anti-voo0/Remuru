package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class RoutePlanResult implements Parcelable {
    public static final Parcelable.Creator<RoutePlanResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLonPoint f72260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLonPoint f72261b;

    static class a implements Parcelable.Creator<RoutePlanResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RoutePlanResult createFromParcel(Parcel parcel) {
            return new RoutePlanResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RoutePlanResult[] newArray(int i10) {
            return new RoutePlanResult[i10];
        }
    }

    public RoutePlanResult(Parcel parcel) {
        this.f72260a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f72261b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public LatLonPoint a() {
        return this.f72260a;
    }

    public LatLonPoint b() {
        return this.f72261b;
    }

    public void c(LatLonPoint latLonPoint) {
        this.f72260a = latLonPoint;
    }

    public void d(LatLonPoint latLonPoint) {
        this.f72261b = latLonPoint;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f72260a, i10);
        parcel.writeParcelable(this.f72261b, i10);
    }

    public RoutePlanResult() {
    }
}