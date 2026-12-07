package com.amap.api.col.s;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.LatLonSharePoint;
import com.amap.api.services.core.PoiItem;
import u4.a;

/* JADX INFO: compiled from: ShareSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i0 implements t4.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f71128c = "http://wb.amap.com/?r=%f,%f,%s,%f,%f,%s,%d,%d,%d,%s,%s,%s&sourceapplication=openapi/0";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f71129d = "http://wb.amap.com/?q=%f,%f,%s&sourceapplication=openapi/0";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f71130e = "http://wb.amap.com/?n=%f,%f,%f,%f,%d&sourceapplication=openapi/0";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f71131f = "http://wb.amap.com/?p=%s,%f,%f,%s,%s&sourceapplication=openapi/0";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f71132g = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.InterfaceC1317a f71134b;

    /* JADX INFO: compiled from: ShareSearchCore.java */
    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ PoiItem f71135a;

        a(PoiItem poiItem) {
            this.f71135a = poiItem;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (i0.this.f71134b == null) {
                return;
            }
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.arg1 = 11;
            messageObtainMessage.what = AMapException.Z2;
            messageObtainMessage.obj = i0.this.f71134b;
            try {
                try {
                    String strM = i0.this.m(this.f71135a);
                    Bundle bundle = new Bundle();
                    bundle.putString("shareurlkey", strM);
                    messageObtainMessage.setData(bundle);
                    messageObtainMessage.arg2 = 1000;
                } catch (AMapException e10) {
                    messageObtainMessage.arg2 = e10.b();
                }
            } finally {
                n3.a().sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: ShareSearchCore.java */
    final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a.b f71137a;

        b(a.b bVar) {
            this.f71137a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (i0.this.f71134b == null) {
                return;
            }
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.arg1 = 11;
            messageObtainMessage.what = AMapException.f71865c3;
            messageObtainMessage.obj = i0.this.f71134b;
            try {
                try {
                    String strL = i0.this.l(this.f71137a);
                    Bundle bundle = new Bundle();
                    bundle.putString("shareurlkey", strL);
                    messageObtainMessage.setData(bundle);
                    messageObtainMessage.arg2 = 1000;
                } catch (AMapException e10) {
                    messageObtainMessage.arg2 = e10.b();
                }
            } finally {
                n3.a().sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: ShareSearchCore.java */
    final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a.f f71139a;

        c(a.f fVar) {
            this.f71139a = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (i0.this.f71134b == null) {
                return;
            }
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.arg1 = 11;
            messageObtainMessage.what = 1105;
            messageObtainMessage.obj = i0.this.f71134b;
            try {
                try {
                    String strF = i0.this.f(this.f71139a);
                    Bundle bundle = new Bundle();
                    bundle.putString("shareurlkey", strF);
                    messageObtainMessage.setData(bundle);
                    messageObtainMessage.arg2 = 1000;
                } catch (AMapException e10) {
                    messageObtainMessage.arg2 = e10.b();
                }
            } finally {
                n3.a().sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: ShareSearchCore.java */
    final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a.c f71141a;

        d(a.c cVar) {
            this.f71141a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (i0.this.f71134b == null) {
                return;
            }
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.arg1 = 11;
            messageObtainMessage.what = 1104;
            messageObtainMessage.obj = i0.this.f71134b;
            try {
                try {
                    String strI = i0.this.i(this.f71141a);
                    Bundle bundle = new Bundle();
                    bundle.putString("shareurlkey", strI);
                    messageObtainMessage.setData(bundle);
                    messageObtainMessage.arg2 = 1000;
                } catch (AMapException e10) {
                    messageObtainMessage.arg2 = e10.b();
                }
            } finally {
                n3.a().sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: ShareSearchCore.java */
    final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a.e f71143a;

        e(a.e eVar) {
            this.f71143a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (i0.this.f71134b == null) {
                return;
            }
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.arg1 = 11;
            messageObtainMessage.what = AMapException.f71864b3;
            messageObtainMessage.obj = i0.this.f71134b;
            try {
                try {
                    String strD = i0.this.d(this.f71143a);
                    Bundle bundle = new Bundle();
                    bundle.putString("shareurlkey", strD);
                    messageObtainMessage.setData(bundle);
                    messageObtainMessage.arg2 = 1000;
                } catch (AMapException e10) {
                    messageObtainMessage.arg2 = e10.b();
                }
            } finally {
                n3.a().sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: ShareSearchCore.java */
    final class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LatLonSharePoint f71145a;

        f(LatLonSharePoint latLonSharePoint) {
            this.f71145a = latLonSharePoint;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (i0.this.f71134b == null) {
                return;
            }
            Message messageObtainMessage = n3.a().obtainMessage();
            messageObtainMessage.arg1 = 11;
            messageObtainMessage.what = AMapException.f71863a3;
            messageObtainMessage.obj = i0.this.f71134b;
            try {
                try {
                    String strH = i0.this.h(this.f71145a);
                    Bundle bundle = new Bundle();
                    bundle.putString("shareurlkey", strH);
                    messageObtainMessage.setData(bundle);
                    messageObtainMessage.arg2 = 1000;
                } catch (AMapException e10) {
                    messageObtainMessage.arg2 = e10.b();
                }
            } finally {
                n3.a().sendMessage(messageObtainMessage);
            }
        }
    }

    public i0(Context context) {
        this.f71133a = context;
    }

    @Override // t4.l
    public final void a(a.e eVar) {
        try {
            o.a().b(new e(eVar));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // t4.l
    public final void b(a.f fVar) {
        try {
            o.a().b(new c(fVar));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // t4.l
    public final void c(a.InterfaceC1317a interfaceC1317a) {
        this.f71134b = interfaceC1317a;
    }

    @Override // t4.l
    public final String d(a.e eVar) throws AMapException {
        try {
            if (eVar == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            a.d dVarA = eVar.a();
            if (dVarA.c() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            LatLonPoint latLonPointA = dVarA.a();
            LatLonPoint latLonPointC = dVarA.c();
            int iB = eVar.b();
            return (String) new l(this.f71133a, dVarA.a() == null ? String.format(f71130e, null, null, Double.valueOf(latLonPointC.b()), Double.valueOf(latLonPointC.c()), Integer.valueOf(iB)) : String.format(f71130e, Double.valueOf(latLonPointA.b()), Double.valueOf(latLonPointA.c()), Double.valueOf(latLonPointC.b()), Double.valueOf(latLonPointC.c()), Integer.valueOf(iB))).H();
        } catch (AMapException e10) {
            d3.h(e10, "ShareSearch", "searchNaviShareUrl");
            throw e10;
        }
    }

    @Override // t4.l
    public final void e(a.c cVar) {
        try {
            o.a().b(new d(cVar));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // t4.l
    public final String f(a.f fVar) throws AMapException {
        try {
            if (fVar == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            try {
                int iB = fVar.b();
                a.d dVarA = fVar.a();
                if (dVarA.a() == null || dVarA.c() == null) {
                    throw new AMapException("无效的参数 - IllegalArgumentException");
                }
                LatLonPoint latLonPointA = dVarA.a();
                LatLonPoint latLonPointC = dVarA.c();
                String strB = dVarA.b();
                String strD = dVarA.d();
                String str = f71128c;
                Double dValueOf = Double.valueOf(latLonPointA.b());
                Double dValueOf2 = Double.valueOf(latLonPointA.c());
                Double dValueOf3 = Double.valueOf(latLonPointC.b());
                Double dValueOf4 = Double.valueOf(latLonPointC.c());
                Integer numValueOf = Integer.valueOf(iB);
                String str2 = f71132g;
                return (String) new l(this.f71133a, String.format(str, dValueOf, dValueOf2, strB, dValueOf3, dValueOf4, strD, numValueOf, 2, 0, str2, str2, str2)).H();
            } catch (AMapException e10) {
                e = e10;
                d3.h(e, "ShareSearch", "searchWalkRouteShareUrl");
                throw e;
            }
        } catch (AMapException e11) {
            e = e11;
        }
    }

    @Override // t4.l
    public final void g(PoiItem poiItem) {
        try {
            o.a().b(new a(poiItem));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // t4.l
    public final String h(LatLonSharePoint latLonSharePoint) throws AMapException {
        try {
            if (latLonSharePoint == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return (String) new l(this.f71133a, String.format(f71129d, Double.valueOf(latLonSharePoint.b()), Double.valueOf(latLonSharePoint.c()), latLonSharePoint.f())).H();
        } catch (AMapException e10) {
            d3.h(e10, "ShareSearch", "searchLocationShareUrl");
            throw e10;
        }
    }

    @Override // t4.l
    public final String i(a.c cVar) throws AMapException {
        try {
            if (cVar == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            try {
                int iA = cVar.a();
                a.d dVarB = cVar.b();
                if (dVarB.a() == null || dVarB.c() == null) {
                    throw new AMapException("无效的参数 - IllegalArgumentException");
                }
                LatLonPoint latLonPointA = dVarB.a();
                LatLonPoint latLonPointC = dVarB.c();
                String strB = dVarB.b();
                String strD = dVarB.d();
                String str = f71128c;
                Double dValueOf = Double.valueOf(latLonPointA.b());
                Double dValueOf2 = Double.valueOf(latLonPointA.c());
                Double dValueOf3 = Double.valueOf(latLonPointC.b());
                Double dValueOf4 = Double.valueOf(latLonPointC.c());
                Integer numValueOf = Integer.valueOf(iA);
                String str2 = f71132g;
                return (String) new l(this.f71133a, String.format(str, dValueOf, dValueOf2, strB, dValueOf3, dValueOf4, strD, numValueOf, 0, 0, str2, str2, str2)).H();
            } catch (AMapException e10) {
                e = e10;
                d3.h(e, "ShareSearch", "searchDrivingRouteShareUrl");
                throw e;
            }
        } catch (AMapException e11) {
            e = e11;
        }
    }

    @Override // t4.l
    public final void j(LatLonSharePoint latLonSharePoint) {
        try {
            o.a().b(new f(latLonSharePoint));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // t4.l
    public final void k(a.b bVar) {
        try {
            o.a().b(new b(bVar));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // t4.l
    public final String l(a.b bVar) throws AMapException {
        try {
            if (bVar == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            try {
                int iA = bVar.a();
                a.d dVarB = bVar.b();
                if (dVarB.a() == null || dVarB.c() == null) {
                    throw new AMapException("无效的参数 - IllegalArgumentException");
                }
                LatLonPoint latLonPointA = dVarB.a();
                LatLonPoint latLonPointC = dVarB.c();
                String strB = dVarB.b();
                String strD = dVarB.d();
                String str = f71128c;
                Double dValueOf = Double.valueOf(latLonPointA.b());
                Double dValueOf2 = Double.valueOf(latLonPointA.c());
                Double dValueOf3 = Double.valueOf(latLonPointC.b());
                Double dValueOf4 = Double.valueOf(latLonPointC.c());
                Integer numValueOf = Integer.valueOf(iA);
                String str2 = f71132g;
                return (String) new l(this.f71133a, String.format(str, dValueOf, dValueOf2, strB, dValueOf3, dValueOf4, strD, numValueOf, 1, 0, str2, str2, str2)).H();
            } catch (AMapException e10) {
                e = e10;
                d3.h(e, "ShareSearch", "searchBusRouteShareUrl");
                throw e;
            }
        } catch (AMapException e11) {
            e = e11;
        }
    }

    @Override // t4.l
    public final String m(PoiItem poiItem) throws AMapException {
        if (poiItem != null) {
            try {
                if (poiItem.l() != null) {
                    LatLonPoint latLonPointL = poiItem.l();
                    return (String) new l(this.f71133a, String.format(f71131f, poiItem.p(), Double.valueOf(latLonPointL.b()), Double.valueOf(latLonPointL.c()), poiItem.x(), poiItem.u())).H();
                }
            } catch (AMapException e10) {
                d3.h(e10, "ShareSearch", "searchPoiShareUrl");
                throw e10;
            }
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }
}