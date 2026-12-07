package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.RouteSearch;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TruckRouteRestult implements Parcelable {
    public static final Parcelable.Creator<TruckRouteRestult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RouteSearch.TruckRouteQuery f72399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<TruckPath> f72400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLonPoint f72401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LatLonPoint f72402d;

    static class a implements Parcelable.Creator<TruckRouteRestult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TruckRouteRestult createFromParcel(Parcel parcel) {
            return new TruckRouteRestult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TruckRouteRestult[] newArray(int i10) {
            return new TruckRouteRestult[i10];
        }
    }

    public TruckRouteRestult() {
    }

    public List<TruckPath> a() {
        return this.f72400b;
    }

    public LatLonPoint b() {
        return this.f72401c;
    }

    public LatLonPoint c() {
        return this.f72402d;
    }

    public RouteSearch.TruckRouteQuery d() {
        return this.f72399a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(List<TruckPath> list) {
        this.f72400b = list;
    }

    public void f(LatLonPoint latLonPoint) {
        this.f72401c = latLonPoint;
    }

    public void g(LatLonPoint latLonPoint) {
        this.f72402d = latLonPoint;
    }

    public void h(RouteSearch.TruckRouteQuery truckRouteQuery) {
        this.f72399a = truckRouteQuery;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeTypedList(this.f72400b);
        parcel.writeParcelable(this.f72401c, i10);
        parcel.writeParcelable(this.f72402d, i10);
    }

    protected TruckRouteRestult(Parcel parcel) {
        this.f72400b = parcel.createTypedArrayList(TruckPath.CREATOR);
        this.f72401c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f72402d = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
    }
}