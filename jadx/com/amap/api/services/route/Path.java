package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Path implements Parcelable {
    public static final Parcelable.Creator<Path> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f72226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f72227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<LatLonPoint> f72228c;

    static class a implements Parcelable.Creator<Path> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Path createFromParcel(Parcel parcel) {
            return new Path(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Path[] newArray(int i10) {
            return null;
        }
    }

    public Path(Parcel parcel) {
        this.f72228c = new ArrayList();
        this.f72226a = parcel.readFloat();
        this.f72227b = parcel.readLong();
        this.f72228c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
    }

    public float a() {
        return this.f72226a;
    }

    public long b() {
        return this.f72227b;
    }

    public List<LatLonPoint> c() {
        return this.f72228c;
    }

    public void d(float f10) {
        this.f72226a = f10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(long j10) {
        this.f72227b = j10;
    }

    public void f(List<LatLonPoint> list) {
        this.f72228c = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f72226a);
        parcel.writeLong(this.f72227b);
        parcel.writeTypedList(this.f72228c);
    }

    public Path() {
        this.f72228c = new ArrayList();
    }
}