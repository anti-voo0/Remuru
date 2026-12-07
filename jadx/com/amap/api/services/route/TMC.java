package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TMC implements Parcelable {
    public static final Parcelable.Creator<TMC> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f72375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<LatLonPoint> f72377c;

    static class a implements Parcelable.Creator<TMC> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TMC createFromParcel(Parcel parcel) {
            return new TMC(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TMC[] newArray(int i10) {
            return null;
        }
    }

    public TMC(Parcel parcel) {
        this.f72377c = new ArrayList();
        this.f72375a = parcel.readInt();
        this.f72376b = parcel.readString();
        this.f72377c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
    }

    public int a() {
        return this.f72375a;
    }

    public List<LatLonPoint> b() {
        return this.f72377c;
    }

    public String c() {
        return this.f72376b;
    }

    public void d(int i10) {
        this.f72375a = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(List<LatLonPoint> list) {
        this.f72377c = list;
    }

    public void f(String str) {
        this.f72376b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f72375a);
        parcel.writeString(this.f72376b);
        parcel.writeTypedList(this.f72377c);
    }

    public TMC() {
        this.f72377c = new ArrayList();
    }
}