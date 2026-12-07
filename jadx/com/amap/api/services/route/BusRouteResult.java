package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BusRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<BusRouteResult> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f72158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<BusPath> f72159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RouteSearch.BusRouteQuery f72160e;

    static class a implements Parcelable.Creator<BusRouteResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusRouteResult createFromParcel(Parcel parcel) {
            return new BusRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusRouteResult[] newArray(int i10) {
            return new BusRouteResult[i10];
        }
    }

    public BusRouteResult() {
        this.f72159d = new ArrayList();
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteSearch.BusRouteQuery e() {
        return this.f72160e;
    }

    public List<BusPath> f() {
        return this.f72159d;
    }

    public float g() {
        return this.f72158c;
    }

    public void h(RouteSearch.BusRouteQuery busRouteQuery) {
        this.f72160e = busRouteQuery;
    }

    public void i(List<BusPath> list) {
        this.f72159d = list;
    }

    public void j(float f10) {
        this.f72158c = f10;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeFloat(this.f72158c);
        parcel.writeTypedList(this.f72159d);
        parcel.writeParcelable(this.f72160e, i10);
    }

    public BusRouteResult(Parcel parcel) {
        super(parcel);
        this.f72159d = new ArrayList();
        this.f72158c = parcel.readFloat();
        this.f72159d = parcel.createTypedArrayList(BusPath.CREATOR);
        this.f72160e = (RouteSearch.BusRouteQuery) parcel.readParcelable(RouteSearch.BusRouteQuery.class.getClassLoader());
    }
}