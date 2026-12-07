package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.TruckRouteRestult;

/* JADX INFO: compiled from: TruckRouteSearchHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends c0<RouteSearch.TruckRouteQuery, TruckRouteRestult> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f71376t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f71377u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f71378v;

    public p(Context context, RouteSearch.TruckRouteQuery truckRouteQuery) {
        super(context, truckRouteQuery);
        this.f71376t = "/direction/truck?";
        this.f71377u = "|";
        this.f71378v = ",";
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        return k3.I(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(k0.i(this.f70900q));
        if (((RouteSearch.TruckRouteQuery) this.f70897n).c() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(d3.c(((RouteSearch.TruckRouteQuery) this.f70897n).c().d()));
            if (!k3.D(((RouteSearch.TruckRouteQuery) this.f70897n).c().h())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).c().h());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(d3.c(((RouteSearch.TruckRouteQuery) this.f70897n).c().i()));
            if (!k3.D(((RouteSearch.TruckRouteQuery) this.f70897n).c().b())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).c().b());
            }
            if (!k3.D(((RouteSearch.TruckRouteQuery) this.f70897n).c().e())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).c().e());
            }
            if (!k3.D(((RouteSearch.TruckRouteQuery) this.f70897n).c().c())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).c().c());
            }
            if (!k3.D(((RouteSearch.TruckRouteQuery) this.f70897n).c().g())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).c().g());
            }
            if (!k3.D(((RouteSearch.TruckRouteQuery) this.f70897n).c().f())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).c().f());
            }
        }
        stringBuffer.append("&strategy=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).d());
        if (((RouteSearch.TruckRouteQuery) this.f70897n).m()) {
            stringBuffer.append("&waypoints=");
            stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).f());
        }
        stringBuffer.append("&size=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).j());
        stringBuffer.append("&height=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).h());
        stringBuffer.append("&width=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).l());
        stringBuffer.append("&load=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).i());
        stringBuffer.append("&weight=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).k());
        stringBuffer.append("&axis=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).g());
        if (TextUtils.isEmpty(((RouteSearch.TruckRouteQuery) this.f70897n).b())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch.TruckRouteQuery) this.f70897n).b());
        }
        stringBuffer.append("&output=json");
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.c().concat("/direction/truck?");
    }
}