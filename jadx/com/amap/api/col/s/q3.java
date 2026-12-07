package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: compiled from: NearbyUpdateHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class q3 extends c0<com.amap.api.services.nearby.e, Integer> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Context f71394t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.amap.api.services.nearby.e f71395u;

    public q3(Context context, com.amap.api.services.nearby.e eVar) {
        super(context, eVar);
        this.f71394t = context;
        this.f71395u = eVar;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        return 0;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(k0.i(this.f71394t));
        stringBuffer.append("&userid=");
        stringBuffer.append(this.f71395u.c());
        LatLonPoint latLonPointB = this.f71395u.b();
        int iC = (int) (latLonPointB.c() * 1000000.0d);
        int iB = (int) (latLonPointB.b() * 1000000.0d);
        stringBuffer.append("&location=");
        stringBuffer.append(iC / 1000000.0f);
        stringBuffer.append(",");
        stringBuffer.append(iB / 1000000.0f);
        stringBuffer.append("&coordtype=");
        stringBuffer.append(this.f71395u.a());
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.d().concat("/nearby/data/create");
    }
}