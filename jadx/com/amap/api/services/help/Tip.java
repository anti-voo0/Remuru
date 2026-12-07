package com.amap.api.services.help;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class Tip implements Parcelable {
    public static final Parcelable.Creator<Tip> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLonPoint f72057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72063h;

    static class a implements Parcelable.Creator<Tip> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Tip createFromParcel(Parcel parcel) {
            return new Tip(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Tip[] newArray(int i10) {
            return null;
        }
    }

    /* synthetic */ Tip(Parcel parcel, byte b10) {
        this(parcel);
    }

    public String a() {
        return this.f72060e;
    }

    public String b() {
        return this.f72061f;
    }

    public String c() {
        return this.f72059d;
    }

    public String d() {
        return this.f72058c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72056a;
    }

    public LatLonPoint f() {
        return this.f72057b;
    }

    public String g() {
        return this.f72062g;
    }

    public void h(String str) {
        this.f72060e = str;
    }

    public void i(String str) {
        this.f72061f = str;
    }

    public void j(String str) {
        this.f72059d = str;
    }

    public void k(String str) {
        this.f72056a = str;
    }

    public void l(String str) {
        this.f72058c = str;
    }

    public void m(LatLonPoint latLonPoint) {
        this.f72057b = latLonPoint;
    }

    public void n(String str) {
        this.f72062g = str;
    }

    public String toString() {
        return "name:" + this.f72058c + " district:" + this.f72059d + " adcode:" + this.f72060e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72058c);
        parcel.writeString(this.f72060e);
        parcel.writeString(this.f72059d);
        parcel.writeString(this.f72056a);
        parcel.writeValue(this.f72057b);
        parcel.writeString(this.f72061f);
        parcel.writeString(this.f72062g);
        parcel.writeString(this.f72063h);
    }

    public Tip() {
        this.f72063h = "";
    }

    private Tip(Parcel parcel) {
        this.f72063h = "";
        this.f72058c = parcel.readString();
        this.f72060e = parcel.readString();
        this.f72059d = parcel.readString();
        this.f72056a = parcel.readString();
        this.f72057b = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f72061f = parcel.readString();
        this.f72062g = parcel.readString();
        this.f72063h = parcel.readString();
    }
}