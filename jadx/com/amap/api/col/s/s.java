package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.weather.LocalWeatherLive;

/* JADX INFO: compiled from: WeatherLiveHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends t<com.amap.api.services.weather.d, LocalWeatherLive> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private LocalWeatherLive f71399t;

    public s(Context context, com.amap.api.services.weather.d dVar) {
        super(context, dVar);
        this.f71399t = new LocalWeatherLive();
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        LocalWeatherLive localWeatherLiveZ = k3.z(str);
        this.f71399t = localWeatherLiveZ;
        return localWeatherLiveZ;
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("output=json");
        String strB = ((com.amap.api.services.weather.d) this.f70897n).b();
        if (!k3.D(strB)) {
            String strH = c0.h(strB);
            stringBuffer.append("&city=");
            stringBuffer.append(strH);
        }
        stringBuffer.append("&extensions=base");
        stringBuffer.append("&key=" + k0.i(this.f70900q));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.t, com.amap.api.col.s.b2
    public final /* bridge */ /* synthetic */ String q() {
        return super.q();
    }
}