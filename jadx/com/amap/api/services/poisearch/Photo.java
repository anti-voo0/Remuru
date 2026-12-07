package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class Photo implements Parcelable {
    public static final Parcelable.Creator<Photo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72095b;

    static class a implements Parcelable.Creator<Photo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Photo createFromParcel(Parcel parcel) {
            return new Photo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Photo[] newArray(int i10) {
            return null;
        }
    }

    public Photo() {
    }

    public final String a() {
        return this.f72094a;
    }

    public final String b() {
        return this.f72095b;
    }

    public final void c(String str) {
        this.f72094a = str;
    }

    public final void d(String str) {
        this.f72095b = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72094a);
        parcel.writeString(this.f72095b);
    }

    public Photo(String str, String str2) {
        this.f72094a = str;
        this.f72095b = str2;
    }

    public Photo(Parcel parcel) {
        this.f72094a = parcel.readString();
        this.f72095b = parcel.readString();
    }
}