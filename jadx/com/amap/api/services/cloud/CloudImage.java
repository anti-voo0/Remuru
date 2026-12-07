package com.amap.api.services.cloud;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class CloudImage implements Parcelable {
    public static final Parcelable.Creator<CloudImage> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71822c;

    static class a implements Parcelable.Creator<CloudImage> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CloudImage createFromParcel(Parcel parcel) {
            return new CloudImage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CloudImage[] newArray(int i10) {
            return new CloudImage[i10];
        }
    }

    public CloudImage(String str, String str2, String str3) {
        this.f71820a = str;
        this.f71821b = str2;
        this.f71822c = str3;
    }

    public String a() {
        return this.f71820a;
    }

    public String b() {
        return this.f71821b;
    }

    public String c() {
        return this.f71822c;
    }

    public void d(String str) {
        this.f71820a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(String str) {
        this.f71821b = str;
    }

    public void f(String str) {
        this.f71822c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71820a);
        parcel.writeString(this.f71821b);
        parcel.writeString(this.f71822c);
    }

    public CloudImage(Parcel parcel) {
        this.f71820a = parcel.readString();
        this.f71821b = parcel.readString();
        this.f71822c = parcel.readString();
    }
}