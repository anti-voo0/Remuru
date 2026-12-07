package com.amap.api.services.weather;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LocalWeatherForecast implements Parcelable {
    public static final Parcelable.Creator<LocalWeatherForecast> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<LocalDayWeatherForecast> f72465e;

    static class a implements Parcelable.Creator<LocalWeatherForecast> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LocalWeatherForecast createFromParcel(Parcel parcel) {
            return new LocalWeatherForecast(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ LocalWeatherForecast[] newArray(int i10) {
            return null;
        }
    }

    public LocalWeatherForecast() {
        this.f72465e = new ArrayList();
    }

    public String a() {
        return this.f72463c;
    }

    public String b() {
        return this.f72462b;
    }

    public String c() {
        return this.f72461a;
    }

    public String d() {
        return this.f72464d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<LocalDayWeatherForecast> e() {
        return this.f72465e;
    }

    public void f(String str) {
        this.f72463c = str;
    }

    public void g(String str) {
        this.f72462b = str;
    }

    public void h(String str) {
        this.f72461a = str;
    }

    public void i(String str) {
        this.f72464d = str;
    }

    public void j(List<LocalDayWeatherForecast> list) {
        this.f72465e = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72461a);
        parcel.writeString(this.f72462b);
        parcel.writeString(this.f72463c);
        parcel.writeString(this.f72464d);
        parcel.writeList(this.f72465e);
    }

    public LocalWeatherForecast(Parcel parcel) {
        this.f72465e = new ArrayList();
        this.f72461a = parcel.readString();
        this.f72462b = parcel.readString();
        this.f72463c = parcel.readString();
        this.f72464d = parcel.readString();
        this.f72465e = parcel.readArrayList(LocalWeatherForecast.class.getClassLoader());
    }
}