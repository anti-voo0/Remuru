package com.amap.api.services.road;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class Crossroad extends Road implements Parcelable {
    public static final Parcelable.Creator<Crossroad> CREATOR = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f72141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f72143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f72144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f72145k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f72146l;

    static class a implements Parcelable.Creator<Crossroad> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Crossroad createFromParcel(Parcel parcel) {
            return new Crossroad(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Crossroad[] newArray(int i10) {
            return null;
        }
    }

    /* synthetic */ Crossroad(Parcel parcel, byte b10) {
        this(parcel);
    }

    @Override // com.amap.api.services.road.Road, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String m() {
        return this.f72142h;
    }

    public final float n() {
        return this.f72141g;
    }

    public final String o() {
        return this.f72143i;
    }

    public final String p() {
        return this.f72144j;
    }

    public final String q() {
        return this.f72145k;
    }

    public final String r() {
        return this.f72146l;
    }

    public final void s(String str) {
        this.f72142h = str;
    }

    public final void t(float f10) {
        this.f72141g = f10;
    }

    public final void u(String str) {
        this.f72143i = str;
    }

    public final void v(String str) {
        this.f72144j = str;
    }

    public final void w(String str) {
        this.f72145k = str;
    }

    @Override // com.amap.api.services.road.Road, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeFloat(this.f72141g);
        parcel.writeString(this.f72142h);
        parcel.writeString(this.f72143i);
        parcel.writeString(this.f72144j);
        parcel.writeString(this.f72145k);
        parcel.writeString(this.f72146l);
    }

    public final void x(String str) {
        this.f72146l = str;
    }

    public Crossroad() {
    }

    private Crossroad(Parcel parcel) {
        super(parcel);
        this.f72141g = parcel.readFloat();
        this.f72142h = parcel.readString();
        this.f72143i = parcel.readString();
        this.f72144j = parcel.readString();
        this.f72145k = parcel.readString();
        this.f72146l = parcel.readString();
    }
}