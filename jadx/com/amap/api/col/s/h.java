package com.amap.api.col.s;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.RouteSearch;
import java.util.List;

/* JADX INFO: compiled from: RequestConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static volatile h f71082r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f71083a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f71084b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f71085c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f71086d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f71087e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f71088f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f71089g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f71090h = 25;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f71091i = 100;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f71092j = 100;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f71093k = 100;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f71094l = 6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f71095m = 100;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f71096n = 5000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f71097o = 1200;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f71098p = 100000000;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f71099q = 16;

    public static h b() {
        if (f71082r == null) {
            synchronized (h.class) {
                try {
                    if (f71082r == null) {
                        f71082r = new h();
                    }
                } finally {
                }
            }
        }
        return f71082r;
    }

    public final int a(int i10) {
        int i11;
        return (this.f71086d && (i11 = this.f71095m) < i10) ? i11 : i10;
    }

    public final void c(RouteSearch.FromAndTo fromAndTo) throws AMapException {
        if (!this.f71087e || fromAndTo == null || fromAndTo.d() == null || fromAndTo.i() == null) {
            return;
        }
        if (this.f71097o < ((double) d3.b(fromAndTo.d(), fromAndTo.i())) / 1000.0d) {
            throw new AMapException("起点终点距离过长");
        }
    }

    public final void d(RouteSearch.FromAndTo fromAndTo, List<LatLonPoint> list) throws AMapException {
        double dB;
        if (!this.f71085c || fromAndTo == null || fromAndTo.d() == null || fromAndTo.i() == null) {
            return;
        }
        if (list == null || list.size() == 0) {
            dB = d3.b(fromAndTo.d(), fromAndTo.i());
        } else {
            LatLonPoint latLonPointD = fromAndTo.d();
            LatLonPoint latLonPointI = fromAndTo.i();
            double dB2 = 0.0d;
            for (LatLonPoint latLonPoint : list) {
                dB2 += (double) d3.b(latLonPointD, latLonPoint);
                latLonPointD = latLonPoint;
            }
            dB = dB2 + ((double) d3.b(latLonPointD, latLonPointI));
        }
        if (this.f71096n < dB / 1000.0d) {
            throw new AMapException("起点终点距离过长");
        }
    }

    public final void e(String str) throws AMapException {
        if (str != null && this.f71084b && str.length() > this.f71091i) {
            throw new AMapException("关键字过长");
        }
    }

    public final void f(List<LatLonPoint> list) throws AMapException {
        if (this.f71089g && list != null) {
            if (this.f71094l < list.size()) {
                throw new AMapException("途经点个数超限");
            }
        }
    }

    public final int g(int i10) {
        int i11;
        return (this.f71086d && (i11 = this.f71090h) < i10) ? i11 : i10;
    }

    public final void h(RouteSearch.FromAndTo fromAndTo) throws AMapException {
        if (!this.f71088f || fromAndTo == null || fromAndTo.d() == null || fromAndTo.i() == null) {
            return;
        }
        if (this.f71093k < ((double) d3.b(fromAndTo.d(), fromAndTo.i())) / 1000.0d) {
            throw new AMapException("起点终点距离过长");
        }
    }

    public final void i(List<List<LatLonPoint>> list) throws AMapException {
        if (this.f71083a && list != null) {
            if (this.f71092j < list.size()) {
                throw new AMapException("避让区域个数超限");
            }
            for (List<LatLonPoint> list2 : list) {
                double dAbs = 0.0d;
                if (list2 != null && list2.size() >= 3) {
                    int size = list2.size();
                    int i10 = 0;
                    while (i10 < size) {
                        LatLonPoint latLonPoint = list2.get(i10);
                        i10++;
                        LatLonPoint latLonPoint2 = list2.get(i10 % size);
                        dAbs += ((latLonPoint2.b() * 111319.49079327357d) * (Math.cos(latLonPoint.b() * 0.017453292519943295d) * (latLonPoint.c() * 111319.49079327357d))) - ((Math.cos(latLonPoint2.b() * 0.017453292519943295d) * (latLonPoint2.c() * 111319.49079327357d)) * (latLonPoint.b() * 111319.49079327357d));
                    }
                    dAbs = Math.abs(dAbs / 2.0d);
                }
                if (this.f71099q < list2.size()) {
                    throw new AMapException("避让区域点个数超限");
                }
                if (this.f71098p < dAbs) {
                    throw new AMapException("避让区域大小超限");
                }
            }
        }
    }
}