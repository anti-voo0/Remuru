package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class DistanceItem implements Parcelable {
    public static final Parcelable.Creator<DistanceItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f72168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f72169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f72170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f72171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f72172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f72173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f72175i;

    static class a implements Parcelable.Creator<DistanceItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistanceItem createFromParcel(Parcel parcel) {
            return new DistanceItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DistanceItem[] newArray(int i10) {
            return new DistanceItem[i10];
        }
    }

    public DistanceItem() {
        this.f72167a = 1;
        this.f72168b = 2;
        this.f72169c = 3;
        this.f72170d = 1;
        this.f72171e = 1;
        this.f72172f = 0.0f;
        this.f72173g = 0.0f;
    }

    public int a() {
        return this.f72171e;
    }

    public float b() {
        return this.f72172f;
    }

    public float c() {
        return this.f72173g;
    }

    public int d() {
        return this.f72175i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72174h;
    }

    public int f() {
        return this.f72170d;
    }

    public void g(int i10) {
        this.f72171e = i10;
    }

    public void h(float f10) {
        this.f72172f = f10;
    }

    public void i(float f10) {
        this.f72173g = f10;
    }

    public void j(int i10) {
        this.f72175i = i10;
    }

    public void k(String str) {
        this.f72174h = str;
    }

    public void l(int i10) {
        this.f72170d = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f72170d);
        parcel.writeInt(this.f72171e);
        parcel.writeFloat(this.f72172f);
        parcel.writeFloat(this.f72173g);
        parcel.writeString(this.f72174h);
        parcel.writeInt(this.f72175i);
    }

    protected DistanceItem(Parcel parcel) {
        this.f72167a = 1;
        this.f72168b = 2;
        this.f72169c = 3;
        this.f72170d = 1;
        this.f72171e = 1;
        this.f72172f = 0.0f;
        this.f72173g = 0.0f;
        this.f72170d = parcel.readInt();
        this.f72171e = parcel.readInt();
        this.f72172f = parcel.readFloat();
        this.f72173g = parcel.readFloat();
        this.f72174h = parcel.readString();
        this.f72175i = parcel.readInt();
    }
}