package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RouteSearch;

/* JADX INFO: compiled from: DriveRouteSearchHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h3 extends c0<RouteSearch.DriveRouteQuery, DriveRouteResult> {
    public h3(Context context, RouteSearch.DriveRouteQuery driveRouteQuery) {
        super(context, driveRouteQuery);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        return k3.n(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(k0.i(this.f70900q));
        if (((RouteSearch.DriveRouteQuery) this.f70897n).h() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(d3.c(((RouteSearch.DriveRouteQuery) this.f70897n).h().d()));
            if (!k3.D(((RouteSearch.DriveRouteQuery) this.f70897n).h().h())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) this.f70897n).h().h());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(d3.c(((RouteSearch.DriveRouteQuery) this.f70897n).h().i()));
            if (!k3.D(((RouteSearch.DriveRouteQuery) this.f70897n).h().b())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) this.f70897n).h().b());
            }
            if (!k3.D(((RouteSearch.DriveRouteQuery) this.f70897n).h().e())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) this.f70897n).h().e());
            }
            if (!k3.D(((RouteSearch.DriveRouteQuery) this.f70897n).h().c())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) this.f70897n).h().c());
            }
            if (!k3.D(((RouteSearch.DriveRouteQuery) this.f70897n).h().g())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) this.f70897n).h().g());
            }
            if (!k3.D(((RouteSearch.DriveRouteQuery) this.f70897n).h().f())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) this.f70897n).h().f());
            }
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearch.DriveRouteQuery) this.f70897n).i());
        stringBuffer.append(sb2.toString());
        if (TextUtils.isEmpty(((RouteSearch.DriveRouteQuery) this.f70897n).g())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) this.f70897n).g());
        }
        stringBuffer.append("&ferry=");
        stringBuffer.append(!((RouteSearch.DriveRouteQuery) this.f70897n).o() ? 1 : 0);
        stringBuffer.append("&cartype=");
        StringBuilder sb3 = new StringBuilder();
        sb3.append(((RouteSearch.DriveRouteQuery) this.f70897n).e());
        stringBuffer.append(sb3.toString());
        if (((RouteSearch.DriveRouteQuery) this.f70897n).n()) {
            stringBuffer.append("&waypoints=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) this.f70897n).k());
        }
        if (((RouteSearch.DriveRouteQuery) this.f70897n).m()) {
            stringBuffer.append("&avoidpolygons=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) this.f70897n).d());
        }
        if (((RouteSearch.DriveRouteQuery) this.f70897n).l()) {
            stringBuffer.append("&avoidroad=");
            stringBuffer.append(c0.h(((RouteSearch.DriveRouteQuery) this.f70897n).b()));
        }
        stringBuffer.append("&output=json&geometry=false");
        if (((RouteSearch.DriveRouteQuery) this.f70897n).f() != null) {
            stringBuffer.append("&exclude=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) this.f70897n).f());
        }
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.b().concat("/direction/driving?");
    }
}