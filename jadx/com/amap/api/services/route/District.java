package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class District implements Parcelable {
    public static final Parcelable.Creator<District> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72190b;

    static class a implements Parcelable.Creator<District> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ District createFromParcel(Parcel parcel) {
            return new District(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ District[] newArray(int i10) {
            return null;
        }
    }

    public District(Parcel parcel) {
        this.f72189a = parcel.readString();
        this.f72190b = parcel.readString();
    }

    public String a() {
        return this.f72190b;
    }

    public String b() {
        return this.f72189a;
    }

    public void c(String str) {
        this.f72190b = str;
    }

    public void d(String str) {
        this.f72189a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72189a);
        parcel.writeString(this.f72190b);
    }

    public District() {
    }
}