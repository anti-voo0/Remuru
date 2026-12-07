package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.n3;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.poisearch.b;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: PoiSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements t4.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static HashMap<Integer, com.amap.api.services.poisearch.a> f71041j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b.c f71042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b.C0719b f71043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f71044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b.a f71045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f71046e = "zh-CN";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b.C0719b f71047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.c f71048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f71049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f71050i;

    /* JADX INFO: compiled from: PoiSearchCore.java */
    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n3.h hVar;
            Message messageObtainMessage = f0.this.f71050i.obtainMessage();
            messageObtainMessage.arg1 = 6;
            messageObtainMessage.what = 600;
            Bundle bundle = new Bundle();
            com.amap.api.services.poisearch.a aVarB = null;
            try {
                try {
                    aVarB = f0.this.b();
                    bundle.putInt("errorCode", 1000);
                    hVar = new n3.h();
                } catch (AMapException e10) {
                    bundle.putInt("errorCode", e10.b());
                    hVar = new n3.h();
                }
                hVar.f71329b = f0.this.f71045d;
                hVar.f71328a = aVarB;
                messageObtainMessage.obj = hVar;
                messageObtainMessage.setData(bundle);
                f0.this.f71050i.sendMessage(messageObtainMessage);
            } catch (Throwable th) {
                n3.h hVar2 = new n3.h();
                hVar2.f71329b = f0.this.f71045d;
                hVar2.f71328a = aVarB;
                messageObtainMessage.obj = hVar2;
                messageObtainMessage.setData(bundle);
                f0.this.f71050i.sendMessage(messageObtainMessage);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: PoiSearchCore.java */
    final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f71052a;

        b(String str) {
            this.f71052a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n3.g gVar;
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.arg1 = 6;
            messageObtainMessage.what = 602;
            Bundle bundle = new Bundle();
            PoiItem poiItemK = null;
            try {
                try {
                    poiItemK = f0.this.k(this.f71052a);
                    bundle.putInt("errorCode", 1000);
                    gVar = new n3.g();
                } catch (AMapException e10) {
                    d3.h(e10, "PoiSearch", "searchPOIIdAsyn");
                    bundle.putInt("errorCode", e10.b());
                    gVar = new n3.g();
                }
                gVar.f71327b = f0.this.f71045d;
                gVar.f71326a = poiItemK;
                messageObtainMessage.obj = gVar;
                messageObtainMessage.setData(bundle);
                f0.this.f71050i.sendMessage(messageObtainMessage);
            } catch (Throwable th) {
                n3.g gVar2 = new n3.g();
                gVar2.f71327b = f0.this.f71045d;
                gVar2.f71326a = poiItemK;
                messageObtainMessage.obj = gVar2;
                messageObtainMessage.setData(bundle);
                f0.this.f71050i.sendMessage(messageObtainMessage);
                throw th;
            }
        }
    }

    public f0(Context context, b.C0719b c0719b) {
        this.f71050i = null;
        this.f71044c = context.getApplicationContext();
        this.f71043b = c0719b;
        this.f71050i = n3.a();
    }

    @Override // t4.i
    public final b.C0719b a() {
        return this.f71043b;
    }

    @Override // t4.i
    public final com.amap.api.services.poisearch.a b() throws AMapException {
        b.C0719b c0719b;
        int i10;
        try {
            l3.d(this.f71044c);
            b.c cVar = this.f71042a;
            if ((cVar == null || !cVar.f().equals("Bound")) && ((c0719b = this.f71043b) == null || (d3.i(c0719b.k()) && d3.i(this.f71043b.c())))) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            b.c cVar2 = this.f71042a;
            if (cVar2 != null) {
                if (cVar2.f().equals("Bound")) {
                    if (cVar2.b() != null) {
                    }
                    throw new AMapException("无效的参数 - IllegalArgumentException");
                }
                if (cVar2.f().equals("Polygon")) {
                    List<LatLonPoint> listD = cVar2.d();
                    if (listD != null && listD.size() != 0) {
                        for (int i11 = 0; i11 < listD.size(); i11++) {
                            if (listD.get(i11) != null) {
                            }
                        }
                    }
                    throw new AMapException("无效的参数 - IllegalArgumentException");
                }
                if (cVar2.f().equals("Rectangle")) {
                    LatLonPoint latLonPointC = cVar2.c();
                    LatLonPoint latLonPointG = cVar2.g();
                    if (latLonPointC != null && latLonPointG != null && latLonPointC.b() < latLonPointG.b() && latLonPointC.c() < latLonPointG.c()) {
                    }
                    throw new AMapException("无效的参数 - IllegalArgumentException");
                }
            }
            b.C0719b c0719b2 = this.f71043b;
            if (c0719b2 == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if ((!c0719b2.o(this.f71047f) && this.f71042a == null) || (!this.f71043b.o(this.f71047f) && !this.f71042a.equals(this.f71048g))) {
                this.f71049h = 0;
                this.f71047f = this.f71043b.clone();
                b.c cVar3 = this.f71042a;
                if (cVar3 != null) {
                    this.f71048g = cVar3.clone();
                }
                HashMap<Integer, com.amap.api.services.poisearch.a> map = f71041j;
                if (map != null) {
                    map.clear();
                }
            }
            b.c cVar4 = this.f71042a;
            b.c cVarClone = cVar4 != null ? cVar4.clone() : null;
            h.b().e(this.f71043b.k());
            this.f71043b.v(h.b().a(this.f71043b.h()));
            this.f71043b.w(h.b().g(this.f71043b.i()));
            if (this.f71049h == 0) {
                com.amap.api.services.poisearch.a aVar = (com.amap.api.services.poisearch.a) new t3(this.f71044c, new c(this.f71043b.clone(), cVarClone)).H();
                f71041j = new HashMap<>();
                b.C0719b c0719b3 = this.f71043b;
                if (c0719b3 != null && aVar != null && (i10 = this.f71049h) > 0 && i10 > c0719b3.h()) {
                    f71041j.put(Integer.valueOf(this.f71043b.h()), aVar);
                }
                return aVar;
            }
            int iH = this.f71043b.h();
            if (iH > this.f71049h || iH < 0) {
                throw new IllegalArgumentException("page out of range");
            }
            com.amap.api.services.poisearch.a aVar2 = f71041j.get(Integer.valueOf(iH));
            if (aVar2 != null) {
                return aVar2;
            }
            com.amap.api.services.poisearch.a aVar3 = (com.amap.api.services.poisearch.a) new t3(this.f71044c, new c(this.f71043b.clone(), cVarClone)).H();
            f71041j.put(Integer.valueOf(this.f71043b.h()), aVar3);
            return aVar3;
        } catch (AMapException e10) {
            d3.h(e10, "PoiSearch", "searchPOI");
            throw new AMapException(e10.d());
        }
    }

    @Override // t4.i
    public final void c(String str) {
        o.a().b(new b(str));
    }

    @Override // t4.i
    public final b.c d() {
        return this.f71042a;
    }

    @Override // t4.i
    public final void e(b.a aVar) {
        this.f71045d = aVar;
    }

    @Override // t4.i
    public final void f(String str) {
        if ("en".equals(str)) {
            this.f71046e = "en";
        } else {
            this.f71046e = "zh-CN";
        }
    }

    @Override // t4.i
    public final void g() {
        try {
            o.a().b(new a());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // t4.i
    public final void h(b.C0719b c0719b) {
        this.f71043b = c0719b;
    }

    @Override // t4.i
    public final void i(b.c cVar) {
        this.f71042a = cVar;
    }

    @Override // t4.i
    public final String j() {
        return this.f71046e;
    }

    @Override // t4.i
    public final PoiItem k(String str) throws AMapException {
        l3.d(this.f71044c);
        b.C0719b c0719b = this.f71043b;
        return (PoiItem) new s3(this.f71044c, str, c0719b != null ? c0719b.clone() : null).H();
    }
}