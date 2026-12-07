package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RideStep implements Parcelable {
    public static final Parcelable.Creator<RideStep> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f72247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f72248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<LatLonPoint> f72249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72251h;

    static class a implements Parcelable.Creator<RideStep> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RideStep createFromParcel(Parcel parcel) {
            return new RideStep(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RideStep[] newArray(int i10) {
            return new RideStep[i10];
        }
    }

    public RideStep() {
        this.f72249f = new ArrayList();
    }

    public String a() {
        return this.f72250g;
    }

    public String b() {
        return this.f72251h;
    }

    public float c() {
        return this.f72247d;
    }

    public float d() {
        return this.f72248e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72244a;
    }

    public String f() {
        return this.f72245b;
    }

    public List<LatLonPoint> g() {
        return this.f72249f;
    }

    public String h() {
        return this.f72246c;
    }

    public void i(String str) {
        this.f72250g = str;
    }

    public void j(String str) {
        this.f72251h = str;
    }

    public void k(float f10) {
        this.f72247d = f10;
    }

    public void l(float f10) {
        this.f72248e = f10;
    }

    public void m(String str) {
        this.f72244a = str;
    }

    public void n(String str) {
        this.f72245b = str;
    }

    public void o(List<LatLonPoint> list) {
        this.f72249f = list;
    }

    public void p(String str) {
        this.f72246c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72244a);
        parcel.writeString(this.f72245b);
        parcel.writeString(this.f72246c);
        parcel.writeFloat(this.f72247d);
        parcel.writeFloat(this.f72248e);
        parcel.writeTypedList(this.f72249f);
        parcel.writeString(this.f72250g);
        parcel.writeString(this.f72251h);
    }

    protected RideStep(Parcel parcel) {
        this.f72249f = new ArrayList();
        this.f72244a = parcel.readString();
        this.f72245b = parcel.readString();
        this.f72246c = parcel.readString();
        this.f72247d = parcel.readFloat();
        this.f72248e = parcel.readFloat();
        this.f72249f = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f72250g = parcel.readString();
        this.f72251h = parcel.readString();
    }
}