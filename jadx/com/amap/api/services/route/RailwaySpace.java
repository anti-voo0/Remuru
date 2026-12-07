package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class RailwaySpace implements Parcelable {
    public static final Parcelable.Creator<RailwaySpace> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f72232b;

    static class a implements Parcelable.Creator<RailwaySpace> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RailwaySpace createFromParcel(Parcel parcel) {
            return new RailwaySpace(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RailwaySpace[] newArray(int i10) {
            return new RailwaySpace[i10];
        }
    }

    public RailwaySpace(String str, float f10) {
        this.f72231a = str;
        this.f72232b = f10;
    }

    public String a() {
        return this.f72231a;
    }

    public float b() {
        return this.f72232b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72231a);
        parcel.writeFloat(this.f72232b);
    }

    protected RailwaySpace(Parcel parcel) {
        this.f72231a = parcel.readString();
        this.f72232b = parcel.readFloat();
    }
}