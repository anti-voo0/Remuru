package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.col.s.b2;
import com.amap.api.col.s.q0;
import com.amap.api.col.s.y1;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AuthConfigManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l0 {
    private static volatile boolean C = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f71205a = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Context f71211g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile boolean f71212h = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f71206b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f71207c = "6";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f71208d = "4";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f71209e = "9";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f71210f = "8";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Vector<f> f71213i = new Vector<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Map<String, Integer> f71214j = new HashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f71215k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static long f71216l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile boolean f71217m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, Long> f71218n = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, Long> f71219o = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, e> f71220p = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static boolean f71221q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f71222r = 5000;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f71223s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f71224t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static int f71225u = 3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f71226v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f71227w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static int f71228x = 3;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static boolean f71229y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static ConcurrentHashMap<String, Boolean> f71230z = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Boolean> A = new ConcurrentHashMap<>();
    private static ArrayList<y1.a> B = new ArrayList<>();
    private static Queue<y1.c> D = new LinkedList();

    /* JADX INFO: compiled from: AuthConfigManager.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f71231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f71232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f71233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f71234d;

        a(String str, String str2, String str3, String str4) {
            this.f71231a = str;
            this.f71232b = str2;
            this.f71233c = str3;
            this.f71234d = str4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar = (e) l0.f71220p.get(this.f71231a);
            if (eVar == null) {
                return;
            }
            b bVar = eVar.f71255c;
            c cVarA = l0.a(l0.f71211g, eVar.f71253a, eVar.f71254b, this.f71232b, this.f71233c, this.f71234d);
            if (bVar != null) {
                bVar.a(cVarA);
            }
        }
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    public interface b {
        void a(c cVar);
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Deprecated
        public JSONObject f71235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public JSONObject f71236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f71237c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f71238d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f71239e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public JSONObject f71240f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public a f71241g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public b f71242h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f71243i;

        /* JADX INFO: compiled from: AuthConfigManager.java */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f71244a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f71245b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public JSONObject f71246c;
        }

        /* JADX INFO: compiled from: AuthConfigManager.java */
        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f71247a;
        }
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    static class d extends w1 {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f71248o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Map<String, String> f71249p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private String f71250q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private String f71251r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private String f71252s;

        d(Context context, t0 t0Var, String str, String str2, String str3, String str4) {
            super(context, t0Var);
            this.f71248o = str;
            this.f71249p = null;
            this.f71250q = str2;
            this.f71251r = str3;
            this.f71252s = str4;
            g(b2.c.HTTPS);
            e(b2.a.FIX);
        }

        private static String L(String str, String str2) {
            try {
                return !TextUtils.isEmpty(str2) ? Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString() : str;
            } catch (Throwable unused) {
                return str;
            }
        }

        @Override // com.amap.api.col.s.w1
        public final byte[] E() {
            String strU = o0.U(this.f71520m);
            if (!TextUtils.isEmpty(strU)) {
                strU = s0.a(new StringBuilder(strU).reverse().toString());
            }
            HashMap map = new HashMap();
            map.put("authkey", TextUtils.isEmpty(this.f71248o) ? "" : this.f71248o);
            map.put("plattype", "android");
            map.put("product", this.f71521n.d());
            map.put("version", this.f71521n.e());
            map.put("output", "json");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Build.VERSION.SDK_INT);
            map.put("androidversion", sb2.toString());
            map.put("deviceId", strU);
            map.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map2 = this.f71249p;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(this.f71249p);
            }
            map.put("abitype", u0.d(this.f71520m));
            map.put("ext", this.f71521n.g());
            return u0.p(u0.f(map));
        }

        @Override // com.amap.api.col.s.w1
        protected final String F() {
            return "3.0";
        }

        @Override // com.amap.api.col.s.r0, com.amap.api.col.s.b2
        public final String a() {
            return L("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.f71251r);
        }

        @Override // com.amap.api.col.s.b2
        public final Map<String, String> o() {
            if (TextUtils.isEmpty(this.f71252s)) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("host", this.f71252s);
            return map;
        }

        @Override // com.amap.api.col.s.b2
        public final String q() {
            return L("https://restsdk.amap.com/v3/iasdkauth", this.f71250q);
        }

        @Override // com.amap.api.col.s.b2
        protected final String r() {
            return !TextUtils.isEmpty(this.f71252s) ? this.f71252s : "";
        }
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        t0 f71253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f71254b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        b f71255c;

        private e() {
        }

        /* synthetic */ e(byte b10) {
            this();
        }
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f71256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f71257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AtomicInteger f71258c;

        public f(String str, String str2, int i10) {
            this.f71256a = str;
            this.f71257b = str2;
            this.f71258c = new AtomicInteger(i10);
        }

        public static f d(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new f(jSONObject.optString("a"), jSONObject.optString("f"), jSONObject.optInt("h"));
            } catch (Throwable unused) {
                return null;
            }
        }

        public final int a() {
            AtomicInteger atomicInteger = this.f71258c;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        public final void c(String str) {
            this.f71257b = str;
        }

        public final String e() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("a", this.f71256a);
                jSONObject.put("f", this.f71257b);
                jSONObject.put("h", this.f71258c.get());
                return jSONObject.toString();
            } catch (Throwable unused) {
                return "";
            }
        }
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static boolean f71259a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static boolean f71260b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static boolean f71261c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static int f71262d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static boolean f71263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static int f71264f;
    }

    public static synchronized void A(String str, boolean z10) {
        l(str, z10, null, null, null);
    }

    public static boolean B() {
        Integer num;
        Context context = f71211g;
        if (context == null) {
            return false;
        }
        String strT = o0.T(context);
        return (TextUtils.isEmpty(strT) || (num = f71214j.get(strT.toUpperCase())) == null || num.intValue() < 2) ? false : true;
    }

    public static synchronized long C(String str) {
        try {
            if (f71218n == null) {
                f71218n = new ConcurrentHashMap<>(8);
            }
            if (f71218n.containsKey(str)) {
                return f71218n.get(str).longValue();
            }
        } finally {
        }
        return 0L;
    }

    public static void D() {
        try {
            f fVarB = b(f71211g, "IPV6_CONFIG_NAME", "open_common");
            String strC = u0.c(System.currentTimeMillis(), "yyyyMMdd");
            if (!strC.equals(fVarB.f71257b)) {
                fVarB.c(strC);
                fVarB.f71258c.set(0);
            }
            fVarB.f71258c.incrementAndGet();
            h(f71211g, "IPV6_CONFIG_NAME", "open_common", fVarB);
        } catch (Throwable unused) {
        }
    }

    private static void E(Context context) {
        if (context == null) {
            return;
        }
        f71223s = k1.k(context, "open_common", "a13", true);
        f71226v = k1.k(context, "open_common", "a6", true);
        f71224t = k1.k(context, "open_common", "a7", false);
        f71222r = k1.a(context, "open_common", "a8", 5000);
        f71225u = k1.a(context, "open_common", "a9", 3);
        f71227w = k1.k(context, "open_common", "a10", false);
        f71228x = k1.a(context, "open_common", "a11", 3);
        f71229y = k1.k(context, "open_common", "a12", false);
    }

    public static void F(y1.c cVar) {
        if (cVar != null && f71229y) {
            synchronized (D) {
                D.offer(cVar);
            }
        }
    }

    public static void G() {
        if (f71217m) {
            return;
        }
        try {
            Context context = f71211g;
            if (context == null) {
                return;
            }
            f71217m = true;
            q0.a.f71389a.c(context);
            w(context);
            E(context);
            g.f71259a = k1.k(context, "open_common", "ucf", g.f71259a);
            g.f71260b = k1.k(context, "open_common", "fsv2", g.f71260b);
            g.f71261c = k1.k(context, "open_common", "usc", g.f71261c);
            g.f71262d = k1.a(context, "open_common", "umv", g.f71262d);
            g.f71263e = k1.k(context, "open_common", "ust", g.f71263e);
            g.f71264f = k1.a(context, "open_common", "ustv", g.f71264f);
        } catch (Throwable unused) {
        }
    }

    private static void H(Context context) {
        try {
            if (f71221q) {
                return;
            }
            e1.f71012e = k1.k(context, "open_common", "a4", true);
            e1.f71013f = k1.k(context, "open_common", "a5", true);
            f71221q = true;
        } catch (Throwable unused) {
        }
    }

    public static boolean I(String str) {
        f fVarB;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (f71223s && f71230z.get(str) == null) {
                Context context = f71211g;
                if (context == null || (fVarB = b(context, v(str, "a14"), "open_common")) == null) {
                    return true;
                }
                if (fVarB.a() < f71225u) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static y1.a J() {
        if (C) {
            return null;
        }
        synchronized (B) {
            try {
                if (C) {
                    return null;
                }
                Collections.sort(B);
                if (B.size() <= 0) {
                    return null;
                }
                y1.a aVarClone = B.get(0).clone();
                C = true;
                return aVarClone;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean K(String str) {
        f fVarB;
        try {
            if (!TextUtils.isEmpty(str) && f71227w && A.get(str) == null) {
                Context context = f71211g;
                if (context == null || (fVarB = b(context, v(str, "a15"), "open_common")) == null) {
                    return true;
                }
                if (fVarB.a() < f71228x) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static y1.c L() {
        synchronized (D) {
            try {
                y1.c cVarPoll = D.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static c a(Context context, t0 t0Var, String str, String str2, String str3, String str4) {
        return u(context, t0Var, str, str2, str3, str4);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static synchronized f b(Context context, String str, String str2) {
        f fVar;
        if (!TextUtils.isEmpty(str)) {
            for (int i10 = 0; i10 < f71213i.size(); i10++) {
                fVar = f71213i.get(i10);
                if (fVar != null && str.equals(fVar.f71256a)) {
                    break;
                }
            }
            fVar = null;
            if (fVar == null) {
                return fVar;
            }
            if (context == null) {
                return null;
            }
            f fVarD = f.d(k1.o(context, str2, str, ""));
            String strC = u0.c(System.currentTimeMillis(), "yyyyMMdd");
            if (fVarD == null) {
                fVarD = new f(str, strC, 0);
            }
            if (!strC.equals(fVarD.f71257b)) {
                fVarD.c(strC);
                fVarD.f71258c.set(0);
            }
            f71213i.add(fVarD);
            return fVarD;
        }
        fVar = null;
        if (fVar == null) {
        }
    }

    public static void c(Context context) {
        if (context != null) {
            f71211g = context.getApplicationContext();
        }
    }

    private static void d(Context context, t0 t0Var, String str) {
        HashMap mapA = b0.a("amap_sdk_auth_fail", "1", "amap_sdk_auth_fail_type", str);
        mapA.put("amap_sdk_name", t0Var.d());
        mapA.put("amap_sdk_version", t0Var.f());
        String string = new JSONObject(mapA).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            i2 i2Var = new i2(context, "core", "2.0", "O001");
            i2Var.a(string);
            j2.d(i2Var, context);
        } catch (bh unused) {
        }
    }

    public static synchronized void e(Context context, t0 t0Var, String str, b bVar) {
        if (context == null || t0Var == null) {
            return;
        }
        try {
            if (f71211g == null) {
                f71211g = context.getApplicationContext();
            }
            String strD = t0Var.d();
            if (TextUtils.isEmpty(strD)) {
                return;
            }
            i(t0Var);
            if (f71220p == null) {
                f71220p = new ConcurrentHashMap<>(8);
            }
            if (f71219o == null) {
                f71219o = new ConcurrentHashMap<>(8);
            }
            if (f71218n == null) {
                f71218n = new ConcurrentHashMap<>(8);
            }
            if (!f71220p.containsKey(strD)) {
                e eVar = new e((byte) 0);
                eVar.f71253a = t0Var;
                eVar.f71254b = str;
                eVar.f71255c = bVar;
                f71220p.put(strD, eVar);
                f71218n.put(strD, Long.valueOf(k1.n(f71211g, "open_common", strD)));
                H(f71211g);
            }
        } catch (Throwable th) {
            f1.e(th, "at", "rglc");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0202 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void f(Context context, t0 t0Var, String str, c cVar, JSONObject jSONObject) throws JSONException {
        String str2;
        String str3;
        String str4;
        boolean zS;
        Context context2;
        boolean z10;
        int i10;
        String[] strArr;
        c.a aVar = new c.a();
        aVar.f71244a = false;
        aVar.f71245b = false;
        cVar.f71241g = aVar;
        try {
            String[] strArrSplit = str.split(";");
            if (strArrSplit != null && strArrSplit.length > 0) {
                int length = strArrSplit.length;
                int i11 = 0;
                while (i11 < length) {
                    String str5 = strArrSplit[i11];
                    if (jSONObject.has(str5)) {
                        strArr = strArrSplit;
                        cVar.f71240f.putOpt(str5, jSONObject.get(str5));
                    } else {
                        strArr = strArrSplit;
                    }
                    i11++;
                    strArrSplit = strArr;
                }
            }
        } catch (Throwable th) {
            f1.e(th, "at", "co");
        }
        if (u0.n(jSONObject, "16H")) {
            try {
                cVar.f71243i = s(jSONObject.getJSONObject("16H").optString("able"), false);
            } catch (Throwable th2) {
                f1.e(th2, "AuthConfigManager", "load 16H");
            }
        }
        if (u0.n(jSONObject, "11K")) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("11K");
                aVar.f71244a = s(jSONObject2.getString("able"), false);
                if (jSONObject2.has("off")) {
                    aVar.f71246c = jSONObject2.getJSONObject("off");
                }
            } catch (Throwable th3) {
                f1.e(th3, "AuthConfigManager", "load 11K");
            }
        }
        if (u0.n(jSONObject, "145")) {
            try {
                cVar.f71235a = jSONObject.getJSONObject("145");
            } catch (Throwable th4) {
                f1.e(th4, "AuthConfigManager", "load 145");
            }
        }
        if (u0.n(jSONObject, "14D")) {
            try {
                cVar.f71236b = jSONObject.getJSONObject("14D");
            } catch (Throwable th5) {
                f1.e(th5, "AuthConfigManager", "load 14D");
            }
        }
        if (u0.n(jSONObject, "151")) {
            try {
                JSONObject jSONObject3 = jSONObject.getJSONObject("151");
                c.b bVar = new c.b();
                if (jSONObject3 != null) {
                    bVar.f71247a = s(jSONObject3.optString("able"), false);
                }
                cVar.f71242h = bVar;
            } catch (Throwable th6) {
                f1.e(th6, "AuthConfigManager", "load 151");
            }
        }
        if (u0.n(jSONObject, "17S")) {
            try {
                JSONObject jSONObject4 = jSONObject.getJSONObject("17S");
                if (jSONObject4 != null && (zS = s(jSONObject4.optString("able"), false)) != f71212h) {
                    f71212h = zS;
                    if (context != null) {
                        SharedPreferences.Editor editorB = k1.b(context, "open_common");
                        k1.j(editorB, "a2", zS);
                        k1.e(editorB);
                    }
                }
                if (jSONObject4 != null) {
                    boolean zS2 = s(jSONObject4.optString("static_enable"), true);
                    boolean zS3 = s(jSONObject4.optString("static_ip_direct_enable"), false);
                    int iOptInt = jSONObject4.optInt("static_timeout", 5) * 1000;
                    int iOptInt2 = jSONObject4.optInt("static_retry", 3);
                    str2 = "ustv";
                    try {
                        boolean zS4 = s(jSONObject4.optString("bgp_enable"), true);
                        str3 = "ust";
                        try {
                            boolean zS5 = s(jSONObject4.optString("bgp_ip_direct_enable"), false);
                            str4 = "umv";
                            try {
                                int iOptInt3 = jSONObject4.optInt("bgp_retry", 3);
                                boolean zS6 = s(jSONObject4.optString("perf_data_upload_enable"), false);
                                if (zS2 != f71223s || zS3 != f71224t || iOptInt != f71222r || iOptInt2 != f71225u || zS4 != f71226v || zS5 != f71227w || iOptInt3 != f71228x || zS6 != f71229y) {
                                    f71223s = zS2;
                                    f71224t = zS3;
                                    f71222r = iOptInt;
                                    f71225u = iOptInt2;
                                    f71226v = zS4;
                                    f71227w = zS5;
                                    f71228x = iOptInt3;
                                    f71229y = zS6;
                                    if (context != null) {
                                        SharedPreferences.Editor editorB2 = k1.b(context, "open_common");
                                        k1.j(editorB2, "a13", zS2);
                                        k1.j(editorB2, "a6", zS4);
                                        k1.j(editorB2, "a7", zS3);
                                        k1.g(editorB2, "a8", iOptInt);
                                        k1.g(editorB2, "a9", iOptInt2);
                                        k1.j(editorB2, "a10", zS5);
                                        k1.g(editorB2, "a11", iOptInt3);
                                        k1.j(editorB2, "a12", zS6);
                                        k1.e(editorB2);
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                f1.e(th, "AuthConfigManager", "load 17S");
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            str4 = "umv";
                            f1.e(th, "AuthConfigManager", "load 17S");
                            if (u0.n(jSONObject, "15K")) {
                            }
                            if (u0.n(jSONObject, "183")) {
                            }
                            if (u0.n(jSONObject, "17I")) {
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str3 = "ust";
                        str4 = "umv";
                        f1.e(th, "AuthConfigManager", "load 17S");
                        if (u0.n(jSONObject, "15K")) {
                        }
                        if (u0.n(jSONObject, "183")) {
                        }
                        if (u0.n(jSONObject, "17I")) {
                        }
                    }
                } else {
                    str2 = "ustv";
                    str3 = "ust";
                    str4 = "umv";
                }
            } catch (Throwable th10) {
                th = th10;
                str2 = "ustv";
            }
        }
        if (u0.n(jSONObject, "15K")) {
            try {
                JSONObject jSONObject5 = jSONObject.getJSONObject("15K");
                if (jSONObject5 != null) {
                    boolean zS7 = s(jSONObject5.optString("ucf"), g.f71259a);
                    boolean zS8 = s(jSONObject5.optString("fsv2"), g.f71260b);
                    boolean zS9 = s(jSONObject5.optString("usc"), g.f71261c);
                    String str6 = str4;
                    int iOptInt4 = jSONObject5.optInt(str6, g.f71262d);
                    String str7 = str3;
                    boolean zS10 = s(jSONObject5.optString(str7), g.f71263e);
                    String str8 = str2;
                    int iOptInt5 = jSONObject5.optInt(str8, g.f71264f);
                    if (zS7 == g.f71259a && zS8 == g.f71260b && zS9 == g.f71261c && iOptInt4 == (i10 = g.f71262d)) {
                        z10 = zS7;
                        if (zS10 == g.f71263e && iOptInt5 == i10) {
                            context2 = context;
                        }
                    } else {
                        z10 = zS7;
                    }
                    g.f71259a = z10;
                    g.f71260b = zS8;
                    g.f71261c = zS9;
                    g.f71262d = iOptInt4;
                    g.f71263e = zS10;
                    g.f71264f = iOptInt5;
                    context2 = context;
                    try {
                        SharedPreferences.Editor editorB3 = k1.b(context2, "open_common");
                        k1.j(editorB3, "ucf", g.f71259a);
                        k1.j(editorB3, "fsv2", g.f71260b);
                        k1.j(editorB3, "usc", g.f71261c);
                        k1.g(editorB3, str6, g.f71262d);
                        k1.j(editorB3, str7, g.f71263e);
                        k1.g(editorB3, str8, g.f71264f);
                        k1.e(editorB3);
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th11) {
                context2 = context;
                f1.e(th11, "AuthConfigManager", "load 15K");
            }
        }
        if (u0.n(jSONObject, "183")) {
            try {
                x1.c(t0Var, jSONObject.getJSONObject("183"));
            } catch (Throwable th12) {
                f1.e(th12, "AuthConfigManager", "load 183");
            }
        }
        if (u0.n(jSONObject, "17I")) {
            try {
                JSONObject jSONObject6 = jSONObject.getJSONObject("17I");
                boolean zS11 = s(jSONObject6.optString("na"), false);
                boolean zS12 = s(jSONObject6.optString("aa"), false);
                e1.f71012e = zS11;
                e1.f71013f = zS12;
                SharedPreferences.Editor editorB4 = k1.b(context2, "open_common");
                k1.j(editorB4, "a4", zS11);
                k1.j(editorB4, "a5", zS12);
                k1.e(editorB4);
            } catch (Throwable th13) {
                f1.e(th13, "AuthConfigManager", "load 17I");
            }
        }
    }

    private static void g(Context context, t0 t0Var, Throwable th) {
        d(context, t0Var, th.getMessage());
    }

    private static void h(Context context, String str, String str2, f fVar) {
        if (fVar == null || TextUtils.isEmpty(fVar.f71256a)) {
            return;
        }
        String strE = fVar.e();
        if (TextUtils.isEmpty(strE) || context == null) {
            return;
        }
        SharedPreferences.Editor editorB = k1.b(context, str2);
        editorB.putString(str, strE);
        k1.e(editorB);
    }

    private static void i(t0 t0Var) {
        if (t0Var != null) {
            try {
                if (TextUtils.isEmpty(t0Var.d())) {
                    return;
                }
                String strF = t0Var.f();
                if (TextUtils.isEmpty(strF)) {
                    strF = t0Var.e();
                }
                if (TextUtils.isEmpty(strF)) {
                    return;
                }
                e1.b(t0Var.d(), strF);
            } catch (Throwable unused) {
            }
        }
    }

    public static void j(y1.c cVar) {
        if (cVar == null || f71211g == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("serverip", cVar.f71602c);
        map.put("hostname", cVar.f71604e);
        map.put("path", cVar.f71603d);
        map.put("csid", cVar.f71600a);
        map.put("degrade", String.valueOf(cVar.f71601b.a()));
        map.put("errorcode", String.valueOf(cVar.f71612m));
        map.put("errorsubcode", String.valueOf(cVar.f71613n));
        map.put("connecttime", String.valueOf(cVar.f71607h));
        map.put("writetime", String.valueOf(cVar.f71608i));
        map.put("readtime", String.valueOf(cVar.f71609j));
        map.put("datasize", String.valueOf(cVar.f71611l));
        map.put("totaltime", String.valueOf(cVar.f71605f));
        String string = new JSONObject(map).toString();
        "--埋点--".concat(String.valueOf(string));
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            i2 i2Var = new i2(f71211g, "core", "2.0", "O008");
            i2Var.a(string);
            j2.d(i2Var, f71211g);
        } catch (bh unused) {
        }
    }

    private static void k(String str, String str2) {
        f fVarB = b(f71211g, str, str2);
        String strC = u0.c(System.currentTimeMillis(), "yyyyMMdd");
        if (!strC.equals(fVarB.f71257b)) {
            fVarB.c(strC);
            fVarB.f71258c.set(0);
        }
        fVarB.f71258c.incrementAndGet();
        h(f71211g, str, str2, fVarB);
    }

    public static synchronized void l(String str, boolean z10, String str2, String str3, String str4) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (f71219o == null) {
                f71219o = new ConcurrentHashMap<>(8);
            }
            f71219o.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            if (f71220p == null) {
                return;
            }
            if (f71220p.containsKey(str)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (z10) {
                    x1.j(true, str);
                }
                i1.n().submit(new a(str, str2, str3, str4));
            }
        } catch (Throwable th) {
            f1.e(th, "at", "lca");
        }
    }

    public static void m(String str, boolean z10, boolean z11, boolean z12) {
        if (TextUtils.isEmpty(str) || f71211g == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("downLevel", String.valueOf(z10));
        map.put("ant", o0.R(f71211g) == 0 ? "0" : "1");
        if (z12) {
            map.put("type", z10 ? f71209e : f71210f);
        } else {
            map.put("type", z10 ? f71207c : f71208d);
        }
        map.put("status", z11 ? "0" : "1");
        String string = new JSONObject(map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            i2 i2Var = new i2(f71211g, "core", "2.0", "O002");
            i2Var.a(string);
            j2.d(i2Var, f71211g);
        } catch (bh unused) {
        }
    }

    public static void n(boolean z10, y1.a aVar) {
        if (!C || aVar == null) {
            return;
        }
        synchronized (B) {
            if (z10) {
                try {
                    Iterator<y1.a> it = B.iterator();
                    while (it.hasNext()) {
                        y1.a next = it.next();
                        if (next.f71589b.equals(aVar.f71589b) && next.f71592e.equals(aVar.f71592e) && next.f71593f == aVar.f71593f) {
                            if (next.f71597j == aVar.f71597j) {
                                it.remove();
                            } else {
                                next.f71597j.set(next.f71597j.get() - aVar.f71597j.get());
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i10 = 0;
            C = false;
            ArrayList<y1.a> arrayList = B;
            int size = arrayList.size();
            while (i10 < size) {
                y1.a aVar2 = arrayList.get(i10);
                i10++;
                y1.a aVar3 = aVar2;
                String str = aVar3.f71592e;
                Objects.toString(aVar3.f71597j);
            }
        }
    }

    public static void o(boolean z10, String str) {
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            if (f71223s || z10) {
                if ((f71227w || !z10) && !TextUtils.isEmpty(str)) {
                    if (z10) {
                        if (A.get(str) != null) {
                            return;
                        }
                        A.put(str, Boolean.TRUE);
                        k(v(str, "a15"), "open_common");
                        return;
                    }
                    if (f71230z.get(str) != null) {
                        return;
                    }
                    f71230z.put(str, Boolean.TRUE);
                    k(v(str, "a14"), "open_common");
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:5:0x0008, B:7:0x0014, B:9:0x001a, B:11:0x0022, B:16:0x0035, B:18:0x003b, B:22:0x004d, B:24:0x0067, B:26:0x0079, B:27:0x0086, B:29:0x008c, B:31:0x009a, B:33:0x00a2, B:34:0x00a5, B:36:0x00a9, B:38:0x00b1, B:40:0x00c1, B:43:0x00c8, B:45:0x00d0, B:47:0x00de, B:49:0x00e6, B:19:0x003e), top: B:74:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean p() {
        Integer num;
        int size;
        int i10;
        f fVarB;
        Context context = f71211g;
        if (context != null) {
            try {
            } catch (Throwable th) {
                f1.e(th, "at", "ipstack");
            }
            if (context != null) {
                String strT = o0.T(context);
                if (TextUtils.isEmpty(f71215k) || TextUtils.isEmpty(strT) || !f71215k.equals(strT) || System.currentTimeMillis() - f71216l >= 60000) {
                    if (!TextUtils.isEmpty(strT)) {
                        f71215k = strT;
                    }
                    f71216l = System.currentTimeMillis();
                    f71214j.clear();
                    ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
                    size = list.size();
                    i10 = 0;
                    while (i10 < size) {
                        Object obj = list.get(i10);
                        i10++;
                        NetworkInterface networkInterface = (NetworkInterface) obj;
                        if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                            String displayName = networkInterface.getDisplayName();
                            Iterator<InterfaceAddress> it = networkInterface.getInterfaceAddresses().iterator();
                            int i11 = 0;
                            while (it.hasNext()) {
                                InetAddress address = it.next().getAddress();
                                if (address instanceof Inet6Address) {
                                    if (!t((Inet6Address) address)) {
                                        i11 |= 2;
                                    }
                                } else if (address instanceof Inet4Address) {
                                    Inet4Address inet4Address = (Inet4Address) address;
                                    if (!t(inet4Address) && !inet4Address.getHostAddress().startsWith(u0.u("FMTkyLjE2OC40My4"))) {
                                        i11 |= 1;
                                    }
                                }
                            }
                            if (i11 != 0) {
                                if (displayName != null && displayName.startsWith("wlan")) {
                                    f71214j.put("WIFI", Integer.valueOf(i11));
                                } else if (displayName != null && displayName.startsWith("rmnet")) {
                                    f71214j.put("MOBILE", Integer.valueOf(i11));
                                }
                            }
                        }
                    }
                    if (!B()) {
                        return false;
                    }
                    Context context2 = f71211g;
                    if (context2 != null) {
                        String strT2 = o0.T(context2);
                        if (!TextUtils.isEmpty(strT2) && (num = f71214j.get(strT2.toUpperCase())) != null && num.intValue() == 2) {
                            return true;
                        }
                    }
                } else if (!B()) {
                }
            } else {
                if (System.currentTimeMillis() - f71216l >= 10000) {
                    f71216l = System.currentTimeMillis();
                    f71214j.clear();
                    ArrayList list2 = Collections.list(NetworkInterface.getNetworkInterfaces());
                    size = list2.size();
                    i10 = 0;
                    while (i10 < size) {
                    }
                }
                if (!B()) {
                }
            }
        }
        return f71212h && (fVarB = b(f71211g, "IPV6_CONFIG_NAME", "open_common")) != null && fVarB.a() < 5;
    }

    public static synchronized boolean q(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (f71220p == null) {
                return false;
            }
            if (f71219o == null) {
                f71219o = new ConcurrentHashMap<>(8);
            }
            if (f71220p.containsKey(str) && !f71219o.containsKey(str)) {
                f71219o.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                return true;
            }
        } finally {
        }
        return false;
    }

    public static synchronized boolean r(String str, long j10) {
        boolean z10 = false;
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (j10 > C(str)) {
                if (SystemClock.elapsedRealtime() - ((f71219o == null || !f71219o.containsKey(str)) ? 0L : f71219o.get(str).longValue()) > 30000) {
                    z10 = true;
                }
            }
        } catch (Throwable unused) {
        }
        return z10;
    }

    public static boolean s(String str, boolean z10) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = URLDecoder.decode(str).split("/");
                return strArrSplit[strArrSplit.length - 1].charAt(4) % 2 == 1;
            }
        } catch (Throwable unused) {
        }
        return z10;
    }

    private static boolean t(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:105|(1:107)(8:(8:113|(1:115)|116|(1:118)|119|(1:121)|122|(1:124))|109|148|126|(1:128)|132|134|(5:136|151|137|(1:139)(1:140)|150))|108|109|148|126|(0)|132|134|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0246, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x024b, code lost:
    
        com.amap.api.col.s.f1.e(r0, "at", "lc");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x023f A[Catch: all -> 0x0246, TRY_LEAVE, TryCatch #14 {all -> 0x0246, blocks: (B:126:0x0239, B:128:0x023f), top: B:148:0x0239, outer: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0255 A[Catch: all -> 0x01f5, TRY_LEAVE, TryCatch #9 {all -> 0x01f5, blocks: (B:103:0x01dc, B:105:0x01e7, B:107:0x01ee, B:134:0x024f, B:136:0x0255, B:133:0x024b, B:115:0x0200, B:116:0x0204, B:118:0x0212, B:119:0x0218, B:121:0x0220, B:122:0x0224, B:124:0x0234, B:126:0x0239, B:128:0x023f), top: B:147:0x01dc, inners: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c5  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v28 */
    /* JADX WARN: Type inference failed for: r17v29 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v30 */
    /* JADX WARN: Type inference failed for: r17v31 */
    /* JADX WARN: Type inference failed for: r17v32 */
    /* JADX WARN: Type inference failed for: r17v33 */
    /* JADX WARN: Type inference failed for: r17v34 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static c u(Context context, t0 t0Var, String str, String str2, String str3, String str4) {
        t0 t0Var2;
        String str5;
        ?? IsEmpty;
        String string;
        c2 c2VarD;
        byte[] bArr;
        ?? r17;
        Context context2;
        t0 t0Var3;
        ?? r22;
        String str6;
        Map map;
        List list;
        c cVar = new c();
        cVar.f71240f = new JSONObject();
        if (context != null) {
            f71211g = context.getApplicationContext();
        }
        G();
        Context context3 = null;
        String strG = null;
        try {
            i(t0Var);
            new v1();
            IsEmpty = TextUtils.isEmpty(str);
            try {
                if (IsEmpty == 0) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            sb2.append(str);
                            sb2.append(";15K;16H;17I;17S;183");
                            string = sb2.toString();
                        } catch (bh e10) {
                            e = e10;
                            throw e;
                        } catch (Throwable unused) {
                            throw new bh("未知的错误");
                        }
                    } catch (bh e11) {
                        e = e11;
                    } catch (Throwable unused2) {
                    }
                } else {
                    string = str;
                }
                try {
                    H(context);
                    str5 = "result";
                    context3 = context;
                    try {
                        t0Var2 = t0Var;
                        try {
                            c2VarD = v1.d(new d(context3, t0Var, string, str2, str3, str4));
                        } catch (bh e12) {
                            e = e12;
                            throw e;
                        } catch (Throwable unused3) {
                            throw new bh("未知的错误");
                        }
                    } catch (bh e13) {
                        e = e13;
                    } catch (Throwable unused4) {
                    }
                } catch (bh e14) {
                    e = e14;
                } catch (Throwable unused5) {
                }
            } catch (bh e15) {
                e = e15;
                string = str;
                c2VarD = null;
                bArr = null;
                cVar.f71237c = e.a();
                d(context3, t0Var2, e.a());
                i1.h(t0Var2, "/v3/iasdkauth", e);
                r17 = IsEmpty;
                String str7 = string;
                if (bArr != null) {
                }
                return cVar;
            } catch (IllegalBlockSizeException e16) {
                e = e16;
                string = str;
                c2VarD = null;
                bArr = null;
                d(context3, t0Var2, e.getMessage());
                r17 = IsEmpty;
                String str72 = string;
                if (bArr != null) {
                }
                return cVar;
            } catch (Throwable th) {
                th = th;
                string = str;
                c2VarD = null;
                bArr = null;
                i1.o(th, "at", "lc");
                d(context3, t0Var2, th.getMessage());
                r17 = IsEmpty;
                String str722 = string;
                if (bArr != null) {
                }
                return cVar;
            }
        } catch (bh e17) {
            e = e17;
            context3 = context;
            t0Var2 = t0Var;
            str5 = "result";
            IsEmpty = "ver";
        } catch (IllegalBlockSizeException e18) {
            e = e18;
            context3 = context;
            t0Var2 = t0Var;
            str5 = "result";
            IsEmpty = "ver";
        } catch (Throwable th2) {
            th = th2;
            context3 = context;
            t0Var2 = t0Var;
            str5 = "result";
            IsEmpty = "ver";
        }
        if (IsEmpty == 0) {
            try {
                bArr = c2VarD.f70961a;
                try {
                    map = c2VarD.f70962b;
                } catch (Throwable th3) {
                    th = th3;
                    IsEmpty = "ver";
                }
            } catch (bh e19) {
                e = e19;
                IsEmpty = "ver";
                bArr = null;
            } catch (IllegalBlockSizeException e20) {
                e = e20;
                IsEmpty = "ver";
                bArr = null;
            } catch (Throwable th4) {
                th = th4;
                IsEmpty = "ver";
                bArr = null;
            }
            if (map == null || !map.containsKey("lct") || (list = (List) map.get("lct")) == null || list.size() <= 0) {
                IsEmpty = "ver";
                byte[] bArr2 = new byte[16];
                byte[] bArr3 = new byte[bArr.length - 16];
                System.arraycopy(bArr, 0, bArr2, 0, 16);
                System.arraycopy(bArr, 16, bArr3, 0, bArr.length - 16);
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, u0.u("EQUVT"));
                Cipher cipher = Cipher.getInstance(u0.u("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
                cipher.init(2, secretKeySpec, new IvParameterSpec(u0.v()));
                strG = u0.g(cipher.doFinal(bArr3));
                r17 = IsEmpty;
                String str7222 = string;
                if (bArr != null) {
                    if (TextUtils.isEmpty(strG)) {
                        strG = u0.g(bArr);
                    }
                    String str8 = strG;
                    if (TextUtils.isEmpty(str8)) {
                        d(context3, t0Var2, "result is null");
                    }
                    try {
                        ?? jSONObject = new JSONObject(str8);
                        if (jSONObject.has("status")) {
                            int i10 = jSONObject.getInt("status");
                            if (i10 == 1) {
                                f71205a = 1;
                            } else {
                                if (i10 == 0) {
                                    String str9 = "authcsid";
                                    String str10 = "authgsid";
                                    if (c2VarD != null) {
                                        str9 = c2VarD.f70963c;
                                        str10 = c2VarD.f70964d;
                                    }
                                    String str11 = str9;
                                    u0.j(context3, str11, str10, jSONObject);
                                    f71205a = 0;
                                    if (jSONObject.has("info")) {
                                        f71206b = jSONObject.getString("info");
                                    }
                                    context2 = context3;
                                    t0Var3 = t0Var;
                                    i1.j(t0Var3, "/v3/iasdkauth", f71206b, str10, str11, jSONObject.has("infocode") ? jSONObject.getString("infocode") : "");
                                    if (f71205a == 0) {
                                        cVar.f71237c = f71206b;
                                    }
                                }
                                r22 = r17;
                                if (jSONObject.has(r22)) {
                                    cVar.f71238d = jSONObject.getInt(r22);
                                }
                                str6 = str5;
                                if (u0.n(jSONObject, str6)) {
                                    JSONObject jSONObject2 = jSONObject.getJSONObject(str6);
                                    f(context2, t0Var3, str7222, cVar, jSONObject2);
                                    try {
                                        JSONObject jSONObject3 = jSONObject2.getJSONObject("15K");
                                        boolean zS = s(jSONObject3.optString("isTargetAble"), false);
                                        if (s(jSONObject3.optString("able"), false)) {
                                            q0.a.f71389a.d(context2, zS);
                                        } else {
                                            q0 q0Var = q0.a.f71389a;
                                            q0.f(context2);
                                        }
                                    } catch (Throwable unused6) {
                                    }
                                }
                            }
                            context2 = context3;
                            t0Var3 = t0Var2;
                            r22 = r17;
                            if (jSONObject.has(r22)) {
                            }
                            str6 = str5;
                            if (u0.n(jSONObject, str6)) {
                            }
                        }
                    } catch (Throwable th5) {
                        f1.e(th5, "at", "lc");
                    }
                }
            } else {
                String str12 = (String) list.get(0);
                if (!TextUtils.isEmpty(str12)) {
                    IsEmpty = "ver";
                    try {
                        long jLongValue = Long.valueOf(str12).longValue();
                        cVar.f71239e = jLongValue;
                        IsEmpty = IsEmpty;
                        if (t0Var2 != null) {
                            IsEmpty = IsEmpty;
                            if (jLongValue != 0) {
                                String strD = t0Var2.d();
                                IsEmpty = IsEmpty;
                                if (!TextUtils.isEmpty(strD)) {
                                    z(strD, cVar.f71239e);
                                    IsEmpty = IsEmpty;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            i1.o(th, "at", "lct");
                            IsEmpty = IsEmpty;
                        } catch (bh e21) {
                            e = e21;
                            cVar.f71237c = e.a();
                            d(context3, t0Var2, e.a());
                            i1.h(t0Var2, "/v3/iasdkauth", e);
                            r17 = IsEmpty;
                        } catch (IllegalBlockSizeException e22) {
                            e = e22;
                            d(context3, t0Var2, e.getMessage());
                            r17 = IsEmpty;
                        } catch (Throwable th7) {
                            th = th7;
                            i1.o(th, "at", "lc");
                            d(context3, t0Var2, th.getMessage());
                            r17 = IsEmpty;
                        }
                    }
                }
                byte[] bArr22 = new byte[16];
                byte[] bArr32 = new byte[bArr.length - 16];
                System.arraycopy(bArr, 0, bArr22, 0, 16);
                System.arraycopy(bArr, 16, bArr32, 0, bArr.length - 16);
                SecretKeySpec secretKeySpec2 = new SecretKeySpec(bArr22, u0.u("EQUVT"));
                Cipher cipher2 = Cipher.getInstance(u0.u("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
                cipher2.init(2, secretKeySpec2, new IvParameterSpec(u0.v()));
                strG = u0.g(cipher2.doFinal(bArr32));
                r17 = IsEmpty;
                String str72222 = string;
                if (bArr != null) {
                }
            }
        }
        return cVar;
    }

    private static String v(String str, String str2) {
        return androidx.camera.core.impl.utils.i.a(str2, "_", s0.b(str.getBytes()));
    }

    private static void w(Context context) {
        if (context == null) {
            return;
        }
        f71212h = k1.k(context, "open_common", "a2", true);
    }

    public static void x(y1.c cVar) {
        synchronized (B) {
            boolean z10 = false;
            for (int i10 = 0; i10 < B.size(); i10++) {
                try {
                    y1.a aVar = B.get(i10);
                    if (cVar.f71602c.equals(aVar.f71589b) && cVar.f71603d.equals(aVar.f71592e)) {
                        int i11 = cVar.f71612m;
                        int i12 = aVar.f71593f;
                        if (i11 == i12) {
                            z10 = true;
                            if (i12 == 1) {
                                aVar.f71596i = ((((long) aVar.f71597j.get()) * aVar.f71596i) + cVar.f71605f) / ((long) (aVar.f71597j.get() + 1));
                            }
                            aVar.f71597j.getAndIncrement();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z10) {
                B.add(new y1.a(cVar));
            }
        }
    }

    public static synchronized void y(String str) {
        if (f71219o == null) {
            return;
        }
        if (f71219o.containsKey(str)) {
            f71219o.remove(str);
        }
    }

    private static synchronized void z(String str, long j10) {
        try {
            if (f71220p != null && f71220p.containsKey(str)) {
                if (f71218n == null) {
                    f71218n = new ConcurrentHashMap<>(8);
                }
                f71218n.put(str, Long.valueOf(j10));
                Context context = f71211g;
                if (context != null) {
                    SharedPreferences.Editor editorB = k1.b(context, "open_common");
                    k1.h(editorB, str, j10);
                    k1.e(editorB);
                }
            }
        } catch (Throwable th) {
            f1.e(th, "at", "ucut");
        }
    }
}