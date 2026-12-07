package com.amap.api.services.busline;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BusStationItem implements Parcelable {
    public static final Parcelable.Creator<BusStationItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLonPoint f71791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<BusLineItem> f71794f;

    static class a implements Parcelable.Creator<BusStationItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ BusStationItem createFromParcel(Parcel parcel) {
            return new BusStationItem(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ BusStationItem[] newArray(int i10) {
            return null;
        }
    }

    /* synthetic */ BusStationItem(Parcel parcel, byte b10) {
        this(parcel);
    }

    private static String a(List<BusLineItem> list) {
        StringBuffer stringBuffer = new StringBuffer();
        if (list != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                stringBuffer.append(list.get(i10).e());
                if (i10 < list.size() - 1) {
                    stringBuffer.append("|");
                }
            }
        }
        return stringBuffer.toString();
    }

    public String b() {
        return this.f71793e;
    }

    public List<BusLineItem> c() {
        return this.f71794f;
    }

    public String d() {
        return this.f71789a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f71790b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BusStationItem busStationItem = (BusStationItem) obj;
        String str = this.f71789a;
        if (str == null) {
            if (busStationItem.f71789a != null) {
                return false;
            }
        } else if (!str.equals(busStationItem.f71789a)) {
            return false;
        }
        return true;
    }

    public String f() {
        return this.f71792d;
    }

    public LatLonPoint g() {
        return this.f71791c;
    }

    public void h(String str) {
        this.f71793e = str;
    }

    public int hashCode() {
        String str = this.f71789a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public void i(List<BusLineItem> list) {
        this.f71794f = list;
    }

    public void j(String str) {
        this.f71789a = str;
    }

    public void k(String str) {
        this.f71790b = str;
    }

    public void l(String str) {
        this.f71792d = str;
    }

    public void m(LatLonPoint latLonPoint) {
        this.f71791c = latLonPoint;
    }

    public String toString() {
        return "BusStationName: " + this.f71790b + " LatLonPoint: " + this.f71791c.toString() + " BusLines: " + a(this.f71794f) + " CityCode: " + this.f71792d + " AdCode: " + this.f71793e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71790b);
        parcel.writeString(this.f71789a);
        parcel.writeValue(this.f71791c);
        parcel.writeString(this.f71792d);
        parcel.writeString(this.f71793e);
        parcel.writeList(this.f71794f);
    }

    public BusStationItem() {
        this.f71794f = new ArrayList();
    }

    private BusStationItem(Parcel parcel) {
        this.f71794f = new ArrayList();
        this.f71790b = parcel.readString();
        this.f71789a = parcel.readString();
        this.f71791c = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f71792d = parcel.readString();
        this.f71793e = parcel.readString();
        this.f71794f = parcel.readArrayList(BusLineItem.class.getClassLoader());
    }
}