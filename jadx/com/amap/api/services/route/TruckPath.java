package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TruckPath implements Parcelable {
    public static final Parcelable.Creator<TruckPath> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f72391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f72392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f72394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f72395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f72396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f72397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<TruckStep> f72398h;

    static class a implements Parcelable.Creator<TruckPath> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TruckPath createFromParcel(Parcel parcel) {
            return new TruckPath(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TruckPath[] newArray(int i10) {
            return new TruckPath[i10];
        }
    }

    public TruckPath() {
    }

    public float a() {
        return this.f72391a;
    }

    public long b() {
        return this.f72392b;
    }

    public int c() {
        return this.f72397g;
    }

    public List<TruckStep> d() {
        return this.f72398h;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f72393c;
    }

    public float f() {
        return this.f72395e;
    }

    public float g() {
        return this.f72394d;
    }

    public int h() {
        return this.f72396f;
    }

    public void i(float f10) {
        this.f72391a = f10;
    }

    public void j(long j10) {
        this.f72392b = j10;
    }

    public void k(int i10) {
        this.f72397g = i10;
    }

    public void l(List<TruckStep> list) {
        this.f72398h = list;
    }

    public void m(String str) {
        this.f72393c = str;
    }

    public void n(float f10) {
        this.f72395e = f10;
    }

    public void o(float f10) {
        this.f72394d = f10;
    }

    public void p(int i10) {
        this.f72396f = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f72391a);
        parcel.writeLong(this.f72392b);
        parcel.writeString(this.f72393c);
        parcel.writeFloat(this.f72394d);
        parcel.writeFloat(this.f72395e);
        parcel.writeInt(this.f72396f);
        parcel.writeInt(this.f72397g);
        parcel.writeTypedList(this.f72398h);
    }

    protected TruckPath(Parcel parcel) {
        this.f72391a = parcel.readFloat();
        this.f72392b = parcel.readLong();
        this.f72393c = parcel.readString();
        this.f72394d = parcel.readFloat();
        this.f72395e = parcel.readFloat();
        this.f72396f = parcel.readInt();
        this.f72397g = parcel.readInt();
        this.f72398h = parcel.createTypedArrayList(TruckStep.CREATOR);
    }
}