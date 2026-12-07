package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.help.Tip;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InputtipsHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j3 extends c0<com.amap.api.services.help.b, ArrayList<Tip>> {
    public j3(Context context, com.amap.api.services.help.b bVar) {
        super(context, bVar);
    }

    private static ArrayList<Tip> N(String str) throws AMapException {
        try {
            return k3.H(new JSONObject(str));
        } catch (JSONException e10) {
            d3.h(e10, "InputtipsHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final /* synthetic */ Object E(String str) throws AMapException {
        return N(str);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuffer stringBuffer = new StringBuffer("output=json");
        String strH = c0.h(((com.amap.api.services.help.b) this.f70897n).c());
        if (!TextUtils.isEmpty(strH)) {
            stringBuffer.append("&keywords=");
            stringBuffer.append(strH);
        }
        String strA = ((com.amap.api.services.help.b) this.f70897n).a();
        if (!k3.D(strA)) {
            String strH2 = c0.h(strA);
            stringBuffer.append("&city=");
            stringBuffer.append(strH2);
        }
        String strE = ((com.amap.api.services.help.b) this.f70897n).e();
        if (!k3.D(strE)) {
            String strH3 = c0.h(strE);
            stringBuffer.append("&type=");
            stringBuffer.append(strH3);
        }
        if (((com.amap.api.services.help.b) this.f70897n).b()) {
            stringBuffer.append("&citylimit=true");
        } else {
            stringBuffer.append("&citylimit=false");
        }
        LatLonPoint latLonPointD = ((com.amap.api.services.help.b) this.f70897n).d();
        if (latLonPointD != null) {
            stringBuffer.append("&location=");
            stringBuffer.append(latLonPointD.c());
            stringBuffer.append(",");
            stringBuffer.append(latLonPointD.b());
        }
        stringBuffer.append("&key=");
        stringBuffer.append(k0.i(this.f70900q));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        return c3.b().concat("/assistant/inputtips?");
    }
}