package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DrivePath extends Path implements Parcelable {
    public static final Parcelable.Creator<DrivePath> CREATOR = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f72194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f72195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f72196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<DriveStep> f72197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f72198i;

    static class a implements Parcelable.Creator<DrivePath> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DrivePath createFromParcel(Parcel parcel) {
            return new DrivePath(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DrivePath[] newArray(int i10) {
            return null;
        }
    }

    public DrivePath(Parcel parcel) {
        super(parcel);
        this.f72197h = new ArrayList();
        this.f72193d = parcel.readString();
        this.f72194e = parcel.readFloat();
        this.f72195f = parcel.readFloat();
        this.f72197h = parcel.createTypedArrayList(DriveStep.CREATOR);
        this.f72196g = parcel.readInt();
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int g() {
        return this.f72198i;
    }

    public List<DriveStep> h() {
        return this.f72197h;
    }

    public String i() {
        return this.f72193d;
    }

    public float j() {
        return this.f72195f;
    }

    public float k() {
        return this.f72194e;
    }

    public int l() {
        return this.f72196g;
    }

    public void m(int i10) {
        this.f72198i = i10;
    }

    public void n(List<DriveStep> list) {
        this.f72197h = list;
    }

    public void o(String str) {
        this.f72193d = str;
    }

    public void p(float f10) {
        this.f72195f = f10;
    }

    public void q(float f10) {
        this.f72194e = f10;
    }

    public void r(int i10) {
        this.f72196g = i10;
    }

    @Override // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.f72193d);
        parcel.writeFloat(this.f72194e);
        parcel.writeFloat(this.f72195f);
        parcel.writeTypedList(this.f72197h);
        parcel.writeInt(this.f72196g);
    }

    public DrivePath() {
        this.f72197h = new ArrayList();
    }
}