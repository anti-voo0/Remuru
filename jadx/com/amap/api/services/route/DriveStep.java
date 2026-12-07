package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DriveStep implements Parcelable {
    public static final Parcelable.Creator<DriveStep> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f72216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f72217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f72218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f72220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<LatLonPoint> f72221i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f72222j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f72223k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<RouteSearchCity> f72224l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<TMC> f72225m;

    static class a implements Parcelable.Creator<DriveStep> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveStep createFromParcel(Parcel parcel) {
            return new DriveStep(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DriveStep[] newArray(int i10) {
            return null;
        }
    }

    public DriveStep(Parcel parcel) {
        this.f72221i = new ArrayList();
        this.f72224l = new ArrayList();
        this.f72225m = new ArrayList();
        this.f72213a = parcel.readString();
        this.f72214b = parcel.readString();
        this.f72215c = parcel.readString();
        this.f72216d = parcel.readFloat();
        this.f72217e = parcel.readFloat();
        this.f72218f = parcel.readFloat();
        this.f72219g = parcel.readString();
        this.f72220h = parcel.readFloat();
        this.f72221i = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f72222j = parcel.readString();
        this.f72223k = parcel.readString();
        this.f72224l = parcel.createTypedArrayList(RouteSearchCity.CREATOR);
        this.f72225m = parcel.createTypedArrayList(TMC.CREATOR);
    }

    public String a() {
        return this.f72222j;
    }

    public String b() {
        return this.f72223k;
    }

    public float c() {
        return this.f72216d;
    }

    public float d() {
        return this.f72220h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72213a;
    }

    public String f() {
        return this.f72214b;
    }

    public List<LatLonPoint> g() {
        return this.f72221i;
    }

    public String h() {
        return this.f72215c;
    }

    public List<RouteSearchCity> i() {
        return this.f72224l;
    }

    public List<TMC> j() {
        return this.f72225m;
    }

    public float k() {
        return this.f72218f;
    }

    public String l() {
        return this.f72219g;
    }

    public float m() {
        return this.f72217e;
    }

    public void n(String str) {
        this.f72222j = str;
    }

    public void o(String str) {
        this.f72223k = str;
    }

    public void p(float f10) {
        this.f72216d = f10;
    }

    public void q(float f10) {
        this.f72220h = f10;
    }

    public void r(String str) {
        this.f72213a = str;
    }

    public void s(String str) {
        this.f72214b = str;
    }

    public void t(List<LatLonPoint> list) {
        this.f72221i = list;
    }

    public void u(String str) {
        this.f72215c = str;
    }

    public void v(List<RouteSearchCity> list) {
        this.f72224l = list;
    }

    public void w(List<TMC> list) {
        this.f72225m = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72213a);
        parcel.writeString(this.f72214b);
        parcel.writeString(this.f72215c);
        parcel.writeFloat(this.f72216d);
        parcel.writeFloat(this.f72217e);
        parcel.writeFloat(this.f72218f);
        parcel.writeString(this.f72219g);
        parcel.writeFloat(this.f72220h);
        parcel.writeTypedList(this.f72221i);
        parcel.writeString(this.f72222j);
        parcel.writeString(this.f72223k);
        parcel.writeTypedList(this.f72224l);
        parcel.writeTypedList(this.f72225m);
    }

    public void x(float f10) {
        this.f72218f = f10;
    }

    public void y(String str) {
        this.f72219g = str;
    }

    public void z(float f10) {
        this.f72217e = f10;
    }

    public DriveStep() {
        this.f72221i = new ArrayList();
        this.f72224l = new ArrayList();
        this.f72225m = new ArrayList();
    }
}