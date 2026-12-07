package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class DistrictResult implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DistrictSearchQuery f71971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<DistrictItem> f71972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AMapException f71974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Parcelable.Creator<DistrictResult> f71975e;

    final class a implements Parcelable.Creator<DistrictResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictResult createFromParcel(Parcel parcel) {
            return new DistrictResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DistrictResult[] newArray(int i10) {
            return new DistrictResult[i10];
        }
    }

    public DistrictResult(DistrictSearchQuery districtSearchQuery, ArrayList<DistrictItem> arrayList) {
        new ArrayList();
        this.f71975e = new a();
        this.f71971a = districtSearchQuery;
        this.f71972b = arrayList;
    }

    public final AMapException a() {
        return this.f71974d;
    }

    public final ArrayList<DistrictItem> b() {
        return this.f71972b;
    }

    public final int c() {
        return this.f71973c;
    }

    public final DistrictSearchQuery d() {
        return this.f71971a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(AMapException aMapException) {
        this.f71974d = aMapException;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DistrictResult.class != obj.getClass()) {
            return false;
        }
        DistrictResult districtResult = (DistrictResult) obj;
        DistrictSearchQuery districtSearchQuery = this.f71971a;
        if (districtSearchQuery == null) {
            if (districtResult.f71971a != null) {
                return false;
            }
        } else if (!districtSearchQuery.equals(districtResult.f71971a)) {
            return false;
        }
        ArrayList<DistrictItem> arrayList = this.f71972b;
        if (arrayList == null) {
            if (districtResult.f71972b != null) {
                return false;
            }
        } else if (!arrayList.equals(districtResult.f71972b)) {
            return false;
        }
        return true;
    }

    public final void f(ArrayList<DistrictItem> arrayList) {
        this.f71972b = arrayList;
    }

    public final void g(int i10) {
        this.f71973c = i10;
    }

    public final void h(DistrictSearchQuery districtSearchQuery) {
        this.f71971a = districtSearchQuery;
    }

    public final int hashCode() {
        DistrictSearchQuery districtSearchQuery = this.f71971a;
        int iHashCode = ((districtSearchQuery == null ? 0 : districtSearchQuery.hashCode()) + 31) * 31;
        ArrayList<DistrictItem> arrayList = this.f71972b;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "DistrictResult [mDisQuery=" + this.f71971a + ", mDistricts=" + this.f71972b + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f71971a, i10);
        parcel.writeTypedList(this.f71972b);
    }

    public DistrictResult() {
        this.f71972b = new ArrayList<>();
        this.f71975e = new a();
    }

    protected DistrictResult(Parcel parcel) {
        this.f71972b = new ArrayList<>();
        this.f71975e = new a();
        this.f71971a = (DistrictSearchQuery) parcel.readParcelable(DistrictSearchQuery.class.getClassLoader());
        this.f71972b = parcel.createTypedArrayList(DistrictItem.CREATOR);
    }
}