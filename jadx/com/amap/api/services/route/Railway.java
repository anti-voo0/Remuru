package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class Railway implements Parcelable {
    public static final Parcelable.Creator<Railway> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72230b;

    static class a implements Parcelable.Creator<Railway> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Railway createFromParcel(Parcel parcel) {
            return new Railway(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Railway[] newArray(int i10) {
            return new Railway[i10];
        }
    }

    public Railway() {
    }

    public String a() {
        return this.f72229a;
    }

    public String b() {
        return this.f72230b;
    }

    public void c(String str) {
        this.f72229a = str;
    }

    public void d(String str) {
        this.f72230b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72229a);
        parcel.writeString(this.f72230b);
    }

    protected Railway(Parcel parcel) {
        this.f72229a = parcel.readString();
        this.f72230b = parcel.readString();
    }
}