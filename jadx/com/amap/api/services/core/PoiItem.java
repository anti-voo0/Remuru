package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.poisearch.IndoorData;
import com.amap.api.services.poisearch.Photo;
import com.amap.api.services.poisearch.PoiItemExtension;
import com.amap.api.services.poisearch.SubPoiItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PoiItem implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new a();
    private String A;
    private String B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f71928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f71930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final LatLonPoint f71931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f71932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f71933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private LatLonPoint f71934j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LatLonPoint f71935k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f71936l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f71937m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f71938n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f71939o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f71940p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f71941q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f71942r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f71943s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private IndoorData f71944t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f71945u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f71946v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f71947w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private List<SubPoiItem> f71948x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<Photo> f71949y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PoiItemExtension f71950z;

    static class a implements Parcelable.Creator<PoiItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PoiItem createFromParcel(Parcel parcel) {
            return new PoiItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ PoiItem[] newArray(int i10) {
            return new PoiItem[i10];
        }
    }

    public PoiItem(String str, LatLonPoint latLonPoint, String str2, String str3) {
        this.f71929e = "";
        this.f71930f = -1;
        this.f71948x = new ArrayList();
        this.f71949y = new ArrayList();
        this.f71925a = str;
        this.f71931g = latLonPoint;
        this.f71932h = str2;
        this.f71933i = str3;
    }

    public String A() {
        return this.f71936l;
    }

    public boolean B() {
        return this.f71943s;
    }

    public void C(String str) {
        this.f71927c = str;
    }

    public void D(String str) {
        this.f71942r = str;
    }

    public void E(String str) {
        this.f71946v = str;
    }

    public void F(String str) {
        this.f71928d = str;
    }

    public void G(String str) {
        this.f71941q = str;
    }

    public void H(String str) {
        this.f71939o = str;
    }

    public void I(int i10) {
        this.f71930f = i10;
    }

    public void J(String str) {
        this.f71938n = str;
    }

    public void K(LatLonPoint latLonPoint) {
        this.f71934j = latLonPoint;
    }

    public void L(LatLonPoint latLonPoint) {
        this.f71935k = latLonPoint;
    }

    public void M(IndoorData indoorData) {
        this.f71944t = indoorData;
    }

    public void N(boolean z10) {
        this.f71943s = z10;
    }

    public void O(String str) {
        this.f71947w = str;
    }

    public void P(List<Photo> list) {
        this.f71949y = list;
    }

    public void R(PoiItemExtension poiItemExtension) {
        this.f71950z = poiItemExtension;
    }

    public void S(String str) {
        this.f71937m = str;
    }

    public void T(String str) {
        this.f71945u = str;
    }

    public void U(String str) {
        this.f71940p = str;
    }

    public void V(String str) {
        this.B = str;
    }

    public void W(List<SubPoiItem> list) {
        this.f71948x = list;
    }

    public void X(String str) {
        this.f71926b = str;
    }

    public void Y(String str) {
        this.A = str;
    }

    public void Z(String str) {
        this.f71929e = str;
    }

    public String a() {
        return this.f71927c;
    }

    public void a0(String str) {
        this.f71936l = str;
    }

    public String b() {
        return this.f71942r;
    }

    public String c() {
        return this.f71946v;
    }

    public String d() {
        return this.f71928d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f71941q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PoiItem poiItem = (PoiItem) obj;
        String str = this.f71925a;
        if (str == null) {
            if (poiItem.f71925a != null) {
                return false;
            }
        } else if (!str.equals(poiItem.f71925a)) {
            return false;
        }
        return true;
    }

    public String f() {
        return this.f71939o;
    }

    public int g() {
        return this.f71930f;
    }

    public String h() {
        return this.f71938n;
    }

    public int hashCode() {
        String str = this.f71925a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public LatLonPoint i() {
        return this.f71934j;
    }

    public LatLonPoint j() {
        return this.f71935k;
    }

    public IndoorData k() {
        return this.f71944t;
    }

    public LatLonPoint l() {
        return this.f71931g;
    }

    public String m() {
        return this.f71947w;
    }

    public List<Photo> n() {
        return this.f71949y;
    }

    public PoiItemExtension o() {
        return this.f71950z;
    }

    public String p() {
        return this.f71925a;
    }

    public String q() {
        return this.f71937m;
    }

    public String r() {
        return this.f71945u;
    }

    public String s() {
        return this.f71940p;
    }

    public String t() {
        return this.B;
    }

    public String toString() {
        return this.f71932h;
    }

    public String u() {
        return this.f71933i;
    }

    public List<SubPoiItem> v() {
        return this.f71948x;
    }

    public String w() {
        return this.f71926b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f71925a);
        parcel.writeString(this.f71927c);
        parcel.writeString(this.f71926b);
        parcel.writeString(this.f71929e);
        parcel.writeInt(this.f71930f);
        parcel.writeValue(this.f71931g);
        parcel.writeString(this.f71932h);
        parcel.writeString(this.f71933i);
        parcel.writeString(this.f71928d);
        parcel.writeValue(this.f71934j);
        parcel.writeValue(this.f71935k);
        parcel.writeString(this.f71936l);
        parcel.writeString(this.f71937m);
        parcel.writeString(this.f71938n);
        parcel.writeBooleanArray(new boolean[]{this.f71943s});
        parcel.writeString(this.f71939o);
        parcel.writeString(this.f71940p);
        parcel.writeString(this.f71941q);
        parcel.writeString(this.f71942r);
        parcel.writeString(this.f71945u);
        parcel.writeString(this.f71946v);
        parcel.writeString(this.f71947w);
        parcel.writeList(this.f71948x);
        parcel.writeValue(this.f71944t);
        parcel.writeTypedList(this.f71949y);
        parcel.writeParcelable(this.f71950z, i10);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
    }

    public String x() {
        return this.f71932h;
    }

    public String y() {
        return this.A;
    }

    public String z() {
        return this.f71929e;
    }

    protected PoiItem(Parcel parcel) {
        this.f71929e = "";
        this.f71930f = -1;
        this.f71948x = new ArrayList();
        this.f71949y = new ArrayList();
        this.f71925a = parcel.readString();
        this.f71927c = parcel.readString();
        this.f71926b = parcel.readString();
        this.f71929e = parcel.readString();
        this.f71930f = parcel.readInt();
        this.f71931g = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f71932h = parcel.readString();
        this.f71933i = parcel.readString();
        this.f71928d = parcel.readString();
        this.f71934j = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f71935k = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.f71936l = parcel.readString();
        this.f71937m = parcel.readString();
        this.f71938n = parcel.readString();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.f71943s = zArr[0];
        this.f71939o = parcel.readString();
        this.f71940p = parcel.readString();
        this.f71941q = parcel.readString();
        this.f71942r = parcel.readString();
        this.f71945u = parcel.readString();
        this.f71946v = parcel.readString();
        this.f71947w = parcel.readString();
        this.f71948x = parcel.readArrayList(SubPoiItem.class.getClassLoader());
        this.f71944t = (IndoorData) parcel.readValue(IndoorData.class.getClassLoader());
        this.f71949y = parcel.createTypedArrayList(Photo.CREATOR);
        this.f71950z = (PoiItemExtension) parcel.readParcelable(PoiItemExtension.class.getClassLoader());
        this.A = parcel.readString();
        this.B = parcel.readString();
    }
}