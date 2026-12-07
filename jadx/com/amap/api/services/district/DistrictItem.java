package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.d;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class DistrictItem implements Parcelable {
    public static final Parcelable.Creator<DistrictItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LatLonPoint f71967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<DistrictItem> f71969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f71970g;

    static class a implements Parcelable.Creator<DistrictItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictItem createFromParcel(Parcel parcel) {
            return new DistrictItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DistrictItem[] newArray(int i10) {
            return new DistrictItem[i10];
        }
    }

    public DistrictItem() {
        this.f71969f = new ArrayList();
        this.f71970g = new String[0];
    }

    public final String[] a() {
        return this.f71970g;
    }

    public final String b() {
        return this.f71965b;
    }

    public final LatLonPoint c() {
        return this.f71967d;
    }

    public final String d() {
        return this.f71964a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f71968e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DistrictItem.class != obj.getClass()) {
            return false;
        }
        DistrictItem districtItem = (DistrictItem) obj;
        String str = this.f71965b;
        if (str == null) {
            if (districtItem.f71965b != null) {
                return false;
            }
        } else if (!str.equals(districtItem.f71965b)) {
            return false;
        }
        LatLonPoint latLonPoint = this.f71967d;
        if (latLonPoint == null) {
            if (districtItem.f71967d != null) {
                return false;
            }
        } else if (!latLonPoint.equals(districtItem.f71967d)) {
            return false;
        }
        String str2 = this.f71964a;
        if (str2 == null) {
            if (districtItem.f71964a != null) {
                return false;
            }
        } else if (!str2.equals(districtItem.f71964a)) {
            return false;
        }
        if (!Arrays.equals(this.f71970g, districtItem.f71970g)) {
            return false;
        }
        List<DistrictItem> list = this.f71969f;
        if (list == null) {
            if (districtItem.f71969f != null) {
                return false;
            }
        } else if (!list.equals(districtItem.f71969f)) {
            return false;
        }
        String str3 = this.f71968e;
        if (str3 == null) {
            if (districtItem.f71968e != null) {
                return false;
            }
        } else if (!str3.equals(districtItem.f71968e)) {
            return false;
        }
        String str4 = this.f71966c;
        if (str4 == null) {
            if (districtItem.f71966c != null) {
                return false;
            }
        } else if (!str4.equals(districtItem.f71966c)) {
            return false;
        }
        return true;
    }

    public final String f() {
        return this.f71966c;
    }

    public final List<DistrictItem> g() {
        return this.f71969f;
    }

    public final void h(String str) {
        this.f71965b = str;
    }

    public final int hashCode() {
        String str = this.f71965b;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        LatLonPoint latLonPoint = this.f71967d;
        int iHashCode2 = (iHashCode + (latLonPoint == null ? 0 : latLonPoint.hashCode())) * 31;
        String str2 = this.f71964a;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Arrays.hashCode(this.f71970g)) * 31;
        List<DistrictItem> list = this.f71969f;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.f71968e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f71966c;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void i(LatLonPoint latLonPoint) {
        this.f71967d = latLonPoint;
    }

    public final void j(String str) {
        this.f71964a = str;
    }

    public final void k(String[] strArr) {
        this.f71970g = strArr;
    }

    public final void l(String str) {
        this.f71968e = str;
    }

    public final void m(String str) {
        this.f71966c = str;
    }

    public final void n(ArrayList<DistrictItem> arrayList) {
        this.f71969f = arrayList;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DistrictItem [mCitycode=");
        sb2.append(this.f71964a);
        sb2.append(", mAdcode=");
        sb2.append(this.f71965b);
        sb2.append(", mName=");
        sb2.append(this.f71966c);
        sb2.append(", mCenter=");
        sb2.append(this.f71967d);
        sb2.append(", mLevel=");
        sb2.append(this.f71968e);
        sb2.append(", mDistricts=");
        return d.a(sb2, this.f71969f, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71964a);
        parcel.writeString(this.f71965b);
        parcel.writeString(this.f71966c);
        parcel.writeParcelable(this.f71967d, i10);
        parcel.writeString(this.f71968e);
        parcel.writeTypedList(this.f71969f);
        parcel.writeInt(this.f71970g.length);
        parcel.writeStringArray(this.f71970g);
    }

    public DistrictItem(String str, String str2, String str3, LatLonPoint latLonPoint, String str4) {
        this.f71969f = new ArrayList();
        this.f71970g = new String[0];
        this.f71966c = str;
        this.f71964a = str2;
        this.f71965b = str3;
        this.f71967d = latLonPoint;
        this.f71968e = str4;
    }

    public DistrictItem(Parcel parcel) {
        this.f71969f = new ArrayList();
        this.f71970g = new String[0];
        this.f71964a = parcel.readString();
        this.f71965b = parcel.readString();
        this.f71966c = parcel.readString();
        this.f71967d = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f71968e = parcel.readString();
        this.f71969f = parcel.createTypedArrayList(CREATOR);
        String[] strArr = new String[parcel.readInt()];
        this.f71970g = strArr;
        parcel.readStringArray(strArr);
    }
}