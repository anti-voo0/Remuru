package com.loc;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.GeoFenceListener;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.DPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: GeoFenceManager.java */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"NewApi"})
public final class a {
    private static boolean A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f91454b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    gb f91453a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    PendingIntent f91455c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f91456d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    GeoFenceListener f91457e = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Object f91478z = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile int f91458f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<GeoFence> f91459g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    c f91460h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Object f91461i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Object f91462j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    HandlerC0984a f91463k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    b f91464l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    volatile boolean f91465m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    volatile boolean f91466n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    volatile boolean f91467o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    com.loc.b f91468p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    com.loc.c f91469q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    AMapLocationClient f91470r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    volatile AMapLocation f91471s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    long f91472t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    AMapLocationClientOption f91473u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f91474v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    AMapLocationListener f91475w = new AMapLocationListener() { // from class: com.loc.a.1
        /* JADX WARN: Removed duplicated region for block: B:17:0x0060 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:2:0x0000, B:5:0x0008, B:8:0x0010, B:10:0x001d, B:12:0x0027, B:17:0x0060, B:19:0x0069, B:21:0x0074, B:22:0x0086, B:24:0x0090, B:13:0x0037), top: B:27:0x0000 }] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0069 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:2:0x0000, B:5:0x0008, B:8:0x0010, B:10:0x001d, B:12:0x0027, B:17:0x0060, B:19:0x0069, B:21:0x0074, B:22:0x0086, B:24:0x0090, B:13:0x0037), top: B:27:0x0000 }] */
        @Override // com.amap.api.location.AMapLocationListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onLocationChanged(AMapLocation aMapLocation) {
            int errorCode;
            boolean z10;
            try {
                if (!a.this.f91477y && a.this.f91467o) {
                    a.this.f91471s = aMapLocation;
                    if (aMapLocation != null) {
                        errorCode = aMapLocation.getErrorCode();
                        if (aMapLocation.getErrorCode() == 0) {
                            a.this.f91472t = gd.b();
                            a.this.a(5, (Bundle) null, 0L);
                            z10 = true;
                            if (!z10) {
                                a aVar = a.this;
                                aVar.f91474v = 0;
                                aVar.a(6, (Bundle) null, 0L);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (!a.this.f91465m) {
                                a.this.b(7);
                                bundle.putLong("interval", 2000L);
                                a.this.a(8, bundle, 2000L);
                            }
                            a aVar2 = a.this;
                            int i10 = aVar2.f91474v + 1;
                            aVar2.f91474v = i10;
                            if (i10 >= 3) {
                                bundle.putInt("location_errorcode", errorCode);
                                a.this.a(1002, bundle);
                                return;
                            }
                            return;
                        }
                        a.a("定位失败", aMapLocation.getErrorCode(), aMapLocation.getErrorInfo(), "locationDetail:" + aMapLocation.getLocationDetail());
                    } else {
                        errorCode = 8;
                    }
                    z10 = false;
                    if (!z10) {
                    }
                }
            } catch (Throwable unused) {
            }
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final int f91476x = 3;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    volatile boolean f91477y = false;

    /* JADX INFO: renamed from: com.loc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GeoFenceManager.java */
    class HandlerC0984a extends Handler {
        public HandlerC0984a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 0:
                        a.this.b(message.getData());
                        break;
                    case 1:
                        a.this.c(message.getData());
                        break;
                    case 2:
                        a.this.e(message.getData());
                        break;
                    case 3:
                        a.this.d(message.getData());
                        break;
                    case 4:
                        a.this.f(message.getData());
                        break;
                    case 5:
                        a.this.e();
                        break;
                    case 6:
                        a aVar = a.this;
                        aVar.a(aVar.f91471s);
                        break;
                    case 7:
                        a.this.d();
                        break;
                    case 8:
                        a.this.j(message.getData());
                        break;
                    case 9:
                        a.this.a(message.getData());
                        break;
                    case 10:
                        a.this.c();
                        break;
                    case 11:
                        a.this.h(message.getData());
                        break;
                    case 12:
                        a.this.g(message.getData());
                        break;
                    case 13:
                        a.this.g();
                        break;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: compiled from: GeoFenceManager.java */
    static class b extends HandlerThread {
        public b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: compiled from: GeoFenceManager.java */
    class c extends Handler {
        public c() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                Bundle data = message.getData();
                try {
                    switch (message.what) {
                        case 1000:
                            a.this.i(data);
                            break;
                        case 1001:
                            a.this.b((GeoFence) data.getParcelable("geoFence"));
                            break;
                        case 1002:
                            a.this.c(data.getInt("location_errorcode"));
                            break;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable unused) {
            }
        }

        public c(Looper looper) {
            super(looper);
        }
    }

    public a(Context context) {
        this.f91454b = null;
        try {
            this.f91454b = context.getApplicationContext();
            j();
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManger", "<init>");
        }
    }

    private static float a(AMapLocation aMapLocation, List<GeoFence> list) {
        float fMin = Float.MAX_VALUE;
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0 && list != null && !list.isEmpty()) {
            DPoint dPoint = new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude());
            for (GeoFence geoFence : list) {
                if (geoFence.isAble()) {
                    float fA = gd.a(dPoint, geoFence.getCenter());
                    if (fA > geoFence.getMinDis2Center() && fA < geoFence.getMaxDis2Center()) {
                        return 0.0f;
                    }
                    if (fA > geoFence.getMaxDis2Center()) {
                        fMin = Math.min(fMin, fA - geoFence.getMaxDis2Center());
                    }
                    if (fA < geoFence.getMinDis2Center()) {
                        fMin = Math.min(fMin, geoFence.getMinDis2Center() - fA);
                    }
                }
            }
        }
        return fMin;
    }

    static float b(DPoint dPoint, List<DPoint> list) {
        float fMax = Float.MIN_VALUE;
        if (dPoint != null && list != null && !list.isEmpty()) {
            Iterator<DPoint> it = list.iterator();
            while (it.hasNext()) {
                fMax = Math.max(fMax, gd.a(dPoint, it.next()));
            }
        }
        return fMax;
    }

    private int c(GeoFence geoFence) {
        try {
            if (this.f91459g == null) {
                this.f91459g = new ArrayList<>();
            }
            if (this.f91459g.contains(geoFence)) {
                return 17;
            }
            this.f91459g.add(geoFence);
            return 0;
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addGeoFence2List");
            a("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001d A[PHI: r2
      0x001d: PHI (r2v3 int) = (r2v2 int), (r2v4 int) binds: [B:14:0x0015, B:16:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int d(int i10) {
        if (i10 != 1) {
            int i11 = 7;
            if (i10 != 7 && i10 != 4 && i10 != 5 && i10 != 16 && i10 != 17) {
                switch (i10) {
                    case 10000:
                        i10 = 0;
                        break;
                    case CameraAccessExceptionCompat.f3217j /* 10001 */:
                    case CameraAccessExceptionCompat.f3218k /* 10002 */:
                    case 10007:
                    case 10008:
                    case 10009:
                    case 10012:
                    case 10013:
                        i10 = i11;
                        break;
                    case 10003:
                    case 10004:
                    case 10005:
                    case 10006:
                    case 10010:
                    case 10011:
                    case 10014:
                    case 10015:
                    case 10016:
                    case 10017:
                        i10 = 4;
                        break;
                    default:
                        i11 = 8;
                        switch (i10) {
                            case 20000:
                            case 20001:
                            case 20002:
                                i10 = 1;
                                break;
                        }
                        break;
                }
            }
        }
        if (i10 != 0) {
            a("添加围栏失败", i10, "searchErrCode is ".concat(String.valueOf(i10)), new String[0]);
        }
        return i10;
    }

    private void j() {
        if (!this.f91467o) {
            this.f91467o = true;
        }
        if (this.f91466n) {
            return;
        }
        try {
            this.f91460h = Looper.myLooper() == null ? new c(this.f91454b.getMainLooper()) : new c();
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManger", "init 1");
        }
        try {
            b bVar = new b("fenceActionThread");
            this.f91464l = bVar;
            bVar.setPriority(5);
            this.f91464l.start();
            this.f91463k = new HandlerC0984a(this.f91464l.getLooper());
        } catch (Throwable th2) {
            fv.a(th2, "GeoFenceManger", "init 2");
        }
        try {
            this.f91468p = new com.loc.b(this.f91454b);
            this.f91469q = new com.loc.c();
            this.f91473u = new AMapLocationClientOption();
            AMapLocationClient aMapLocationClient = new AMapLocationClient(this.f91454b);
            this.f91470r = aMapLocationClient;
            aMapLocationClient.setLocationListener(this.f91475w);
            if (this.f91453a == null) {
                this.f91453a = new gb();
            }
        } catch (Throwable th3) {
            fv.a(th3, "GeoFenceManger", "initBase");
        }
        this.f91466n = true;
        try {
            String str = this.f91456d;
            if (str != null && this.f91455c == null) {
                a(str);
            }
        } catch (Throwable th4) {
            fv.a(th4, "GeoFenceManger", "init 4");
        }
        if (A) {
            return;
        }
        A = true;
        gb.a(this.f91454b, "O020", (JSONObject) null);
    }

    private boolean k() {
        ArrayList<GeoFence> arrayList = this.f91459g;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<GeoFence> arrayList2 = this.f91459g;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                GeoFence geoFence = arrayList2.get(i10);
                i10++;
                if (geoFence.isAble()) {
                    return false;
                }
            }
        }
        return true;
    }

    private void l() {
        try {
            synchronized (this.f91462j) {
                try {
                    c cVar = this.f91460h;
                    if (cVar != null) {
                        cVar.removeCallbacksAndMessages(null);
                    }
                    this.f91460h = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            fv.a(th2, "GeoFenceManager", "destroyResultHandler");
        }
    }

    private void m() {
        try {
            synchronized (this.f91461i) {
                try {
                    HandlerC0984a handlerC0984a = this.f91463k;
                    if (handlerC0984a != null) {
                        handlerC0984a.removeCallbacksAndMessages(null);
                    }
                    this.f91463k = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            fv.a(th2, "GeoFenceManager", "destroyActionHandler");
        }
    }

    private void n() {
        int i10;
        if (this.f91477y || this.f91463k == null) {
            return;
        }
        if (p()) {
            a(6, (Bundle) null, 0L);
            i10 = 5;
        } else {
            i10 = 7;
            b(7);
        }
        a(i10, (Bundle) null, 0L);
    }

    private void o() {
        try {
            if (this.f91465m) {
                b(8);
            }
            AMapLocationClient aMapLocationClient = this.f91470r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.f91465m = false;
        } catch (Throwable unused) {
        }
    }

    private boolean p() {
        return this.f91471s != null && gd.a(this.f91471s) && gd.b() - this.f91472t < 10000;
    }

    final void e() {
        try {
            if (!this.f91477y && gd.a(this.f91471s)) {
                float fA = a(this.f91471s, this.f91459g);
                if (fA == Float.MAX_VALUE) {
                    return;
                }
                if (fA < 1000.0f) {
                    b(7);
                    Bundle bundle = new Bundle();
                    bundle.putLong("interval", 2000L);
                    a(8, bundle, 500L);
                    return;
                }
                if (fA < 5000.0f) {
                    o();
                    b(7);
                    a(7, (Bundle) null, 10000L);
                } else {
                    o();
                    b(7);
                    a(7, (Bundle) null, (long) (((fA - 4000.0f) / 100.0f) * 1000.0f));
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doCheckLocationPolicy");
        }
    }

    public final void f() {
        try {
            j();
            this.f91477y = true;
            a(13, (Bundle) null, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "pauseGeoFence");
        }
    }

    final void g() {
        try {
            b(7);
            b(8);
            AMapLocationClient aMapLocationClient = this.f91470r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.f91465m = false;
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doPauseGeoFence");
        }
    }

    public final void h() {
        try {
            j();
            if (this.f91477y) {
                this.f91477y = false;
                n();
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "resumeGeoFence");
        }
    }

    final void i(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                int i10 = bundle.getInt("errorCode");
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("resultList");
                if (parcelableArrayList == null) {
                    parcelableArrayList = new ArrayList();
                }
                String string = bundle.getString("customId");
                if (string == null) {
                    string = "";
                }
                GeoFenceListener geoFenceListener = this.f91457e;
                if (geoFenceListener != null) {
                    geoFenceListener.onGeoFenceCreateFinished((ArrayList) parcelableArrayList.clone(), i10, string);
                }
                if (i10 == 0) {
                    n();
                }
            } catch (Throwable th) {
                fv.a(th, "GeoFenceManager", "resultAddGeoFenceFinished");
            }
        }
    }

    static float a(DPoint dPoint, List<DPoint> list) {
        float fMin = Float.MAX_VALUE;
        if (dPoint != null && list != null && !list.isEmpty()) {
            Iterator<DPoint> it = list.iterator();
            while (it.hasNext()) {
                fMin = Math.min(fMin, gd.a(dPoint, it.next()));
            }
        }
        return fMin;
    }

    private static DPoint b(List<DPoint> list) {
        DPoint dPoint = new DPoint();
        if (list != null) {
            try {
                double latitude = 0.0d;
                double longitude = 0.0d;
                for (DPoint dPoint2 : list) {
                    latitude += dPoint2.getLatitude();
                    longitude += dPoint2.getLongitude();
                }
                return new DPoint(gd.b(latitude / ((double) list.size())), gd.b(longitude / ((double) list.size())));
            } catch (Throwable th) {
                fv.a(th, "GeoFenceUtil", "getPolygonCenter");
            }
        }
        return dPoint;
    }

    final void c() {
        try {
            if (!this.f91466n) {
                return;
            }
            ArrayList<GeoFence> arrayList = this.f91459g;
            if (arrayList != null) {
                arrayList.clear();
                this.f91459g = null;
            }
            if (this.f91467o) {
                return;
            }
            m();
            AMapLocationClient aMapLocationClient = this.f91470r;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
                this.f91470r.onDestroy();
            }
            this.f91470r = null;
            b bVar = this.f91464l;
            if (bVar != null) {
                bVar.quitSafely();
            }
            this.f91464l = null;
            this.f91468p = null;
            synchronized (this.f91478z) {
                try {
                    PendingIntent pendingIntent = this.f91455c;
                    if (pendingIntent != null) {
                        pendingIntent.cancel();
                    }
                    this.f91455c = null;
                } finally {
                }
            }
            l();
            gb gbVar = this.f91453a;
            if (gbVar != null) {
                gbVar.b(this.f91454b);
            }
        } catch (Throwable unused) {
        }
        this.f91465m = false;
        this.f91466n = false;
    }

    final void d() {
        try {
            if (this.f91470r != null) {
                o();
                this.f91473u.setLocationCacheEnable(true);
                this.f91473u.setNeedAddress(false);
                this.f91473u.setOnceLocation(true);
                this.f91470r.setLocationOption(this.f91473u);
                this.f91470r.startLocation();
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doStartOnceLocation");
        }
    }

    final void e(Bundle bundle) {
        b(1, bundle);
    }

    final void f(Bundle bundle) {
        b(3, bundle);
    }

    final void g(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                String string = bundle.getString("fid");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                boolean z10 = bundle.getBoolean("ab", true);
                ArrayList<GeoFence> arrayList = this.f91459g;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList<GeoFence> arrayList2 = this.f91459g;
                    int size = arrayList2.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            break;
                        }
                        GeoFence geoFence = arrayList2.get(i10);
                        i10++;
                        GeoFence geoFence2 = geoFence;
                        if (geoFence2.getFenceId().equals(string)) {
                            geoFence2.setAble(z10);
                            break;
                        }
                    }
                }
                if (z10) {
                    n();
                } else if (k()) {
                    g();
                }
            } catch (Throwable th) {
                fv.a(th, "GeoFenceManager", "doSetGeoFenceAble");
            }
        }
    }

    final void h(Bundle bundle) {
        try {
            if (this.f91459g != null) {
                GeoFence geoFence = (GeoFence) bundle.getParcelable("fc");
                if (this.f91459g.contains(geoFence)) {
                    this.f91459g.remove(geoFence);
                }
                if (this.f91459g.size() <= 0) {
                    c();
                } else {
                    n();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean i() {
        return this.f91477y;
    }

    final void j(Bundle bundle) {
        try {
            if (this.f91470r != null) {
                long j10 = 2000;
                if (bundle != null && !bundle.isEmpty()) {
                    j10 = bundle.getLong("interval", 2000L);
                }
                this.f91473u.setOnceLocation(false);
                this.f91473u.setInterval(j10);
                this.f91473u.setLocationCacheEnable(true);
                this.f91473u.setNeedAddress(false);
                this.f91470r.setLocationOption(this.f91473u);
                if (this.f91465m) {
                    return;
                }
                this.f91470r.stopLocation();
                this.f91470r.startLocation();
                this.f91465m = true;
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doStartContinueLocation");
        }
    }

    private int a(List<GeoFence> list) {
        try {
            if (this.f91459g == null) {
                this.f91459g = new ArrayList<>();
            }
            Iterator<GeoFence> it = list.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
            return 0;
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addGeoFenceList");
            a("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    public final List<GeoFence> b() {
        try {
            if (this.f91459g == null) {
                this.f91459g = new ArrayList<>();
            }
            return (ArrayList) this.f91459g.clone();
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    final void c(int i10) {
        try {
            if (this.f91454b != null) {
                synchronized (this.f91478z) {
                    try {
                        if (this.f91455c != null) {
                            Intent intent = new Intent();
                            intent.putExtras(a((GeoFence) null, (String) null, (String) null, 4, i10));
                            this.f91455c.send(this.f91454b, 0, intent);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            fv.a(th2, "GeoFenceManager", "resultRemindLocationError");
        }
    }

    final void d(Bundle bundle) {
        b(2, bundle);
    }

    private void d(GeoFence geoFence) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("geoFence", geoFence);
        a(1001, bundle);
    }

    public final PendingIntent a(String str) {
        int i10;
        ArrayList<GeoFence> arrayList;
        synchronized (this.f91478z) {
            try {
                Intent intent = new Intent(str);
                intent.setPackage(m.c(this.f91454b));
                i10 = 0;
                this.f91455c = (Build.VERSION.SDK_INT < 31 || this.f91454b.getApplicationInfo().targetSdkVersion < 31) ? PendingIntent.getBroadcast(this.f91454b, 0, intent, 0) : PendingIntent.getBroadcast(this.f91454b, 0, intent, androidx.compose.runtime.composer.linkbuffer.f.f30044c);
                this.f91456d = str;
                arrayList = this.f91459g;
            } finally {
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<GeoFence> arrayList2 = this.f91459g;
                int size = arrayList2.size();
                while (i10 < size) {
                    GeoFence geoFence = arrayList2.get(i10);
                    i10++;
                    GeoFence geoFence2 = geoFence;
                    geoFence2.setPendingIntent(this.f91455c);
                    geoFence2.setPendingIntentAction(this.f91456d);
                }
            }
        }
        return this.f91455c;
    }

    final void b(int i10) {
        try {
            synchronized (this.f91461i) {
                try {
                    HandlerC0984a handlerC0984a = this.f91463k;
                    if (handlerC0984a != null) {
                        handlerC0984a.removeMessages(i10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            fv.a(th2, "GeoFenceManager", "removeActionHandlerMessage");
        }
    }

    final void c(Bundle bundle) {
        GeoFence geoFenceA;
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String str = "";
            int iC = 1;
            if (bundle != null && !bundle.isEmpty()) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("pointList");
                String string = bundle.getString("customId");
                if (parcelableArrayList != null && parcelableArrayList.size() > 2 && (iC = c((geoFenceA = a(bundle, true)))) == 0) {
                    arrayList.add(geoFenceA);
                }
                str = string;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("customId", str);
            bundle2.putInt("errorCode", iC);
            bundle2.putParcelableArrayList("resultList", arrayList);
            a(1000, bundle2);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doAddGeoFencePolygon");
        }
    }

    private static Bundle a(GeoFence geoFence, String str, String str2, int i10, int i11) {
        Bundle bundle = new Bundle();
        if (str == null) {
            str = "";
        }
        bundle.putString("fenceid", str);
        bundle.putString("customId", str2);
        bundle.putInt("event", i10);
        bundle.putInt("location_errorcode", i11);
        bundle.putParcelable("fence", geoFence);
        return bundle;
    }

    private void b(int i10, Bundle bundle) {
        int iA;
        int i11;
        int i12;
        int i13;
        String strA;
        int iD;
        Bundle bundle2 = new Bundle();
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            if (bundle == null || bundle.isEmpty()) {
                i11 = 1;
            } else {
                ArrayList arrayList2 = new ArrayList();
                String string = bundle.getString("customId");
                String string2 = bundle.getString("keyWords");
                String string3 = bundle.getString("city");
                String string4 = bundle.getString("poiType");
                DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                int i14 = bundle.getInt("searchSize", 10);
                float f10 = bundle.getFloat("aroundRadius", 3000.0f);
                if (a(i10, string2, string4, dPoint)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("customId", string);
                    bundle3.putString("pendingIntentAction", this.f91456d);
                    bundle3.putLong("expiration", -1L);
                    bundle3.putInt("activatesAction", this.f91458f);
                    if (i10 == 1) {
                        i12 = 2;
                        i13 = 3;
                        bundle3.putFloat("fenceRadius", 1000.0f);
                        strA = this.f91468p.a(this.f91454b, "http://restsdk.amap.com/v3/place/text?", string2, string4, string3, String.valueOf(i14));
                    } else if (i10 != 2) {
                        strA = i10 != 3 ? null : this.f91468p.a(this.f91454b, "http://restsdk.amap.com/v3/config/district?", string2);
                        i13 = 3;
                        i12 = 2;
                    } else {
                        double dB = gd.b(dPoint.getLatitude());
                        double dB2 = gd.b(dPoint.getLongitude());
                        int iIntValue = Float.valueOf(f10).intValue();
                        bundle3.putFloat("fenceRadius", 200.0f);
                        com.loc.b bVar = this.f91468p;
                        Context context = this.f91454b;
                        String strValueOf = String.valueOf(i14);
                        String strValueOf2 = String.valueOf(dB);
                        String strValueOf3 = String.valueOf(dB2);
                        String strValueOf4 = String.valueOf(iIntValue);
                        i13 = 3;
                        i12 = 2;
                        strA = bVar.a(context, "http://restsdk.amap.com/v3/place/around?", string2, string4, strValueOf, strValueOf2, strValueOf3, strValueOf4);
                    }
                    if (strA != null) {
                        int iA2 = 1 == i10 ? com.loc.c.a(strA, arrayList2, bundle3) : 0;
                        if (i12 == i10) {
                            iA2 = com.loc.c.b(strA, arrayList2, bundle3);
                        }
                        if (i13 == i10) {
                            iA2 = this.f91469q.c(strA, arrayList2, bundle3);
                        }
                        if (iA2 != 10000) {
                            iD = d(iA2);
                        } else if (arrayList2.isEmpty()) {
                            iD = 16;
                        } else {
                            iA = a(arrayList2);
                            if (iA == 0) {
                                try {
                                    arrayList.addAll(arrayList2);
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        fv.a(th, "GeoFenceManager", "doAddGeoFenceNearby");
                                        bundle2.putInt("errorCode", 8);
                                    } catch (Throwable th2) {
                                        bundle2.putInt("errorCode", iA);
                                        a(1000, bundle2);
                                        throw th2;
                                    }
                                }
                            }
                        }
                        iA = iD;
                    } else {
                        iA = 4;
                    }
                } else {
                    iA = 1;
                }
                bundle2.putString("customId", string);
                bundle2.putParcelableArrayList("resultList", arrayList);
                i11 = iA;
            }
            bundle2.putInt("errorCode", i11);
        } catch (Throwable th3) {
            th = th3;
            iA = 0;
        }
        a(1000, bundle2);
    }

    private GeoFence a(Bundle bundle, boolean z10) {
        GeoFence geoFence = new GeoFence();
        ArrayList arrayList = new ArrayList();
        DPoint dPoint = new DPoint();
        if (z10) {
            geoFence.setType(1);
            arrayList = bundle.getParcelableArrayList("pointList");
            if (arrayList != null) {
                dPoint = b(arrayList);
            }
            geoFence.setMaxDis2Center(b(dPoint, arrayList));
            geoFence.setMinDis2Center(a(dPoint, arrayList));
        } else {
            geoFence.setType(0);
            dPoint = (DPoint) bundle.getParcelable("centerPoint");
            if (dPoint != null) {
                arrayList.add(dPoint);
            }
            float f10 = bundle.getFloat("fenceRadius", 1000.0f);
            float f11 = f10 > 0.0f ? f10 : 1000.0f;
            geoFence.setRadius(f11);
            geoFence.setMinDis2Center(f11);
            geoFence.setMaxDis2Center(f11);
        }
        geoFence.setActivatesAction(this.f91458f);
        geoFence.setCustomId(bundle.getString("customId"));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(arrayList);
        geoFence.setPointList(arrayList2);
        geoFence.setCenter(dPoint);
        geoFence.setPendingIntentAction(this.f91456d);
        geoFence.setExpiration(-1L);
        geoFence.setPendingIntent(this.f91455c);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(com.loc.c.a());
        geoFence.setFenceId(sb2.toString());
        gb gbVar = this.f91453a;
        if (gbVar != null) {
            gbVar.a(this.f91454b, 2);
        }
        return geoFence;
    }

    final void b(Bundle bundle) {
        String string;
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String str = "";
            int iC = 1;
            if (bundle == null || bundle.isEmpty()) {
                string = str;
            } else {
                DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                string = bundle.getString("customId");
                if (dPoint == null) {
                    str = string;
                    string = str;
                } else if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d || dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
                    a("添加围栏失败", 1, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
                } else {
                    GeoFence geoFenceA = a(bundle, false);
                    iC = c(geoFenceA);
                    if (iC == 0) {
                        arrayList.add(geoFenceA);
                    }
                }
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("errorCode", iC);
            bundle2.putParcelableArrayList("resultList", arrayList);
            bundle2.putString("customId", string);
            a(1000, bundle2);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doAddGeoFenceRound");
        }
    }

    public final void a() {
        try {
            this.f91467o = false;
            a(10, (Bundle) null, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "removeGeoFence");
        }
    }

    final void b(GeoFence geoFence) {
        PendingIntent pendingIntent;
        Context context;
        try {
            synchronized (this.f91478z) {
                try {
                    if (this.f91454b != null && (this.f91455c != null || geoFence.getPendingIntent() != null)) {
                        Intent intent = new Intent();
                        intent.putExtras(a(geoFence, geoFence.getFenceId(), geoFence.getCustomId(), geoFence.getStatus(), 0));
                        String str = this.f91456d;
                        if (str != null) {
                            intent.setAction(str);
                        }
                        intent.setPackage(m.c(this.f91454b));
                        if (geoFence.getPendingIntent() != null) {
                            pendingIntent = geoFence.getPendingIntent();
                            context = this.f91454b;
                        } else {
                            pendingIntent = this.f91455c;
                            context = this.f91454b;
                        }
                        pendingIntent.send(context, 0, intent);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "resultTriggerGeoFence");
        }
    }

    private static boolean b(AMapLocation aMapLocation, GeoFence geoFence) {
        boolean z10 = false;
        try {
            if (a(aMapLocation, geoFence)) {
                if (geoFence.getEnterTime() == -1) {
                    if (geoFence.getStatus() != 1) {
                        geoFence.setEnterTime(gd.b());
                        geoFence.setStatus(1);
                        return true;
                    }
                } else if (geoFence.getStatus() != 3 && gd.b() - geoFence.getEnterTime() > 600000) {
                    geoFence.setStatus(3);
                    return true;
                }
            } else if (geoFence.getStatus() != 2) {
                try {
                    geoFence.setStatus(2);
                    geoFence.setEnterTime(-1L);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    z10 = true;
                    fv.a(th, "Utils", "isFenceStatusChanged");
                    return z10;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void a(int i10) {
        try {
            j();
            if (i10 > 7 || i10 <= 0) {
                i10 = 1;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("activatesAction", i10);
            a(9, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "setActivateAction");
        }
    }

    private static boolean b(AMapLocation aMapLocation, List<DPoint> list) {
        if (list.size() < 3) {
            return false;
        }
        return fv.a(new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()), list);
    }

    final void a(int i10, Bundle bundle) {
        try {
            synchronized (this.f91462j) {
                try {
                    c cVar = this.f91460h;
                    if (cVar != null) {
                        Message messageObtainMessage = cVar.obtainMessage();
                        messageObtainMessage.what = i10;
                        messageObtainMessage.setData(bundle);
                        this.f91460h.sendMessage(messageObtainMessage);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "sendResultHandlerMessage");
        }
    }

    final void a(int i10, Bundle bundle, long j10) {
        try {
            synchronized (this.f91461i) {
                try {
                    HandlerC0984a handlerC0984a = this.f91463k;
                    if (handlerC0984a != null) {
                        Message messageObtainMessage = handlerC0984a.obtainMessage();
                        messageObtainMessage.what = i10;
                        messageObtainMessage.setData(bundle);
                        this.f91463k.sendMessageDelayed(messageObtainMessage, j10);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "sendActionHandlerMessage");
        }
    }

    final void a(Bundle bundle) {
        int i10 = 1;
        if (bundle != null) {
            try {
                i10 = bundle.getInt("activatesAction", 1);
            } catch (Throwable th) {
                fv.a(th, "GeoFenceManager", "doSetActivatesAction");
                return;
            }
        }
        if (this.f91458f != i10) {
            ArrayList<GeoFence> arrayList = this.f91459g;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList<GeoFence> arrayList2 = this.f91459g;
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    GeoFence geoFence = arrayList2.get(i11);
                    i11++;
                    GeoFence geoFence2 = geoFence;
                    geoFence2.setStatus(0);
                    geoFence2.setEnterTime(-1L);
                }
            }
            n();
        }
        this.f91458f = i10;
    }

    public final void a(GeoFenceListener geoFenceListener) {
        try {
            this.f91457e = geoFenceListener;
        } catch (Throwable unused) {
        }
    }

    final void a(AMapLocation aMapLocation) {
        ArrayList<GeoFence> arrayList;
        try {
            if (this.f91477y || (arrayList = this.f91459g) == null || arrayList.isEmpty() || aMapLocation == null || aMapLocation.getErrorCode() != 0) {
                return;
            }
            ArrayList<GeoFence> arrayList2 = this.f91459g;
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                GeoFence geoFence = arrayList2.get(i10);
                i10++;
                GeoFence geoFence2 = geoFence;
                if (geoFence2.isAble() && b(aMapLocation, geoFence2) && a(geoFence2, this.f91458f)) {
                    geoFence2.setCurrentLocation(aMapLocation);
                    d(geoFence2);
                }
            }
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "doCheckFence");
        }
    }

    public final void a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.f91473u = aMapLocationClientOption.m2clone();
        } catch (Throwable unused) {
        }
    }

    public final void a(DPoint dPoint, float f10, String str) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("fenceRadius", f10);
            bundle.putString("customId", str);
            a(0, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addRoundGeoFence");
        }
    }

    static void a(String str, int i10, String str2, String... strArr) {
        StringBuffer stringBuffer = new StringBuffer("===========================================\n");
        stringBuffer.append("              " + str + "                ");
        stringBuffer.append("\n-------------------------------------------\n");
        stringBuffer.append("errorCode:".concat(String.valueOf(i10)));
        stringBuffer.append("\n");
        stringBuffer.append("错误信息:".concat(String.valueOf(str2)));
        stringBuffer.append("\n");
        if (strArr.length > 0) {
            for (String str3 : strArr) {
                stringBuffer.append(str3);
                stringBuffer.append("\n");
            }
        }
        stringBuffer.append("===========================================\n");
    }

    public final void a(String str, String str2) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("customId", str2);
            a(4, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addDistricetGeoFence");
        }
    }

    public final void a(String str, String str2, DPoint dPoint, float f10, int i10, String str3) {
        try {
            j();
            if (f10 <= 0.0f || f10 > 50000.0f) {
                f10 = 3000.0f;
            }
            if (i10 <= 0) {
                i10 = 10;
            }
            if (i10 > 25) {
                i10 = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("poiType", str2);
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("aroundRadius", f10);
            bundle.putInt("searchSize", i10);
            bundle.putString("customId", str3);
            a(3, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addNearbyGeoFence");
        }
    }

    public final void a(String str, String str2, String str3, int i10, String str4) {
        try {
            j();
            if (i10 <= 0) {
                i10 = 10;
            }
            if (i10 > 25) {
                i10 = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("poiType", str2);
            bundle.putString("city", str3);
            bundle.putInt("searchSize", i10);
            bundle.putString("customId", str4);
            a(2, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addKeywordGeoFence");
        }
    }

    public final void a(String str, boolean z10) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putString("fid", str);
            bundle.putBoolean("ab", z10);
            a(12, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "setGeoFenceAble");
        }
    }

    public final void a(List<DPoint> list, String str) {
        try {
            j();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("pointList", new ArrayList<>(list));
            bundle.putString("customId", str);
            a(1, bundle, 0L);
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "addPolygonGeoFence");
        }
    }

    private static boolean a(int i10, String str, String str2, DPoint dPoint) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                if (dPoint == null) {
                    return false;
                }
                if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d || dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
                    a("添加围栏失败", 0, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
                    return false;
                }
            }
        } else if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return true;
    }

    public final boolean a(GeoFence geoFence) {
        try {
            ArrayList<GeoFence> arrayList = this.f91459g;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (!this.f91459g.contains(geoFence)) {
                    return false;
                }
                if (this.f91459g.size() == 1) {
                    this.f91467o = false;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("fc", geoFence);
                a(11, bundle, 0L);
                return true;
            }
            this.f91467o = false;
            a(10, (Bundle) null, 0L);
            return true;
        } catch (Throwable th) {
            fv.a(th, "GeoFenceManager", "removeGeoFence(GeoFence)");
            return false;
        }
    }

    private static boolean a(GeoFence geoFence, int i10) {
        boolean z10 = false;
        if ((i10 & 1) == 1) {
            try {
                if (geoFence.getStatus() == 1) {
                    z10 = true;
                }
            } catch (Throwable th) {
                fv.a(th, "Utils", "remindStatus");
            }
        }
        if ((i10 & 2) == 2 && geoFence.getStatus() == 2) {
            z10 = true;
        }
        if ((i10 & 4) == 4) {
            if (geoFence.getStatus() == 3) {
                return true;
            }
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0048 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:3:0x0001, B:6:0x0009, B:8:0x000f, B:10:0x0019, B:18:0x0029, B:19:0x0031, B:21:0x0037, B:27:0x0048), top: B:33:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean a(AMapLocation aMapLocation, GeoFence geoFence) {
        boolean z10 = false;
        try {
            if (gd.a(aMapLocation) && geoFence != null && geoFence.getPointList() != null && !geoFence.getPointList().isEmpty()) {
                int type = geoFence.getType();
                if (type != 0) {
                    if (type != 1) {
                        if (type != 2) {
                            if (type != 3) {
                            }
                        }
                    }
                    Iterator<List<DPoint>> it = geoFence.getPointList().iterator();
                    while (it.hasNext()) {
                        if (b(aMapLocation, it.next())) {
                            z10 = true;
                        }
                    }
                    return z10;
                }
                if (a(aMapLocation, geoFence.getCenter(), geoFence.getRadius())) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            fv.a(th, "Utils", "isInGeoFence");
            return false;
        }
    }

    private static boolean a(AMapLocation aMapLocation, DPoint dPoint, float f10) {
        return gd.a(new double[]{dPoint.getLatitude(), dPoint.getLongitude(), aMapLocation.getLatitude(), aMapLocation.getLongitude()}) <= f10;
    }
}