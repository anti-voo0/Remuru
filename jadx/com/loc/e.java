package com.loc;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ApsManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static boolean f92010g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Context f92015e;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List<Messenger> f92032w;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f92024o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f92025p = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f92011a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b f92012b = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f92026q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f92027r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ey f92028s = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    AMapLocation f92013c = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f92029t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f92030u = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    a f92014d = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private j f92031v = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    et f92016f = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    HashMap<Messenger, Long> f92017h = new HashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    gb f92018i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f92019j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f92020k = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f92033x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private HashMap<String, Boolean> f92034y = new HashMap<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String f92021l = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f92035z = true;
    private String A = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    AMapLocationClientOption f92022m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    AMapLocationClientOption f92023n = new AMapLocationClientOption();

    /* JADX INFO: compiled from: ApsManager.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Messenger messenger;
            Throwable th;
            Bundle data;
            e eVar;
            try {
                data = message.getData();
                try {
                    messenger = message.replyTo;
                    if (data != null) {
                        try {
                            if (!data.isEmpty()) {
                                if (!e.this.a(data.getString("c"))) {
                                    if (message.what == 1) {
                                        gb.a((String) null, 2102);
                                        ey eyVarB = e.b("invalid handlder scode!!!#1002");
                                        es esVar = new es();
                                        esVar.f("#1002");
                                        esVar.e("conitue");
                                        e.this.a(messenger, eyVarB, eyVarB.k(), esVar);
                                        return;
                                    }
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                fv.a(th, "ApsServiceCore", "ActionHandler handlerMessage");
                            } catch (Throwable th3) {
                                fv.a(th3, "actionHandler", "handleMessage");
                                return;
                            }
                        }
                    }
                } catch (Throwable th4) {
                    messenger = null;
                    th = th4;
                }
            } catch (Throwable th5) {
                messenger = null;
                th = th5;
                data = null;
            }
            int i10 = message.what;
            if (i10 == 0) {
                e.this.a(data);
                e.this.a(messenger, data);
            } else if (i10 != 1) {
                switch (i10) {
                    case 9:
                        e.this.a(data);
                        e.this.g();
                        break;
                    case 10:
                        e.this.a(data);
                        e.this.a(messenger, data, "FINE_LOC", 1);
                        break;
                    case 11:
                        e.this.d();
                        break;
                    case 12:
                        e.this.a(messenger);
                        break;
                    case 13:
                        Messenger messenger2 = message.replyTo;
                        if (messenger2 != null && e.this.f92032w != null && !e.this.f92032w.contains(messenger2)) {
                            e.this.f92032w.add(messenger2);
                            if (e.this.f92032w.size() == 1) {
                                e.this.f();
                            }
                        }
                        break;
                    case 14:
                        Messenger messenger3 = message.replyTo;
                        if (messenger3 != null && e.this.f92032w != null && e.this.f92032w.contains(messenger3)) {
                            e.this.f92032w.remove(messenger3);
                        }
                        if (e.this.f92032w != null && e.this.f92032w.size() == 0) {
                            e.this.f92016f.h();
                        }
                        break;
                    case 15:
                        e.this.a(data);
                        e.this.a(messenger, data, "COARSE_LOC", 1);
                        break;
                    case 16:
                        if (data != null && !data.isEmpty()) {
                            e.this.f92034y.put(data.getString("objHash"), Boolean.TRUE);
                            eVar = e.this;
                            eVar.c();
                        }
                        break;
                    case 17:
                        if (data != null && !data.isEmpty()) {
                            e.this.f92034y.put(data.getString("objHash"), Boolean.FALSE);
                            eVar = e.this;
                            eVar.c();
                        }
                        break;
                    case 18:
                        e.this.a(data);
                        e.this.a(messenger, data, "FINE_LOC", 12);
                        break;
                }
            } else {
                e.this.a(data);
                e.this.b(messenger, data);
            }
            super.handleMessage(message);
        }
    }

    /* JADX INFO: compiled from: ApsManager.java */
    class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            try {
                try {
                    e eVar = e.this;
                    eVar.f92031v = new j(eVar.f92015e);
                } catch (Throwable th) {
                    fv.a(th, "APSManager$ActionThread", "init 2");
                }
                try {
                    fu.b(e.this.f92015e);
                    fu.a(e.this.f92015e);
                } catch (Throwable th2) {
                    fv.a(th2, "APSManager$ActionThread", "init 3");
                }
                e.this.f92016f = new et(false);
                super.onLooperPrepared();
            } catch (Throwable th3) {
                fv.a(th3, "APSManager$ActionThread", "onLooperPrepared");
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable th) {
                fv.a(th, "APSManager$ActionThread", "run");
            }
        }
    }

    public e(Context context) {
        this.f92015e = null;
        this.f92015e = context;
    }

    private static ey a(int i10, String str) {
        try {
            ey eyVar = new ey("");
            eyVar.setErrorCode(i10);
            eyVar.setLocationDetail(str);
            return eyVar;
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "newInstanceAMapLoc");
            return null;
        }
    }

    public static void e() {
        f92010g = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (gd.m(this.f92015e)) {
            fx.a();
            return;
        }
        try {
            et etVar = this.f92016f;
            if (etVar == null || etVar == null) {
                return;
            }
            etVar.a(this.f92014d);
            this.f92016f.g();
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "startColl");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            fu.c(this.f92015e);
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "doCallOtherSer");
        }
    }

    public final Handler b() {
        return this.f92014d;
    }

    public final void d() {
        try {
            HashMap<Messenger, Long> map = this.f92017h;
            if (map != null) {
                map.clear();
                this.f92017h = null;
            }
            try {
                List<Messenger> list = this.f92032w;
                if (list != null) {
                    list.clear();
                }
            } catch (Throwable th) {
                fv.a(th, "apm", "des1");
            }
            j jVar = this.f92031v;
            if (jVar != null) {
                jVar.c();
                this.f92031v = null;
            }
            this.f92024o = false;
            this.f92025p = false;
            this.f92016f.e();
            a aVar = this.f92014d;
            if (aVar != null) {
                aVar.removeCallbacksAndMessages(null);
            }
            this.f92014d = null;
            b bVar = this.f92012b;
            if (bVar != null) {
                try {
                    fz.a(bVar, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused) {
                    this.f92012b.quit();
                }
            }
            this.f92012b = null;
            if (this.f92018i != null && this.f92019j != 0 && this.f92020k != 0) {
                long jB = gd.b() - this.f92019j;
                gb.a(this.f92015e, this.f92018i.c(this.f92015e), this.f92018i.d(this.f92015e), this.f92020k, jB);
                this.f92018i.e(this.f92015e);
            }
            HashMap<String, Boolean> map2 = this.f92034y;
            if (map2 != null) {
                map2.clear();
                this.f92034y = null;
            }
            gb.a(this.f92015e);
            aw.b();
            if (f92010g) {
                Process.killProcess(Process.myPid());
            }
        } catch (Throwable th2) {
            fv.a(th2, "apm", "tdest");
        }
    }

    private static AMapLocationClientOption b(Bundle bundle) {
        AMapLocationClientOption aMapLocationClientOptionA = null;
        try {
            aMapLocationClientOptionA = fv.a(bundle.getBundle("optBundle"));
            try {
                String string = bundle.getString("d");
                if (!TextUtils.isEmpty(string)) {
                    p.a(string);
                }
            } catch (Throwable th) {
                fv.a(th, "APSManager", "doLocation setUmidToken");
            }
        } catch (Throwable th2) {
            fv.a(th2, "APSManager", "parseBundle");
        }
        return aMapLocationClientOptionA;
    }

    public final void c() {
        HashMap<String, Boolean> map;
        et etVar;
        boolean z10;
        if (this.f92016f == null || (map = this.f92034y) == null || map.isEmpty()) {
            return;
        }
        Iterator<Boolean> it = this.f92034y.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                etVar = this.f92016f;
                z10 = false;
                break;
            } else if (it.next().booleanValue()) {
                etVar = this.f92016f;
                z10 = true;
                break;
            }
        }
        etVar.a(z10);
    }

    static /* synthetic */ ey b(String str) {
        return a(10, str);
    }

    public final void a() {
        try {
            this.f92018i = new gb();
            b bVar = new b("amapLocCoreThread");
            this.f92012b = bVar;
            bVar.setPriority(5);
            this.f92012b.start();
            this.f92014d = new a(this.f92012b.getLooper());
            this.f92032w = new ArrayList();
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "onCreate");
        }
    }

    public final void a(Intent intent) {
        a aVar;
        if (!"true".equals(intent.getStringExtra("as")) || (aVar = this.f92014d) == null) {
            return;
        }
        aVar.sendEmptyMessageDelayed(9, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        try {
            if (this.f92024o) {
                et etVar = this.f92016f;
                if (etVar != null) {
                    etVar.a();
                    return;
                }
                return;
            }
            fv.a(this.f92015e);
            if (bundle != null) {
                this.f92023n = fv.a(bundle.getBundle("optBundle"));
            }
            this.f92016f.a(this.f92015e);
            this.f92016f.b();
            a(this.f92023n);
            this.f92016f.c();
            this.f92024o = true;
            this.f92035z = true;
            this.A = "";
            List<Messenger> list = this.f92032w;
            if (list == null || list.size() <= 0) {
                return;
            }
            f();
        } catch (Throwable th) {
            this.f92035z = false;
            th.printStackTrace();
            this.A = th.getMessage();
            fv.a(th, "ApsServiceCore", "init");
        }
    }

    public final void b(Intent intent) {
        String stringExtra = intent.getStringExtra("a");
        if (!TextUtils.isEmpty(stringExtra)) {
            n.a(this.f92015e, stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("b");
        this.f92011a = stringExtra2;
        m.a(stringExtra2);
        String stringExtra3 = intent.getStringExtra("d");
        if (TextUtils.isEmpty(stringExtra3)) {
            return;
        }
        p.a(stringExtra3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger) {
        this.f92017h.remove(messenger);
    }

    private void b(Messenger messenger) {
        try {
            this.f92016f.f();
            if (fu.l()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("installMockApp", true);
                a(messenger, 9, bundle);
            }
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "initAuth");
        }
    }

    private static void a(Messenger messenger, int i10, Bundle bundle) {
        if (messenger != null) {
            try {
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = i10;
                messenger.send(messageObtain);
            } catch (Throwable th) {
                fv.a(th, "ApsServiceCore", "sendMessage");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Messenger messenger, Bundle bundle) {
        String str;
        j jVar;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                es esVar = new es();
                esVar.e("conitue");
                AMapLocationClientOption aMapLocationClientOptionB = b(bundle);
                a(aMapLocationClientOptionB);
                if (this.f92017h.containsKey(messenger) && !aMapLocationClientOptionB.isOnceLocation()) {
                    if (gd.b() - this.f92017h.get(messenger).longValue() < 800) {
                        return;
                    }
                }
                AMapLocation aMapLocationA = null;
                if (!this.f92035z) {
                    this.f92028s = a(9, "init error : " + this.A + "#0901");
                    esVar.f("#0901");
                    ey eyVar = this.f92028s;
                    a(messenger, eyVar, eyVar.k(), esVar);
                    gb.a((String) null, 2091);
                    return;
                }
                long jB = gd.b();
                if (gd.a(this.f92028s) && jB - this.f92027r < 600) {
                    ey eyVar2 = this.f92028s;
                    a(messenger, eyVar2, eyVar2.k(), esVar);
                    this.f92016f.a(this.f92028s, 3);
                    return;
                }
                esVar.c(gd.b());
                try {
                    ey eyVarA = this.f92016f.a(esVar);
                    this.f92028s = eyVarA;
                    if (eyVarA.getLocationType() == 6 || this.f92028s.getLocationType() == 5) {
                        this.f92016f.a(this.f92028s, 2);
                    } else if (this.f92028s.getLocationType() == 2) {
                        this.f92016f.a(this.f92028s, 3);
                    } else if (this.f92028s.getLocationType() == 4) {
                        this.f92016f.a(this.f92028s, 4);
                    }
                    this.f92028s = this.f92016f.a(this.f92028s);
                } catch (Throwable th) {
                    gb.a((String) null, 2081);
                    esVar.f("#0801");
                    this.f92028s = a(8, "loc error : " + th.getMessage() + "#0801");
                    fv.a(th, "ApsServiceCore", "run part2");
                }
                if (gd.a(this.f92028s)) {
                    this.f92027r = gd.b();
                }
                if (this.f92028s == null) {
                    this.f92028s = a(8, "loc is null#0801");
                    esVar.f("#0801");
                }
                ey eyVar3 = this.f92028s;
                if (eyVar3 != null) {
                    String strK = eyVar3.k();
                    aMapLocationA = this.f92028s.m1clone();
                    str = strK;
                } else {
                    str = null;
                }
                try {
                    if (aMapLocationClientOptionB.isLocationCacheEnable() && (jVar = this.f92031v) != null) {
                        aMapLocationA = jVar.a(aMapLocationA, str, aMapLocationClientOptionB.getLastLocationLifeCycle());
                    }
                } catch (Throwable th2) {
                    fv.a(th2, "ApsServiceCore", "fixLastLocation");
                }
                a(messenger, aMapLocationA, str, esVar);
            } catch (Throwable th3) {
                fv.a(th3, "ApsServiceCore", "doLocation");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger, Bundle bundle) {
        if (bundle != null) {
            try {
                if (!bundle.isEmpty() && !this.f92025p) {
                    this.f92025p = true;
                    b(messenger);
                }
            } catch (Throwable th) {
                fv.a(th, "ApsServiceCore", "doInitAuth");
            }
        }
    }

    final void a(Messenger messenger, Bundle bundle, String str, int i10) {
        char c10;
        AMapLocationClientOption aMapLocationClientOptionB;
        float fA;
        AMapLocation aMapLocation;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                double d10 = bundle.getDouble("lat");
                double d11 = bundle.getDouble("lon");
                float f10 = bundle.getFloat("radius");
                long j10 = bundle.getLong("time");
                if ("FINE_LOC".equals(str)) {
                    if (i10 == 1) {
                        aMapLocation = new AMapLocation("gps");
                        aMapLocation.setLocationType(1);
                        c10 = 3;
                    } else if (i10 == 12) {
                        c10 = 3;
                        AMapLocation aMapLocation2 = new AMapLocation("network");
                        aMapLocation2.setLocationType(12);
                        aMapLocation = aMapLocation2;
                    } else {
                        c10 = 3;
                        aMapLocation = null;
                    }
                    aMapLocation.setLatitude(d10);
                    aMapLocation.setLongitude(d11);
                    aMapLocation.setAccuracy(f10);
                    aMapLocation.setTime(j10);
                    this.f92016f.a(aMapLocation);
                } else {
                    c10 = 3;
                }
                if (fu.h() && (aMapLocationClientOptionB = b(bundle)) != null && aMapLocationClientOptionB.isNeedAddress()) {
                    a(aMapLocationClientOptionB);
                    AMapLocation aMapLocation3 = this.f92013c;
                    if (aMapLocation3 != null) {
                        double latitude = aMapLocation3.getLatitude();
                        double longitude = this.f92013c.getLongitude();
                        double[] dArr = new double[4];
                        dArr[0] = d10;
                        dArr[1] = d11;
                        dArr[2] = latitude;
                        dArr[c10] = longitude;
                        fA = gd.a(dArr);
                        if (fA < fu.i() * 3) {
                            a(messenger, str, i10);
                        }
                    } else {
                        fA = -1.0f;
                    }
                    if (fA == -1.0f || (fA > fu.i() && gd.b() - this.f92033x > fu.j() * 1000)) {
                        a(bundle);
                        this.f92013c = this.f92016f.a(d10, d11);
                        this.f92033x = gd.b();
                        AMapLocation aMapLocation4 = this.f92013c;
                        if (aMapLocation4 == null || TextUtils.isEmpty(aMapLocation4.getAdCode())) {
                            return;
                        }
                        a(messenger, str, i10);
                    }
                }
            } catch (Throwable th) {
                fv.a(th, "ApsServiceCore", "doLocationGeo");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Messenger messenger, AMapLocation aMapLocation, String str, es esVar) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("nb", str);
        bundle.putParcelable("statics", esVar);
        this.f92017h.put(messenger, Long.valueOf(gd.b()));
        a(messenger, 1, bundle);
    }

    private void a(Messenger messenger, String str, int i10) {
        int i11;
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putInt("I_MAX_GEO_DIS", fu.i() * 3);
        bundle.putInt("I_MIN_GEO_DIS", fu.i());
        bundle.putParcelable("loc", this.f92013c);
        if ("COARSE_LOC".equals(str)) {
            i11 = org.objectweb.asm.w.P1;
        } else if (i10 == 1) {
            i11 = 6;
        } else if (i10 != 12) {
            return;
        } else {
            i11 = 18;
        }
        a(messenger, i11, bundle);
    }

    private void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            et etVar = this.f92016f;
            if (etVar != null) {
                etVar.a(aMapLocationClientOption);
            }
            if (aMapLocationClientOption != null) {
                f92010g = aMapLocationClientOption.isKillProcess();
                if (this.f92022m != null) {
                    if (aMapLocationClientOption.isOffset() != this.f92022m.isOffset() || aMapLocationClientOption.isNeedAddress() != this.f92022m.isNeedAddress() || aMapLocationClientOption.isLocationCacheEnable() != this.f92022m.isLocationCacheEnable() || this.f92022m.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.f92027r = 0L;
                    }
                    if (aMapLocationClientOption.isOffset() != this.f92022m.isOffset() || this.f92022m.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.f92013c = null;
                    }
                }
                this.f92022m = aMapLocationClientOption;
            }
        } catch (Throwable th) {
            fv.a(th, "ApsServiceCore", "setExtra");
        }
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(this.f92021l)) {
            this.f92021l = fv.b(this.f92015e);
        }
        return !TextUtils.isEmpty(str) && str.equals(this.f92021l);
    }
}