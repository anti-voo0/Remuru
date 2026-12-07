package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public final class GeocodeAddress implements Parcelable {
    public static final Parcelable.Creator<GeocodeAddress> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LatLonPoint f72006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f72007j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f72008k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f72009l;

    static class a implements Parcelable.Creator<GeocodeAddress> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ GeocodeAddress createFromParcel(Parcel parcel) {
            return new GeocodeAddress(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ GeocodeAddress[] newArray(int i10) {
            return null;
        }
    }

    /* synthetic */ GeocodeAddress(Parcel parcel, byte b10) {
        this(parcel);
    }

    public final String a() {
        return this.f72005h;
    }

    public final String b() {
        return this.f72004g;
    }

    public final String c() {
        return this.f72000c;
    }

    public final String d() {
        return this.f72008k;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f72001d;
    }

    public final String f() {
        return this.f71998a;
    }

    public final LatLonPoint g() {
        return this.f72006i;
    }

    public final String h() {
        return this.f72007j;
    }

    public final String i() {
        return this.f72003f;
    }

    public final String j() {
        return this.f72009l;
    }

    public final String k() {
        return this.f71999b;
    }

    public final String l() {
        return this.f72002e;
    }

    public final void m(String str) {
        this.f72005h = str;
    }

    public final void n(String str) {
        this.f72004g = str;
    }

    public final void o(String str) {
        this.f72000c = str;
    }

    public final void p(String str) {
        this.f72008k = str;
    }

    public final void q(String str) {
        this.f72001d = str;
    }

    public final void r(String str) {
        this.f71998a = str;
    }

    public final void s(LatLonPoint latLonPoint) {
        this.f72006i = latLonPoint;
    }

    public final void t(String str) {
        this.f72007j = str;
    }

    public final void u(String str) {
        this.f72003f = str;
    }

    public final void v(String str) {
        this.f72009l = str;
    }

    public final void w(String str) {
        this.f71999b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71998a);
        parcel.writeString(this.f71999b);
        parcel.writeString(this.f72000c);
        parcel.writeString(this.f72001d);
        parcel.writeString(this.f72002e);
        parcel.writeString(this.f72003f);
        parcel.writeString(this.f72004g);
        parcel.writeString(this.f72005h);
        parcel.writeValue(this.f72006i);
        parcel.writeString(this.f72007j);
        parcel.writeString(this.f72008k);
        parcel.writeString(this.f72009l);
    }

    public final void x(String str) {
        this.f72002e = str;
    }

    public GeocodeAddress() {
    }

    private GeocodeAddress(Parcel parcel) {
        this.f71998a = parcel.readString();
        this.f71999b = parcel.readString();
        this.f72000c = parcel.readString();
        this.f72001d = parcel.readString();
        this.f72002e = parcel.readString();
        this.f72003f = parcel.readString();
        this.f72004g = parcel.readString();
        this.f72005h = parcel.readString();
        this.f72006i = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f72007j = parcel.readString();
        this.f72008k = parcel.readString();
        this.f72009l = parcel.readString();
    }
}