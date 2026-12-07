package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: loaded from: classes3.dex */
public class SubPoiItem implements Parcelable {
    public static final Parcelable.Creator<SubPoiItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f72101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LatLonPoint f72102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72104g;

    static class a implements Parcelable.Creator<SubPoiItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SubPoiItem createFromParcel(Parcel parcel) {
            return new SubPoiItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SubPoiItem[] newArray(int i10) {
            return null;
        }
    }

    public SubPoiItem(String str, LatLonPoint latLonPoint, String str2, String str3) {
        this.f72098a = str;
        this.f72102e = latLonPoint;
        this.f72099b = str2;
        this.f72103f = str3;
    }

    public int a() {
        return this.f72101d;
    }

    public LatLonPoint b() {
        return this.f72102e;
    }

    public String c() {
        return this.f72098a;
    }

    public String d() {
        return this.f72103f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72100c;
    }

    public String f() {
        return this.f72104g;
    }

    public String g() {
        return this.f72099b;
    }

    public void h(int i10) {
        this.f72101d = i10;
    }

    public void i(LatLonPoint latLonPoint) {
        this.f72102e = latLonPoint;
    }

    public void j(String str) {
        this.f72098a = str;
    }

    public void k(String str) {
        this.f72103f = str;
    }

    public void l(String str) {
        this.f72100c = str;
    }

    public void m(String str) {
        this.f72104g = str;
    }

    public void n(String str) {
        this.f72099b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72098a);
        parcel.writeString(this.f72099b);
        parcel.writeString(this.f72100c);
        parcel.writeInt(this.f72101d);
        parcel.writeValue(this.f72102e);
        parcel.writeString(this.f72103f);
        parcel.writeString(this.f72104g);
    }

    public SubPoiItem(Parcel parcel) {
        this.f72098a = parcel.readString();
        this.f72099b = parcel.readString();
        this.f72100c = parcel.readString();
        this.f72101d = parcel.readInt();
        this.f72102e = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f72103f = parcel.readString();
        this.f72104g = parcel.readString();
    }
}