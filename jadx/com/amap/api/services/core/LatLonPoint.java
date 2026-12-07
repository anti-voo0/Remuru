package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class LatLonPoint implements Parcelable {
    public static final Parcelable.Creator<LatLonPoint> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f71922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f71923b;

    static class a implements Parcelable.Creator<LatLonPoint> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LatLonPoint createFromParcel(Parcel parcel) {
            return new LatLonPoint(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LatLonPoint[] newArray(int i10) {
            return new LatLonPoint[i10];
        }
    }

    public LatLonPoint(double d10, double d11) {
        this.f71922a = d10;
        this.f71923b = d11;
    }

    public LatLonPoint a() {
        return new LatLonPoint(this.f71922a, this.f71923b);
    }

    public double b() {
        return this.f71922a;
    }

    public double c() {
        return this.f71923b;
    }

    public void d(double d10) {
        this.f71922a = d10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(double d10) {
        this.f71923b = d10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LatLonPoint latLonPoint = (LatLonPoint) obj;
        return Double.doubleToLongBits(this.f71922a) == Double.doubleToLongBits(latLonPoint.f71922a) && Double.doubleToLongBits(this.f71923b) == Double.doubleToLongBits(latLonPoint.f71923b);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f71922a);
        int i10 = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f71923b);
        return (i10 * 31) + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2));
    }

    public String toString() {
        return this.f71922a + "," + this.f71923b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeDouble(this.f71922a);
        parcel.writeDouble(this.f71923b);
    }

    protected LatLonPoint(Parcel parcel) {
        this.f71922a = parcel.readDouble();
        this.f71923b = parcel.readDouble();
    }
}