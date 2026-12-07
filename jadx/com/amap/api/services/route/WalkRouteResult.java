package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.route.RouteSearch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class WalkRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator<WalkRouteResult> CREATOR = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<WalkPath> f72417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RouteSearch.WalkRouteQuery f72418d;

    static class a implements Parcelable.Creator<WalkRouteResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ WalkRouteResult createFromParcel(Parcel parcel) {
            return new WalkRouteResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ WalkRouteResult[] newArray(int i10) {
            return new WalkRouteResult[i10];
        }
    }

    public WalkRouteResult(Parcel parcel) {
        super(parcel);
        this.f72417c = new ArrayList();
        this.f72417c = parcel.createTypedArrayList(WalkPath.CREATOR);
        this.f72418d = (RouteSearch.WalkRouteQuery) parcel.readParcelable(RouteSearch.WalkRouteQuery.class.getClassLoader());
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<WalkPath> e() {
        return this.f72417c;
    }

    public RouteSearch.WalkRouteQuery f() {
        return this.f72418d;
    }

    public void g(List<WalkPath> list) {
        this.f72417c = list;
    }

    public void h(RouteSearch.WalkRouteQuery walkRouteQuery) {
        this.f72418d = walkRouteQuery;
    }

    @Override // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeTypedList(this.f72417c);
        parcel.writeParcelable(this.f72418d, i10);
    }

    public WalkRouteResult() {
        this.f72417c = new ArrayList();
    }
}