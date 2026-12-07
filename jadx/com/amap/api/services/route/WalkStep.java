package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class WalkStep implements Parcelable {
    public static final Parcelable.Creator<WalkStep> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f72422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f72423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<LatLonPoint> f72424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f72426h;

    static class a implements Parcelable.Creator<WalkStep> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ WalkStep createFromParcel(Parcel parcel) {
            return new WalkStep(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ WalkStep[] newArray(int i10) {
            return null;
        }
    }

    public WalkStep(Parcel parcel) {
        this.f72424f = new ArrayList();
        this.f72419a = parcel.readString();
        this.f72420b = parcel.readString();
        this.f72421c = parcel.readString();
        this.f72422d = parcel.readFloat();
        this.f72423e = parcel.readFloat();
        this.f72424f = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f72425g = parcel.readString();
        this.f72426h = parcel.readString();
    }

    public String a() {
        return this.f72425g;
    }

    public String b() {
        return this.f72426h;
    }

    public float c() {
        return this.f72422d;
    }

    public float d() {
        return this.f72423e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72419a;
    }

    public String f() {
        return this.f72420b;
    }

    public List<LatLonPoint> g() {
        return this.f72424f;
    }

    public String h() {
        return this.f72421c;
    }

    public void i(String str) {
        this.f72425g = str;
    }

    public void j(String str) {
        this.f72426h = str;
    }

    public void k(float f10) {
        this.f72422d = f10;
    }

    public void l(float f10) {
        this.f72423e = f10;
    }

    public void m(String str) {
        this.f72419a = str;
    }

    public void n(String str) {
        this.f72420b = str;
    }

    public void o(List<LatLonPoint> list) {
        this.f72424f = list;
    }

    public void p(String str) {
        this.f72421c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72419a);
        parcel.writeString(this.f72420b);
        parcel.writeString(this.f72421c);
        parcel.writeFloat(this.f72422d);
        parcel.writeFloat(this.f72423e);
        parcel.writeTypedList(this.f72424f);
        parcel.writeString(this.f72425g);
        parcel.writeString(this.f72426h);
    }

    public WalkStep() {
        this.f72424f = new ArrayList();
    }
}