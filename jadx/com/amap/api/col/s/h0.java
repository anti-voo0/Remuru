package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.WalkRouteResult;

/* JADX INFO: compiled from: RouteSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements t4.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RouteSearch.b f71100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RouteSearch.c f71101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RouteSearch.a f71102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f71103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f71104e = n3.a();

    /* JADX INFO: compiled from: RouteSearchCore.java */
    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RouteSearch.WalkRouteQuery f71105a;

        a(RouteSearch.WalkRouteQuery walkRouteQuery) {
            this.f71105a = walkRouteQuery;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.what = 102;
            messageObtainMessage.arg1 = 1;
            Bundle bundle = new Bundle();
            WalkRouteResult walkRouteResultM = null;
            try {
                try {
                    walkRouteResultM = h0.this.m(this.f71105a);
                    bundle.putInt("errorCode", 1000);
                } catch (AMapException e10) {
                    bundle.putInt("errorCode", e10.b());
                }
            } finally {
                messageObtainMessage.obj = h0.this.f71100a;
                bundle.putParcelable("result", walkRouteResultM);
                messageObtainMessage.setData(bundle);
                h0.this.f71104e.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: RouteSearchCore.java */
    final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RouteSearch.BusRouteQuery f71107a;

        b(RouteSearch.BusRouteQuery busRouteQuery) {
            this.f71107a = busRouteQuery;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.what = 100;
            messageObtainMessage.arg1 = 1;
            Bundle bundle = new Bundle();
            BusRouteResult busRouteResultH = null;
            try {
                try {
                    busRouteResultH = h0.this.h(this.f71107a);
                    bundle.putInt("errorCode", 1000);
                } catch (AMapException e10) {
                    bundle.putInt("errorCode", e10.b());
                }
            } finally {
                messageObtainMessage.obj = h0.this.f71100a;
                bundle.putParcelable("result", busRouteResultH);
                messageObtainMessage.setData(bundle);
                h0.this.f71104e.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: RouteSearchCore.java */
    final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RouteSearch.DriveRouteQuery f71109a;

        c(RouteSearch.DriveRouteQuery driveRouteQuery) {
            this.f71109a = driveRouteQuery;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.what = 101;
            messageObtainMessage.arg1 = 1;
            Bundle bundle = new Bundle();
            DriveRouteResult driveRouteResultI = null;
            try {
                try {
                    driveRouteResultI = h0.this.i(this.f71109a);
                    bundle.putInt("errorCode", 1000);
                } catch (AMapException e10) {
                    bundle.putInt("errorCode", e10.b());
                }
            } finally {
                messageObtainMessage.obj = h0.this.f71100a;
                bundle.putParcelable("result", driveRouteResultI);
                messageObtainMessage.setData(bundle);
                h0.this.f71104e.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: RouteSearchCore.java */
    final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RouteSearch.RideRouteQuery f71111a;

        d(RouteSearch.RideRouteQuery rideRouteQuery) {
            this.f71111a = rideRouteQuery;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.what = org.objectweb.asm.w.P1;
            messageObtainMessage.arg1 = 1;
            Bundle bundle = new Bundle();
            RideRouteResult rideRouteResultO = null;
            try {
                try {
                    rideRouteResultO = h0.this.o(this.f71111a);
                    bundle.putInt("errorCode", 1000);
                } catch (AMapException e10) {
                    bundle.putInt("errorCode", e10.b());
                }
            } finally {
                messageObtainMessage.obj = h0.this.f71100a;
                bundle.putParcelable("result", rideRouteResultO);
                messageObtainMessage.setData(bundle);
                h0.this.f71104e.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: RouteSearchCore.java */
    final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RouteSearch.TruckRouteQuery f71113a;

        e(RouteSearch.TruckRouteQuery truckRouteQuery) {
            this.f71113a = truckRouteQuery;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.what = 104;
            messageObtainMessage.arg1 = 17;
            Bundle bundle = new Bundle();
            TruckRouteRestult truckRouteRestultF = null;
            try {
                try {
                    truckRouteRestultF = h0.this.f(this.f71113a);
                    bundle.putInt("errorCode", 1000);
                } catch (AMapException e10) {
                    bundle.putInt("errorCode", e10.b());
                }
            } finally {
                messageObtainMessage.obj = h0.this.f71101b;
                bundle.putParcelable("result", truckRouteRestultF);
                messageObtainMessage.setData(bundle);
                h0.this.f71104e.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: RouteSearchCore.java */
    final class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RouteSearch.DrivePlanQuery f71115a;

        f(RouteSearch.DrivePlanQuery drivePlanQuery) {
            this.f71115a = drivePlanQuery;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.what = 105;
            messageObtainMessage.arg1 = 18;
            Bundle bundle = new Bundle();
            DriveRoutePlanResult driveRoutePlanResultC = null;
            try {
                try {
                    driveRoutePlanResultC = h0.this.c(this.f71115a);
                    bundle.putInt("errorCode", 1000);
                } catch (AMapException e10) {
                    bundle.putInt("errorCode", e10.b());
                }
            } finally {
                messageObtainMessage.obj = h0.this.f71102c;
                bundle.putParcelable("result", driveRoutePlanResultC);
                messageObtainMessage.setData(bundle);
                h0.this.f71104e.sendMessage(messageObtainMessage);
            }
        }
    }

    public h0(Context context) {
        this.f71103d = context.getApplicationContext();
    }

    private static boolean q(RouteSearch.FromAndTo fromAndTo) {
        return (fromAndTo == null || fromAndTo.d() == null || fromAndTo.i() == null) ? false : true;
    }

    @Override // t4.k
    public final void a(RouteSearch.RideRouteQuery rideRouteQuery) {
        try {
            o.a().b(new d(rideRouteQuery));
        } catch (Throwable th) {
            d3.h(th, "RouteSearch", "calculateRideRouteAsyn");
        }
    }

    @Override // t4.k
    public final void b(RouteSearch.BusRouteQuery busRouteQuery) {
        try {
            o.a().b(new b(busRouteQuery));
        } catch (Throwable th) {
            d3.h(th, "RouteSearch", "calculateBusRouteAsyn");
        }
    }

    @Override // t4.k
    public final DriveRoutePlanResult c(RouteSearch.DrivePlanQuery drivePlanQuery) throws AMapException {
        try {
            l3.d(this.f71103d);
            if (drivePlanQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!q(drivePlanQuery.f())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            DriveRoutePlanResult driveRoutePlanResult = (DriveRoutePlanResult) new g3(this.f71103d, (Object) drivePlanQuery.clone()).H();
            if (driveRoutePlanResult == null) {
                return driveRoutePlanResult;
            }
            driveRoutePlanResult.g(drivePlanQuery);
            return driveRoutePlanResult;
        } catch (AMapException e10) {
            d3.h(e10, "RouteSearch", "calculateDrivePlan");
            throw e10;
        }
    }

    @Override // t4.k
    public final void d(RouteSearch.DrivePlanQuery drivePlanQuery) {
        try {
            o.a().b(new f(drivePlanQuery));
        } catch (Throwable th) {
            d3.h(th, "RouteSearch", "calculateTruckRouteAsyn");
        }
    }

    @Override // t4.k
    public final void e(RouteSearch.c cVar) {
        this.f71101b = cVar;
    }

    @Override // t4.k
    public final TruckRouteRestult f(RouteSearch.TruckRouteQuery truckRouteQuery) throws AMapException {
        try {
            l3.d(this.f71103d);
            if (truckRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!q(truckRouteQuery.c())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            h.b().d(truckRouteQuery.c(), truckRouteQuery.e());
            h.b().f(truckRouteQuery.e());
            RouteSearch.TruckRouteQuery truckRouteQueryClone = truckRouteQuery.clone();
            TruckRouteRestult truckRouteRestult = (TruckRouteRestult) new p(this.f71103d, truckRouteQueryClone).H();
            if (truckRouteRestult == null) {
                return truckRouteRestult;
            }
            truckRouteRestult.h(truckRouteQueryClone);
            return truckRouteRestult;
        } catch (AMapException e10) {
            d3.h(e10, "RouteSearch", "calculateDriveRoute");
            throw e10;
        }
    }

    @Override // t4.k
    public final void g(RouteSearch.b bVar) {
        this.f71100a = bVar;
    }

    @Override // t4.k
    public final BusRouteResult h(RouteSearch.BusRouteQuery busRouteQuery) throws AMapException {
        try {
            l3.d(this.f71103d);
            if (busRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!q(busRouteQuery.e())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            RouteSearch.BusRouteQuery busRouteQueryClone = busRouteQuery.clone();
            BusRouteResult busRouteResult = (BusRouteResult) new c1(this.f71103d, (Object) busRouteQueryClone).H();
            if (busRouteResult == null) {
                return busRouteResult;
            }
            busRouteResult.h(busRouteQueryClone);
            return busRouteResult;
        } catch (AMapException e10) {
            d3.h(e10, "RouteSearch", "calculateBusRoute");
            throw e10;
        }
    }

    @Override // t4.k
    public final DriveRouteResult i(RouteSearch.DriveRouteQuery driveRouteQuery) throws AMapException {
        try {
            l3.d(this.f71103d);
            if (driveRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!q(driveRouteQuery.h())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            h.b().f(driveRouteQuery.j());
            h.b().i(driveRouteQuery.c());
            RouteSearch.DriveRouteQuery driveRouteQueryClone = driveRouteQuery.clone();
            DriveRouteResult driveRouteResult = (DriveRouteResult) new h3(this.f71103d, (Object) driveRouteQueryClone).H();
            if (driveRouteResult == null) {
                return driveRouteResult;
            }
            driveRouteResult.h(driveRouteQueryClone);
            return driveRouteResult;
        } catch (AMapException e10) {
            d3.h(e10, "RouteSearch", "calculateDriveRoute");
            throw e10;
        }
    }

    @Override // t4.k
    public final void j(RouteSearch.TruckRouteQuery truckRouteQuery) {
        try {
            o.a().b(new e(truckRouteQuery));
        } catch (Throwable th) {
            d3.h(th, "RouteSearch", "calculateTruckRouteAsyn");
        }
    }

    @Override // t4.k
    public final void k(RouteSearch.a aVar) {
        this.f71102c = aVar;
    }

    @Override // t4.k
    public final void l(RouteSearch.DriveRouteQuery driveRouteQuery) {
        try {
            o.a().b(new c(driveRouteQuery));
        } catch (Throwable th) {
            d3.h(th, "RouteSearch", "calculateDriveRouteAsyn");
        }
    }

    @Override // t4.k
    public final WalkRouteResult m(RouteSearch.WalkRouteQuery walkRouteQuery) throws AMapException {
        try {
            l3.d(this.f71103d);
            if (walkRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!q(walkRouteQuery.c())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            h.b().h(walkRouteQuery.c());
            RouteSearch.WalkRouteQuery walkRouteQueryClone = walkRouteQuery.clone();
            WalkRouteResult walkRouteResult = (WalkRouteResult) new q(this.f71103d, (Object) walkRouteQueryClone).H();
            if (walkRouteResult == null) {
                return walkRouteResult;
            }
            walkRouteResult.h(walkRouteQueryClone);
            return walkRouteResult;
        } catch (AMapException e10) {
            d3.h(e10, "RouteSearch", "calculateWalkRoute");
            throw e10;
        }
    }

    @Override // t4.k
    public final void n(RouteSearch.WalkRouteQuery walkRouteQuery) {
        try {
            o.a().b(new a(walkRouteQuery));
        } catch (Throwable th) {
            d3.h(th, "RouteSearch", "calculateWalkRouteAsyn");
        }
    }

    @Override // t4.k
    public final RideRouteResult o(RouteSearch.RideRouteQuery rideRouteQuery) throws AMapException {
        try {
            l3.d(this.f71103d);
            if (rideRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!q(rideRouteQuery.c())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            h.b().c(rideRouteQuery.c());
            RouteSearch.RideRouteQuery rideRouteQueryClone = rideRouteQuery.clone();
            RideRouteResult rideRouteResult = (RideRouteResult) new j(this.f71103d, (Object) rideRouteQueryClone).H();
            if (rideRouteResult == null) {
                return rideRouteResult;
            }
            rideRouteResult.h(rideRouteQueryClone);
            return rideRouteResult;
        } catch (AMapException e10) {
            d3.h(e10, "RouteSearch", "calculaterideRoute");
            throw e10;
        }
    }
}