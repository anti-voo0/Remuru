package com.amap.api.services.cloud;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CloudItem implements Parcelable {
    public static final Parcelable.Creator<CloudItem> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f71824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final LatLonPoint f71825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final String f71826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final String f71827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f71828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f71829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HashMap<String, String> f71830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<CloudImage> f71831i;

    static class a implements Parcelable.Creator<CloudItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CloudItem createFromParcel(Parcel parcel) {
            return new CloudItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CloudItem[] newArray(int i10) {
            return new CloudItem[i10];
        }
    }

    public CloudItem(String str, LatLonPoint latLonPoint, String str2, String str3) {
        this.f71824b = -1;
        this.f71823a = str;
        this.f71825c = latLonPoint;
        this.f71826d = str2;
        this.f71827e = str3;
    }

    public List<CloudImage> a() {
        return this.f71831i;
    }

    public String b() {
        return this.f71828f;
    }

    public HashMap<String, String> c() {
        return this.f71830h;
    }

    public int d() {
        return this.f71824b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f71823a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CloudItem)) {
            return false;
        }
        CloudItem cloudItem = (CloudItem) obj;
        String str = this.f71823a;
        if (str == null) {
            if (cloudItem.f71823a != null) {
                return false;
            }
        } else if (!str.equals(cloudItem.f71823a)) {
            return false;
        }
        return true;
    }

    public LatLonPoint f() {
        return this.f71825c;
    }

    public String g() {
        return this.f71827e;
    }

    public String h() {
        return this.f71826d;
    }

    public int hashCode() {
        String str = this.f71823a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public String i() {
        return this.f71829g;
    }

    public void j(String str) {
        this.f71828f = str;
    }

    public void k(HashMap<String, String> map) {
        this.f71830h = map;
    }

    public void l(int i10) {
        this.f71824b = i10;
    }

    public void m(String str) {
        this.f71829g = str;
    }

    public void n(List<CloudImage> list) {
        this.f71831i = list;
    }

    public String toString() {
        return this.f71826d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71823a);
        parcel.writeInt(this.f71824b);
        parcel.writeValue(this.f71825c);
        parcel.writeString(this.f71826d);
        parcel.writeString(this.f71827e);
        parcel.writeString(this.f71828f);
        parcel.writeString(this.f71829g);
        parcel.writeMap(this.f71830h);
        parcel.writeList(this.f71831i);
    }

    protected CloudItem(Parcel parcel) {
        this.f71824b = -1;
        this.f71823a = parcel.readString();
        this.f71824b = parcel.readInt();
        this.f71825c = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f71826d = parcel.readString();
        this.f71827e = parcel.readString();
        this.f71828f = parcel.readString();
        this.f71829g = parcel.readString();
        HashMap<String, String> map = new HashMap<>();
        this.f71830h = map;
        parcel.readMap(map, HashMap.class.getClassLoader());
        List arrayList = new ArrayList();
        this.f71831i = arrayList;
        parcel.readList(arrayList, getClass().getClassLoader());
    }
}