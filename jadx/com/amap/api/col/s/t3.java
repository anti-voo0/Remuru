package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.col.s.e;
import com.amap.api.col.s.g;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.poisearch.b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PoiSearchKeywordsHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class t3 extends r3<c, com.amap.api.services.poisearch.a> {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f71468t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f71469u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List<String> f71470v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<com.amap.api.services.core.c> f71471w;

    public t3(Context context, c cVar) {
        super(context, cVar);
        this.f71468t = 0;
        this.f71469u = false;
        this.f71470v = new ArrayList();
        this.f71471w = new ArrayList();
    }

    private String O(boolean z10) {
        String str;
        List<LatLonPoint> listD;
        StringBuilder sb2 = new StringBuilder("output=json");
        b.c cVar = ((c) this.f70897n).f70960b;
        if (cVar == null) {
            str = "&sortrule=";
        } else if (cVar.f().equals("Bound")) {
            if (z10) {
                double dA = d3.a(((c) this.f70897n).f70960b.b().c());
                double dA2 = d3.a(((c) this.f70897n).f70960b.b().b());
                sb2.append("&location=");
                sb2.append(dA + "," + dA2);
            }
            sb2.append("&radius=");
            sb2.append(((c) this.f70897n).f70960b.e());
            sb2.append("&sortrule=");
            sb2.append(P(((c) this.f70897n).f70960b.h()));
            str = "&sortrule=";
        } else if (((c) this.f70897n).f70960b.f().equals("Rectangle")) {
            LatLonPoint latLonPointC = ((c) this.f70897n).f70960b.c();
            LatLonPoint latLonPointG = ((c) this.f70897n).f70960b.g();
            double dA3 = d3.a(latLonPointC.b());
            double dA4 = d3.a(latLonPointC.c());
            double dA5 = d3.a(latLonPointG.b());
            double dC = latLonPointG.c();
            str = "&sortrule=";
            sb2.append("&polygon=" + dA4 + "," + dA3 + ";" + d3.a(dC) + "," + dA5);
        } else {
            str = "&sortrule=";
            if (((c) this.f70897n).f70960b.f().equals("Polygon") && (listD = ((c) this.f70897n).f70960b.d()) != null && listD.size() > 0) {
                sb2.append("&polygon=" + d3.f(listD, ";"));
            }
        }
        String strD = ((c) this.f70897n).f70959a.d();
        if (!r3.N(strD)) {
            String strH = c0.h(strD);
            sb2.append("&city=");
            sb2.append(strH);
        }
        String strH2 = c0.h(((c) this.f70897n).f70959a.k());
        if (!r3.N(strH2)) {
            sb2.append("&keywords=");
            sb2.append(strH2);
        }
        sb2.append("&offset=");
        sb2.append(((c) this.f70897n).f70959a.i());
        sb2.append("&page=");
        sb2.append(((c) this.f70897n).f70959a.h());
        String strB = ((c) this.f70897n).f70959a.b();
        if (strB != null && strB.trim().length() > 0) {
            sb2.append("&building=");
            sb2.append(((c) this.f70897n).f70959a.b());
        }
        String strH3 = c0.h(((c) this.f70897n).f70959a.c());
        if (!r3.N(strH3)) {
            sb2.append("&types=");
            sb2.append(strH3);
        }
        if (r3.N(((c) this.f70897n).f70959a.f())) {
            sb2.append("&extensions=base");
        } else {
            sb2.append("&extensions=");
            sb2.append(((c) this.f70897n).f70959a.f());
        }
        sb2.append("&key=");
        sb2.append(k0.i(this.f70900q));
        if (((c) this.f70897n).f70959a.e()) {
            sb2.append("&citylimit=true");
        } else {
            sb2.append("&citylimit=false");
        }
        if (((c) this.f70897n).f70959a.m()) {
            sb2.append("&children=1");
        } else {
            sb2.append("&children=0");
        }
        if (this.f71469u) {
            if (((c) this.f70897n).f70959a.n()) {
                sb2.append("&special=1");
            } else {
                sb2.append("&special=0");
            }
        }
        c cVar2 = (c) this.f70897n;
        if (cVar2.f70960b == null && cVar2.f70959a.g() != null) {
            sb2.append(str);
            sb2.append(P(((c) this.f70897n).f70959a.l()));
            double dA6 = d3.a(((c) this.f70897n).f70959a.g().c());
            double dA7 = d3.a(((c) this.f70897n).f70959a.g().b());
            sb2.append("&location=");
            sb2.append(dA6 + "," + dA7);
        }
        return sb2.toString();
    }

    private static String P(boolean z10) {
        return z10 ? "distance" : "weight";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public com.amap.api.services.poisearch.a E(String str) throws AMapException {
        ArrayList<PoiItem> arrayListU;
        JSONObject jSONObject;
        ArrayList<PoiItem> arrayList = new ArrayList<>();
        if (str == null) {
            c cVar = (c) this.f70897n;
            b.C0719b c0719b = cVar.f70959a;
            return com.amap.api.services.poisearch.a.a(c0719b, cVar.f70960b, this.f71470v, this.f71471w, c0719b.i(), this.f71468t, arrayList);
        }
        try {
            jSONObject = new JSONObject(str);
            this.f71468t = jSONObject.optInt("count");
            arrayListU = k3.u(jSONObject);
            try {
            } catch (JSONException e10) {
                e = e10;
                arrayList = arrayListU;
                d3.h(e, "PoiSearchKeywordHandler", "paseJSONJSONException");
                arrayListU = arrayList;
            } catch (Exception e11) {
                e = e11;
                arrayList = arrayListU;
                d3.h(e, "PoiSearchKeywordHandler", "paseJSONException");
                arrayListU = arrayList;
            }
        } catch (JSONException e12) {
            e = e12;
        } catch (Exception e13) {
            e = e13;
        }
        if (!jSONObject.has("suggestion")) {
            Object obj = this.f70897n;
            return com.amap.api.services.poisearch.a.a(((c) obj).f70959a, ((c) obj).f70960b, this.f71470v, this.f71471w, ((c) obj).f70959a.i(), this.f71468t, arrayListU);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("suggestion");
        if (jSONObjectOptJSONObject == null) {
            Object obj2 = this.f70897n;
            return com.amap.api.services.poisearch.a.a(((c) obj2).f70959a, ((c) obj2).f70960b, this.f71470v, this.f71471w, ((c) obj2).f70959a.i(), this.f71468t, arrayListU);
        }
        this.f71471w = k3.c(jSONObjectOptJSONObject);
        this.f71470v = k3.o(jSONObjectOptJSONObject);
        c cVar2 = (c) this.f70897n;
        b.C0719b c0719b2 = cVar2.f70959a;
        return com.amap.api.services.poisearch.a.a(c0719b2, cVar2.f70960b, this.f71470v, this.f71471w, c0719b2.i(), this.f71468t, arrayListU);
    }

    @Override // com.amap.api.col.s.c0, com.amap.api.col.s.a
    protected final String G() {
        return O(true);
    }

    @Override // com.amap.api.col.s.a
    protected final e.b I() {
        e.b bVar = new e.b();
        if (!this.f71469u) {
            bVar.f70986a = q() + O(true) + "language=" + com.amap.api.services.core.b.c().d();
            return bVar;
        }
        f fVarC = e.b().c("regeo");
        g gVar = fVarC == null ? null : (g) fVarC;
        double dJ = gVar != null ? gVar.j() : 0.0d;
        bVar.f70986a = q() + O(false) + "language=" + com.amap.api.services.core.b.c().d();
        if (((c) this.f70897n).f70960b.f().equals("Bound")) {
            bVar.f70987b = new g.a(d3.a(((c) this.f70897n).f70960b.b().b()), d3.a(((c) this.f70897n).f70960b.b().c()), dJ);
        }
        return bVar;
    }

    @Override // com.amap.api.col.s.b2
    public final String q() {
        String strConcat = c3.b().concat("/place");
        b.c cVar = ((c) this.f70897n).f70960b;
        if (cVar == null) {
            return androidx.camera.core.k.a(strConcat, "/text?");
        }
        if (!cVar.f().equals("Bound")) {
            return (((c) this.f70897n).f70960b.f().equals("Rectangle") || ((c) this.f70897n).f70960b.f().equals("Polygon")) ? androidx.camera.core.k.a(strConcat, "/polygon?") : strConcat;
        }
        String strA = androidx.camera.core.k.a(strConcat, "/around?");
        this.f71469u = true;
        return strA;
    }
}