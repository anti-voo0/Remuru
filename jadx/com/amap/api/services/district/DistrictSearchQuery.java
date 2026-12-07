package com.amap.api.services.district;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.col.s.d3;

/* JADX INFO: loaded from: classes3.dex */
public class DistrictSearchQuery implements Parcelable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f71982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f71983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f71986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f71987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f71988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f71989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f71977i = "country";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f71978j = "province";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f71979k = "city";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f71980l = "district";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f71981m = "biz_area";
    public static final Parcelable.Creator<DistrictSearchQuery> CREATOR = new a();

    static class a implements Parcelable.Creator<DistrictSearchQuery> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictSearchQuery createFromParcel(Parcel parcel) {
            DistrictSearchQuery districtSearchQuery = new DistrictSearchQuery();
            districtSearchQuery.l(parcel.readString());
            districtSearchQuery.m(parcel.readString());
            districtSearchQuery.n(parcel.readInt());
            districtSearchQuery.o(parcel.readInt());
            districtSearchQuery.r(parcel.readByte() == 1);
            districtSearchQuery.p(parcel.readByte() == 1);
            districtSearchQuery.q(parcel.readByte() == 1);
            districtSearchQuery.s(parcel.readInt());
            return districtSearchQuery;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DistrictSearchQuery[] newArray(int i10) {
            return new DistrictSearchQuery[i10];
        }
    }

    public DistrictSearchQuery() {
        this.f71982a = 1;
        this.f71983b = 20;
        this.f71986e = true;
        this.f71987f = false;
        this.f71988g = false;
        this.f71989h = 1;
    }

    public boolean a() {
        String str = this.f71984c;
        return (str == null || str.trim().equalsIgnoreCase("")) ? false : true;
    }

    public boolean b() {
        String str = this.f71985d;
        if (str == null) {
            return false;
        }
        return str.trim().equals("country") || this.f71985d.trim().equals("province") || this.f71985d.trim().equals("city") || this.f71985d.trim().equals("district") || this.f71985d.trim().equals("biz_area");
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public DistrictSearchQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e10) {
            d3.h(e10, "DistrictSearchQuery", "clone");
        }
        DistrictSearchQuery districtSearchQuery = new DistrictSearchQuery();
        districtSearchQuery.f71984c = this.f71984c;
        districtSearchQuery.f71985d = this.f71985d;
        districtSearchQuery.f71982a = this.f71982a;
        districtSearchQuery.f71983b = this.f71983b;
        districtSearchQuery.f71986e = this.f71986e;
        districtSearchQuery.f71989h = this.f71989h;
        districtSearchQuery.f71988g = this.f71988g;
        districtSearchQuery.f71987f = this.f71987f;
        return districtSearchQuery;
    }

    public String d() {
        return this.f71984c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f71985d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DistrictSearchQuery districtSearchQuery = (DistrictSearchQuery) obj;
        if (this.f71988g != districtSearchQuery.f71988g) {
            return false;
        }
        String str = this.f71984c;
        if (str == null) {
            if (districtSearchQuery.f71984c != null) {
                return false;
            }
        } else if (!str.equals(districtSearchQuery.f71984c)) {
            return false;
        }
        return this.f71982a == districtSearchQuery.f71982a && this.f71983b == districtSearchQuery.f71983b && this.f71986e == districtSearchQuery.f71986e && this.f71989h == districtSearchQuery.f71989h;
    }

    public int f() {
        int i10 = this.f71982a;
        if (i10 <= 0) {
            return 1;
        }
        return i10;
    }

    public int g() {
        return this.f71983b;
    }

    public int h() {
        return this.f71989h;
    }

    public int hashCode() {
        int i10 = ((this.f71988g ? 1231 : 1237) + 31) * 31;
        String str = this.f71984c;
        int iHashCode = (i10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f71985d;
        return ((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f71982a) * 31) + this.f71983b) * 31) + (this.f71986e ? 1231 : 1237)) * 31) + this.f71989h;
    }

    public boolean i() {
        return this.f71988g;
    }

    public boolean j() {
        return this.f71987f;
    }

    public boolean k() {
        return this.f71986e;
    }

    public void l(String str) {
        this.f71984c = str;
    }

    public void m(String str) {
        this.f71985d = str;
    }

    public void n(int i10) {
        this.f71982a = i10;
    }

    public void o(int i10) {
        this.f71983b = i10;
    }

    public void p(boolean z10) {
        this.f71988g = z10;
    }

    public void q(boolean z10) {
        this.f71987f = z10;
    }

    public void r(boolean z10) {
        this.f71986e = z10;
    }

    public void s(int i10) {
        this.f71989h = i10;
    }

    public boolean t(DistrictSearchQuery districtSearchQuery) {
        if (this == districtSearchQuery) {
            return true;
        }
        if (districtSearchQuery == null) {
            return false;
        }
        String str = this.f71984c;
        if (str == null) {
            if (districtSearchQuery.f71984c != null) {
                return false;
            }
        } else if (!str.equals(districtSearchQuery.f71984c)) {
            return false;
        }
        return this.f71983b == districtSearchQuery.f71983b && this.f71986e == districtSearchQuery.f71986e && this.f71988g == districtSearchQuery.f71988g && this.f71989h == districtSearchQuery.f71989h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71984c);
        parcel.writeString(this.f71985d);
        parcel.writeInt(this.f71982a);
        parcel.writeInt(this.f71983b);
        parcel.writeByte(this.f71986e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71988g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f71987f ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f71989h);
    }

    public DistrictSearchQuery(String str, String str2, int i10) {
        this.f71983b = 20;
        this.f71986e = true;
        this.f71987f = false;
        this.f71988g = false;
        this.f71989h = 1;
        this.f71984c = str;
        this.f71985d = str2;
        this.f71982a = i10;
    }

    public DistrictSearchQuery(String str, String str2, int i10, boolean z10, int i11) {
        this(str, str2, i10);
        this.f71986e = z10;
        this.f71983b = i11;
    }
}