package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch;
import java.util.List;

/* JADX INFO: compiled from: DistanceSearchHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e3 extends c0<DistanceSearch.DistanceQuery, DistanceResult> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f71029t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f71030u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f71031v;

    public e3(Context context, DistanceSearch.DistanceQuery distanceQuery) {
        super(context, distanceQuery);
        this.f71029t = "/distance?";
        this.f71030u = "|";
        this.f71031v = ",";
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        return k3.G(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(k0.i(this.f70900q));
        List<LatLonPoint> listF = ((DistanceSearch.DistanceQuery) this.f70897n).f();
        if (listF != null && listF.size() > 0) {
            stringBuffer.append("&origins=");
            int size = listF.size();
            for (int i10 = 0; i10 < size; i10++) {
                LatLonPoint latLonPoint = listF.get(i10);
                if (latLonPoint != null) {
                    double dA = d3.a(latLonPoint.b());
                    stringBuffer.append(d3.a(latLonPoint.c()));
                    stringBuffer.append(",");
                    stringBuffer.append(dA);
                    if (i10 < size) {
                        stringBuffer.append("|");
                    }
                }
            }
        }
        LatLonPoint latLonPointC = ((DistanceSearch.DistanceQuery) this.f70897n).c();
        if (latLonPointC != null) {
            double dA2 = d3.a(latLonPointC.b());
            double dA3 = d3.a(latLonPointC.c());
            stringBuffer.append("&destination=");
            stringBuffer.append(dA3);
            stringBuffer.append(",");
            stringBuffer.append(dA2);
        }
        stringBuffer.append("&type=");
        stringBuffer.append(((DistanceSearch.DistanceQuery) this.f70897n).g());
        if (TextUtils.isEmpty(((DistanceSearch.DistanceQuery) this.f70897n).d())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((DistanceSearch.DistanceQuery) this.f70897n).d());
        }
        stringBuffer.append("&output=json");
        if (((DistanceSearch.DistanceQuery) this.f70897n).g() == 1) {
            stringBuffer.append("&strategy=");
            stringBuffer.append(((DistanceSearch.DistanceQuery) this.f70897n).e());
        }
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.b().concat("/distance?");
    }
}