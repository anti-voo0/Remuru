package com.loc;

import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* JADX INFO: compiled from: WifiManagerWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fj {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static long f92319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static long f92320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static long f92321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static long f92322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static long f92323h;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static HashMap<String, Long> f92324v = new HashMap<>(36);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static long f92325w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static int f92326x = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static long f92327z = 0;
    private eu E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WifiManager f92328a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Context f92331i;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    fh f92342t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<ei> f92329b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ArrayList<ei> f92330c = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f92332j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    StringBuilder f92333k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f92334l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f92335m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f92336n = true;
    private volatile fi B = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    String f92337o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    TreeMap<Integer, ei> f92338p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f92339q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f92340r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f92341s = false;
    private String C = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f92343u = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ConnectivityManager f92344y = null;
    private long D = 30000;
    volatile boolean A = false;

    public fj(Context context, WifiManager wifiManager, Handler handler) {
        this.f92328a = wifiManager;
        this.f92331i = context;
        fh fhVar = new fh(context, "wifiAgee", handler);
        this.f92342t = fhVar;
        fhVar.a();
    }

    private void A() {
        int iT;
        try {
            if (this.f92328a == null) {
                return;
            }
            try {
                iT = t();
            } catch (Throwable th) {
                fv.a(th, "OPENSDK_WMW", "cwsc");
                iT = 4;
            }
            if (this.f92329b == null) {
                this.f92329b = new ArrayList<>();
            }
            if (iT == 0 || iT == 1 || iT == 4) {
                g();
            }
        } catch (Throwable unused) {
        }
    }

    private void B() {
        try {
            if (gd.c(this.f92331i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                this.f92340r = this.f92328a.isWifiEnabled();
            }
        } catch (Throwable unused) {
            fx.b();
        }
    }

    private boolean C() {
        this.f92339q = w();
        B();
        if (!this.f92339q || !this.f92334l) {
            return false;
        }
        if (f92321f == 0) {
            return true;
        }
        if (gd.b() - f92321f < 4900 || gd.b() - f92322g < 1500) {
            return false;
        }
        gd.b();
        return true;
    }

    public static long b() {
        return ((gd.b() - f92325w) / 1000) + 1;
    }

    public static String q() {
        return String.valueOf(gd.b() - f92322g);
    }

    private List<ei> s() {
        List<ScanResult> scanResults;
        if (this.f92328a != null) {
            try {
                if (gd.c(this.f92331i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                    scanResults = this.f92328a.getScanResults();
                } else {
                    fv.a(new Exception("gst_n_aws"), "OPENSDK_WMW", "gsr_n_aws");
                    scanResults = null;
                }
                HashMap<String, Long> map = new HashMap<>(36);
                if (scanResults != null) {
                    for (ScanResult scanResult : scanResults) {
                        map.put(scanResult.BSSID, Long.valueOf(scanResult.timestamp));
                    }
                }
                if (f92324v.isEmpty() || !f92324v.equals(map)) {
                    f92324v = map;
                    f92325w = gd.b();
                }
                this.f92337o = null;
                ArrayList arrayList = new ArrayList();
                this.C = "";
                this.B = n();
                if (a(this.B)) {
                    this.C = this.B.a();
                }
                if (scanResults != null && scanResults.size() > 0) {
                    int size = scanResults.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ScanResult scanResult2 = scanResults.get(i10);
                        ei eiVar = new ei(!TextUtils.isEmpty(this.C) && this.C.equals(scanResult2.BSSID));
                        eiVar.f92082b = scanResult2.SSID;
                        eiVar.f92084d = scanResult2.frequency;
                        eiVar.f92085e = scanResult2.timestamp;
                        eiVar.f92081a = ei.a(scanResult2.BSSID);
                        eiVar.f92083c = (short) scanResult2.level;
                        short sElapsedRealtime = (short) ((SystemClock.elapsedRealtime() - (scanResult2.timestamp / 1000)) / 1000);
                        eiVar.f92087g = sElapsedRealtime;
                        if (sElapsedRealtime < 0) {
                            eiVar.f92087g = (short) 0;
                        }
                        eiVar.f92086f = gd.b();
                        arrayList.add(eiVar);
                    }
                }
                this.f92342t.a((List) arrayList);
                return arrayList;
            } catch (SecurityException e10) {
                this.f92337o = e10.getMessage();
            } catch (Throwable th) {
                this.f92337o = null;
                fv.a(th, "WifiManagerWrapper", "getScanResults");
            }
        }
        return null;
    }

    private int t() {
        WifiManager wifiManager = this.f92328a;
        if (wifiManager != null) {
            return wifiManager.getWifiState();
        }
        return 4;
    }

    private boolean u() {
        long jB = gd.b() - f92319d;
        if (jB < 4900) {
            return false;
        }
        if (v() && jB < 9900) {
            return false;
        }
        if (f92326x > 1) {
            long jO = this.D;
            if (jO == 30000) {
                jO = fu.o() != -1 ? fu.o() : 30000L;
            }
            if (Build.VERSION.SDK_INT >= 28 && jB < jO) {
                return false;
            }
        }
        if (this.f92328a != null) {
            f92319d = gd.b();
            int i10 = f92326x;
            if (i10 < 2) {
                f92326x = i10 + 1;
            }
            if (gd.c(this.f92331i, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF")) {
                return this.f92328a.startScan();
            }
            fv.a(new Exception("n_cws"), "OPENSDK_WMW", "wfs_n_cws");
        }
        return false;
    }

    private boolean v() {
        if (this.f92344y == null) {
            this.f92344y = (ConnectivityManager) gd.a(this.f92331i, "connectivity");
        }
        return a(this.f92344y);
    }

    private boolean w() {
        if (this.f92328a == null) {
            return false;
        }
        return gd.g(this.f92331i);
    }

    private void x() {
        if (C()) {
            long jB = gd.b();
            if (jB - f92320e >= 10000) {
                this.f92329b.clear();
                f92323h = f92322g;
            }
            y();
            if (jB - f92320e >= 10000) {
                for (int i10 = 20; i10 > 0 && f92322g == f92323h; i10--) {
                    try {
                        Thread.sleep(150L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    private void y() {
        if (C()) {
            try {
                if (u()) {
                    f92321f = gd.b();
                }
            } catch (Throwable th) {
                fv.a(th, "WifiManager", "wifiScan");
            }
        }
    }

    private void z() {
        List<ei> listS;
        if (f92323h != f92322g) {
            try {
                listS = s();
            } catch (Throwable th) {
                fv.a(th, "WifiManager", "updateScanResult");
                listS = null;
            }
            f92323h = f92322g;
            if (listS == null) {
                this.f92329b.clear();
            } else {
                this.f92329b.clear();
                this.f92329b.addAll(listS);
            }
        }
    }

    public final ArrayList<ei> a() {
        if (!this.f92341s) {
            return this.f92330c;
        }
        b(true);
        return this.f92330c;
    }

    public final WifiInfo c() {
        try {
            if (this.f92328a == null) {
                return null;
            }
            if (gd.c(this.f92331i, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                return this.f92328a.getConnectionInfo();
            }
            fv.a(new Exception("gci_n_aws"), "OPENSDK_WMW", "gci_n_aws");
            return null;
        } catch (Throwable th) {
            fv.a(th, "WifiManagerWrapper", "getConnectionInfo");
            return null;
        }
    }

    public final String d() {
        return this.f92337o;
    }

    public final ArrayList<ei> e() {
        if (this.f92329b == null) {
            return null;
        }
        ArrayList<ei> arrayList = new ArrayList<>();
        if (!this.f92329b.isEmpty()) {
            arrayList.addAll(this.f92329b);
        }
        return arrayList;
    }

    public final void f() {
        try {
            this.f92341s = true;
            List<ei> listS = s();
            if (listS != null) {
                this.f92329b.clear();
                this.f92329b.addAll(listS);
            }
            d(true);
        } catch (Throwable unused) {
        }
    }

    public final void g() {
        this.B = null;
        this.f92329b.clear();
    }

    public final void h() {
        this.B = null;
    }

    public final void i() {
        f92327z = System.currentTimeMillis();
        eu euVar = this.E;
        if (euVar != null) {
            euVar.b();
        }
    }

    public final void j() {
        if (this.f92328a != null && gd.b() - f92322g > 4900) {
            f92322g = gd.b();
        }
    }

    public final void k() {
        if (this.f92328a == null) {
            return;
        }
        this.A = true;
    }

    public final boolean l() {
        return this.f92339q;
    }

    public final boolean m() {
        return this.f92340r;
    }

    public final fi n() {
        B();
        if (!m()) {
            return null;
        }
        if (this.B == null) {
            this.B = new fi(c());
        }
        return this.B;
    }

    public final boolean o() {
        return this.f92332j;
    }

    public final String p() {
        String str;
        StringBuilder sb2 = this.f92333k;
        int i10 = 0;
        if (sb2 == null) {
            this.f92333k = new StringBuilder(700);
        } else {
            sb2.delete(0, sb2.length());
        }
        this.f92332j = false;
        int size = this.f92329b.size();
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            boolean z12 = true;
            if (i10 >= size) {
                break;
            }
            String strA = ei.a(this.f92329b.get(i10).f92081a);
            if (!this.f92335m && !"<unknown ssid>".equals(this.f92329b.get(i10).f92082b)) {
                z10 = true;
            }
            if (TextUtils.isEmpty(this.C) || !this.C.equals(strA)) {
                z12 = z11;
                str = "nb";
            } else {
                str = "access";
            }
            this.f92333k.append(String.format(Locale.US, "#%s,%s", strA, str));
            i10++;
            z11 = z12;
        }
        if (this.f92329b.size() == 0) {
            z10 = true;
        }
        if (!this.f92335m && !z10) {
            this.f92332j = true;
        }
        if (!z11 && !TextUtils.isEmpty(this.C)) {
            StringBuilder sb3 = this.f92333k;
            sb3.append("#");
            sb3.append(this.C);
            this.f92333k.append(",access");
        }
        return this.f92333k.toString();
    }

    public final long r() {
        return this.f92343u;
    }

    private void d(boolean z10) {
        String strValueOf;
        ArrayList<ei> arrayList = this.f92329b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (gd.b() - f92322g > 3600000) {
            g();
        }
        if (this.f92338p == null) {
            this.f92338p = new TreeMap<>(Collections.reverseOrder());
        }
        this.f92338p.clear();
        if (this.f92341s && z10) {
            try {
                this.f92330c.clear();
            } catch (Throwable unused) {
            }
        }
        int size = this.f92329b.size();
        this.f92343u = 0L;
        for (int i10 = 0; i10 < size; i10++) {
            ei eiVar = this.f92329b.get(i10);
            if (eiVar.f92088h) {
                this.f92343u = eiVar.f92086f;
            }
            if (gd.a(ei.a(eiVar.f92081a)) && (size <= 20 || a(eiVar.f92083c))) {
                if (this.f92341s && z10) {
                    this.f92330c.add(eiVar);
                }
                if (!TextUtils.isEmpty(eiVar.f92082b)) {
                    strValueOf = "<unknown ssid>".equals(eiVar.f92082b) ? "unkwn" : String.valueOf(i10);
                    this.f92338p.put(Integer.valueOf((eiVar.f92083c * 25) + i10), eiVar);
                }
                eiVar.f92082b = strValueOf;
                this.f92338p.put(Integer.valueOf((eiVar.f92083c * 25) + i10), eiVar);
            }
        }
        this.f92329b.clear();
        Iterator<ei> it = this.f92338p.values().iterator();
        while (it.hasNext()) {
            this.f92329b.add(it.next());
        }
        this.f92338p.clear();
    }

    public final void a(eu euVar) {
        this.E = euVar;
    }

    public final void b(boolean z10) {
        if (z10) {
            x();
        } else {
            y();
        }
        boolean z11 = false;
        if (this.A) {
            this.A = false;
            A();
        }
        z();
        if (gd.b() - f92322g > 20000) {
            this.f92329b.clear();
        }
        f92320e = gd.b();
        if (this.f92329b.isEmpty()) {
            f92322g = gd.b();
            List<ei> listS = s();
            if (listS != null) {
                this.f92329b.addAll(listS);
                z11 = true;
            }
        }
        d(z11);
    }

    public final void c(boolean z10) {
        g();
        this.f92329b.clear();
        this.f92342t.a(z10);
    }

    public final void a(boolean z10) {
        Context context = this.f92331i;
        if (!fu.n() || !this.f92336n || this.f92328a == null || context == null || !z10 || gd.c() <= 17) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            if (((Integer) fz.a("android.provider.Settings$Global", "getInt", new Object[]{contentResolver, "wifi_scan_always_enabled"}, (Class<?>[]) new Class[]{ContentResolver.class, String.class})).intValue() == 0) {
                fz.a("android.provider.Settings$Global", "putInt", new Object[]{contentResolver, "wifi_scan_always_enabled", 1}, (Class<?>[]) new Class[]{ContentResolver.class, String.class, Integer.TYPE});
            }
        } catch (Throwable th) {
            fv.a(th, "WifiManagerWrapper", "enableWifiAlwaysScan");
        }
    }

    public final void a(boolean z10, boolean z11, boolean z12, long j10) {
        this.f92334l = z10;
        this.f92335m = z11;
        this.f92336n = z12;
        if (j10 < 10000) {
            this.D = 10000L;
        } else {
            this.D = j10;
        }
    }

    private static boolean a(int i10) {
        int iCalculateSignalLevel = 20;
        try {
            iCalculateSignalLevel = WifiManager.calculateSignalLevel(i10, 20);
        } catch (ArithmeticException e10) {
            fv.a(e10, "Aps", "wifiSigFine");
        }
        return iCalculateSignalLevel > 0;
    }

    public final boolean a(ConnectivityManager connectivityManager) {
        try {
            if (gd.a(connectivityManager.getActiveNetworkInfo()) == 1) {
                return a(n());
            }
            return false;
        } catch (Throwable th) {
            fv.a(th, "WifiManagerWrapper", "wifiAccess");
            return false;
        }
    }

    public static boolean a(fi fiVar) {
        if (fiVar == null) {
            return false;
        }
        return fiVar.d();
    }
}