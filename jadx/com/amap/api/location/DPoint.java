package com.amap.api.location;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class DPoint implements Parcelable {
    public static final Parcelable.Creator<DPoint> CREATOR = new Parcelable.Creator<DPoint>() { // from class: com.amap.api.location.DPoint.1
        private static DPoint a(Parcel parcel) {
            return new DPoint(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DPoint createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DPoint[] newArray(int i10) {
            return a(i10);
        }

        private static DPoint[] a(int i10) {
            return new DPoint[i10];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f71767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f71768b;

    public DPoint() {
        this.f71767a = 0.0d;
        this.f71768b = 0.0d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DPoint)) {
            return false;
        }
        DPoint dPoint = (DPoint) obj;
        return this.f71768b == dPoint.f71768b && this.f71767a == dPoint.f71767a;
    }

    public double getLatitude() {
        return this.f71768b;
    }

    public double getLongitude() {
        return this.f71767a;
    }

    public int hashCode() {
        return Double.valueOf((this.f71768b + this.f71767a) * 1000000.0d).intValue();
    }

    public void setLatitude(double d10) {
        if (d10 > 90.0d) {
            d10 = 90.0d;
        }
        if (d10 < -90.0d) {
            d10 = -90.0d;
        }
        this.f71768b = d10;
    }

    public void setLongitude(double d10) {
        if (d10 > 180.0d) {
            d10 = 180.0d;
        }
        if (d10 < -180.0d) {
            d10 = -180.0d;
        }
        this.f71767a = d10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeDouble(this.f71767a);
        parcel.writeDouble(this.f71768b);
    }

    public DPoint(double d10, double d11) {
        this.f71767a = 0.0d;
        this.f71768b = 0.0d;
        d11 = d11 > 180.0d ? 180.0d : d11;
        d11 = d11 < -180.0d ? -180.0d : d11;
        d10 = d10 > 90.0d ? 90.0d : d10;
        d10 = d10 < -90.0d ? -90.0d : d10;
        this.f71767a = d11;
        this.f71768b = d10;
    }

    protected DPoint(Parcel parcel) {
        this.f71767a = 0.0d;
        this.f71768b = 0.0d;
        this.f71767a = parcel.readDouble();
        this.f71768b = parcel.readDouble();
    }
}