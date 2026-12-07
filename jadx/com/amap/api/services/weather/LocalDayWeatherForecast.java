package com.amap.api.services.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class LocalDayWeatherForecast implements Parcelable {
    public static final Parcelable.Creator<LocalDayWeatherForecast> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f72459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f72460j;

    static class a implements Parcelable.Creator<LocalDayWeatherForecast> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LocalDayWeatherForecast createFromParcel(Parcel parcel) {
            return new LocalDayWeatherForecast(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LocalDayWeatherForecast[] newArray(int i10) {
            return null;
        }
    }

    public LocalDayWeatherForecast() {
    }

    public String a() {
        return this.f72451a;
    }

    public String b() {
        return this.f72455e;
    }

    public String c() {
        return this.f72453c;
    }

    public String d() {
        return this.f72457g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72459i;
    }

    public String f() {
        return this.f72456f;
    }

    public String g() {
        return this.f72454d;
    }

    public String h() {
        return this.f72458h;
    }

    public String i() {
        return this.f72460j;
    }

    public String j() {
        return this.f72452b;
    }

    public void k(String str) {
        this.f72451a = str;
    }

    public void l(String str) {
        this.f72455e = str;
    }

    public void m(String str) {
        this.f72453c = str;
    }

    public void n(String str) {
        this.f72457g = str;
    }

    public void o(String str) {
        this.f72459i = str;
    }

    public void p(String str) {
        this.f72456f = str;
    }

    public void q(String str) {
        this.f72454d = str;
    }

    public void r(String str) {
        this.f72458h = str;
    }

    public void s(String str) {
        this.f72460j = str;
    }

    public void t(String str) {
        this.f72452b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72451a);
        parcel.writeString(this.f72452b);
        parcel.writeString(this.f72453c);
        parcel.writeString(this.f72454d);
        parcel.writeString(this.f72455e);
        parcel.writeString(this.f72456f);
        parcel.writeString(this.f72457g);
        parcel.writeString(this.f72458h);
        parcel.writeString(this.f72459i);
        parcel.writeString(this.f72460j);
    }

    public LocalDayWeatherForecast(Parcel parcel) {
        this.f72451a = parcel.readString();
        this.f72452b = parcel.readString();
        this.f72453c = parcel.readString();
        this.f72454d = parcel.readString();
        this.f72455e = parcel.readString();
        this.f72456f = parcel.readString();
        this.f72457g = parcel.readString();
        this.f72458h = parcel.readString();
        this.f72459i = parcel.readString();
        this.f72460j = parcel.readString();
    }
}