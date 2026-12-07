package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.busline.BusLineItem;
import com.amap.api.services.busline.BusStationItem;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RouteBusLineItem extends BusLineItem implements Parcelable {
    public static final Parcelable.Creator<RouteBusLineItem> CREATOR = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BusStationItem f72252p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private BusStationItem f72253q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<LatLonPoint> f72254r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f72255s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List<BusStationItem> f72256t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f72257u;

    static class a implements Parcelable.Creator<RouteBusLineItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RouteBusLineItem createFromParcel(Parcel parcel) {
            return new RouteBusLineItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RouteBusLineItem[] newArray(int i10) {
            return null;
        }
    }

    public RouteBusLineItem(Parcel parcel) {
        super(parcel);
        this.f72254r = new ArrayList();
        this.f72256t = new ArrayList();
        this.f72252p = (BusStationItem) parcel.readParcelable(BusStationItem.class.getClassLoader());
        this.f72253q = (BusStationItem) parcel.readParcelable(BusStationItem.class.getClassLoader());
        this.f72254r = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f72255s = parcel.readInt();
        this.f72256t = parcel.createTypedArrayList(BusStationItem.CREATOR);
        this.f72257u = parcel.readFloat();
    }

    public BusStationItem E() {
        return this.f72253q;
    }

    public BusStationItem F() {
        return this.f72252p;
    }

    public float G() {
        return this.f72257u;
    }

    public int H() {
        return this.f72255s;
    }

    public List<BusStationItem> I() {
        return this.f72256t;
    }

    public List<LatLonPoint> J() {
        return this.f72254r;
    }

    public void K(BusStationItem busStationItem) {
        this.f72253q = busStationItem;
    }

    public void L(BusStationItem busStationItem) {
        this.f72252p = busStationItem;
    }

    public void M(float f10) {
        this.f72257u = f10;
    }

    public void N(int i10) {
        this.f72255s = i10;
    }

    public void O(List<BusStationItem> list) {
        this.f72256t = list;
    }

    public void P(List<LatLonPoint> list) {
        this.f72254r = list;
    }

    @Override // com.amap.api.services.busline.BusLineItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.services.busline.BusLineItem
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || getClass() != obj.getClass()) {
            return false;
        }
        RouteBusLineItem routeBusLineItem = (RouteBusLineItem) obj;
        BusStationItem busStationItem = this.f72253q;
        if (busStationItem == null) {
            if (routeBusLineItem.f72253q != null) {
                return false;
            }
        } else if (!busStationItem.equals(routeBusLineItem.f72253q)) {
            return false;
        }
        BusStationItem busStationItem2 = this.f72252p;
        if (busStationItem2 == null) {
            if (routeBusLineItem.f72252p != null) {
                return false;
            }
        } else if (!busStationItem2.equals(routeBusLineItem.f72252p)) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.services.busline.BusLineItem
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        BusStationItem busStationItem = this.f72253q;
        int iHashCode2 = (iHashCode + (busStationItem == null ? 0 : busStationItem.hashCode())) * 31;
        BusStationItem busStationItem2 = this.f72252p;
        return iHashCode2 + (busStationItem2 != null ? busStationItem2.hashCode() : 0);
    }

    @Override // com.amap.api.services.busline.BusLineItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeParcelable(this.f72252p, i10);
        parcel.writeParcelable(this.f72253q, i10);
        parcel.writeTypedList(this.f72254r);
        parcel.writeInt(this.f72255s);
        parcel.writeTypedList(this.f72256t);
        parcel.writeFloat(this.f72257u);
    }

    public RouteBusLineItem() {
        this.f72254r = new ArrayList();
        this.f72256t = new ArrayList();
    }
}