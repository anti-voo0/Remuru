package com.amap.api.fence;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.location.DPoint;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DistrictItem implements Parcelable {
    public static final Parcelable.Creator<DistrictItem> CREATOR = new Parcelable.Creator<DistrictItem>() { // from class: com.amap.api.fence.DistrictItem.1
        private static DistrictItem a(Parcel parcel) {
            return new DistrictItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictItem createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictItem[] newArray(int i10) {
            return a(i10);
        }

        private static DistrictItem[] a(int i10) {
            return new DistrictItem[i10];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<DPoint> f71650d;

    public DistrictItem() {
        this.f71647a = "";
        this.f71648b = null;
        this.f71649c = null;
        this.f71650d = null;
    }

    public static Parcelable.Creator<DistrictItem> getCreator() {
        return CREATOR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdcode() {
        return this.f71649c;
    }

    public String getCitycode() {
        return this.f71648b;
    }

    public String getDistrictName() {
        return this.f71647a;
    }

    public List<DPoint> getPolyline() {
        return this.f71650d;
    }

    public void setAdcode(String str) {
        this.f71649c = str;
    }

    public void setCitycode(String str) {
        this.f71648b = str;
    }

    public void setDistrictName(String str) {
        this.f71647a = str;
    }

    public void setPolyline(List<DPoint> list) {
        this.f71650d = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71647a);
        parcel.writeString(this.f71648b);
        parcel.writeString(this.f71649c);
        parcel.writeTypedList(this.f71650d);
    }

    protected DistrictItem(Parcel parcel) {
        this.f71647a = "";
        this.f71648b = null;
        this.f71649c = null;
        this.f71650d = null;
        this.f71647a = parcel.readString();
        this.f71648b = parcel.readString();
        this.f71649c = parcel.readString();
        this.f71650d = parcel.createTypedArrayList(DPoint.CREATOR);
    }
}