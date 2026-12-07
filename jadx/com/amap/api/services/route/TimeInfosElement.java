package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TimeInfosElement implements Parcelable {
    public static final Parcelable.Creator<TimeInfosElement> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f72386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f72387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f72388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f72389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<TMC> f72390e;

    static class a implements Parcelable.Creator<TimeInfosElement> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TimeInfosElement createFromParcel(Parcel parcel) {
            return new TimeInfosElement(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TimeInfosElement[] newArray(int i10) {
            return null;
        }
    }

    public TimeInfosElement(Parcel parcel) {
        this.f72390e = new ArrayList();
        this.f72386a = parcel.readInt();
        this.f72387b = parcel.readFloat();
        this.f72388c = parcel.readFloat();
        this.f72389d = parcel.readInt();
        this.f72390e = parcel.createTypedArrayList(TMC.CREATOR);
    }

    public float a() {
        return this.f72387b;
    }

    public int b() {
        return this.f72386a;
    }

    public int c() {
        return this.f72389d;
    }

    public List<TMC> d() {
        return this.f72390e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float e() {
        return this.f72388c;
    }

    public void f(float f10) {
        this.f72387b = f10;
    }

    public void g(int i10) {
        this.f72386a = i10;
    }

    public void h(int i10) {
        this.f72389d = i10;
    }

    public void i(List<TMC> list) {
        this.f72390e = list;
    }

    public void j(float f10) {
        this.f72388c = f10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f72386a);
        parcel.writeFloat(this.f72387b);
        parcel.writeFloat(this.f72388c);
        parcel.writeInt(this.f72389d);
        parcel.writeTypedList(this.f72390e);
    }

    public TimeInfosElement() {
        this.f72390e = new ArrayList();
    }
}