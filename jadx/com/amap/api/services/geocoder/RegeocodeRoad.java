package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public final class RegeocodeRoad implements Parcelable {
    public static final Parcelable.Creator<RegeocodeRoad> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f72030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LatLonPoint f72032e;

    static class a implements Parcelable.Creator<RegeocodeRoad> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RegeocodeRoad createFromParcel(Parcel parcel) {
            return new RegeocodeRoad(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RegeocodeRoad[] newArray(int i10) {
            return null;
        }
    }

    /* synthetic */ RegeocodeRoad(Parcel parcel, byte b10) {
        this(parcel);
    }

    public final String a() {
        return this.f72031d;
    }

    public final float b() {
        return this.f72030c;
    }

    public final String c() {
        return this.f72028a;
    }

    public final LatLonPoint d() {
        return this.f72032e;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f72029b;
    }

    public final void f(String str) {
        this.f72031d = str;
    }

    public final void g(float f10) {
        this.f72030c = f10;
    }

    public final void h(String str) {
        this.f72028a = str;
    }

    public final void i(LatLonPoint latLonPoint) {
        this.f72032e = latLonPoint;
    }

    public final void j(String str) {
        this.f72029b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72028a);
        parcel.writeString(this.f72029b);
        parcel.writeFloat(this.f72030c);
        parcel.writeString(this.f72031d);
        parcel.writeValue(this.f72032e);
    }

    public RegeocodeRoad() {
    }

    private RegeocodeRoad(Parcel parcel) {
        this.f72028a = parcel.readString();
        this.f72029b = parcel.readString();
        this.f72030c = parcel.readFloat();
        this.f72031d = parcel.readString();
        this.f72032e = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
    }
}