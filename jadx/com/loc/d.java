package com.loc;

import android.app.Application;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.AMapLocationQualityReport;
import com.amap.api.location.APSService;
import com.amap.api.location.UmidtokenInfo;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AmapLocationManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d {
    private static boolean J = true;
    private static boolean L;
    private static AtomicBoolean N = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f91925g;
    private Context E;
    private g G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ey f91926a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f91928c;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    j f91936l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Intent f91939o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    AMapLocationClientOption f91927b = new AMapLocationClientOption();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    h f91929d = null;
    private k F = null;
    private boolean H = false;
    private volatile boolean I = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<AMapLocationListener> f91930e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f91931f = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f91932h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f91933i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f91934j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f91935k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Messenger f91937m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Messenger f91938n = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f91940p = 0;
    private boolean K = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    b f91941q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f91942r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    AMapLocationClientOption.AMapLocationMode f91943s = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Object f91944t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    gb f91945u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f91946v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    e f91947w = null;
    private boolean M = false;
    private AMapLocationClientOption O = new AMapLocationClientOption();
    private i P = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f91948x = null;
    private ServiceConnection Q = new ServiceConnection() { // from class: com.loc.d.2
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                d.this.f91937m = new Messenger(iBinder);
                d.this.H = true;
                d.this.f91946v = true;
            } catch (Throwable th) {
                fv.a(th, "ALManager", "onServiceConnected");
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            d dVar = d.this;
            dVar.f91937m = null;
            dVar.H = false;
        }
    };

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    AMapLocationQualityReport f91949y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f91950z = false;
    boolean A = false;
    private volatile boolean R = false;
    a B = null;
    String C = null;
    boolean D = false;

    /* JADX INFO: renamed from: com.loc.d$3, reason: invalid class name */
    /* JADX INFO: compiled from: AmapLocationManager.java */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f91953a;

        static {
            int[] iArr = new int[AMapLocationClientOption.AMapLocationMode.values().length];
            f91953a = iArr;
            try {
                iArr[AMapLocationClientOption.AMapLocationMode.Battery_Saving.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91953a[AMapLocationClientOption.AMapLocationMode.Device_Sensors.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91953a[AMapLocationClientOption.AMapLocationMode.Hight_Accuracy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: AmapLocationManager.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v8 */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            d dVar;
            d dVar2;
            ?? r02 = 0;
            try {
                super.handleMessage(message);
                if (fu.f92439h) {
                }
                int i10 = message.what;
                if (i10 == 11) {
                    d.this.a(message.getData());
                    return;
                }
                if (i10 == 12) {
                    d.this.b(message);
                    return;
                }
                if (i10 == 16) {
                    d.this.c(message);
                    return;
                }
                if (i10 == 1011) {
                    d.this.a(14, (Bundle) null);
                    d.this.g();
                    return;
                }
                try {
                    switch (i10) {
                        case 1002:
                            d.this.c((AMapLocationListener) message.obj);
                            break;
                        case 1003:
                            d.this.j();
                            d.this.a(13, (Bundle) null);
                            break;
                        case 1004:
                            d.this.l();
                            d.this.a(14, (Bundle) null);
                            break;
                        case 1005:
                            d.this.d((AMapLocationListener) message.obj);
                            break;
                        default:
                            switch (i10) {
                                case 1014:
                                    d.this.a(message);
                                    break;
                                case 1015:
                                    d dVar3 = d.this;
                                    dVar3.f91929d.a(dVar3.f91927b);
                                    dVar = d.this;
                                    break;
                                case 1016:
                                    if (gd.m(d.this.E)) {
                                        fx.a();
                                        d.this.r();
                                    } else if (!d.this.f91929d.b()) {
                                        d.this.n();
                                    } else {
                                        d.this.a(1016, (Object) null, 1000L);
                                    }
                                    break;
                                case 1017:
                                    d.this.f91929d.a();
                                    d.this.a(1025);
                                    break;
                                case 1018:
                                    d dVar4 = d.this;
                                    AMapLocationClientOption aMapLocationClientOption = (AMapLocationClientOption) message.obj;
                                    dVar4.f91927b = aMapLocationClientOption;
                                    if (aMapLocationClientOption != null) {
                                        dVar4.s();
                                    }
                                    break;
                                default:
                                    switch (i10) {
                                        case 1023:
                                            d.this.d(message);
                                            break;
                                        case 1024:
                                            d.this.e(message);
                                            break;
                                        case 1025:
                                            if (d.this.f91929d.f()) {
                                                d.this.f91929d.a();
                                                d dVar5 = d.this;
                                                dVar5.f91929d.a(dVar5.f91927b);
                                            }
                                            dVar = d.this;
                                            break;
                                        case androidx.media3.exoplayer.analytics.b.f50379f0 /* 1026 */:
                                            fx.b();
                                            d.this.G.a(d.this.f91927b);
                                            break;
                                        case androidx.media3.exoplayer.analytics.b.f50381g0 /* 1027 */:
                                            d.this.G.a();
                                            break;
                                        case androidx.media3.exoplayer.analytics.b.f50383h0 /* 1028 */:
                                            d.this.g((AMapLocation) message.obj);
                                            break;
                                        case androidx.media3.exoplayer.analytics.b.f50385i0 /* 1029 */:
                                            Bundle bundle = new Bundle();
                                            bundle.putString("objHash", Integer.toString(System.identityHashCode(this)));
                                            d.this.a(16, bundle);
                                            break;
                                        case androidx.media3.exoplayer.analytics.b.f50387j0 /* 1030 */:
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putString("objHash", Integer.toString(System.identityHashCode(this)));
                                            d.this.a(17, bundle2);
                                            break;
                                        case androidx.media3.exoplayer.analytics.b.f50389k0 /* 1031 */:
                                            if (d.this.f91927b.isSysNetworkLocEnable()) {
                                                d.this.F.a(d.this.f91927b);
                                                dVar2 = d.this;
                                                dVar2.a(androidx.media3.exoplayer.analytics.b.f50393m0, (Object) null, 300000L);
                                            }
                                            break;
                                        case androidx.media3.exoplayer.analytics.b.f50391l0 /* 1032 */:
                                            d.this.F.a();
                                            d.this.a(androidx.media3.exoplayer.analytics.b.f50393m0);
                                            break;
                                        case androidx.media3.exoplayer.analytics.b.f50393m0 /* 1033 */:
                                            if (d.this.F.b()) {
                                                d.this.F.a();
                                                d.this.F.a(d.this.f91927b);
                                            }
                                            dVar2 = d.this;
                                            dVar2.a(androidx.media3.exoplayer.analytics.b.f50393m0, (Object) null, 300000L);
                                            break;
                                        case androidx.media3.exoplayer.analytics.b.f50395n0 /* 1034 */:
                                            Bundle data = message.getData();
                                            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("mapLoc");
                                            es esVar = (es) data.getParcelable("entity");
                                            data.getSerializable("ex");
                                            d.this.a(aMapLocation, esVar);
                                            break;
                                    }
                                    break;
                            }
                            dVar.a(1025, (Object) null, 300000L);
                            break;
                    }
                } catch (Throwable th) {
                    r02 = message;
                    th = th;
                    if (r02 == 0) {
                        r02 = "handleMessage";
                    }
                    fv.a(th, "AMapLocationManage$MHandlerr", r02);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: compiled from: AmapLocationManager.java */
    static class b extends HandlerThread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        d f91955a;

        public b(String str, d dVar) {
            super(str);
            this.f91955a = dVar;
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            try {
                this.f91955a.f91936l.a();
                ga.a(this.f91955a.E);
                this.f91955a.p();
                d dVar = this.f91955a;
                if (dVar != null && dVar.E != null) {
                    fu.b(this.f91955a.E);
                    fu.a(this.f91955a.E);
                }
                super.onLooperPrepared();
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: compiled from: AmapLocationManager.java */
    public class c extends Handler {
        public c() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Message messageObtainMessage;
            a aVar;
            c cVar;
            AMapLocation aMapLocation;
            try {
                super.handleMessage(message);
                d dVar = d.this;
                if (dVar.f91942r) {
                    return;
                }
                int i10 = message.what;
                if (i10 != 1) {
                    if (i10 == 2) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 12;
                        messageObtain.obj = message.obj;
                        d.this.B.sendMessage(messageObtain);
                        if (d.this.O != null || !d.this.O.getCacheCallBack() || (cVar = d.this.f91928c) == null) {
                            return;
                        }
                    } else {
                        if (i10 != 17) {
                            if (i10 == 18) {
                                Bundle data = message.getData();
                                if (d.this.F != null) {
                                    d.this.F.a(data);
                                    return;
                                }
                                return;
                            }
                            switch (i10) {
                                case 5:
                                    Bundle data2 = message.getData();
                                    data2.putBundle("optBundle", fv.a(d.this.f91927b));
                                    d.this.a(10, data2);
                                    break;
                                case 6:
                                    Bundle data3 = message.getData();
                                    h hVar = d.this.f91929d;
                                    if (hVar != null) {
                                        hVar.a(data3);
                                    }
                                    break;
                                case 7:
                                    d.this.K = message.getData().getBoolean("ngpsAble");
                                    break;
                                case 8:
                                    gb.a((String) null, 2141);
                                    Message messageObtain2 = Message.obtain();
                                    messageObtain2.what = 12;
                                    messageObtain2.obj = message.obj;
                                    d.this.B.sendMessage(messageObtain2);
                                    if (d.this.O != null) {
                                    }
                                    break;
                                case 9:
                                    boolean unused = d.L = message.getData().getBoolean("installMockApp");
                                    break;
                                case 10:
                                    aMapLocation = (AMapLocation) message.obj;
                                    dVar.a(aMapLocation);
                                    break;
                                default:
                                    switch (i10) {
                                        case 13:
                                            aMapLocation = dVar.f91926a;
                                            if (aMapLocation == null) {
                                                aMapLocation = new AMapLocation("LBS");
                                                aMapLocation.setErrorCode(33);
                                                dVar = d.this;
                                            }
                                            dVar.a(aMapLocation);
                                            break;
                                        case 14:
                                            Bundle data4 = message.getData();
                                            data4.putBundle("optBundle", fv.a(d.this.f91927b));
                                            d.this.a(18, data4);
                                            break;
                                        case 15:
                                            break;
                                        default:
                                            switch (i10) {
                                                case 100:
                                                    gb.a((String) null, 2155);
                                                case 101:
                                                    Message messageObtain3 = Message.obtain();
                                                    messageObtain3.what = androidx.media3.exoplayer.analytics.b.f50383h0;
                                                    messageObtain3.obj = message.obj;
                                                    d.this.B.sendMessage(messageObtain3);
                                                    if (d.this.O == null || !d.this.O.getCacheCallBack() || (cVar = d.this.f91928c) == null) {
                                                    }
                                                    break;
                                                case 102:
                                                    Bundle data5 = message.getData();
                                                    data5.putBundle("optBundle", fv.a(d.this.f91927b));
                                                    d.this.a(15, data5);
                                                    break;
                                                case org.objectweb.asm.w.P1 /* 103 */:
                                                    Bundle data6 = message.getData();
                                                    if (d.this.G != null) {
                                                        d.this.G.a(data6);
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            return;
                        }
                        gb.a((String) null, 2131);
                        messageObtainMessage = Message.obtain();
                        messageObtainMessage.what = 16;
                        messageObtainMessage.obj = message.obj;
                        aVar = d.this.B;
                    }
                    cVar.removeMessages(13);
                    return;
                }
                messageObtainMessage = dVar.B.obtainMessage();
                messageObtainMessage.what = 11;
                messageObtainMessage.setData(message.getData());
                aVar = d.this.B;
                aVar.sendMessage(messageObtainMessage);
            } catch (Throwable th) {
                fv.a(th, "AmapLocationManager$MainHandler", 0 == 0 ? "handleMessage" : null);
            }
        }

        public c(Looper looper) {
            super(looper);
        }
    }

    public d(Context context, Intent intent, Looper looper) {
        this.f91939o = null;
        this.E = context;
        this.f91939o = intent;
        b(looper);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:0|2|(12:122|3|101|4|(1:6)|116|10|(1:12)|16|17|115|18)|(5:20|(1:37)(2:22|(3:25|(2:27|(1:31))|37)(1:24))|103|88|94)(1:34)|38|(5:40|113|41|(2:43|(1:45))|48)(1:53)|(3:111|55|56)(1:59)|107|60|(1:64)|123|68|(1:72)|120|73|(1:75)|78|(1:80)|(1:87)|103|88|94|(3:(0)|(1:106)|(1:119))) */
    /* JADX WARN: Can't wrap try/catch for region: R(34:0|2|122|3|101|4|(1:6)|116|10|(1:12)|16|17|115|18|(5:20|(1:37)(2:22|(3:25|(2:27|(1:31))|37)(1:24))|103|88|94)(1:34)|38|(5:40|113|41|(2:43|(1:45))|48)(1:53)|(3:111|55|56)(1:59)|107|60|(1:64)|123|68|(1:72)|120|73|(1:75)|78|(1:80)|(1:87)|103|88|94|(3:(0)|(1:106)|(1:119))) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e7, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e8, code lost:
    
        com.loc.fv.a(r8, "ALManager", "fixLastLocation");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0119, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0124, code lost:
    
        com.loc.fv.a(r1, "ALManager", "apsLocation:callback");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ey b(et etVar) {
        ey eyVar;
        Throwable th;
        boolean zM;
        boolean z10;
        ey eyVarA;
        boolean z11;
        String strK;
        c cVar;
        j jVar;
        AMapLocation aMapLocationM1clone = null;
        this.f91926a = null;
        es esVar = new es();
        try {
            esVar.c(gd.b());
            try {
                String apikey = AMapLocationClientOption.getAPIKEY();
                if (!TextUtils.isEmpty(apikey)) {
                    n.a(this.E, apikey);
                }
            } catch (Throwable th2) {
                fv.a(th2, "ALManager", "apsLocation setAuthKey");
            }
            try {
                String umidtoken = UmidtokenInfo.getUmidtoken();
                if (!TextUtils.isEmpty(umidtoken)) {
                    p.a(umidtoken);
                }
            } catch (Throwable th3) {
                fv.a(th3, "ALManager", "apsLocation setUmidToken");
            }
            a(etVar, esVar);
            zM = fu.m();
            z10 = false;
            try {
            } catch (Throwable th4) {
                fv.a(th4, "ALManager", "apscach");
            }
        } catch (Throwable th5) {
            eyVar = null;
            th = th5;
            try {
                fv.a(th, "ALManager", "apsLocation");
                return eyVar;
            } finally {
                try {
                    etVar.e();
                } catch (Throwable unused) {
                }
            }
        }
        if (this.O.getCacheCallBack()) {
            eyVarA = a(etVar, this.O.getCacheCallBack());
            if (eyVarA == null) {
                eyVarA = null;
            } else if (!fu.a(eyVarA.getTime())) {
                if (this.O.getCacheCallBack()) {
                    int cacheTimeOut = this.O.getCacheTimeOut();
                    long jA = gd.a() - eyVarA.getTime();
                    if (jA > 0 && jA < cacheTimeOut) {
                        this.f91926a = eyVarA;
                        eyVarA.setLocationType(10);
                    }
                }
                eyVarA = null;
            }
            return eyVar;
        }
        eyVarA = a(etVar, false);
        if (eyVarA == null) {
            try {
                eyVarA = etVar.a(!zM, esVar);
                if (eyVarA != null) {
                    if (eyVarA.getErrorCode() == 0) {
                        z10 = true;
                    }
                }
            } catch (Throwable th6) {
                try {
                    fv.a(th6, "ALManager", "apsLocation:doFirstNetLocate");
                } catch (Throwable th7) {
                    th = th7;
                    eyVar = eyVarA;
                    fv.a(th, "ALManager", "apsLocation");
                    return eyVar;
                }
            }
            eyVar = eyVarA;
            z11 = z10;
            z10 = true;
        } else {
            eyVar = eyVarA;
            z11 = false;
        }
        if (eyVar != null) {
            try {
                strK = eyVar.k();
                aMapLocationM1clone = eyVar.m1clone();
            } catch (Throwable th8) {
                th = th8;
                fv.a(th, "ALManager", "apsLocation");
            }
        } else {
            strK = null;
        }
        if (this.f91927b.isLocationCacheEnable() && (jVar = this.f91936l) != null) {
            aMapLocationM1clone = jVar.a(aMapLocationM1clone, strK, this.f91927b.getLastLocationLifeCycle());
        }
        if (this.O.getCacheCallBack() && (cVar = this.f91928c) != null) {
            cVar.removeMessages(13);
        }
        Bundle bundle = new Bundle();
        if (aMapLocationM1clone != null) {
            bundle.putParcelable("loc", aMapLocationM1clone);
            bundle.putString("nb", eyVar.k());
            bundle.putParcelable("statics", esVar);
        }
        a(bundle);
        if (z11) {
            a(etVar, eyVar);
        }
        if (z10 && zM && !f91925g) {
            f91925g = true;
            a(etVar);
        }
        return eyVar;
    }

    private void h() {
        synchronized (this.f91944t) {
            try {
                a aVar = this.B;
                if (aVar != null) {
                    aVar.removeCallbacksAndMessages(null);
                }
                this.B = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j() {
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 29 || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) {
                if ((i10 >= 31 || i10 < 29 || this.E.getApplicationInfo().targetSdkVersion < 29 || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) && ((i10 >= 31 || i10 < 29 || this.E.getApplicationInfo().targetSdkVersion >= 29 || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) && (i10 < 31 || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")))) {
                    if (this.f91927b == null) {
                        this.f91927b = new AMapLocationClientOption();
                    }
                    if (this.I) {
                        return;
                    }
                    this.I = true;
                    fx.c();
                    long gpsFirstTimeout = 0;
                    a(androidx.media3.exoplayer.analytics.b.f50385i0, (Object) null, 0L);
                    int i11 = AnonymousClass3.f91953a[this.f91927b.getLocationMode().ordinal()];
                    if (i11 == 1) {
                        a(androidx.media3.exoplayer.analytics.b.f50381g0, (Object) null, 0L);
                        a(1017, (Object) null, 0L);
                        a(1016, (Object) null, 0L);
                        a(androidx.media3.exoplayer.analytics.b.f50389k0, (Object) null, 0L);
                        return;
                    }
                    if (i11 == 2) {
                        if (gd.m(this.E)) {
                            a(1016);
                            a(1017, (Object) null, 0L);
                            a(androidx.media3.exoplayer.analytics.b.f50391l0, (Object) null, 0L);
                            a(androidx.media3.exoplayer.analytics.b.f50379f0, (Object) null, 0L);
                            return;
                        }
                        a(1016);
                        a(androidx.media3.exoplayer.analytics.b.f50381g0, (Object) null, 0L);
                        a(androidx.media3.exoplayer.analytics.b.f50391l0, (Object) null, 0L);
                        a(1015, (Object) null, 0L);
                        return;
                    }
                    if (i11 == 3) {
                        if (gd.m(this.E)) {
                            a(1016);
                            a(1017, (Object) null, 0L);
                            a(androidx.media3.exoplayer.analytics.b.f50391l0, (Object) null, 0L);
                            a(androidx.media3.exoplayer.analytics.b.f50379f0, (Object) null, 0L);
                            return;
                        }
                        a(androidx.media3.exoplayer.analytics.b.f50381g0, (Object) null, 0L);
                        a(1015, (Object) null, 0L);
                        if (this.f91927b.isGpsFirst() && this.f91927b.isOnceLocation()) {
                            gpsFirstTimeout = this.f91927b.getGpsFirstTimeout();
                        }
                        a(1016, (Object) null, gpsFirstTimeout);
                        a(androidx.media3.exoplayer.analytics.b.f50389k0, (Object) null, gpsFirstTimeout);
                    }
                    return;
                }
            }
            k();
        } finally {
        }
    }

    private void k() {
        AMapLocation aMapLocation = new AMapLocation("");
        aMapLocation.setErrorCode(12);
        aMapLocation.setLocationDetail("定位权限被禁用,请授予应用定位权限 #1201");
        if (this.f91949y == null) {
            this.f91949y = new AMapLocationQualityReport();
        }
        AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
        this.f91949y = aMapLocationQualityReport;
        aMapLocationQualityReport.setGpsStatus(4);
        this.f91949y.setGPSSatellites(0);
        this.f91949y.setLocationMode(this.f91927b.getLocationMode());
        this.f91949y.setWifiAble(gd.g(this.E));
        this.f91949y.setNetworkType(gd.h(this.E));
        this.f91949y.setNetUseTime(0L);
        aMapLocation.setLocationQualityReport(this.f91949y);
        gb.a((String) null, 2121);
        d(aMapLocation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            fx.c();
            a(1025);
            a(androidx.media3.exoplayer.analytics.b.f50393m0);
            h hVar = this.f91929d;
            if (hVar != null) {
                hVar.a();
            }
            k kVar = this.F;
            if (kVar != null) {
                kVar.a();
            }
            g gVar = this.G;
            if (gVar != null) {
                gVar.a();
            }
            a(1016);
            a(androidx.media3.exoplayer.analytics.b.f50387j0, (Object) null, 0L);
            this.I = false;
            this.f91940p = 0;
        } catch (Throwable th) {
            fv.a(th, "ALManager", "stopLocation");
        }
    }

    private void m() {
        ey eyVarB = b(new et(true));
        if (i()) {
            Bundle bundle = new Bundle();
            String str = (eyVarB == null || !(eyVarB.getLocationType() == 2 || eyVarB.getLocationType() == 4)) ? "0" : "1";
            bundle.putBundle("optBundle", fv.a(this.f91927b));
            bundle.putString("isCacheLoc", str);
            a(0, bundle);
            if (this.I) {
                a(13, (Bundle) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            try {
                if (J || !(this.f91946v || this.R)) {
                    J = false;
                    this.R = true;
                    m();
                } else {
                    try {
                        if (this.f91946v && !a() && !this.A) {
                            this.A = true;
                            p();
                        }
                    } catch (Throwable th) {
                        this.A = true;
                        fv.a(th, "ALManager", "doLBSLocation reStartService");
                    }
                    if (i()) {
                        this.A = false;
                        Bundle bundle = new Bundle();
                        bundle.putBundle("optBundle", fv.a(this.f91927b));
                        bundle.putString("d", UmidtokenInfo.getUmidtoken());
                        if (!this.f91929d.b()) {
                            a(1, bundle);
                        }
                    }
                }
                if (this.f91927b.isOnceLocation()) {
                    return;
                }
            } catch (Throwable th2) {
                try {
                    fv.a(th2, "ALManager", "doLBSLocation");
                    if (this.f91927b.isOnceLocation()) {
                        return;
                    }
                } catch (Throwable th3) {
                    try {
                        if (!this.f91927b.isOnceLocation()) {
                            o();
                        }
                    } catch (Throwable unused) {
                    }
                    throw th3;
                }
            }
            o();
        } catch (Throwable unused2) {
        }
    }

    private void o() {
        if (this.f91927b.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
            a(1016, (Object) null, this.f91927b.getInterval() >= 1000 ? this.f91927b.getInterval() : 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        try {
            if (this.f91938n == null) {
                this.f91938n = new Messenger(this.f91928c);
            }
            a(q());
        } catch (Throwable unused) {
        }
    }

    private Intent q() {
        String apikey;
        if (this.f91939o == null) {
            this.f91939o = new Intent(this.E, (Class<?>) APSService.class);
        }
        try {
            apikey = !TextUtils.isEmpty(AMapLocationClientOption.getAPIKEY()) ? AMapLocationClientOption.getAPIKEY() : m.f(this.E);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "startServiceImpl p2");
            apikey = "";
        }
        this.f91939o.putExtra("a", apikey);
        this.f91939o.putExtra("b", m.c(this.E));
        this.f91939o.putExtra("d", UmidtokenInfo.getUmidtoken());
        return this.f91939o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        try {
            new es().f("#2001");
            gb.a((String) null, 2153);
            ey eyVar = new ey("");
            eyVar.setErrorCode(20);
            eyVar.setLocationDetail("模糊权限下不支持低功耗定位#2001");
            g(eyVar);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "apsLocation:callback");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        gb gbVar;
        Context context;
        int i10;
        this.f91929d.b(this.f91927b);
        this.G.b(this.f91927b);
        if (this.I && !this.f91927b.getLocationMode().equals(this.f91943s)) {
            l();
            j();
        }
        this.f91943s = this.f91927b.getLocationMode();
        if (this.f91945u != null) {
            if (this.f91927b.isOnceLocation()) {
                gbVar = this.f91945u;
                context = this.E;
                i10 = 0;
            } else {
                gbVar = this.f91945u;
                context = this.E;
                i10 = 1;
            }
            gbVar.a(context, i10);
            this.f91945u.a(this.E, this.f91927b);
        }
    }

    private boolean t() {
        int iB;
        if (!gd.j(this.E)) {
            return true;
        }
        try {
            iB = fz.b(((Application) this.E.getApplicationContext()).getBaseContext(), "checkSelfPermission", "android.permission.FOREGROUND_SERVICE");
        } catch (Throwable unused) {
            iB = -1;
        }
        return iB == 0;
    }

    public final AMapLocation e() {
        AMapLocation aMapLocationB = null;
        try {
            j jVar = this.f91936l;
            if (jVar == null || (aMapLocationB = jVar.b()) == null) {
                return aMapLocationB;
            }
            aMapLocationB.setTrustedLevel(3);
            return aMapLocationB;
        } catch (Throwable th) {
            fv.a(th, "ALManager", "getLastKnownLocation");
            return aMapLocationB;
        }
    }

    public final void f() {
        try {
            i iVar = this.P;
            if (iVar != null) {
                iVar.b();
                this.P = null;
            }
        } catch (Throwable th) {
            fv.a(th, "ALManager", "stopAssistantLocation");
        }
    }

    final void g() {
        a(12, (Bundle) null);
        this.f91932h = true;
        this.f91934j = true;
        this.f91933i = true;
        this.f91935k = true;
        this.H = false;
        this.f91946v = false;
        l();
        gb gbVar = this.f91945u;
        if (gbVar != null) {
            gbVar.b(this.E);
        }
        ga.a(this.E).a();
        gb.a(this.E);
        e eVar = this.f91947w;
        if (eVar != null) {
            eVar.b().sendEmptyMessage(11);
        } else {
            ServiceConnection serviceConnection = this.Q;
            if (serviceConnection != null) {
                this.E.unbindService(serviceConnection);
            }
        }
        try {
            if (this.D) {
                this.E.stopService(q());
            }
        } catch (Throwable unused) {
        }
        this.D = false;
        ArrayList<AMapLocationListener> arrayList = this.f91930e;
        if (arrayList != null) {
            arrayList.clear();
            this.f91930e = null;
        }
        this.Q = null;
        h();
        b bVar = this.f91941q;
        if (bVar != null) {
            try {
                fz.a(bVar, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
            } catch (Throwable unused2) {
                this.f91941q.quit();
            }
        }
        this.f91941q = null;
        c cVar = this.f91928c;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
        }
        j jVar = this.f91936l;
        if (jVar != null) {
            jVar.c();
            this.f91936l = null;
        }
    }

    private a a(Looper looper) {
        a aVar;
        synchronized (this.f91944t) {
            aVar = new a(looper);
            this.B = aVar;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            boolean z10 = data.getBoolean("j", true);
            Intent intentQ = q();
            intentQ.putExtra("j", z10);
            intentQ.putExtra("g", 2);
            a(intentQ, false);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "doDisableBackgroundLocation");
        }
    }

    private void f(AMapLocation aMapLocation) {
        AMapLocation aMapLocationA;
        if (aMapLocation == null) {
            return;
        }
        try {
            fm fmVar = j.f92591b;
            if (fmVar == null) {
                j jVar = this.f91936l;
                aMapLocationA = jVar != null ? jVar.b() : null;
            } else {
                aMapLocationA = fmVar.a();
            }
            gb.a(aMapLocationA, aMapLocation);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(AMapLocation aMapLocation) {
        try {
            if (this.f91933i && this.f91937m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", fv.a(this.f91927b));
                a(0, bundle);
                if (this.I) {
                    a(13, (Bundle) null);
                }
                this.f91933i = false;
            }
            e(aMapLocation);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    private boolean i() {
        boolean z10 = false;
        int i10 = 0;
        while (this.f91937m == null) {
            try {
                Thread.sleep(100L);
                i10++;
                if (i10 >= 50) {
                    break;
                }
            } catch (Throwable th) {
                fv.a(th, "ALManager", "checkAPSManager");
            }
        }
        if (this.f91937m == null) {
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setErrorCode(10);
            aMapLocation.setLocationDetail(!gd.k(this.E.getApplicationContext()) ? "请检查配置文件是否配置服务，并且manifest中service标签是否配置在application标签内#1003" : "启动ApsServcie失败#1001");
            bundle.putParcelable("loc", aMapLocation);
            messageObtain.setData(bundle);
            messageObtain.what = 1;
            this.f91928c.sendMessage(messageObtain);
        } else {
            z10 = true;
        }
        if (!z10) {
            gb.a((String) null, !gd.k(this.E.getApplicationContext()) ? 2103 : AMapException.B3);
        }
        return z10;
    }

    public final void c() {
        try {
            a(1004, (Object) null, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "stopLocation");
        }
    }

    public final void d() {
        try {
            i iVar = this.P;
            if (iVar != null) {
                iVar.b();
                this.P = null;
            }
            a(1011, (Object) null, 0L);
            this.f91942r = true;
        } catch (Throwable th) {
            fv.a(th, "ALManager", "onDestroy");
        }
    }

    private ey a(et etVar, boolean z10) {
        if (!this.f91927b.isLocationCacheEnable()) {
            return null;
        }
        try {
            return etVar.b(z10);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "doFirstCacheLoc");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            aMapLocation.getLongitude();
            aMapLocation.getLatitude();
            fx.c();
            if (this.f91934j && this.f91937m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", fv.a(this.f91927b));
                a(0, bundle);
                if (this.I) {
                    a(13, (Bundle) null);
                }
                this.f91934j = false;
            }
            if (this.M) {
                a(androidx.media3.exoplayer.analytics.b.f50395n0);
                a(aMapLocation, (es) null);
            }
            a(androidx.media3.exoplayer.analytics.b.f50393m0);
            a(androidx.media3.exoplayer.analytics.b.f50393m0, (Object) null, 300000L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "resultNetworkLocationSuccess");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            int i10 = data.getInt("i", 0);
            Notification notification = (Notification) data.getParcelable("h");
            Intent intentQ = q();
            intentQ.putExtra("i", i10);
            intentQ.putExtra("h", notification);
            intentQ.putExtra("g", 1);
            a(intentQ, true);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "doEnableBackgroundLocation");
        }
    }

    private synchronized void e(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            try {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("coarse amapLocation is null#2005");
            } catch (Throwable th) {
                fv.a(th, "ALManager", "handlerCoarseLocation part2");
                return;
            }
        }
        if (this.f91949y == null) {
            this.f91949y = new AMapLocationQualityReport();
        }
        this.f91949y.setLocationMode(this.f91927b.getLocationMode());
        if (this.G != null) {
            this.f91949y.setGPSSatellites(aMapLocation.getSatellites());
            this.f91949y.setGpsStatus(this.G.b());
        }
        this.f91949y.setWifiAble(gd.g(this.E));
        this.f91949y.setNetworkType(gd.h(this.E));
        this.f91949y.setNetUseTime(0L);
        this.f91949y.setInstallHighDangerMockApp(L);
        aMapLocation.setLocationQualityReport(this.f91949y);
        try {
            if (this.I) {
                gb.a(this.E, aMapLocation);
                d(aMapLocation.m1clone());
                ga.a(this.E).a(aMapLocation);
                ga.a(this.E).b();
            }
        } catch (Throwable th2) {
            fv.a(th2, "ALManager", "handlerCoarseLocation part");
        }
        if (this.f91942r) {
            return;
        }
        if (this.G != null) {
            l();
        }
        a(14, (Bundle) null);
    }

    public final void b() {
        c cVar;
        try {
            if (this.O.getCacheCallBack() && (cVar = this.f91928c) != null) {
                cVar.sendEmptyMessageDelayed(13, this.O.getCacheCallBackTime());
            }
        } catch (Throwable unused) {
        }
        try {
            a(1003, (Object) null, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "startLocation");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10) {
        synchronized (this.f91944t) {
            try {
                a aVar = this.B;
                if (aVar != null) {
                    aVar.removeMessages(i10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void b(Looper looper) {
        try {
            if (looper == null) {
                this.f91928c = Looper.myLooper() == null ? new c(this.E.getMainLooper()) : new c();
            } else {
                this.f91928c = new c(looper);
            }
        } catch (Throwable th) {
            fv.a(th, "ALManager", "init 1");
        }
        try {
            try {
                this.f91936l = new j(this.E);
            } catch (Throwable th2) {
                fv.a(th2, "ALManager", "init 2");
            }
            b bVar = new b("amapLocManagerThread", this);
            this.f91941q = bVar;
            bVar.setPriority(5);
            this.f91941q.start();
            this.B = a(this.f91941q.getLooper());
        } catch (Throwable th3) {
            fv.a(th3, "ALManager", "init 5");
        }
        try {
            this.f91929d = new h(this.E, this.f91928c);
            this.F = new k(this.E, this.f91928c);
            this.G = new g(this.E, this.f91928c);
        } catch (Throwable th4) {
            fv.a(th4, "ALManager", "init 3");
        }
        if (this.f91945u == null) {
            this.f91945u = new gb();
        }
        a(this.E);
    }

    private void c(AMapLocation aMapLocation) {
        if (aMapLocation != null) {
            try {
                String locationDetail = aMapLocation.getLocationDetail();
                StringBuilder sb2 = TextUtils.isEmpty(locationDetail) ? new StringBuilder() : new StringBuilder(locationDetail);
                boolean zC = gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF");
                boolean zC2 = gd.c(this.E, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF");
                boolean zC3 = gd.c(this.E, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==");
                boolean zC4 = gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=");
                boolean zC5 = gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O");
                boolean zC6 = gd.c(this.E, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=");
                sb2.append(zC ? "#pm1" : "#pm0");
                sb2.append(zC2 ? "1" : "0");
                sb2.append(zC3 ? "1" : "0");
                sb2.append(zC4 ? "1" : "0");
                sb2.append(zC5 ? "1" : "0");
                sb2.append(zC6 ? "1" : "0");
                aMapLocation.setLocationDetail(sb2.toString());
            } catch (Throwable unused) {
                fx.b();
            }
        }
    }

    private void d(AMapLocation aMapLocation) {
        Message messageObtainMessage = this.f91928c.obtainMessage();
        messageObtainMessage.what = 10;
        messageObtainMessage.obj = aMapLocation;
        this.f91928c.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            aMapLocation.getLongitude();
            aMapLocation.getLatitude();
            fx.c();
            if (this.f91932h && this.f91937m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", fv.a(this.f91927b));
                a(0, bundle);
                if (this.I) {
                    a(13, (Bundle) null);
                }
                this.f91932h = false;
            }
            a(aMapLocation, (es) null);
            a(1025);
            a(1025, (Object) null, 300000L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(AMapLocationListener aMapLocationListener) {
        if (aMapLocationListener == null) {
            throw new IllegalArgumentException("listener参数不能为null");
        }
        if (this.f91930e == null) {
            this.f91930e = new ArrayList<>();
        }
        if (this.f91930e.contains(aMapLocationListener)) {
            return;
        }
        this.f91930e.add(aMapLocationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(AMapLocationListener aMapLocationListener) {
        if (!this.f91930e.isEmpty() && this.f91930e.contains(aMapLocationListener)) {
            this.f91930e.remove(aMapLocationListener);
        }
        if (this.f91930e.isEmpty()) {
            l();
        }
    }

    public final void a(int i10, Notification notification) {
        if (i10 == 0 || notification == null) {
            return;
        }
        try {
            if (this.f91935k && this.f91937m != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", fv.a(this.f91927b));
                a(0, bundle);
                this.f91935k = false;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("i", i10);
            bundle2.putParcelable("h", notification);
            a(1023, bundle2, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "disableBackgroundLocation");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, Bundle bundle) {
        if (bundle == null) {
            try {
                bundle = new Bundle();
            } catch (Throwable th) {
                boolean z10 = (th instanceof IllegalStateException) && th.getMessage().contains("sending message to a Handler on a dead thread");
                if ((th instanceof RemoteException) || z10) {
                    this.f91937m = null;
                    this.H = false;
                }
                fv.a(th, "ALManager", "sendLocMessage");
                return;
            }
        }
        if (TextUtils.isEmpty(this.f91948x)) {
            this.f91948x = fv.b(this.E);
        }
        bundle.putString("c", this.f91948x);
        Message messageObtain = Message.obtain();
        messageObtain.what = i10;
        messageObtain.setData(bundle);
        messageObtain.replyTo = this.f91938n;
        Messenger messenger = this.f91937m;
        if (messenger != null) {
            messenger.send(messageObtain);
        }
    }

    private static void b(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            return;
        }
        try {
            if (2 == aMapLocation.getLocationType() || 4 == aMapLocation.getLocationType()) {
                long time = aMapLocation.getTime();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis > time) {
                    aMapLocation.setTime(jCurrentTimeMillis);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i10, Object obj, long j10) {
        synchronized (this.f91944t) {
            try {
                if (this.B != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i10;
                    if (obj instanceof Bundle) {
                        messageObtain.setData((Bundle) obj);
                    } else {
                        messageObtain.obj = obj;
                    }
                    this.B.sendMessageDelayed(messageObtain, j10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(AMapLocationListener aMapLocationListener) {
        try {
            a(1005, aMapLocationListener, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "unRegisterLocationListener");
        }
    }

    private static void a(final Context context) {
        if (N.compareAndSet(false, true)) {
            ct.a().b(new cu() { // from class: com.loc.d.1
                @Override // com.loc.cu
                public final void a() {
                    p.l();
                    p.a(context);
                    p.f(context);
                }
            });
        }
    }

    private void a(Intent intent) {
        try {
            this.E.bindService(intent, this.Q, 1);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "startServiceImpl");
        }
    }

    private void a(Intent intent, boolean z10) {
        Context context = this.E;
        if (context != null) {
            if (!z10) {
                context.startService(intent);
            } else {
                if (!t()) {
                    return;
                }
                try {
                    this.E.getClass().getMethod("startForegroundService", Intent.class).invoke(this.E, intent);
                } catch (Throwable unused) {
                    this.E.startService(intent);
                }
            }
            this.D = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        es esVar;
        AMapLocation aMapLocationA;
        h hVar;
        AMapLocation aMapLocation = null;
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                aMapLocationA = (AMapLocation) bundle.getParcelable("loc");
                aMapLocationA.getLongitude();
                aMapLocationA.getLatitude();
                fx.c();
                aMapLocationA.setProvider("lbs");
                this.C = bundle.getString("nb");
                esVar = (es) bundle.getParcelable("statics");
            } catch (Throwable th) {
                th = th;
                esVar = null;
                fv.a(th, "AmapLocationManager", "resultLbsLocationSuccess");
            }
            try {
                if (aMapLocationA.getErrorCode() == 0 && (hVar = this.f91929d) != null) {
                    hVar.c();
                    if (!TextUtils.isEmpty(aMapLocationA.getAdCode())) {
                        h.f92556y = aMapLocationA;
                        k.f92606y = aMapLocationA;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fv.a(th, "AmapLocationManager", "resultLbsLocationSuccess");
            }
        } else {
            esVar = null;
            aMapLocationA = null;
        }
        h hVar2 = this.f91929d;
        if (hVar2 != null) {
            aMapLocationA = hVar2.a(aMapLocationA, this.C);
        }
        if (this.F != null && (!gd.a(aMapLocationA) || (this.f91927b.isNeedAddress() && TextUtils.isEmpty(aMapLocationA.getAdCode())))) {
            aMapLocationA = this.F.a(aMapLocationA, this.C);
        }
        AMapLocation aMapLocation2 = aMapLocationA;
        th = null;
        aMapLocation = aMapLocation2;
        if (gd.a(aMapLocation)) {
            this.M = false;
            a(aMapLocation, esVar);
            return;
        }
        this.M = true;
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("mapLoc", aMapLocation);
        bundle2.putParcelable("entity", esVar);
        bundle2.putSerializable("ex", th);
        a(androidx.media3.exoplayer.analytics.b.f50395n0, bundle2, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        try {
            Bundle data = message.getData();
            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("loc");
            String string = data.getString("lastLocNb");
            f(aMapLocation);
            if (this.f91936l.a(aMapLocation, string)) {
                this.f91936l.d();
            }
        } catch (Throwable th) {
            fv.a(th, "ALManager", "doSaveLastLocation");
        }
    }

    public final void a(WebView webView) {
        if (this.P == null) {
            this.P = new i(this.E, webView);
        }
        this.P.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AMapLocation aMapLocation) {
        try {
            int i10 = 0;
            if (aMapLocation.getErrorCode() != 0) {
                aMapLocation.setLocationType(0);
            }
            if (aMapLocation.getErrorCode() == 0) {
                double latitude = aMapLocation.getLatitude();
                double longitude = aMapLocation.getLongitude();
                if ((latitude == 0.0d && longitude == 0.0d) || latitude < -90.0d || latitude > 90.0d || longitude < -180.0d || longitude > 180.0d) {
                    gb.a("errorLatLng", aMapLocation.toStr());
                    aMapLocation.setLocationType(0);
                    aMapLocation.setErrorCode(8);
                    aMapLocation.setLocationDetail("LatLng is error#0802");
                }
            }
            if ("gps".equalsIgnoreCase(aMapLocation.getProvider()) || !this.f91929d.b() || "network".equalsIgnoreCase(aMapLocation.getProvider()) || !this.F.c()) {
                aMapLocation.setAltitude(gd.c(aMapLocation.getAltitude()));
                aMapLocation.setBearing(gd.a(aMapLocation.getBearing()));
                aMapLocation.setSpeed(gd.a(aMapLocation.getSpeed()));
                c(aMapLocation);
                b(aMapLocation);
                aMapLocation.getProvider();
                aMapLocation.getLongitude();
                aMapLocation.getLatitude();
                fx.c();
                ArrayList<AMapLocationListener> arrayList = this.f91930e;
                int size = arrayList.size();
                while (i10 < size) {
                    AMapLocationListener aMapLocationListener = arrayList.get(i10);
                    i10++;
                    try {
                        aMapLocationListener.onLocationChanged(aMapLocation);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(AMapLocation aMapLocation, es esVar) {
        try {
            fx.c();
            if (aMapLocation == null) {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("amapLocation is null#0801");
            }
            if (this.f91949y == null) {
                this.f91949y = new AMapLocationQualityReport();
            }
            this.f91949y.setLocationMode(this.f91927b.getLocationMode());
            h hVar = this.f91929d;
            if (hVar != null) {
                this.f91949y.setGPSSatellites(hVar.e());
                this.f91949y.setGpsStatus(this.f91929d.d());
            }
            this.f91949y.setWifiAble(gd.g(this.E));
            this.f91949y.setNetworkType(gd.h(this.E));
            if (aMapLocation.getLocationType() == 1 || "gps".equalsIgnoreCase(aMapLocation.getProvider())) {
                this.f91949y.setNetUseTime(0L);
            }
            if (esVar != null) {
                this.f91949y.setNetUseTime(esVar.a());
            }
            this.f91949y.setInstallHighDangerMockApp(L);
            aMapLocation.setLocationQualityReport(this.f91949y);
            try {
                if (this.I) {
                    a(aMapLocation, this.C);
                    if (esVar != null) {
                        esVar.d(gd.b());
                    }
                    gb.a(this.E, aMapLocation, esVar);
                    gb.a(this.E, aMapLocation);
                    d(aMapLocation.m1clone());
                    ga.a(this.E).a(aMapLocation);
                    ga.a(this.E).b();
                }
            } catch (Throwable th) {
                fv.a(th, "ALManager", "handlerLocation part2");
            }
            if (this.f91942r) {
                return;
            }
            if (this.f91927b.isOnceLocation()) {
                l();
                a(14, (Bundle) null);
            }
        } catch (Throwable th2) {
            fv.a(th2, "ALManager", "handlerLocation part3");
        }
    }

    private void a(AMapLocation aMapLocation, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("lastLocNb", str);
        a(1014, bundle, 0L);
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.O = aMapLocationClientOption.m2clone();
            a(1018, aMapLocationClientOption.m2clone(), 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "setLocationOption");
        }
    }

    public final void a(AMapLocationListener aMapLocationListener) {
        try {
            a(1002, aMapLocationListener, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "setLocationListener");
        }
    }

    private static void a(et etVar) {
        try {
            etVar.d();
            etVar.a(new AMapLocationClientOption().setNeedAddress(false));
            etVar.a(true, new es());
        } catch (Throwable th) {
            fv.a(th, "ALManager", "apsLocation:doFirstNetLocate 2");
        }
    }

    private void a(et etVar, es esVar) {
        try {
            etVar.a(this.E);
            etVar.a(this.f91927b);
            etVar.b(esVar);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "initApsBase");
        }
    }

    private static void a(et etVar, ey eyVar) {
        if (eyVar != null) {
            try {
                if (eyVar.getErrorCode() == 0) {
                    etVar.b(eyVar);
                }
            } catch (Throwable th) {
                fv.a(th, "ALManager", "apsLocation:doFirstAddCache");
            }
        }
    }

    public final void a(boolean z10) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("j", z10);
            a(1024, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "ALManager", "disableBackgroundLocation");
        }
    }

    public final boolean a() {
        return this.H;
    }
}