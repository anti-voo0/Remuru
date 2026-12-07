package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.RouteSearch;

/* JADX INFO: compiled from: BusRouteSearchHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c1 extends c0<RouteSearch.BusRouteQuery, BusRouteResult> {
    public c1(Context context, RouteSearch.BusRouteQuery busRouteQuery) {
        super(context, busRouteQuery);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* bridge */ /* synthetic */ Object E(String str) throws AMapException {
        return k3.a(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(k0.i(this.f70900q));
        stringBuffer.append("&origin=");
        stringBuffer.append(d3.c(((RouteSearch.BusRouteQuery) this.f70897n).e().d()));
        stringBuffer.append("&destination=");
        stringBuffer.append(d3.c(((RouteSearch.BusRouteQuery) this.f70897n).e().i()));
        String strB = ((RouteSearch.BusRouteQuery) this.f70897n).b();
        if (!k3.D(strB)) {
            strB = c0.h(strB);
            stringBuffer.append("&city=");
            stringBuffer.append(strB);
        }
        if (!k3.D(((RouteSearch.BusRouteQuery) this.f70897n).b())) {
            String strH = c0.h(strB);
            stringBuffer.append("&cityd=");
            stringBuffer.append(strH);
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearch.BusRouteQuery) this.f70897n).f());
        stringBuffer.append(sb2.toString());
        stringBuffer.append("&nightflag=");
        stringBuffer.append(((RouteSearch.BusRouteQuery) this.f70897n).g());
        if (TextUtils.isEmpty(((RouteSearch.BusRouteQuery) this.f70897n).d())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch.BusRouteQuery) this.f70897n).d());
        }
        stringBuffer.append("&output=json");
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.b().concat("/direction/transit/integrated?");
    }
}