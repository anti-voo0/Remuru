package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.services.busline.c;
import com.amap.api.services.busline.f;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.b;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.a;
import com.amap.api.services.geocoder.c;
import com.amap.api.services.help.a;
import com.amap.api.services.nearby.b;
import com.amap.api.services.poisearch.b;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.WalkRouteResult;
import com.amap.api.services.routepoisearch.a;
import com.amap.api.services.weather.c;
import java.util.Iterator;
import java.util.List;
import u4.a;

/* JADX INFO: compiled from: MessageHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class n3 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static n3 f71313a;

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.amap.api.services.busline.b f71314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.a f71315b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.amap.api.services.busline.e f71316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f.a f71317b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CloudItemDetail f71318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.a f71319b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.amap.api.services.cloud.a f71320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.a f71321b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.amap.api.services.geocoder.b f71322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.a f71323b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<b.InterfaceC0718b> f71324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.amap.api.services.nearby.d f71325b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PoiItem f71326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.a f71327b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.amap.api.services.poisearch.a f71328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.a f71329b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.amap.api.services.geocoder.e f71330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.a f71331b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.amap.api.services.routepoisearch.c f71332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a.InterfaceC0720a f71333b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.amap.api.services.weather.a f71334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.a f71335b;
    }

    /* JADX INFO: compiled from: MessageHandler.java */
    public static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.amap.api.services.weather.b f71336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c.a f71337b;
    }

    n3() {
    }

    public static synchronized n3 a() {
        try {
            if (f71313a == null) {
                if (Looper.myLooper() == null || Looper.myLooper() != Looper.getMainLooper()) {
                    f71313a = new n3(Looper.getMainLooper());
                } else {
                    f71313a = new n3();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f71313a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Bundle data;
        e eVar;
        c.a aVar;
        c.a aVar2;
        c.a aVar3;
        g gVar;
        b.a aVar4;
        Bundle data2;
        f.a aVar5;
        List<b.InterfaceC0718b> list;
        c cVar;
        k kVar;
        c.a aVar6;
        Bundle data3;
        c.a aVar7;
        Bundle data4;
        a.InterfaceC0720a interfaceC0720a;
        Bundle data5;
        Bundle data6;
        Bundle data7;
        Bundle data8;
        try {
            switch (message.arg1) {
                case 1:
                    RouteSearch.b bVar = (RouteSearch.b) message.obj;
                    if (bVar != null) {
                        int i10 = message.what;
                        if (i10 == 100) {
                            Bundle data9 = message.getData();
                            if (data9 != null) {
                                bVar.b((BusRouteResult) message.getData().getParcelable("result"), data9.getInt("errorCode"));
                            }
                            break;
                        } else if (i10 == 101) {
                            Bundle data10 = message.getData();
                            if (data10 != null) {
                                bVar.d((DriveRouteResult) message.getData().getParcelable("result"), data10.getInt("errorCode"));
                            }
                            break;
                        } else if (i10 == 102) {
                            Bundle data11 = message.getData();
                            if (data11 != null) {
                                bVar.c((WalkRouteResult) message.getData().getParcelable("result"), data11.getInt("errorCode"));
                            }
                            break;
                        } else if (i10 == 103) {
                            Bundle data12 = message.getData();
                            if (data12 != null) {
                                bVar.a((RideRouteResult) message.getData().getParcelable("result"), data12.getInt("errorCode"));
                            }
                            break;
                        } else if (i10 == 104 && (data = message.getData()) != null) {
                            bVar.a((RideRouteResult) message.getData().getParcelable("result"), data.getInt("errorCode"));
                            break;
                        }
                    }
                    break;
                case 2:
                    int i11 = message.what;
                    if (i11 == 201) {
                        i iVar = (i) message.obj;
                        if (iVar != null && (aVar2 = iVar.f71331b) != null) {
                            aVar2.a(iVar.f71330a, message.arg2);
                            break;
                        }
                    } else if (i11 == 200 && (eVar = (e) message.obj) != null && (aVar = eVar.f71323b) != null) {
                        aVar.b(eVar.f71322a, message.arg2);
                        break;
                    }
                    break;
                case 3:
                    a aVar8 = (a) message.obj;
                    if (aVar8 != null && (aVar3 = aVar8.f71315b) != null) {
                        int i12 = message.what;
                        aVar3.a(i12 == 1000 ? aVar8.f71314a : null, i12);
                        break;
                    }
                    break;
                case 4:
                    a.InterfaceC0716a interfaceC0716a = (a.InterfaceC0716a) message.obj;
                    if (interfaceC0716a != null) {
                        interfaceC0716a.a((DistrictResult) message.getData().getParcelable("result"));
                    }
                    break;
                case 5:
                    a.InterfaceC0717a interfaceC0717a = (a.InterfaceC0717a) message.obj;
                    if (interfaceC0717a != null) {
                        interfaceC0717a.a(message.what == 1000 ? message.getData().getParcelableArrayList("result") : null, message.what);
                    }
                    break;
                case 6:
                    int i13 = message.what;
                    if (i13 == 600) {
                        h hVar = (h) message.obj;
                        if (hVar != null && (aVar4 = hVar.f71329b) != null && (data2 = message.getData()) != null) {
                            aVar4.a(hVar.f71328a, data2.getInt("errorCode"));
                            break;
                        }
                    } else if (i13 == 602 && (gVar = (g) message.obj) != null) {
                        b.a aVar9 = gVar.f71327b;
                        Bundle data13 = message.getData();
                        if (data13 != null) {
                            data13.getInt("errorCode");
                            aVar9.getClass();
                        }
                        break;
                    }
                    break;
                case 7:
                    b bVar2 = (b) message.obj;
                    if (bVar2 != null && (aVar5 = bVar2.f71317b) != null) {
                        int i14 = message.what;
                        aVar5.a(i14 == 1000 ? bVar2.f71316a : null, i14);
                        break;
                    }
                    break;
                case 8:
                    List list2 = (List) message.obj;
                    if (list2 != null && list2.size() != 0) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            ((b.InterfaceC0718b) it.next()).c(message.what);
                        }
                    }
                    break;
                case 9:
                    f fVar = (f) message.obj;
                    if (fVar != null && (list = fVar.f71324a) != null && list.size() != 0) {
                        com.amap.api.services.nearby.d dVar = message.what == 1000 ? fVar.f71325b : null;
                        Iterator<b.InterfaceC0718b> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().b(dVar, message.what);
                        }
                    }
                    break;
                case 10:
                    List list3 = (List) message.obj;
                    if (list3 != null && list3.size() != 0) {
                        Iterator it3 = list3.iterator();
                        while (it3.hasNext()) {
                            ((b.InterfaceC0718b) it3.next()).a(message.what);
                        }
                    }
                    break;
                case 11:
                    int i15 = message.arg2;
                    a.InterfaceC1317a interfaceC1317a = (a.InterfaceC1317a) message.obj;
                    String string = message.getData().getString("shareurlkey");
                    if (interfaceC1317a != null) {
                        switch (message.what) {
                            case AMapException.Z2 /* 1100 */:
                                interfaceC1317a.e(string, i15);
                                break;
                            case AMapException.f71863a3 /* 1101 */:
                                interfaceC1317a.c(string, i15);
                                break;
                            case AMapException.f71864b3 /* 1102 */:
                                interfaceC1317a.b(string, i15);
                                break;
                            case AMapException.f71865c3 /* 1103 */:
                                interfaceC1317a.f(string, i15);
                                break;
                            case 1104:
                                interfaceC1317a.a(string, i15);
                                break;
                            case 1105:
                                interfaceC1317a.d(string, i15);
                                break;
                        }
                    }
                    break;
                case 12:
                    int i16 = message.what;
                    if (i16 == 700) {
                        d dVar2 = (d) message.obj;
                        if (dVar2 != null) {
                            dVar2.f71321b.b(dVar2.f71320a, message.arg2);
                        }
                        break;
                    } else if (i16 == 701 && (cVar = (c) message.obj) != null) {
                        cVar.f71319b.a(cVar.f71318a, message.arg2);
                        break;
                    }
                    break;
                case 13:
                    int i17 = message.what;
                    if (i17 == 1301) {
                        l lVar = (l) message.obj;
                        if (lVar != null && (aVar7 = lVar.f71337b) != null && (data4 = message.getData()) != null) {
                            aVar7.a(lVar.f71336a, data4.getInt("errorCode"));
                            break;
                        }
                    } else if (i17 == 1302 && (kVar = (k) message.obj) != null && (aVar6 = kVar.f71335b) != null && (data3 = message.getData()) != null) {
                        aVar6.b(kVar.f71334a, data3.getInt("errorCode"));
                        break;
                    }
                    break;
                case 14:
                    j jVar = (j) message.obj;
                    if (jVar != null && (interfaceC0720a = jVar.f71333b) != null && (data5 = message.getData()) != null) {
                        interfaceC0720a.a(jVar.f71332a, data5.getInt("errorCode"));
                        break;
                    }
                    break;
                case 16:
                    DistanceSearch.a aVar10 = (DistanceSearch.a) message.obj;
                    if (aVar10 != null && message.what == 400 && (data6 = message.getData()) != null) {
                        aVar10.a((DistanceResult) message.getData().getParcelable("result"), data6.getInt("errorCode"));
                        break;
                    }
                    break;
                case 17:
                    RouteSearch.c cVar2 = (RouteSearch.c) message.obj;
                    if (cVar2 != null && message.what == 104 && (data7 = message.getData()) != null) {
                        cVar2.a((TruckRouteRestult) message.getData().getParcelable("result"), data7.getInt("errorCode"));
                        break;
                    }
                    break;
                case 18:
                    RouteSearch.a aVar11 = (RouteSearch.a) message.obj;
                    if (aVar11 != null && message.what == 105 && (data8 = message.getData()) != null) {
                        aVar11.a((DriveRoutePlanResult) message.getData().getParcelable("result"), data8.getInt("errorCode"));
                        break;
                    }
                    break;
            }
        } catch (Throwable th) {
            d3.h(th, "MessageHandler", "handleMessage");
        }
    }

    private n3(Looper looper) {
        super(looper);
    }
}