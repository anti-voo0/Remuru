package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BusStep implements Parcelable {
    public static final Parcelable.Creator<BusStep> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RouteBusWalkItem f72161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<RouteBusLineItem> f72162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Doorway f72163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Doorway f72164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RouteRailwayItem f72165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TaxiItem f72166f;

    static class a implements Parcelable.Creator<BusStep> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusStep createFromParcel(Parcel parcel) {
            return new BusStep(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusStep[] newArray(int i10) {
            return null;
        }
    }

    public BusStep(Parcel parcel) {
        this.f72162b = new ArrayList();
        this.f72161a = (RouteBusWalkItem) parcel.readParcelable(RouteBusWalkItem.class.getClassLoader());
        this.f72162b = parcel.createTypedArrayList(RouteBusLineItem.CREATOR);
        this.f72163c = (Doorway) parcel.readParcelable(Doorway.class.getClassLoader());
        this.f72164d = (Doorway) parcel.readParcelable(Doorway.class.getClassLoader());
        this.f72165e = (RouteRailwayItem) parcel.readParcelable(RouteRailwayItem.class.getClassLoader());
        this.f72166f = (TaxiItem) parcel.readParcelable(TaxiItem.class.getClassLoader());
    }

    @Deprecated
    public RouteBusLineItem a() {
        List<RouteBusLineItem> list = this.f72162b;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.f72162b.get(0);
    }

    public List<RouteBusLineItem> b() {
        return this.f72162b;
    }

    public Doorway c() {
        return this.f72163c;
    }

    public Doorway d() {
        return this.f72164d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteRailwayItem e() {
        return this.f72165e;
    }

    public TaxiItem f() {
        return this.f72166f;
    }

    public RouteBusWalkItem g() {
        return this.f72161a;
    }

    @Deprecated
    public void h(RouteBusLineItem routeBusLineItem) {
        List<RouteBusLineItem> list = this.f72162b;
        if (list == null) {
            return;
        }
        if (list.size() == 0) {
            this.f72162b.add(routeBusLineItem);
        }
        this.f72162b.set(0, routeBusLineItem);
    }

    public void i(List<RouteBusLineItem> list) {
        this.f72162b = list;
    }

    public void j(Doorway doorway) {
        this.f72163c = doorway;
    }

    public void k(Doorway doorway) {
        this.f72164d = doorway;
    }

    public void l(RouteRailwayItem routeRailwayItem) {
        this.f72165e = routeRailwayItem;
    }

    public void m(TaxiItem taxiItem) {
        this.f72166f = taxiItem;
    }

    public void n(RouteBusWalkItem routeBusWalkItem) {
        this.f72161a = routeBusWalkItem;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f72161a, i10);
        parcel.writeTypedList(this.f72162b);
        parcel.writeParcelable(this.f72163c, i10);
        parcel.writeParcelable(this.f72164d, i10);
        parcel.writeParcelable(this.f72165e, i10);
        parcel.writeParcelable(this.f72166f, i10);
    }

    public BusStep() {
        this.f72162b = new ArrayList();
    }
}