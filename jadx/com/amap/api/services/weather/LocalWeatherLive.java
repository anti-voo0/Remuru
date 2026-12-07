package com.amap.api.services.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class LocalWeatherLive implements Parcelable {
    public static final Parcelable.Creator<LocalWeatherLive> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f72474i;

    static class a implements Parcelable.Creator<LocalWeatherLive> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LocalWeatherLive createFromParcel(Parcel parcel) {
            return new LocalWeatherLive(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LocalWeatherLive[] newArray(int i10) {
            return null;
        }
    }

    public LocalWeatherLive() {
    }

    public String a() {
        return this.f72468c;
    }

    public String b() {
        return this.f72467b;
    }

    public String c() {
        return this.f72473h;
    }

    public String d() {
        return this.f72466a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72474i;
    }

    public String f() {
        return this.f72470e;
    }

    public String g() {
        return this.f72469d;
    }

    public String h() {
        return this.f72471f;
    }

    public String i() {
        return this.f72472g;
    }

    public void j(String str) {
        this.f72468c = str;
    }

    public void k(String str) {
        this.f72467b = str;
    }

    public void l(String str) {
        this.f72473h = str;
    }

    public void m(String str) {
        this.f72466a = str;
    }

    public void n(String str) {
        this.f72474i = str;
    }

    public void o(String str) {
        this.f72470e = str;
    }

    public void p(String str) {
        this.f72469d = str;
    }

    public void q(String str) {
        this.f72471f = str;
    }

    public void r(String str) {
        this.f72472g = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72466a);
        parcel.writeString(this.f72467b);
        parcel.writeString(this.f72468c);
        parcel.writeString(this.f72469d);
        parcel.writeString(this.f72470e);
        parcel.writeString(this.f72471f);
        parcel.writeString(this.f72472g);
        parcel.writeString(this.f72473h);
        parcel.writeString(this.f72474i);
    }

    public LocalWeatherLive(Parcel parcel) {
        this.f72466a = parcel.readString();
        this.f72467b = parcel.readString();
        this.f72468c = parcel.readString();
        this.f72469d = parcel.readString();
        this.f72470e = parcel.readString();
        this.f72471f = parcel.readString();
        this.f72472g = parcel.readString();
        this.f72473h = parcel.readString();
        this.f72474i = parcel.readString();
    }
}