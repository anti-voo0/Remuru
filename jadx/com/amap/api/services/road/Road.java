package com.amap.api.services.road;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class Road implements Parcelable {
    public static final Parcelable.Creator<Road> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f72150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LatLonPoint f72152f;

    static class a implements Parcelable.Creator<Road> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Road createFromParcel(Parcel parcel) {
            return new Road(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Road[] newArray(int i10) {
            return null;
        }
    }

    public Road() {
    }

    public LatLonPoint a() {
        return this.f72152f;
    }

    public String b() {
        return this.f72149c;
    }

    public String c() {
        return this.f72147a;
    }

    public String d() {
        return this.f72148b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float e() {
        return this.f72150d;
    }

    public String f() {
        return this.f72151e;
    }

    public void g(LatLonPoint latLonPoint) {
        this.f72152f = latLonPoint;
    }

    public void h(String str) {
        this.f72149c = str;
    }

    public void i(String str) {
        this.f72147a = str;
    }

    public void j(String str) {
        this.f72148b = str;
    }

    public void k(float f10) {
        this.f72150d = f10;
    }

    public void l(String str) {
        this.f72151e = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72147a);
        parcel.writeString(this.f72148b);
        parcel.writeString(this.f72149c);
        parcel.writeFloat(this.f72150d);
        parcel.writeString(this.f72151e);
        parcel.writeValue(this.f72152f);
    }

    public Road(String str, String str2) {
        this.f72147a = str;
        this.f72148b = str2;
    }

    protected Road(Parcel parcel) {
        this.f72147a = parcel.readString();
        this.f72148b = parcel.readString();
        this.f72149c = parcel.readString();
        this.f72150d = parcel.readFloat();
        this.f72151e = parcel.readString();
        this.f72152f = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
    }
}