package t4;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.WalkRouteResult;

/* JADX INFO: compiled from: IRouteSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public interface k {
    void a(RouteSearch.RideRouteQuery rideRouteQuery);

    void b(RouteSearch.BusRouteQuery busRouteQuery);

    DriveRoutePlanResult c(RouteSearch.DrivePlanQuery drivePlanQuery) throws AMapException;

    void d(RouteSearch.DrivePlanQuery drivePlanQuery);

    void e(RouteSearch.c cVar);

    TruckRouteRestult f(RouteSearch.TruckRouteQuery truckRouteQuery) throws AMapException;

    void g(RouteSearch.b bVar);

    BusRouteResult h(RouteSearch.BusRouteQuery busRouteQuery) throws AMapException;

    DriveRouteResult i(RouteSearch.DriveRouteQuery driveRouteQuery) throws AMapException;

    void j(RouteSearch.TruckRouteQuery truckRouteQuery);

    void k(RouteSearch.a aVar);

    void l(RouteSearch.DriveRouteQuery driveRouteQuery);

    WalkRouteResult m(RouteSearch.WalkRouteQuery walkRouteQuery) throws AMapException;

    void n(RouteSearch.WalkRouteQuery walkRouteQuery);

    RideRouteResult o(RouteSearch.RideRouteQuery rideRouteQuery) throws AMapException;
}