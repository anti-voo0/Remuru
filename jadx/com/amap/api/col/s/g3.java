package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.RouteSearch;

/* JADX INFO: compiled from: DrivePlanSearchHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g3 extends c0<RouteSearch.DrivePlanQuery, DriveRoutePlanResult> {
    public g3(Context context, RouteSearch.DrivePlanQuery drivePlanQuery) {
        super(context, drivePlanQuery);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        return k3.L(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(k0.i(this.f70900q));
        if (((RouteSearch.DrivePlanQuery) this.f70897n).f() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(d3.c(((RouteSearch.DrivePlanQuery) this.f70897n).f().d()));
            if (!k3.D(((RouteSearch.DrivePlanQuery) this.f70897n).f().h())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) this.f70897n).f().h());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(d3.c(((RouteSearch.DrivePlanQuery) this.f70897n).f().i()));
            if (!k3.D(((RouteSearch.DrivePlanQuery) this.f70897n).f().b())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) this.f70897n).f().b());
            }
            if (!k3.D(((RouteSearch.DrivePlanQuery) this.f70897n).f().e())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) this.f70897n).f().e());
            }
            if (!k3.D(((RouteSearch.DrivePlanQuery) this.f70897n).f().c())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) this.f70897n).f().c());
            }
            if (!k3.D(((RouteSearch.DrivePlanQuery) this.f70897n).f().g())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) this.f70897n).f().g());
            }
            if (!k3.D(((RouteSearch.DrivePlanQuery) this.f70897n).f().f())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) this.f70897n).f().f());
            }
        }
        if (((RouteSearch.DrivePlanQuery) this.f70897n).d() != null) {
            stringBuffer.append("&parentid=");
            stringBuffer.append(((RouteSearch.DrivePlanQuery) this.f70897n).d());
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearch.DrivePlanQuery) this.f70897n).h());
        stringBuffer.append(sb2.toString());
        stringBuffer.append("&cartype=");
        StringBuilder sb3 = new StringBuilder();
        sb3.append(((RouteSearch.DrivePlanQuery) this.f70897n).b());
        stringBuffer.append(sb3.toString());
        stringBuffer.append("&firsttime=");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(((RouteSearch.DrivePlanQuery) this.f70897n).e());
        stringBuffer.append(sb4.toString());
        stringBuffer.append("&interval=");
        StringBuilder sb5 = new StringBuilder();
        sb5.append(((RouteSearch.DrivePlanQuery) this.f70897n).g());
        stringBuffer.append(sb5.toString());
        stringBuffer.append("&count=");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(((RouteSearch.DrivePlanQuery) this.f70897n).c());
        stringBuffer.append(sb6.toString());
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.c().concat("/etd/driving?");
    }
}