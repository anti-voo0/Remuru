package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.road.Crossroad;
import com.amap.api.services.road.Road;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class RegeocodeAddress implements Parcelable {
    public static final Parcelable.Creator<RegeocodeAddress> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f72014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f72015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f72016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private StreetNumber f72017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f72018i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f72019j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f72020k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<RegeocodeRoad> f72021l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<Crossroad> f72022m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<PoiItem> f72023n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<BusinessArea> f72024o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<AoiItem> f72025p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f72026q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f72027r;

    static class a implements Parcelable.Creator<RegeocodeAddress> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ RegeocodeAddress createFromParcel(Parcel parcel) {
            return new RegeocodeAddress(parcel, (byte) 0);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ RegeocodeAddress[] newArray(int i10) {
            return null;
        }
    }

    /* synthetic */ RegeocodeAddress(Parcel parcel, byte b10) {
        this(parcel);
    }

    public final void A(List<Crossroad> list) {
        this.f72022m = list;
    }

    public final void B(String str) {
        this.f72013d = str;
    }

    public final void C(String str) {
        this.f72010a = str;
    }

    public final void D(String str) {
        this.f72015f = str;
    }

    public final void E(List<PoiItem> list) {
        this.f72023n = list;
    }

    public final void F(String str) {
        this.f72011b = str;
    }

    public final void G(List<RegeocodeRoad> list) {
        this.f72021l = list;
    }

    public final void H(StreetNumber streetNumber) {
        this.f72017h = streetNumber;
    }

    public final void I(String str) {
        this.f72020k = str;
    }

    public final void J(String str) {
        this.f72014e = str;
    }

    public final String a() {
        return this.f72019j;
    }

    public final List<AoiItem> b() {
        return this.f72025p;
    }

    public final String c() {
        return this.f72016g;
    }

    public final List<BusinessArea> d() {
        return this.f72024o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.f72012c;
    }

    public final String f() {
        return this.f72018i;
    }

    public final String g() {
        return this.f72026q;
    }

    public final String h() {
        return this.f72027r;
    }

    public final List<Crossroad> i() {
        return this.f72022m;
    }

    public final String j() {
        return this.f72013d;
    }

    public final String k() {
        return this.f72010a;
    }

    public final String l() {
        return this.f72015f;
    }

    public final List<PoiItem> m() {
        return this.f72023n;
    }

    public final String n() {
        return this.f72011b;
    }

    public final List<RegeocodeRoad> o() {
        return this.f72021l;
    }

    public final StreetNumber p() {
        return this.f72017h;
    }

    public final String q() {
        return this.f72020k;
    }

    public final String r() {
        return this.f72014e;
    }

    public final void s(String str) {
        this.f72019j = str;
    }

    public final void t(List<AoiItem> list) {
        this.f72025p = list;
    }

    public final void u(String str) {
        this.f72016g = str;
    }

    public final void v(List<BusinessArea> list) {
        this.f72024o = list;
    }

    public final void w(String str) {
        this.f72012c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f72010a);
        parcel.writeString(this.f72011b);
        parcel.writeString(this.f72012c);
        parcel.writeString(this.f72013d);
        parcel.writeString(this.f72014e);
        parcel.writeString(this.f72015f);
        parcel.writeString(this.f72016g);
        parcel.writeValue(this.f72017h);
        parcel.writeList(this.f72021l);
        parcel.writeList(this.f72022m);
        parcel.writeList(this.f72023n);
        parcel.writeString(this.f72018i);
        parcel.writeString(this.f72019j);
        parcel.writeList(this.f72024o);
        parcel.writeList(this.f72025p);
        parcel.writeString(this.f72020k);
        parcel.writeString(this.f72026q);
        parcel.writeString(this.f72027r);
    }

    public final void x(String str) {
        this.f72018i = str;
    }

    public final void y(String str) {
        this.f72026q = str;
    }

    public final void z(String str) {
        this.f72027r = str;
    }

    public RegeocodeAddress() {
        this.f72021l = new ArrayList();
        this.f72022m = new ArrayList();
        this.f72023n = new ArrayList();
        this.f72024o = new ArrayList();
        this.f72025p = new ArrayList();
    }

    private RegeocodeAddress(Parcel parcel) {
        this.f72021l = new ArrayList();
        this.f72022m = new ArrayList();
        this.f72023n = new ArrayList();
        this.f72024o = new ArrayList();
        this.f72025p = new ArrayList();
        this.f72010a = parcel.readString();
        this.f72011b = parcel.readString();
        this.f72012c = parcel.readString();
        this.f72013d = parcel.readString();
        this.f72014e = parcel.readString();
        this.f72015f = parcel.readString();
        this.f72016g = parcel.readString();
        this.f72017h = (StreetNumber) parcel.readValue(StreetNumber.class.getClassLoader());
        this.f72021l = parcel.readArrayList(Road.class.getClassLoader());
        this.f72022m = parcel.readArrayList(Crossroad.class.getClassLoader());
        this.f72023n = parcel.readArrayList(PoiItem.class.getClassLoader());
        this.f72018i = parcel.readString();
        this.f72019j = parcel.readString();
        this.f72024o = parcel.readArrayList(BusinessArea.class.getClassLoader());
        this.f72025p = parcel.readArrayList(AoiItem.class.getClassLoader());
        this.f72020k = parcel.readString();
        this.f72026q = parcel.readString();
        this.f72027r = parcel.readString();
    }
}