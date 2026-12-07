package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.busline.a;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: BusSearchServerHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d2<T> extends c0<T, Object> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f70977t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List<String> f70978u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<com.amap.api.services.core.c> f70979v;

    public d2(Context context, T t10) {
        super(context, t10);
        this.f70977t = 0;
        this.f70978u = new ArrayList();
        this.f70979v = new ArrayList();
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final Object E(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("suggestion");
            if (jSONObjectOptJSONObject != null) {
                this.f70979v = k3.c(jSONObjectOptJSONObject);
                this.f70978u = k3.o(jSONObjectOptJSONObject);
            }
            this.f70977t = jSONObject.optInt("count");
            if (this.f70897n instanceof com.amap.api.services.busline.a) {
                return com.amap.api.services.busline.b.a((com.amap.api.services.busline.a) this.f70897n, this.f70977t, this.f70979v, this.f70978u, k3.C(jSONObject));
            }
            return com.amap.api.services.busline.e.a((com.amap.api.services.busline.d) this.f70897n, this.f70977t, this.f70979v, this.f70978u, k3.B(jSONObject));
        } catch (Exception e10) {
            d3.h(e10, "BusSearchServerHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        StringBuilder sb2 = new StringBuilder("output=json");
        Object obj = this.f70897n;
        if (obj instanceof com.amap.api.services.busline.a) {
            com.amap.api.services.busline.a aVar = (com.amap.api.services.busline.a) obj;
            if (TextUtils.isEmpty(aVar.d())) {
                sb2.append("&extensions=base");
            } else {
                sb2.append("&extensions=");
                sb2.append(aVar.d());
            }
            if (aVar.b() == a.EnumC0714a.BY_LINE_ID) {
                sb2.append("&id=");
                sb2.append(c0.h(((com.amap.api.services.busline.a) this.f70897n).g()));
            } else {
                String strC = aVar.c();
                if (!k3.D(strC)) {
                    String strH = c0.h(strC);
                    sb2.append("&city=");
                    sb2.append(strH);
                }
                sb2.append("&keywords=" + c0.h(aVar.g()));
                sb2.append("&offset=" + aVar.f());
                sb2.append("&page=" + aVar.e());
            }
        } else {
            com.amap.api.services.busline.d dVar = (com.amap.api.services.busline.d) obj;
            String strB = dVar.b();
            if (!k3.D(strB)) {
                String strH2 = c0.h(strB);
                sb2.append("&city=");
                sb2.append(strH2);
            }
            sb2.append("&keywords=" + c0.h(dVar.e()));
            sb2.append("&offset=" + dVar.d());
            sb2.append("&page=" + dVar.c());
        }
        sb2.append("&key=" + k0.i(this.f70900q));
        return sb2.toString();
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        Object obj = this.f70897n;
        return c3.b() + "/bus/" + (obj instanceof com.amap.api.services.busline.a ? ((com.amap.api.services.busline.a) obj).b() == a.EnumC0714a.BY_LINE_ID ? "lineid" : ((com.amap.api.services.busline.a) this.f70897n).b() == a.EnumC0714a.BY_LINE_NAME ? "linename" : "" : "stopname") + "?";
    }
}