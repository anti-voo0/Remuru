package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DrivePlanStep implements Parcelable {
    public static final Parcelable.Creator<DrivePlanStep> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f72204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f72205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<LatLonPoint> f72206e;

    static class a implements Parcelable.Creator<DrivePlanStep> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DrivePlanStep createFromParcel(Parcel parcel) {
            return new DrivePlanStep(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DrivePlanStep[] newArray(int i10) {
            return null;
        }
    }

    public DrivePlanStep(Parcel parcel) {
        this.f72206e = new ArrayList();
        this.f72202a = parcel.readString();
        this.f72203b = parcel.readString();
        this.f72204c = parcel.readFloat();
        this.f72205d = parcel.readInt() == 1;
        this.f72204c = parcel.readFloat();
        this.f72206e = parcel.createTypedArrayList(LatLonPoint.CREATOR);
    }

    public String a() {
        return this.f72203b;
    }

    public float b() {
        return this.f72204c;
    }

    public List<LatLonPoint> c() {
        return this.f72206e;
    }

    public String d() {
        return this.f72202a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean e() {
        return this.f72205d;
    }

    public void f(String str) {
        this.f72203b = str;
    }

    public void g(float f10) {
        this.f72204c = f10;
    }

    public void h(List<LatLonPoint> list) {
        this.f72206e = list;
    }

    public void i(String str) {
        this.f72202a = str;
    }

    public void j(boolean z10) {
        this.f72205d = z10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72202a);
        parcel.writeString(this.f72203b);
        parcel.writeFloat(this.f72204c);
        parcel.writeInt(this.f72205d ? 1 : 0);
        parcel.writeFloat(this.f72204c);
        parcel.writeTypedList(this.f72206e);
    }

    public DrivePlanStep() {
        this.f72206e = new ArrayList();
    }
}