package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch;

/* JADX INFO: compiled from: RideRouteSearchHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends c0<RouteSearch.RideRouteQuery, RideRouteResult> {
    public j(Context context, RouteSearch.RideRouteQuery rideRouteQuery) {
        super(context, rideRouteQuery);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        return k3.E(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(k0.i(this.f70900q));
        stringBuffer.append("&origin=");
        stringBuffer.append(d3.c(((RouteSearch.RideRouteQuery) this.f70897n).c().d()));
        stringBuffer.append("&destination=");
        stringBuffer.append(d3.c(((RouteSearch.RideRouteQuery) this.f70897n).c().i()));
        stringBuffer.append("&output=json&geometry=false");
        if (TextUtils.isEmpty(((RouteSearch.RideRouteQuery) this.f70897n).b())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch.RideRouteQuery) this.f70897n).b());
        }
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.c().concat("/direction/bicycling?");
    }
}