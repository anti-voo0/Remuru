package com.amap.api.col.s;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.col.s.n3;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.nearby.b;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: NearbySearchCore.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements t4.h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static long f70990l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f70992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f70993c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ExecutorService f70995e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.amap.api.services.nearby.f f71000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TimerTask f71001k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<b.InterfaceC0718b> f70991a = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LatLonPoint f70996f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f70997g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f70998h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Timer f70999i = new Timer();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n3 f70994d = n3.a();

    /* JADX INFO: compiled from: NearbySearchCore.java */
    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = e0.this.f70994d.obtainMessage();
            messageObtainMessage.arg1 = 8;
            messageObtainMessage.obj = e0.this.f70991a;
            try {
                try {
                    e0.this.j();
                    messageObtainMessage.what = 1000;
                    if (e0.this.f70994d == null) {
                        return;
                    }
                } catch (AMapException e10) {
                    messageObtainMessage.what = e10.b();
                    d3.h(e10, "NearbySearch", "clearUserInfoAsyn");
                    if (e0.this.f70994d == null) {
                        return;
                    }
                }
                e0.this.f70994d.sendMessage(messageObtainMessage);
            } catch (Throwable th) {
                if (e0.this.f70994d != null) {
                    e0.this.f70994d.sendMessage(messageObtainMessage);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: NearbySearchCore.java */
    final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.amap.api.services.nearby.e f71003a;

        b(com.amap.api.services.nearby.e eVar) {
            this.f71003a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Message messageObtainMessage = e0.this.f70994d.obtainMessage();
                messageObtainMessage.arg1 = 10;
                messageObtainMessage.obj = e0.this.f70991a;
                messageObtainMessage.what = e0.k(e0.this, this.f71003a);
                e0.this.f70994d.sendMessage(messageObtainMessage);
            } catch (Throwable th) {
                d3.h(th, "NearbySearch", "uploadNearbyInfoAsyn");
            }
        }
    }

    /* JADX INFO: compiled from: NearbySearchCore.java */
    final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b.c f71005a;

        c(b.c cVar) {
            this.f71005a = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Message messageObtainMessage = e0.this.f70994d.obtainMessage();
            messageObtainMessage.arg1 = 9;
            n3.f fVar = new n3.f();
            fVar.f71324a = e0.this.f70991a;
            messageObtainMessage.obj = fVar;
            try {
                try {
                    fVar.f71325b = e0.this.g(this.f71005a);
                    messageObtainMessage.what = 1000;
                    if (e0.this.f70994d == null) {
                        return;
                    }
                } catch (AMapException e10) {
                    messageObtainMessage.what = e10.b();
                    d3.h(e10, "NearbySearch", "searchNearbyInfoAsyn");
                    if (e0.this.f70994d == null) {
                        return;
                    }
                }
                e0.this.f70994d.sendMessage(messageObtainMessage);
            } catch (Throwable th) {
                if (e0.this.f70994d != null) {
                    e0.this.f70994d.sendMessage(messageObtainMessage);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: NearbySearchCore.java */
    private class d extends TimerTask {
        private d() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            try {
                if (e0.this.f71000j != null) {
                    int iL = e0.this.l(e0.this.f71000j.a());
                    Message messageObtainMessage = e0.this.f70994d.obtainMessage();
                    messageObtainMessage.arg1 = 10;
                    messageObtainMessage.obj = e0.this.f70991a;
                    messageObtainMessage.what = iL;
                    e0.this.f70994d.sendMessage(messageObtainMessage);
                }
            } catch (Throwable th) {
                d3.h(th, "NearbySearch", "UpdateDataTask");
            }
        }

        /* synthetic */ d(e0 e0Var, byte b10) {
            this();
        }
    }

    public e0(Context context) {
        this.f70993c = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j() throws AMapException {
        try {
            if (this.f70998h) {
                throw new AMapException("已开启自动上传");
            }
            if (!n(this.f70992b)) {
                throw new AMapException("USERID非法");
            }
            l3.d(this.f70993c);
            return ((Integer) new o3(this.f70993c, this.f70992b).H()).intValue();
        } catch (AMapException e10) {
            throw e10;
        }
    }

    static /* synthetic */ int k(e0 e0Var, com.amap.api.services.nearby.e eVar) {
        return e0Var.f70998h ? AMapException.C3 : e0Var.l(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int l(com.amap.api.services.nearby.e eVar) {
        try {
            l3.d(this.f70993c);
            if (eVar == null) {
                return AMapException.E3;
            }
            long time = new Date().getTime();
            if (time - f70990l < 6500) {
                return AMapException.F3;
            }
            f70990l = time;
            String strC = eVar.c();
            if (!n(strC)) {
                return AMapException.D3;
            }
            if (TextUtils.isEmpty(this.f70997g)) {
                this.f70997g = strC;
            }
            if (!strC.equals(this.f70997g)) {
                return AMapException.D3;
            }
            LatLonPoint latLonPointB = eVar.b();
            if (latLonPointB != null && !latLonPointB.equals(this.f70996f)) {
                new q3(this.f70993c, eVar).H();
                this.f70996f = latLonPointB.a();
                return 1000;
            }
            return AMapException.G3;
        } catch (AMapException e10) {
            return e10.b();
        } catch (Throwable unused) {
            return AMapException.f71899s3;
        }
    }

    private static boolean n(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^[a-z0-9A-Z_-]{1,32}$").matcher(str).find();
    }

    @Override // t4.h
    public final synchronized void a() {
        TimerTask timerTask;
        try {
            timerTask = this.f71001k;
        } finally {
        }
        if (timerTask != null) {
            timerTask.cancel();
            this.f70998h = false;
            this.f71001k = null;
        } else {
            this.f70998h = false;
            this.f71001k = null;
        }
    }

    @Override // t4.h
    public final synchronized void b(b.InterfaceC0718b interfaceC0718b) {
        try {
            this.f70991a.add(interfaceC0718b);
        } catch (Throwable th) {
            d3.h(th, "NearbySearch", "addNearbyListener");
        }
    }

    @Override // t4.h
    public final void c(String str) {
        this.f70992b = str;
    }

    @Override // t4.h
    public final synchronized void d(com.amap.api.services.nearby.f fVar, int i10) {
        TimerTask timerTask;
        if (i10 < 7000) {
            i10 = 7000;
        }
        try {
            this.f71000j = fVar;
            if (this.f70998h && (timerTask = this.f71001k) != null) {
                timerTask.cancel();
            }
            this.f70998h = true;
            d dVar = new d(this, (byte) 0);
            this.f71001k = dVar;
            this.f70999i.schedule(dVar, 0L, i10);
        } catch (Throwable th) {
            d3.h(th, "NearbySearch", "startUploadNearbyInfoAuto");
        }
    }

    @Override // t4.h
    public final synchronized void destroy() {
        try {
            this.f70999i.cancel();
        } catch (Throwable th) {
            d3.h(th, "NearbySearch", "destryoy");
        }
    }

    @Override // t4.h
    public final synchronized void e(b.InterfaceC0718b interfaceC0718b) {
        if (interfaceC0718b == null) {
            return;
        }
        try {
            this.f70991a.remove(interfaceC0718b);
        } catch (Throwable th) {
            d3.h(th, "NearbySearch", "removeNearbyListener");
        }
    }

    @Override // t4.h
    public final void f() {
        try {
            o.a().b(new a());
        } catch (Throwable th) {
            d3.h(th, "NearbySearch", "clearUserInfoAsynThrowable");
        }
    }

    @Override // t4.h
    public final com.amap.api.services.nearby.d g(b.c cVar) throws AMapException {
        try {
            l3.d(this.f70993c);
            if (cVar == null || cVar.a() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return (com.amap.api.services.nearby.d) new p3(this.f70993c, cVar).H();
        } catch (AMapException e10) {
            throw e10;
        } catch (Throwable th) {
            d3.h(th, "NearbySearch", "searchNearbyInfo");
            throw new AMapException("未知错误");
        }
    }

    @Override // t4.h
    public final void h(com.amap.api.services.nearby.e eVar) {
        if (this.f70995e == null) {
            this.f70995e = Executors.newSingleThreadExecutor();
        }
        this.f70995e.submit(new b(eVar));
    }

    @Override // t4.h
    public final void i(b.c cVar) {
        try {
            o.a().b(new c(cVar));
        } catch (Throwable th) {
            d3.h(th, "NearbySearch", "searchNearbyInfoAsynThrowable");
        }
    }
}