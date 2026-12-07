package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.DistanceSearch;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DistanceResult implements Parcelable {
    public static final Parcelable.Creator<DistanceResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DistanceSearch.DistanceQuery f72176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<DistanceItem> f72177b;

    static class a implements Parcelable.Creator<DistanceResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistanceResult createFromParcel(Parcel parcel) {
            return new DistanceResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DistanceResult[] newArray(int i10) {
            return new DistanceResult[i10];
        }
    }

    public DistanceResult() {
        this.f72177b = null;
    }

    public DistanceSearch.DistanceQuery a() {
        return this.f72176a;
    }

    public List<DistanceItem> b() {
        return this.f72177b;
    }

    public void c(DistanceSearch.DistanceQuery distanceQuery) {
        this.f72176a = distanceQuery;
    }

    public void d(List<DistanceItem> list) {
        this.f72177b = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeTypedList(this.f72177b);
    }

    protected DistanceResult(Parcel parcel) {
        this.f72177b = null;
        this.f72177b = parcel.createTypedArrayList(DistanceItem.CREATOR);
    }
}