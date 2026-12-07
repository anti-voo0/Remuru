package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public final class StreetNumber implements Parcelable {
    public static final Parcelable.Creator<StreetNumber> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLonPoint f72035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f72037e;

    static class a implements Parcelable.Creator<StreetNumber> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StreetNumber createFromParcel(Parcel parcel) {
            return new StreetNumber(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ StreetNumber[] newArray(int i10) {
            return null;
        }
    }

    /* synthetic */ StreetNumber(Parcel parcel, byte b10) {
        this(parcel);
    }

    public final String a() {
        return this.f72036d;
    }

    public final float b() {
        return this.f72037e;
    }

    public final LatLonPoint c() {
        return this.f72035c;
    }

    public final String d() {
        return this.f72034b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f72033a;
    }

    public final void f(String str) {
        this.f72036d = str;
    }

    public final void g(float f10) {
        this.f72037e = f10;
    }

    public final void h(LatLonPoint latLonPoint) {
        this.f72035c = latLonPoint;
    }

    public final void i(String str) {
        this.f72034b = str;
    }

    public final void j(String str) {
        this.f72033a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72033a);
        parcel.writeString(this.f72034b);
        parcel.writeValue(this.f72035c);
        parcel.writeString(this.f72036d);
        parcel.writeFloat(this.f72037e);
    }

    public StreetNumber() {
    }

    private StreetNumber(Parcel parcel) {
        this.f72033a = parcel.readString();
        this.f72034b = parcel.readString();
        this.f72035c = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f72036d = parcel.readString();
        this.f72037e = parcel.readFloat();
    }
}