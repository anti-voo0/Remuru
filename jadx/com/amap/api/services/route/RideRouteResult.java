package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RideRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<RideRouteResult> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<RidePath> f72242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RouteSearch.RideRouteQuery f72243d;

    static class a implements Parcelable.Creator<RideRouteResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RideRouteResult createFromParcel(Parcel parcel) {
            return new RideRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RideRouteResult[] newArray(int i10) {
            return new RideRouteResult[i10];
        }
    }

    public RideRouteResult(Parcel parcel) {
        super(parcel);
        this.f72242c = new ArrayList();
        this.f72242c = parcel.createTypedArrayList(RidePath.CREATOR);
        this.f72243d = (RouteSearch.RideRouteQuery) parcel.readParcelable(RouteSearch.RideRouteQuery.class.getClassLoader());
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<RidePath> e() {
        return this.f72242c;
    }

    public RouteSearch.RideRouteQuery f() {
        return this.f72243d;
    }

    public void g(List<RidePath> list) {
        this.f72242c = list;
    }

    public void h(RouteSearch.RideRouteQuery rideRouteQuery) {
        this.f72243d = rideRouteQuery;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeTypedList(this.f72242c);
        parcel.writeParcelable(this.f72243d, i10);
    }

    public RideRouteResult() {
        this.f72242c = new ArrayList();
    }
}