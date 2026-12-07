package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class Doorway implements Parcelable {
    public static final Parcelable.Creator<Doorway> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLonPoint f72192b;

    static class a implements Parcelable.Creator<Doorway> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Doorway createFromParcel(Parcel parcel) {
            return new Doorway(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Doorway[] newArray(int i10) {
            return null;
        }
    }

    public Doorway(Parcel parcel) {
        this.f72191a = parcel.readString();
        this.f72192b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }

    public LatLonPoint a() {
        return this.f72192b;
    }

    public String b() {
        return this.f72191a;
    }

    public void c(LatLonPoint latLonPoint) {
        this.f72192b = latLonPoint;
    }

    public void d(String str) {
        this.f72191a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72191a);
        parcel.writeParcelable(this.f72192b, i10);
    }

    public Doorway() {
    }
}