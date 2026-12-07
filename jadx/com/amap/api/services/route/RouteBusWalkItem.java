package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class RouteBusWalkItem extends WalkPath implements Parcelable {
    public static final Parcelable.Creator<RouteBusWalkItem> CREATOR = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LatLonPoint f72258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LatLonPoint f72259f;

    static class a implements Parcelable.Creator<RouteBusWalkItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteBusWalkItem createFromParcel(Parcel parcel) {
            return new RouteBusWalkItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RouteBusWalkItem[] newArray(int i10) {
            return null;
        }
    }

    public RouteBusWalkItem(Parcel parcel) {
        super(parcel);
        this.f72258e = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f72259f = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    @Override // com.amap.api.services.route.WalkPath, com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonPoint i() {
        return this.f72259f;
    }

    public LatLonPoint j() {
        return this.f72258e;
    }

    public void k(LatLonPoint latLonPoint) {
        this.f72259f = latLonPoint;
    }

    public void l(LatLonPoint latLonPoint) {
        this.f72258e = latLonPoint;
    }

    @Override // com.amap.api.services.route.WalkPath, com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeParcelable(this.f72258e, i10);
        parcel.writeParcelable(this.f72259f, i10);
    }

    public RouteBusWalkItem() {
    }
}