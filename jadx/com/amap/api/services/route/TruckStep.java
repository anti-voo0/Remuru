package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TruckStep implements Parcelable {
    public static final Parcelable.Creator<TruckStep> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f72406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f72407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f72408f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f72410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<LatLonPoint> f72411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f72412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f72413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<RouteSearchCity> f72414l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<TMC> f72415m;

    static class a implements Parcelable.Creator<TruckStep> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TruckStep createFromParcel(Parcel parcel) {
            return new TruckStep(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TruckStep[] newArray(int i10) {
            return new TruckStep[i10];
        }
    }

    public TruckStep() {
    }

    public String a() {
        return this.f72412j;
    }

    public String b() {
        return this.f72413k;
    }

    public float c() {
        return this.f72407e;
    }

    public float d() {
        return this.f72410h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72403a;
    }

    public String f() {
        return this.f72404b;
    }

    public List<LatLonPoint> g() {
        return this.f72411i;
    }

    public String h() {
        return this.f72405c;
    }

    public List<RouteSearchCity> i() {
        return this.f72414l;
    }

    public List<TMC> j() {
        return this.f72415m;
    }

    public float k() {
        return this.f72408f;
    }

    public String l() {
        return this.f72409g;
    }

    public float m() {
        return this.f72406d;
    }

    public void n(String str) {
        this.f72412j = str;
    }

    public void o(String str) {
        this.f72413k = str;
    }

    public void p(float f10) {
        this.f72407e = f10;
    }

    public void q(float f10) {
        this.f72410h = f10;
    }

    public void r(String str) {
        this.f72403a = str;
    }

    public void s(String str) {
        this.f72404b = str;
    }

    public void t(List<LatLonPoint> list) {
        this.f72411i = list;
    }

    public void u(String str) {
        this.f72405c = str;
    }

    public void v(List<RouteSearchCity> list) {
        this.f72414l = list;
    }

    public void w(List<TMC> list) {
        this.f72415m = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72403a);
        parcel.writeString(this.f72404b);
        parcel.writeString(this.f72405c);
        parcel.writeFloat(this.f72406d);
        parcel.writeFloat(this.f72407e);
        parcel.writeFloat(this.f72408f);
        parcel.writeString(this.f72409g);
        parcel.writeFloat(this.f72410h);
        parcel.writeTypedList(this.f72411i);
        parcel.writeString(this.f72412j);
        parcel.writeString(this.f72413k);
        parcel.writeTypedList(this.f72414l);
        parcel.writeTypedList(this.f72415m);
    }

    public void x(float f10) {
        this.f72408f = f10;
    }

    public void y(String str) {
        this.f72409g = str;
    }

    public void z(float f10) {
        this.f72406d = f10;
    }

    protected TruckStep(Parcel parcel) {
        this.f72403a = parcel.readString();
        this.f72404b = parcel.readString();
        this.f72405c = parcel.readString();
        this.f72406d = parcel.readFloat();
        this.f72407e = parcel.readFloat();
        this.f72408f = parcel.readFloat();
        this.f72409g = parcel.readString();
        this.f72410h = parcel.readFloat();
        this.f72411i = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f72412j = parcel.readString();
        this.f72413k = parcel.readString();
        this.f72414l = parcel.createTypedArrayList(RouteSearchCity.CREATOR);
        this.f72415m = parcel.createTypedArrayList(TMC.CREATOR);
    }
}