package com.amap.api.fence;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class PoiItem implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new Parcelable.Creator<PoiItem>() { // from class: com.amap.api.fence.PoiItem.1
        private static PoiItem a(Parcel parcel) {
            return new PoiItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItem createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItem[] newArray(int i10) {
            return a(i10);
        }

        private static PoiItem[] a(int i10) {
            return new PoiItem[i10];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f71676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f71677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f71678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f71679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f71680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f71681k;

    public PoiItem() {
        this.f71671a = "";
        this.f71672b = "";
        this.f71673c = "";
        this.f71674d = "";
        this.f71675e = "";
        this.f71676f = 0.0d;
        this.f71677g = 0.0d;
        this.f71678h = "";
        this.f71679i = "";
        this.f71680j = "";
        this.f71681k = "";
    }

    public static Parcelable.Creator<PoiItem> getCreator() {
        return CREATOR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return this.f71675e;
    }

    public String getAdname() {
        return this.f71681k;
    }

    public String getCity() {
        return this.f71680j;
    }

    public double getLatitude() {
        return this.f71676f;
    }

    public double getLongitude() {
        return this.f71677g;
    }

    public String getPoiId() {
        return this.f71672b;
    }

    public String getPoiName() {
        return this.f71671a;
    }

    public String getPoiType() {
        return this.f71673c;
    }

    public String getProvince() {
        return this.f71679i;
    }

    public String getTel() {
        return this.f71678h;
    }

    public String getTypeCode() {
        return this.f71674d;
    }

    public void setAddress(String str) {
        this.f71675e = str;
    }

    public void setAdname(String str) {
        this.f71681k = str;
    }

    public void setCity(String str) {
        this.f71680j = str;
    }

    public void setLatitude(double d10) {
        this.f71676f = d10;
    }

    public void setLongitude(double d10) {
        this.f71677g = d10;
    }

    public void setPoiId(String str) {
        this.f71672b = str;
    }

    public void setPoiName(String str) {
        this.f71671a = str;
    }

    public void setPoiType(String str) {
        this.f71673c = str;
    }

    public void setProvince(String str) {
        this.f71679i = str;
    }

    public void setTel(String str) {
        this.f71678h = str;
    }

    public void setTypeCode(String str) {
        this.f71674d = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71671a);
        parcel.writeString(this.f71672b);
        parcel.writeString(this.f71673c);
        parcel.writeString(this.f71674d);
        parcel.writeString(this.f71675e);
        parcel.writeDouble(this.f71676f);
        parcel.writeDouble(this.f71677g);
        parcel.writeString(this.f71678h);
        parcel.writeString(this.f71679i);
        parcel.writeString(this.f71680j);
        parcel.writeString(this.f71681k);
    }

    protected PoiItem(Parcel parcel) {
        this.f71671a = "";
        this.f71672b = "";
        this.f71673c = "";
        this.f71674d = "";
        this.f71675e = "";
        this.f71676f = 0.0d;
        this.f71677g = 0.0d;
        this.f71678h = "";
        this.f71679i = "";
        this.f71680j = "";
        this.f71681k = "";
        this.f71671a = parcel.readString();
        this.f71672b = parcel.readString();
        this.f71673c = parcel.readString();
        this.f71674d = parcel.readString();
        this.f71675e = parcel.readString();
        this.f71676f = parcel.readDouble();
        this.f71677g = parcel.readDouble();
        this.f71678h = parcel.readString();
        this.f71679i = parcel.readString();
        this.f71680j = parcel.readString();
        this.f71681k = parcel.readString();
    }
}