package com.amap.api.services.route;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.col.s.d3;
import com.amap.api.col.s.y;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;
import t4.d;

/* JADX INFO: loaded from: classes3.dex */
public class DistanceSearch {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f72178b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f72179c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f72180d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f72181e = "all";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f72182f = "base";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f72183a;

    public interface a {
        void a(DistanceResult distanceResult, int i10);
    }

    public DistanceSearch(Context context) {
        if (this.f72183a == null) {
            try {
                this.f72183a = new y(context);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public DistanceResult a(DistanceQuery distanceQuery) throws AMapException {
        d dVar = this.f72183a;
        if (dVar != null) {
            return dVar.b(distanceQuery);
        }
        return null;
    }

    public void b(DistanceQuery distanceQuery) {
        d dVar = this.f72183a;
        if (dVar != null) {
            dVar.a(distanceQuery);
        }
    }

    public void c(a aVar) {
        d dVar = this.f72183a;
        if (dVar != null) {
            dVar.c(aVar);
        }
    }

    public static class DistanceQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<DistanceQuery> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f72184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<LatLonPoint> f72185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private LatLonPoint f72186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f72187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f72188e;

        static class a implements Parcelable.Creator<DistanceQuery> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DistanceQuery createFromParcel(Parcel parcel) {
                return new DistanceQuery(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ DistanceQuery[] newArray(int i10) {
                return new DistanceQuery[i10];
            }
        }

        public DistanceQuery() {
            this.f72184a = 1;
            this.f72185b = new ArrayList();
            this.f72187d = "base";
            this.f72188e = 4;
        }

        public void a(LatLonPoint... latLonPointArr) {
            for (LatLonPoint latLonPoint : latLonPointArr) {
                if (latLonPoint != null) {
                    this.f72185b.add(latLonPoint);
                }
            }
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DistanceQuery clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                d3.h(e10, "DistanceSearch", "DistanceQueryclone");
            }
            DistanceQuery distanceQuery = new DistanceQuery();
            distanceQuery.f72184a = this.f72184a;
            List<LatLonPoint> list = this.f72185b;
            if (list != null) {
                distanceQuery.f72185b = list;
            }
            distanceQuery.f72186c = this.f72186c;
            distanceQuery.f72187d = this.f72187d;
            distanceQuery.f72188e = this.f72188e;
            return distanceQuery;
        }

        public LatLonPoint c() {
            return this.f72186c;
        }

        public String d() {
            return this.f72187d;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int e() {
            return this.f72188e;
        }

        public List<LatLonPoint> f() {
            return this.f72185b;
        }

        public int g() {
            return this.f72184a;
        }

        public void h(LatLonPoint latLonPoint) {
            this.f72186c = latLonPoint;
        }

        public void i(String str) {
            this.f72187d = str;
        }

        public void j(int i10) {
            this.f72188e = i10;
        }

        public void k(List<LatLonPoint> list) {
            if (list != null) {
                this.f72185b = list;
            }
        }

        public void l(int i10) {
            this.f72184a = i10;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f72184a);
            parcel.writeTypedList(this.f72185b);
            parcel.writeParcelable(this.f72186c, i10);
            parcel.writeString(this.f72187d);
            parcel.writeInt(this.f72188e);
        }

        protected DistanceQuery(Parcel parcel) {
            this.f72184a = 1;
            this.f72185b = new ArrayList();
            this.f72187d = "base";
            this.f72188e = 4;
            this.f72184a = parcel.readInt();
            this.f72185b = parcel.createTypedArrayList(LatLonPoint.CREATOR);
            this.f72186c = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
            this.f72187d = parcel.readString();
            this.f72188e = parcel.readInt();
        }
    }
}