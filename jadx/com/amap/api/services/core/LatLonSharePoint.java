package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class LatLonSharePoint extends LatLonPoint implements Parcelable {
    public static final Parcelable.Creator<LatLonSharePoint> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71924c;

    static class a implements Parcelable.Creator<LatLonSharePoint> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LatLonSharePoint createFromParcel(Parcel parcel) {
            return new LatLonSharePoint(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LatLonSharePoint[] newArray(int i10) {
            return new LatLonSharePoint[i10];
        }
    }

    public LatLonSharePoint(double d10, double d11, String str) {
        super(d10, d11);
        this.f71924c = str;
    }

    @Override // com.amap.api.services.core.LatLonPoint, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.services.core.LatLonPoint
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        LatLonSharePoint latLonSharePoint = (LatLonSharePoint) obj;
        String str = this.f71924c;
        if (str == null) {
            if (latLonSharePoint.f71924c != null) {
                return false;
            }
        } else if (!str.equals(latLonSharePoint.f71924c)) {
            return false;
        }
        return true;
    }

    public String f() {
        return this.f71924c;
    }

    public void g(String str) {
        this.f71924c = str;
    }

    @Override // com.amap.api.services.core.LatLonPoint
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f71924c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // com.amap.api.services.core.LatLonPoint
    public String toString() {
        return super.toString() + "," + this.f71924c;
    }

    @Override // com.amap.api.services.core.LatLonPoint, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.f71924c);
    }

    protected LatLonSharePoint(Parcel parcel) {
        super(parcel);
        this.f71924c = parcel.readString();
    }
}