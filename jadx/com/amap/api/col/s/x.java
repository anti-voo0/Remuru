package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.s.n3;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.b;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: CloudSearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class x implements t4.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f71526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b.a f71527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b.C0715b f71528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap<Integer, com.amap.api.services.cloud.a> f71530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f71531f = n3.a();

    /* JADX INFO: compiled from: CloudSearchCore.java */
    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b.C0715b f71532a;

        a(b.C0715b c0715b) {
            this.f71532a = c0715b;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            try {
                try {
                    messageObtainMessage.arg1 = 12;
                    messageObtainMessage.what = 700;
                    n3.d dVar = new n3.d();
                    dVar.f71321b = x.this.f71527b;
                    messageObtainMessage.obj = dVar;
                    dVar.f71320a = x.this.g(this.f71532a);
                    messageObtainMessage.arg2 = 1000;
                } catch (AMapException e10) {
                    messageObtainMessage.arg2 = e10.b();
                }
            } finally {
                x.this.f71531f.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: compiled from: CloudSearchCore.java */
    final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f71534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f71535b;

        b(String str, String str2) {
            this.f71534a = str;
            this.f71535b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = n3.a().obtainMessage();
            try {
                try {
                    messageObtainMessage.arg1 = 12;
                    messageObtainMessage.what = 701;
                    n3.c cVar = new n3.c();
                    cVar.f71319b = x.this.f71527b;
                    messageObtainMessage.obj = cVar;
                    cVar.f71318a = x.this.e(this.f71534a, this.f71535b);
                    messageObtainMessage.arg2 = 1000;
                } catch (AMapException e10) {
                    messageObtainMessage.arg2 = e10.b();
                }
            } finally {
                x.this.f71531f.sendMessage(messageObtainMessage);
            }
        }
    }

    public x(Context context) {
        this.f71526a = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public CloudItemDetail e(String str, String str2) throws AMapException {
        if (str == null || str.trim().equals("")) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        if (str2 == null || str2.trim().equals("")) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        try {
            return (CloudItemDetail) new a3(this.f71526a, new com.amap.api.col.s.b(str, str2)).H();
        } catch (Throwable th) {
            d3.h(th, "CloudSearch", "searchCloudDetail");
            if (th instanceof AMapException) {
                throw th;
            }
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    public com.amap.api.services.cloud.a g(b.C0715b c0715b) throws AMapException {
        com.amap.api.services.cloud.a aVar = 0;
        if (c0715b != null) {
            try {
                if (!d3.i(c0715b.k()) && c0715b.d() != null && (c0715b.d() == null || !c0715b.d().h().equals("Bound") || c0715b.d().c() != null)) {
                    if (c0715b.d() != null && c0715b.d().h().equals("Rectangle")) {
                        LatLonPoint latLonPointE = c0715b.d().e();
                        LatLonPoint latLonPointI = c0715b.d().i();
                        if (latLonPointE != null && latLonPointI != null && latLonPointE.b() < latLonPointI.b() && latLonPointE.c() < latLonPointI.c()) {
                        }
                    }
                    if (c0715b.d() != null && c0715b.d().h().equals("Polygon")) {
                        List<LatLonPoint> listF = c0715b.d().f();
                        for (int i10 = 0; i10 < listF.size(); i10++) {
                            if (listF.get(i10) != null) {
                            }
                        }
                    }
                    if (!c0715b.l(this.f71528c)) {
                        this.f71529d = 0;
                        this.f71528c = c0715b.clone();
                        HashMap<Integer, com.amap.api.services.cloud.a> map = this.f71530e;
                        if (map != null) {
                            map.clear();
                        }
                    }
                    ?? r12 = this.f71529d;
                    try {
                        if (r12 == 0) {
                            com.amap.api.services.cloud.a aVar2 = (com.amap.api.services.cloud.a) new b3(this.f71526a, c0715b).H();
                            HashMap<Integer, com.amap.api.services.cloud.a> map2 = new HashMap<>();
                            this.f71530e = map2;
                            if (this.f71529d <= 0) {
                                return aVar2;
                            }
                            map2.put(Integer.valueOf(c0715b.g()), aVar2);
                            return aVar2;
                        }
                        int iG = c0715b.g();
                        if (iG > this.f71529d || iG <= 0) {
                            throw new IllegalArgumentException("page out of range");
                        }
                        com.amap.api.services.cloud.a aVar3 = this.f71530e.get(Integer.valueOf(iG));
                        if (aVar3 != null) {
                            return aVar3;
                        }
                        com.amap.api.services.cloud.a aVar4 = (com.amap.api.services.cloud.a) new b3(this.f71526a, c0715b).H();
                        this.f71530e.put(Integer.valueOf(c0715b.g()), aVar4);
                        return aVar4;
                    } catch (Throwable th) {
                        th = th;
                        aVar = r12;
                        d3.h(th, "CloudSearch", "searchCloud");
                        if (th instanceof AMapException) {
                            throw th;
                        }
                        th.printStackTrace();
                        return aVar;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    @Override // t4.c
    public final void a(b.C0715b c0715b) {
        try {
            o.a().b(new a(c0715b));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // t4.c
    public final void b(String str, String str2) {
        try {
            o.a().b(new b(str, str2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // t4.c
    public final void c(b.a aVar) {
        this.f71527b = aVar;
    }
}