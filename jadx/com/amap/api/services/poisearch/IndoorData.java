package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class IndoorData implements Parcelable {
    public static final Parcelable.Creator<IndoorData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f72092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72093c;

    static class a implements Parcelable.Creator<IndoorData> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ IndoorData createFromParcel(Parcel parcel) {
            return new IndoorData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ IndoorData[] newArray(int i10) {
            return new IndoorData[i10];
        }
    }

    public IndoorData(String str, int i10, String str2) {
        this.f72091a = str;
        this.f72092b = i10;
        this.f72093c = str2;
    }

    public int a() {
        return this.f72092b;
    }

    public String b() {
        return this.f72093c;
    }

    public String c() {
        return this.f72091a;
    }

    public void d(int i10) {
        this.f72092b = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(String str) {
        this.f72093c = str;
    }

    public void f(String str) {
        this.f72091a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72091a);
        parcel.writeInt(this.f72092b);
        parcel.writeString(this.f72093c);
    }

    protected IndoorData(Parcel parcel) {
        this.f72091a = parcel.readString();
        this.f72092b = parcel.readInt();
        this.f72093c = parcel.readString();
    }
}