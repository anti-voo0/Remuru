package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class TaxiItem implements Parcelable {
    public static final Parcelable.Creator<TaxiItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLonPoint f72378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLonPoint f72379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f72380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f72381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72382e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72383f;

    static class a implements Parcelable.Creator<TaxiItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TaxiItem createFromParcel(Parcel parcel) {
            return new TaxiItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TaxiItem[] newArray(int i10) {
            return new TaxiItem[i10];
        }
    }

    public TaxiItem() {
    }

    public LatLonPoint a() {
        return this.f72379b;
    }

    public float b() {
        return this.f72380c;
    }

    public float c() {
        return this.f72381d;
    }

    public LatLonPoint d() {
        return this.f72378a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72382e;
    }

    public String f() {
        return this.f72383f;
    }

    public void g(LatLonPoint latLonPoint) {
        this.f72379b = latLonPoint;
    }

    public void h(float f10) {
        this.f72380c = f10;
    }

    public void i(float f10) {
        this.f72381d = f10;
    }

    public void j(LatLonPoint latLonPoint) {
        this.f72378a = latLonPoint;
    }

    public void k(String str) {
        this.f72382e = str;
    }

    public void l(String str) {
        this.f72383f = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f72378a, i10);
        parcel.writeParcelable(this.f72379b, i10);
        parcel.writeFloat(this.f72380c);
        parcel.writeFloat(this.f72381d);
        parcel.writeString(this.f72382e);
        parcel.writeString(this.f72383f);
    }

    protected TaxiItem(Parcel parcel) {
        this.f72378a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f72379b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f72380c = parcel.readFloat();
        this.f72381d = parcel.readFloat();
        this.f72382e = parcel.readString();
        this.f72383f = parcel.readString();
    }
}