package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class SearchCity implements Parcelable {
    public static final Parcelable.Creator<SearchCity> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72374c;

    static class a implements Parcelable.Creator<SearchCity> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SearchCity createFromParcel(Parcel parcel) {
            return new SearchCity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SearchCity[] newArray(int i10) {
            return null;
        }
    }

    public SearchCity(Parcel parcel) {
        this.f72372a = parcel.readString();
        this.f72373b = parcel.readString();
        this.f72374c = parcel.readString();
    }

    public String a() {
        return this.f72374c;
    }

    public String b() {
        return this.f72372a;
    }

    public String c() {
        return this.f72373b;
    }

    public void d(String str) {
        this.f72372a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(String str) {
        this.f72373b = str;
    }

    public void f(String str) {
        this.f72374c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72372a);
        parcel.writeString(this.f72373b);
        parcel.writeString(this.f72374c);
    }

    public SearchCity() {
    }
}