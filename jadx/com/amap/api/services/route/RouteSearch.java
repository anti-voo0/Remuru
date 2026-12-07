package com.amap.api.services.route;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.col.s.d3;
import com.amap.api.col.s.h0;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t4.k;

/* JADX INFO: loaded from: classes3.dex */
public class RouteSearch {
    public static final int A = 4;
    public static final int A0 = 9;
    public static final int B = 5;
    public static final int B0 = 10;
    public static final int C = 0;
    public static final int C0 = 11;
    public static final int D = 1;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 2;
    public static final int H = 0;
    public static final int I = 1;
    public static final int J = 2;
    public static final int K = 3;
    public static final int L = 4;
    public static final int M = 5;
    public static final int N = 6;
    public static final int O = 7;
    public static final int P = 8;
    public static final int Q = 9;
    public static final int R = 10;
    public static final int S = 11;
    public static final int T = 12;
    public static final int U = 13;
    public static final int V = 14;
    public static final int W = 15;
    public static final int X = 16;
    public static final int Y = 17;
    public static final int Z = 18;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f72273a0 = 19;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f72274b = 0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f72275b0 = 20;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f72276c = 1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f72277c0 = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f72278d = 2;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int f72279d0 = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f72280e = 3;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int f72281e0 = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f72282f = 4;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int f72283f0 = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f72284g = 5;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final int f72285g0 = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f72286h = 0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int f72287h0 = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f72288i = 1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int f72289i0 = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f72290j = 2;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int f72291j0 = 5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f72292k = 3;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final int f72293k0 = 6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f72294l = 4;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int f72295l0 = 7;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f72296m = 5;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final int f72297m0 = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f72298n = 6;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int f72299n0 = 9;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f72300o = 7;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final int f72301o0 = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f72302p = 8;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f72303p0 = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f72304q = 9;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int f72305q0 = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f72306r = 0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final int f72307r0 = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f72308s = 1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final int f72309s0 = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f72310t = 0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final int f72311t0 = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f72312u = 1;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final int f72313u0 = 3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f72314v = 2;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final int f72315v0 = 4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f72316w = 0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final int f72317w0 = 5;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f72318x = 1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int f72319x0 = 6;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f72320y = 2;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final int f72321y0 = 7;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f72322z = 3;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final int f72323z0 = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f72324a;
    public static final String H0 = "base";
    public static final String G0 = "all";
    public static final String F0 = "ferry";
    public static final String E0 = "motorway";
    public static final String D0 = "toll";

    public interface a {
        void a(DriveRoutePlanResult driveRoutePlanResult, int i10);
    }

    public interface b {
        void a(RideRouteResult rideRouteResult, int i10);

        void b(BusRouteResult busRouteResult, int i10);

        void c(WalkRouteResult walkRouteResult, int i10);

        void d(DriveRouteResult driveRouteResult, int i10);
    }

    public interface c {
        void a(TruckRouteRestult truckRouteRestult, int i10);
    }

    public RouteSearch(Context context) {
        if (this.f72324a == null) {
            try {
                this.f72324a = new h0(context);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public BusRouteResult a(BusRouteQuery busRouteQuery) throws AMapException {
        k kVar = this.f72324a;
        if (kVar != null) {
            return kVar.h(busRouteQuery);
        }
        return null;
    }

    public void b(BusRouteQuery busRouteQuery) {
        k kVar = this.f72324a;
        if (kVar != null) {
            kVar.b(busRouteQuery);
        }
    }

    public DriveRoutePlanResult c(DrivePlanQuery drivePlanQuery) throws AMapException {
        k kVar = this.f72324a;
        if (kVar != null) {
            return kVar.c(drivePlanQuery);
        }
        return null;
    }

    public void d(DrivePlanQuery drivePlanQuery) {
        k kVar = this.f72324a;
        if (kVar != null) {
            kVar.d(drivePlanQuery);
        }
    }

    public DriveRouteResult e(DriveRouteQuery driveRouteQuery) throws AMapException {
        k kVar = this.f72324a;
        if (kVar != null) {
            return kVar.i(driveRouteQuery);
        }
        return null;
    }

    public void f(DriveRouteQuery driveRouteQuery) {
        k kVar = this.f72324a;
        if (kVar != null) {
            kVar.l(driveRouteQuery);
        }
    }

    public RideRouteResult g(RideRouteQuery rideRouteQuery) throws AMapException {
        k kVar = this.f72324a;
        if (kVar != null) {
            return kVar.o(rideRouteQuery);
        }
        return null;
    }

    public void h(RideRouteQuery rideRouteQuery) {
        k kVar = this.f72324a;
        if (kVar != null) {
            kVar.a(rideRouteQuery);
        }
    }

    public TruckRouteRestult i(TruckRouteQuery truckRouteQuery) throws AMapException {
        k kVar = this.f72324a;
        if (kVar != null) {
            return kVar.f(truckRouteQuery);
        }
        return null;
    }

    public void j(TruckRouteQuery truckRouteQuery) {
        k kVar = this.f72324a;
        if (kVar != null) {
            kVar.j(truckRouteQuery);
        }
    }

    public WalkRouteResult k(WalkRouteQuery walkRouteQuery) throws AMapException {
        k kVar = this.f72324a;
        if (kVar != null) {
            return kVar.m(walkRouteQuery);
        }
        return null;
    }

    public void l(WalkRouteQuery walkRouteQuery) {
        k kVar = this.f72324a;
        if (kVar != null) {
            kVar.n(walkRouteQuery);
        }
    }

    public void m(a aVar) {
        k kVar = this.f72324a;
        if (kVar != null) {
            kVar.k(aVar);
        }
    }

    public void n(c cVar) {
        k kVar = this.f72324a;
        if (kVar != null) {
            kVar.e(cVar);
        }
    }

    public void o(b bVar) {
        k kVar = this.f72324a;
        if (kVar != null) {
            kVar.g(bVar);
        }
    }

    public static class FromAndTo implements Parcelable, Cloneable {
        public static final Parcelable.Creator<FromAndTo> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLonPoint f72347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private LatLonPoint f72348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f72349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f72350d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f72351e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f72352f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f72353g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f72354h;

        static class a implements Parcelable.Creator<FromAndTo> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromAndTo createFromParcel(Parcel parcel) {
                return new FromAndTo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ FromAndTo[] newArray(int i10) {
                return new FromAndTo[i10];
            }
        }

        public FromAndTo(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
            this.f72347a = latLonPoint;
            this.f72348b = latLonPoint2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FromAndTo clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                d3.h(e10, "RouteSearch", "FromAndToclone");
            }
            FromAndTo fromAndTo = new FromAndTo(this.f72347a, this.f72348b);
            fromAndTo.f72349c = this.f72349c;
            fromAndTo.f72350d = this.f72350d;
            fromAndTo.f72351e = this.f72351e;
            fromAndTo.f72352f = this.f72352f;
            return fromAndTo;
        }

        public String b() {
            return this.f72350d;
        }

        public String c() {
            return this.f72352f;
        }

        public LatLonPoint d() {
            return this.f72347a;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String e() {
            return this.f72351e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            FromAndTo fromAndTo = (FromAndTo) obj;
            String str = this.f72350d;
            if (str == null) {
                if (fromAndTo.f72350d != null) {
                    return false;
                }
            } else if (!str.equals(fromAndTo.f72350d)) {
                return false;
            }
            LatLonPoint latLonPoint = this.f72347a;
            if (latLonPoint == null) {
                if (fromAndTo.f72347a != null) {
                    return false;
                }
            } else if (!latLonPoint.equals(fromAndTo.f72347a)) {
                return false;
            }
            String str2 = this.f72349c;
            if (str2 == null) {
                if (fromAndTo.f72349c != null) {
                    return false;
                }
            } else if (!str2.equals(fromAndTo.f72349c)) {
                return false;
            }
            LatLonPoint latLonPoint2 = this.f72348b;
            if (latLonPoint2 == null) {
                if (fromAndTo.f72348b != null) {
                    return false;
                }
            } else if (!latLonPoint2.equals(fromAndTo.f72348b)) {
                return false;
            }
            String str3 = this.f72351e;
            if (str3 == null) {
                if (fromAndTo.f72351e != null) {
                    return false;
                }
            } else if (!str3.equals(fromAndTo.f72351e)) {
                return false;
            }
            String str4 = this.f72352f;
            if (str4 == null) {
                if (fromAndTo.f72352f != null) {
                    return false;
                }
            } else if (!str4.equals(fromAndTo.f72352f)) {
                return false;
            }
            return true;
        }

        public String f() {
            return this.f72354h;
        }

        public String g() {
            return this.f72353g;
        }

        public String h() {
            return this.f72349c;
        }

        public int hashCode() {
            String str = this.f72350d;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            LatLonPoint latLonPoint = this.f72347a;
            int iHashCode2 = (iHashCode + (latLonPoint == null ? 0 : latLonPoint.hashCode())) * 31;
            String str2 = this.f72349c;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            LatLonPoint latLonPoint2 = this.f72348b;
            int iHashCode4 = (iHashCode3 + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
            String str3 = this.f72351e;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f72352f;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        public LatLonPoint i() {
            return this.f72348b;
        }

        public void j(String str) {
            this.f72350d = str;
        }

        public void k(String str) {
            this.f72352f = str;
        }

        public void l(String str) {
            this.f72351e = str;
        }

        public void m(String str) {
            this.f72354h = str;
        }

        public void n(String str) {
            this.f72353g = str;
        }

        public void o(String str) {
            this.f72349c = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f72347a, i10);
            parcel.writeParcelable(this.f72348b, i10);
            parcel.writeString(this.f72349c);
            parcel.writeString(this.f72350d);
            parcel.writeString(this.f72351e);
            parcel.writeString(this.f72352f);
        }

        public FromAndTo(Parcel parcel) {
            this.f72347a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
            this.f72348b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
            this.f72349c = parcel.readString();
            this.f72350d = parcel.readString();
            this.f72351e = parcel.readString();
            this.f72352f = parcel.readString();
        }

        public FromAndTo() {
        }
    }

    public static class RideRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<RideRouteQuery> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private FromAndTo f72355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f72356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f72357c;

        static class a implements Parcelable.Creator<RideRouteQuery> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ RideRouteQuery createFromParcel(Parcel parcel) {
                return new RideRouteQuery(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ RideRouteQuery[] newArray(int i10) {
                return new RideRouteQuery[i10];
            }
        }

        public RideRouteQuery(FromAndTo fromAndTo, int i10) {
            this.f72357c = "base";
            this.f72355a = fromAndTo;
            this.f72356b = i10;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RideRouteQuery clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                d3.h(e10, "RouteSearch", "RideRouteQueryclone");
            }
            RideRouteQuery rideRouteQuery = new RideRouteQuery(this.f72355a);
            rideRouteQuery.f72357c = this.f72357c;
            return rideRouteQuery;
        }

        public String b() {
            return this.f72357c;
        }

        public FromAndTo c() {
            return this.f72355a;
        }

        public int d() {
            return this.f72356b;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public void e(String str) {
            this.f72357c = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            RideRouteQuery rideRouteQuery = (RideRouteQuery) obj;
            FromAndTo fromAndTo = this.f72355a;
            if (fromAndTo == null) {
                if (rideRouteQuery.f72355a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(rideRouteQuery.f72355a)) {
                return false;
            }
            return this.f72356b == rideRouteQuery.f72356b;
        }

        public int hashCode() {
            FromAndTo fromAndTo = this.f72355a;
            return (((fromAndTo == null ? 0 : fromAndTo.hashCode()) + 31) * 31) + this.f72356b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f72355a, i10);
            parcel.writeInt(this.f72356b);
            parcel.writeString(this.f72357c);
        }

        public RideRouteQuery(FromAndTo fromAndTo) {
            this.f72357c = "base";
            this.f72355a = fromAndTo;
        }

        public RideRouteQuery(Parcel parcel) {
            this.f72357c = "base";
            this.f72355a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f72356b = parcel.readInt();
            this.f72357c = parcel.readString();
        }

        public RideRouteQuery() {
            this.f72357c = "base";
        }
    }

    public static class WalkRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<WalkRouteQuery> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private FromAndTo f72368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f72369b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f72370c;

        static class a implements Parcelable.Creator<WalkRouteQuery> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ WalkRouteQuery createFromParcel(Parcel parcel) {
                return new WalkRouteQuery(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ WalkRouteQuery[] newArray(int i10) {
                return new WalkRouteQuery[i10];
            }
        }

        public WalkRouteQuery(FromAndTo fromAndTo, int i10) {
            this.f72370c = "base";
            this.f72368a = fromAndTo;
            this.f72369b = i10;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WalkRouteQuery clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                d3.h(e10, "RouteSearch", "WalkRouteQueryclone");
            }
            WalkRouteQuery walkRouteQuery = new WalkRouteQuery(this.f72368a);
            walkRouteQuery.f72370c = this.f72370c;
            return walkRouteQuery;
        }

        public String b() {
            return this.f72370c;
        }

        public FromAndTo c() {
            return this.f72368a;
        }

        public int d() {
            return this.f72369b;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public void e(String str) {
            this.f72370c = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            WalkRouteQuery walkRouteQuery = (WalkRouteQuery) obj;
            FromAndTo fromAndTo = this.f72368a;
            if (fromAndTo == null) {
                if (walkRouteQuery.f72368a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(walkRouteQuery.f72368a)) {
                return false;
            }
            String str = this.f72370c;
            if (str == null) {
                if (walkRouteQuery.f72370c != null) {
                    return false;
                }
            } else if (!str.equals(walkRouteQuery.f72370c)) {
                return false;
            }
            return this.f72369b == walkRouteQuery.f72369b;
        }

        public int hashCode() {
            FromAndTo fromAndTo = this.f72368a;
            return (((fromAndTo == null ? 0 : fromAndTo.hashCode()) + 31) * 31) + this.f72369b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f72368a, i10);
            parcel.writeInt(this.f72369b);
            parcel.writeString(this.f72370c);
        }

        public WalkRouteQuery(FromAndTo fromAndTo) {
            this.f72370c = "base";
            this.f72368a = fromAndTo;
        }

        public WalkRouteQuery(Parcel parcel) {
            this.f72370c = "base";
            this.f72368a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f72369b = parcel.readInt();
            this.f72370c = parcel.readString();
        }

        public WalkRouteQuery() {
            this.f72370c = "base";
        }
    }

    public static class BusRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<BusRouteQuery> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private FromAndTo f72325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f72326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f72327c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f72328d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f72329e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f72330f;

        static class a implements Parcelable.Creator<BusRouteQuery> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ BusRouteQuery createFromParcel(Parcel parcel) {
                return new BusRouteQuery(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ BusRouteQuery[] newArray(int i10) {
                return new BusRouteQuery[i10];
            }
        }

        public BusRouteQuery(FromAndTo fromAndTo, int i10, String str, int i11) {
            this.f72330f = "base";
            this.f72325a = fromAndTo;
            this.f72326b = i10;
            this.f72327c = str;
            this.f72329e = i11;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BusRouteQuery clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                d3.h(e10, "RouteSearch", "BusRouteQueryclone");
            }
            BusRouteQuery busRouteQuery = new BusRouteQuery(this.f72325a, this.f72326b, this.f72327c, this.f72329e);
            busRouteQuery.f72328d = this.f72328d;
            busRouteQuery.f72330f = this.f72330f;
            return busRouteQuery;
        }

        public String b() {
            return this.f72327c;
        }

        public String c() {
            return this.f72328d;
        }

        public String d() {
            return this.f72330f;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public FromAndTo e() {
            return this.f72325a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            BusRouteQuery busRouteQuery = (BusRouteQuery) obj;
            String str = this.f72327c;
            if (str == null) {
                if (busRouteQuery.f72327c != null) {
                    return false;
                }
            } else if (!str.equals(busRouteQuery.f72327c)) {
                return false;
            }
            String str2 = this.f72328d;
            if (str2 == null) {
                if (busRouteQuery.f72328d != null) {
                    return false;
                }
            } else if (!str2.equals(busRouteQuery.f72328d)) {
                return false;
            }
            String str3 = this.f72330f;
            if (str3 == null) {
                if (busRouteQuery.f72330f != null) {
                    return false;
                }
            } else if (!str3.equals(busRouteQuery.f72330f)) {
                return false;
            }
            FromAndTo fromAndTo = this.f72325a;
            if (fromAndTo == null) {
                if (busRouteQuery.f72325a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(busRouteQuery.f72325a)) {
                return false;
            }
            return this.f72326b == busRouteQuery.f72326b && this.f72329e == busRouteQuery.f72329e;
        }

        public int f() {
            return this.f72326b;
        }

        public int g() {
            return this.f72329e;
        }

        public void h(String str) {
            this.f72328d = str;
        }

        public int hashCode() {
            String str = this.f72327c;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            FromAndTo fromAndTo = this.f72325a;
            int iHashCode2 = (((((iHashCode + (fromAndTo == null ? 0 : fromAndTo.hashCode())) * 31) + this.f72326b) * 31) + this.f72329e) * 31;
            String str2 = this.f72328d;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public void i(String str) {
            this.f72330f = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f72325a, i10);
            parcel.writeInt(this.f72326b);
            parcel.writeString(this.f72327c);
            parcel.writeInt(this.f72329e);
            parcel.writeString(this.f72328d);
            parcel.writeString(this.f72330f);
        }

        public BusRouteQuery(Parcel parcel) {
            this.f72330f = "base";
            this.f72325a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f72326b = parcel.readInt();
            this.f72327c = parcel.readString();
            this.f72329e = parcel.readInt();
            this.f72328d = parcel.readString();
            this.f72330f = parcel.readString();
        }

        public BusRouteQuery() {
            this.f72330f = "base";
        }
    }

    public static class TruckRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<TruckRouteQuery> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private FromAndTo f72358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f72359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f72360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<LatLonPoint> f72361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f72362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f72363f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f72364g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f72365h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f72366i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f72367j;

        static class a implements Parcelable.Creator<TruckRouteQuery> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ TruckRouteQuery createFromParcel(Parcel parcel) {
                return new TruckRouteQuery(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ TruckRouteQuery[] newArray(int i10) {
                return new TruckRouteQuery[i10];
            }
        }

        public TruckRouteQuery(FromAndTo fromAndTo, int i10, List<LatLonPoint> list, int i11) {
            this.f72367j = "base";
            this.f72358a = fromAndTo;
            this.f72360c = i10;
            this.f72361d = list;
            this.f72359b = i11;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TruckRouteQuery clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                d3.h(e10, "RouteSearch", "TruckRouteQueryclone");
            }
            TruckRouteQuery truckRouteQuery = new TruckRouteQuery(this.f72358a, this.f72360c, this.f72361d, this.f72359b);
            truckRouteQuery.f72367j = this.f72367j;
            return truckRouteQuery;
        }

        public String b() {
            return this.f72367j;
        }

        public FromAndTo c() {
            return this.f72358a;
        }

        public int d() {
            return this.f72360c;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public List<LatLonPoint> e() {
            return this.f72361d;
        }

        public String f() {
            StringBuffer stringBuffer = new StringBuffer();
            List<LatLonPoint> list = this.f72361d;
            if (list == null || list.size() == 0) {
                return null;
            }
            for (int i10 = 0; i10 < this.f72361d.size(); i10++) {
                LatLonPoint latLonPoint = this.f72361d.get(i10);
                stringBuffer.append(latLonPoint.c());
                stringBuffer.append(",");
                stringBuffer.append(latLonPoint.b());
                if (i10 < this.f72361d.size() - 1) {
                    stringBuffer.append(";");
                }
            }
            return stringBuffer.toString();
        }

        public float g() {
            return this.f72366i;
        }

        public float h() {
            return this.f72362e;
        }

        public float i() {
            return this.f72364g;
        }

        public int j() {
            return this.f72359b;
        }

        public float k() {
            return this.f72365h;
        }

        public float l() {
            return this.f72363f;
        }

        public boolean m() {
            return !d3.i(f());
        }

        public void n(String str) {
            this.f72367j = str;
        }

        public void o(int i10) {
            this.f72360c = i10;
        }

        public void p(float f10) {
            this.f72366i = f10;
        }

        public void q(float f10) {
            this.f72362e = f10;
        }

        public void r(float f10) {
            this.f72364g = f10;
        }

        public void s(int i10) {
            this.f72359b = i10;
        }

        public void t(float f10) {
            this.f72365h = f10;
        }

        public void u(float f10) {
            this.f72363f = f10;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f72358a, i10);
            parcel.writeInt(this.f72359b);
            parcel.writeInt(this.f72360c);
            parcel.writeTypedList(this.f72361d);
            parcel.writeFloat(this.f72362e);
            parcel.writeFloat(this.f72363f);
            parcel.writeFloat(this.f72364g);
            parcel.writeFloat(this.f72365h);
            parcel.writeFloat(this.f72366i);
            parcel.writeString(this.f72367j);
        }

        protected TruckRouteQuery(Parcel parcel) {
            this.f72359b = 2;
            this.f72367j = "base";
            this.f72358a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f72359b = parcel.readInt();
            this.f72360c = parcel.readInt();
            this.f72361d = parcel.createTypedArrayList(LatLonPoint.CREATOR);
            this.f72362e = parcel.readFloat();
            this.f72363f = parcel.readFloat();
            this.f72364g = parcel.readFloat();
            this.f72365h = parcel.readFloat();
            this.f72366i = parcel.readFloat();
            this.f72367j = parcel.readString();
        }
    }

    public static class DrivePlanQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<DrivePlanQuery> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private FromAndTo f72331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f72332b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f72333c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f72334d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f72335e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f72336f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f72337g;

        static class a implements Parcelable.Creator<DrivePlanQuery> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DrivePlanQuery createFromParcel(Parcel parcel) {
                return new DrivePlanQuery(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ DrivePlanQuery[] newArray(int i10) {
                return new DrivePlanQuery[i10];
            }
        }

        public DrivePlanQuery(FromAndTo fromAndTo, int i10, int i11, int i12) {
            this.f72333c = 1;
            this.f72334d = 0;
            this.f72331a = fromAndTo;
            this.f72335e = i10;
            this.f72336f = i11;
            this.f72337g = i12;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrivePlanQuery clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                d3.h(e10, "RouteSearch", "DriveRouteQueryclone");
            }
            DrivePlanQuery drivePlanQuery = new DrivePlanQuery(this.f72331a, this.f72335e, this.f72336f, this.f72337g);
            drivePlanQuery.f72332b = this.f72332b;
            drivePlanQuery.f72333c = this.f72333c;
            drivePlanQuery.f72334d = this.f72334d;
            return drivePlanQuery;
        }

        public int b() {
            return this.f72334d;
        }

        public int c() {
            return this.f72337g;
        }

        public String d() {
            return this.f72332b;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int e() {
            return this.f72335e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            DrivePlanQuery drivePlanQuery = (DrivePlanQuery) obj;
            FromAndTo fromAndTo = this.f72331a;
            if (fromAndTo == null) {
                if (drivePlanQuery.f72331a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(drivePlanQuery.f72331a)) {
                return false;
            }
            String str = this.f72332b;
            if (str == null) {
                if (drivePlanQuery.f72332b != null) {
                    return false;
                }
            } else if (!str.equals(drivePlanQuery.f72332b)) {
                return false;
            }
            return this.f72333c == drivePlanQuery.f72333c && this.f72334d == drivePlanQuery.f72334d && this.f72335e == drivePlanQuery.f72335e && this.f72336f == drivePlanQuery.f72336f && this.f72337g == drivePlanQuery.f72337g;
        }

        public FromAndTo f() {
            return this.f72331a;
        }

        public int g() {
            return this.f72336f;
        }

        public int h() {
            return this.f72333c;
        }

        public int hashCode() {
            FromAndTo fromAndTo = this.f72331a;
            int iHashCode = ((fromAndTo == null ? 0 : fromAndTo.hashCode()) + 31) * 31;
            String str = this.f72332b;
            return ((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f72333c) * 31) + this.f72334d) * 31) + this.f72335e) * 31) + this.f72336f) * 31) + this.f72337g;
        }

        public void i(int i10) {
            this.f72334d = i10;
        }

        public void j(String str) {
            this.f72332b = str;
        }

        public void k(int i10) {
            this.f72333c = i10;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f72331a, i10);
            parcel.writeString(this.f72332b);
            parcel.writeInt(this.f72333c);
            parcel.writeInt(this.f72334d);
            parcel.writeInt(this.f72335e);
            parcel.writeInt(this.f72336f);
            parcel.writeInt(this.f72337g);
        }

        public DrivePlanQuery() {
            this.f72333c = 1;
            this.f72334d = 0;
            this.f72335e = 0;
            this.f72336f = 0;
            this.f72337g = 48;
        }

        protected DrivePlanQuery(Parcel parcel) {
            this.f72333c = 1;
            this.f72334d = 0;
            this.f72335e = 0;
            this.f72336f = 0;
            this.f72337g = 48;
            this.f72331a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f72332b = parcel.readString();
            this.f72333c = parcel.readInt();
            this.f72334d = parcel.readInt();
            this.f72335e = parcel.readInt();
            this.f72336f = parcel.readInt();
            this.f72337g = parcel.readInt();
        }
    }

    public static class DriveRouteQuery implements Parcelable, Cloneable {
        public static final Parcelable.Creator<DriveRouteQuery> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private FromAndTo f72338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f72339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<LatLonPoint> f72340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<List<LatLonPoint>> f72341d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f72342e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f72343f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f72344g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f72345h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f72346i;

        static class a implements Parcelable.Creator<DriveRouteQuery> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ DriveRouteQuery createFromParcel(Parcel parcel) {
                return new DriveRouteQuery(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final /* bridge */ /* synthetic */ DriveRouteQuery[] newArray(int i10) {
                return new DriveRouteQuery[i10];
            }
        }

        public DriveRouteQuery(FromAndTo fromAndTo, int i10, List<LatLonPoint> list, List<List<LatLonPoint>> list2, String str) {
            this.f72343f = true;
            this.f72344g = 0;
            this.f72345h = null;
            this.f72346i = "base";
            this.f72338a = fromAndTo;
            this.f72339b = i10;
            this.f72340c = list;
            this.f72341d = list2;
            this.f72342e = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DriveRouteQuery clone() {
            try {
                super.clone();
            } catch (CloneNotSupportedException e10) {
                d3.h(e10, "RouteSearch", "DriveRouteQueryclone");
            }
            DriveRouteQuery driveRouteQuery = new DriveRouteQuery(this.f72338a, this.f72339b, this.f72340c, this.f72341d, this.f72342e);
            driveRouteQuery.f72343f = this.f72343f;
            driveRouteQuery.f72344g = this.f72344g;
            driveRouteQuery.f72345h = this.f72345h;
            driveRouteQuery.f72346i = this.f72346i;
            return driveRouteQuery;
        }

        public String b() {
            return this.f72342e;
        }

        public List<List<LatLonPoint>> c() {
            return this.f72341d;
        }

        public String d() {
            StringBuffer stringBuffer = new StringBuffer();
            List<List<LatLonPoint>> list = this.f72341d;
            if (list == null || list.size() == 0) {
                return null;
            }
            for (int i10 = 0; i10 < this.f72341d.size(); i10++) {
                List<LatLonPoint> list2 = this.f72341d.get(i10);
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    LatLonPoint latLonPoint = list2.get(i11);
                    stringBuffer.append(latLonPoint.c());
                    stringBuffer.append(",");
                    stringBuffer.append(latLonPoint.b());
                    if (i11 < list2.size() - 1) {
                        stringBuffer.append(";");
                    }
                }
                if (i10 < this.f72341d.size() - 1) {
                    stringBuffer.append("|");
                }
            }
            return stringBuffer.toString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int e() {
            return this.f72344g;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            DriveRouteQuery driveRouteQuery = (DriveRouteQuery) obj;
            String str = this.f72342e;
            if (str == null) {
                if (driveRouteQuery.f72342e != null) {
                    return false;
                }
            } else if (!str.equals(driveRouteQuery.f72342e)) {
                return false;
            }
            List<List<LatLonPoint>> list = this.f72341d;
            if (list == null) {
                if (driveRouteQuery.f72341d != null) {
                    return false;
                }
            } else if (!list.equals(driveRouteQuery.f72341d)) {
                return false;
            }
            FromAndTo fromAndTo = this.f72338a;
            if (fromAndTo == null) {
                if (driveRouteQuery.f72338a != null) {
                    return false;
                }
            } else if (!fromAndTo.equals(driveRouteQuery.f72338a)) {
                return false;
            }
            if (this.f72339b != driveRouteQuery.f72339b) {
                return false;
            }
            List<LatLonPoint> list2 = this.f72340c;
            if (list2 == null) {
                if (driveRouteQuery.f72340c != null) {
                    return false;
                }
            } else if (!list2.equals(driveRouteQuery.f72340c) || this.f72343f != driveRouteQuery.o() || this.f72344g != driveRouteQuery.f72344g) {
                return false;
            }
            String str2 = this.f72346i;
            return str2 == null ? driveRouteQuery.f72346i == null : str2.equals(driveRouteQuery.f72346i);
        }

        public String f() {
            return this.f72345h;
        }

        public String g() {
            return this.f72346i;
        }

        public FromAndTo h() {
            return this.f72338a;
        }

        public int hashCode() {
            String str = this.f72342e;
            int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            List<List<LatLonPoint>> list = this.f72341d;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            FromAndTo fromAndTo = this.f72338a;
            int iHashCode3 = (((iHashCode2 + (fromAndTo == null ? 0 : fromAndTo.hashCode())) * 31) + this.f72339b) * 31;
            List<LatLonPoint> list2 = this.f72340c;
            return ((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.f72344g;
        }

        public int i() {
            return this.f72339b;
        }

        public List<LatLonPoint> j() {
            return this.f72340c;
        }

        public String k() {
            StringBuffer stringBuffer = new StringBuffer();
            List<LatLonPoint> list = this.f72340c;
            if (list == null || list.size() == 0) {
                return null;
            }
            for (int i10 = 0; i10 < this.f72340c.size(); i10++) {
                LatLonPoint latLonPoint = this.f72340c.get(i10);
                stringBuffer.append(latLonPoint.c());
                stringBuffer.append(",");
                stringBuffer.append(latLonPoint.b());
                if (i10 < this.f72340c.size() - 1) {
                    stringBuffer.append(";");
                }
            }
            return stringBuffer.toString();
        }

        public boolean l() {
            return !d3.i(b());
        }

        public boolean m() {
            return !d3.i(d());
        }

        public boolean n() {
            return !d3.i(k());
        }

        public boolean o() {
            return this.f72343f;
        }

        public void p(int i10) {
            this.f72344g = i10;
        }

        public void q(String str) {
            this.f72345h = str;
        }

        public void r(String str) {
            this.f72346i = str;
        }

        public void s(boolean z10) {
            this.f72343f = z10;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f72338a, i10);
            parcel.writeInt(this.f72339b);
            parcel.writeTypedList(this.f72340c);
            List<List<LatLonPoint>> list = this.f72341d;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(list.size());
                Iterator<List<LatLonPoint>> it = this.f72341d.iterator();
                while (it.hasNext()) {
                    parcel.writeTypedList(it.next());
                }
            }
            parcel.writeString(this.f72342e);
            parcel.writeInt(this.f72343f ? 1 : 0);
            parcel.writeInt(this.f72344g);
            parcel.writeString(this.f72345h);
            parcel.writeString(this.f72346i);
        }

        public DriveRouteQuery(Parcel parcel) {
            this.f72343f = true;
            this.f72344g = 0;
            this.f72345h = null;
            this.f72346i = "base";
            this.f72338a = (FromAndTo) parcel.readParcelable(FromAndTo.class.getClassLoader());
            this.f72339b = parcel.readInt();
            this.f72340c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
            int i10 = parcel.readInt();
            if (i10 == 0) {
                this.f72341d = null;
            } else {
                this.f72341d = new ArrayList();
            }
            for (int i11 = 0; i11 < i10; i11++) {
                this.f72341d.add(parcel.createTypedArrayList(LatLonPoint.CREATOR));
            }
            this.f72342e = parcel.readString();
            this.f72343f = parcel.readInt() == 1;
            this.f72344g = parcel.readInt();
            this.f72345h = parcel.readString();
            this.f72346i = parcel.readString();
        }

        public DriveRouteQuery() {
            this.f72343f = true;
            this.f72344g = 0;
            this.f72345h = null;
            this.f72346i = "base";
        }
    }
}