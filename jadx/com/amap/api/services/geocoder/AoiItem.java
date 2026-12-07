package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class AoiItem implements Parcelable {
    public static final Parcelable.Creator<AoiItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LatLonPoint f71994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Float f71995e;

    static class a implements Parcelable.Creator<AoiItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AoiItem createFromParcel(Parcel parcel) {
            return new AoiItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ AoiItem[] newArray(int i10) {
            return new AoiItem[i10];
        }
    }

    public AoiItem() {
    }

    public String a() {
        return this.f71993c;
    }

    public Float b() {
        return this.f71995e;
    }

    public LatLonPoint c() {
        return this.f71994d;
    }

    public String d() {
        return this.f71991a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f71992b;
    }

    public void f(String str) {
        this.f71993c = str;
    }

    public void g(Float f10) {
        this.f71995e = f10;
    }

    public void h(String str) {
        this.f71991a = str;
    }

    public void i(LatLonPoint latLonPoint) {
        this.f71994d = latLonPoint;
    }

    public void j(String str) {
        this.f71992b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71991a);
        parcel.writeString(this.f71992b);
        parcel.writeString(this.f71993c);
        parcel.writeParcelable(this.f71994d, i10);
        parcel.writeFloat(this.f71995e.floatValue());
    }

    public AoiItem(Parcel parcel) {
        this.f71991a = parcel.readString();
        this.f71992b = parcel.readString();
        this.f71993c = parcel.readString();
        this.f71994d = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f71995e = Float.valueOf(parcel.readFloat());
    }
}