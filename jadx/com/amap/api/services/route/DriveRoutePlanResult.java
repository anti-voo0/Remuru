package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DriveRoutePlanResult extends RoutePlanResult implements Parcelable {
    public static final Parcelable.Creator<DriveRoutePlanResult> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<DrivePlanPath> f72207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<TimeInfo> f72208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RouteSearch.DrivePlanQuery f72209e;

    static class a implements Parcelable.Creator<DriveRoutePlanResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DriveRoutePlanResult createFromParcel(Parcel parcel) {
            return new DriveRoutePlanResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DriveRoutePlanResult[] newArray(int i10) {
            return new DriveRoutePlanResult[i10];
        }
    }

    public DriveRoutePlanResult(Parcel parcel) {
        super(parcel);
        this.f72207c = new ArrayList();
        this.f72208d = new ArrayList();
        this.f72207c = parcel.createTypedArrayList(DrivePlanPath.CREATOR);
        this.f72208d = parcel.createTypedArrayList(TimeInfo.CREATOR);
        this.f72209e = (RouteSearch.DrivePlanQuery) parcel.readParcelable(RouteSearch.DrivePlanQuery.class.getClassLoader());
    }

    @Override // com.amap.api.services.route.RoutePlanResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<DrivePlanPath> e() {
        return this.f72207c;
    }

    public List<TimeInfo> f() {
        return this.f72208d;
    }

    public void g(RouteSearch.DrivePlanQuery drivePlanQuery) {
        this.f72209e = drivePlanQuery;
        RouteSearch.FromAndTo fromAndToF = drivePlanQuery.f();
        if (fromAndToF != null) {
            c(fromAndToF.d());
            d(fromAndToF.i());
        }
    }

    public void h(List<DrivePlanPath> list) {
        this.f72207c = list;
    }

    public void i(List<TimeInfo> list) {
        this.f72208d = list;
    }

    @Override // com.amap.api.services.route.RoutePlanResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeTypedList(this.f72207c);
        parcel.writeTypedList(this.f72208d);
        parcel.writeParcelable(this.f72209e, i10);
    }

    public DriveRoutePlanResult() {
        this.f72207c = new ArrayList();
        this.f72208d = new ArrayList();
    }
}