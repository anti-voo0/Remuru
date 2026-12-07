package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DrivePlanPath implements Parcelable {
    public static final Parcelable.Creator<DrivePlanPath> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f72199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f72200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<DrivePlanStep> f72201c;

    static class a implements Parcelable.Creator<DrivePlanPath> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DrivePlanPath createFromParcel(Parcel parcel) {
            return new DrivePlanPath(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DrivePlanPath[] newArray(int i10) {
            return null;
        }
    }

    public DrivePlanPath(Parcel parcel) {
        this.f72201c = new ArrayList();
        this.f72199a = parcel.readFloat();
        this.f72200b = parcel.readInt();
        this.f72201c = parcel.createTypedArrayList(DrivePlanStep.CREATOR);
    }

    public float a() {
        return this.f72199a;
    }

    public List<DrivePlanStep> b() {
        return this.f72201c;
    }

    public float c() {
        return this.f72200b;
    }

    public void d(float f10) {
        this.f72199a = f10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(List<DrivePlanStep> list) {
        this.f72201c = list;
    }

    public void f(int i10) {
        this.f72200b = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f72199a);
        parcel.writeInt(this.f72200b);
        parcel.writeTypedList(this.f72201c);
    }

    public DrivePlanPath() {
        this.f72201c = new ArrayList();
    }
}