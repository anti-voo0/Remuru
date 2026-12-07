package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: HttpLimitUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, c> f71544a = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile List<String> f71545b = Collections.synchronizedList(new ArrayList(8));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, b> f71546c = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Random f71547d = new Random();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ConcurrentHashMap<String, String> f71548e = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static List<i2> f71549f = Collections.synchronizedList(new ArrayList(16));

    /* JADX INFO: compiled from: HttpLimitUtil.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f71550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f71551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f71552c;

        private a() {
        }

        /* synthetic */ a(byte b10) {
            this();
        }
    }

    /* JADX INFO: compiled from: HttpLimitUtil.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c2 f71553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f71554b;

        private b() {
        }

        /* synthetic */ b(byte b10) {
            this();
        }
    }

    public static synchronized String a(String str, String str2) throws bh {
        try {
            try {
                try {
                    System.currentTimeMillis();
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                        Context context = l0.f71211g;
                        try {
                            if (f71545b == null) {
                                f71545b = Collections.synchronizedList(new ArrayList(8));
                            }
                            if (context != null && !f71545b.contains(str2)) {
                                f71545b.add(str2);
                                String strC = k1.c(context, "Yb3Blbl9odHRwX2NvbnRyb2w", str2);
                                if (!TextUtils.isEmpty(strC)) {
                                    h(str2, new JSONObject(strC));
                                }
                            }
                        } catch (Throwable th) {
                            f1.e(th, "hlUtil", "llhl");
                        }
                        if (f71544a != null && f71544a.size() > 0) {
                            if (!f71544a.containsKey(str2)) {
                                return str;
                            }
                            c cVar = f71544a.get(str2);
                            if (cVar == null) {
                                return str;
                            }
                            if (m(str, cVar, str2)) {
                                throw new bh("服务QPS超限");
                            }
                            return p(str, cVar, str2);
                        }
                        return str;
                    }
                    return str;
                } catch (Throwable th2) {
                    f1.e(th2, "hlUtil", "pcr");
                    return str;
                }
            } catch (bh e10) {
                throw e10;
            }
        } finally {
        }
    }

    public static void b() {
        try {
            Context context = l0.f71211g;
            if (context == null) {
                return;
            }
            j2.e(q(), context);
        } catch (Throwable unused) {
        }
    }

    public static synchronized void c(t0 t0Var, JSONObject jSONObject) {
        if (t0Var == null) {
            return;
        }
        try {
            String strD = t0Var.d();
            if (TextUtils.isEmpty(strD)) {
                return;
            }
            if (jSONObject == null) {
                e(strD);
            }
            if (!l0.s(jSONObject.optString("able", null), false)) {
                e(strD);
            } else {
                k1.d(l0.f71211g, "Yb3Blbl9odHRwX2NvbnRyb2w", strD, jSONObject.toString());
                h(strD, jSONObject);
            }
        } catch (Throwable th) {
            f1.e(th, "hlUtil", "par");
        }
    }

    private static void d(c cVar, JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("block");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            HashMap map = new HashMap(8);
            byte b10 = 0;
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("api");
                    if (!TextUtils.isEmpty(strOptString)) {
                        if (!strOptString.startsWith("/")) {
                            strOptString = "/".concat(strOptString);
                        }
                        if (strOptString.endsWith("/")) {
                            strOptString = strOptString.substring(0, strOptString.length() - 1);
                        }
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("periods");
                        ArrayList arrayList = new ArrayList();
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i11);
                            if (jSONObjectOptJSONObject2 != null) {
                                a aVar = new a(b10);
                                aVar.f71550a = jSONObjectOptJSONObject2.optString("begin");
                                aVar.f71551b = jSONObjectOptJSONObject2.optInt("duration");
                                aVar.f71552c = jSONObjectOptJSONObject2.optDouble("percent");
                                arrayList.add(aVar);
                            }
                        }
                        map.put(strOptString, arrayList);
                    }
                }
            }
            cVar.f71555a = map;
        } catch (Throwable th) {
            f1.e(th, "hlUtil", "pbr");
        }
    }

    private static synchronized void e(String str) {
        try {
            if (f71544a.containsKey(str)) {
                f71544a.remove(str);
            }
            SharedPreferences.Editor editorB = k1.b(l0.f71211g, "Yb3Blbl9odHRwX2NvbnRyb2w");
            k1.f(editorB, str);
            k1.e(editorB);
        } catch (Throwable th) {
            f1.e(th, "hlUtil", "rc");
        }
    }

    private static void f(String str, c cVar) {
        try {
            if (f71544a == null) {
                f71544a = new ConcurrentHashMap<>(8);
            }
            f71544a.put(str, cVar);
        } catch (Throwable th) {
            f1.e(th, "hlUtil", "ucr");
        }
    }

    private static void g(String str, String str2, String str3) {
        try {
            Context context = l0.f71211g;
            if (context != null && !TextUtils.isEmpty(str)) {
                if (f71548e == null) {
                    f71548e = new ConcurrentHashMap<>(8);
                }
                synchronized (f71548e) {
                    try {
                        if (f71548e.containsKey(str2)) {
                            return;
                        }
                        f71548e.put(str2, str3);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        jSONObject.put("type", e1.f71019l);
                        jSONObject.put("name", str);
                        jSONObject.put("version", e1.a(str));
                        jSONObject.put("hostname", str2 + "#" + str3);
                        String string = jSONObject.toString();
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        i2 i2Var = new i2(context, "core", "2.0", "O005");
                        i2Var.a(string);
                        j2.d(i2Var, context);
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void h(String str, JSONObject jSONObject) {
        try {
            c cVar = new c((byte) 0);
            d(cVar, jSONObject);
            r(cVar, jSONObject);
            if (cVar.f71556b == null && cVar.f71555a == null) {
                e(str);
            } else {
                f(str, cVar);
            }
        } catch (Throwable unused) {
        }
    }

    public static void i(URL url, c2 c2Var) {
        List list;
        try {
            if (f71546c == null) {
                f71546c = new ConcurrentHashMap<>(8);
            }
            Map map = c2Var.f70962b;
            if (map != null && map.containsKey("nb") && (list = (List) c2Var.f70962b.get("nb")) != null && list.size() > 0) {
                byte b10 = 0;
                String[] strArrSplit = ((String) list.get(0)).split("#");
                if (strArrSplit.length < 2) {
                    return;
                }
                int i10 = Integer.parseInt(strArrSplit[0]);
                long j10 = Integer.parseInt(strArrSplit[1]);
                b bVar = new b(b10);
                bVar.f71553a = c2Var;
                if (j10 <= 0) {
                    j10 = 30;
                }
                bVar.f71554b = (j10 * 1000) + SystemClock.elapsedRealtime();
                if (i10 == 1) {
                    f71546c.put("app", bVar);
                } else {
                    if (i10 != 2 || url == null) {
                        return;
                    }
                    f71546c.put(url.getPath(), bVar);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void j(boolean z10, String str) {
        try {
            Context context = l0.f71211g;
            if (context != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                if (z10) {
                    jSONObject.put("type", e1.f71016i);
                } else {
                    jSONObject.put("type", e1.f71015h);
                }
                jSONObject.put("name", str);
                jSONObject.put("version", e1.a(str));
                String string = jSONObject.toString();
                i2 i2Var = new i2(context, "core", "2.0", "O005");
                i2Var.a(string);
                j2.d(i2Var, context);
            }
        } catch (Throwable unused) {
        }
    }

    private static void k(boolean z10, String str, String str2, int i10) {
        try {
            Context context = l0.f71211g;
            if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", System.currentTimeMillis());
                String strA = e1.a(str);
                if (z10) {
                    jSONObject.put("type", e1.f71018k);
                } else {
                    jSONObject.put("type", e1.f71017j);
                }
                jSONObject.put("name", str);
                jSONObject.put("version", strA);
                jSONObject.put("uri", Uri.parse(str2).getPath());
                jSONObject.put("blockLevel", i10);
                String string = jSONObject.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                i2 i2Var = new i2(context, "core", "2.0", "O005");
                i2Var.a(string);
                if (f71549f == null) {
                    f71549f = Collections.synchronizedList(new ArrayList(16));
                }
                synchronized (f71549f) {
                    try {
                        f71549f.add(i2Var);
                        if (f71549f.size() >= 15) {
                            b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean l(a aVar) {
        if (aVar == null || aVar.f71552c == 1.0d) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(aVar.f71550a) && aVar.f71551b > 0) {
            long timeInMillis = jCurrentTimeMillis - u0.i(aVar.f71550a, "HH:mm:ss").getTimeInMillis();
            if (timeInMillis > 0 && timeInMillis < aVar.f71551b * 1000) {
                if (aVar.f71552c == 0.0d) {
                    return true;
                }
                if (f71547d == null) {
                    f71547d = new Random();
                }
                f71547d.setSeed(((long) UUID.randomUUID().hashCode()) + jCurrentTimeMillis);
                if (f71547d.nextDouble() > aVar.f71552c) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean m(String str, c cVar, String str2) {
        Map<String, List<a>> map;
        try {
            map = cVar.f71555a;
        } catch (Throwable th) {
            f1.e(th, "hlUtil", "inb");
        }
        if (map != null && map.size() > 0) {
            if (map.containsKey("*")) {
                Iterator<Map.Entry<String, List<a>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (n(it.next().getValue())) {
                        k(false, str2, str, 1);
                        return true;
                    }
                }
            } else {
                String path = Uri.parse(str).getPath();
                if (map.containsKey(path) && n(map.get(path))) {
                    k(false, str2, str, 2);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private static boolean n(List<a> list) {
        if (list != null && list.size() > 0) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                if (l(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static c2 o(String str, String str2) {
        Uri uri;
        if (f71546c == null) {
            return null;
        }
        if (f71546c.containsKey("app")) {
            b bVar = f71546c.get("app");
            if (SystemClock.elapsedRealtime() <= bVar.f71554b) {
                c2 c2Var = bVar.f71553a;
                if (c2Var != null) {
                    c2Var.f70965e = false;
                }
                k(true, str2, str, 1);
                return c2Var;
            }
            f71546c.remove("app");
        } else if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null) {
            String path = uri.getPath();
            if (f71546c.containsKey(path)) {
                b bVar2 = f71546c.get(path);
                if (SystemClock.elapsedRealtime() <= bVar2.f71554b) {
                    c2 c2Var2 = bVar2.f71553a;
                    if (c2Var2 != null) {
                        c2Var2.f70965e = false;
                    }
                    k(true, str2, str, 2);
                    return c2Var2;
                }
                f71546c.remove(path);
            }
        }
        return null;
    }

    private static String p(String str, c cVar, String str2) {
        try {
            Map<String, String> map = cVar.f71556b;
            if (map != null && map.size() > 0) {
                Uri uri = Uri.parse(str);
                String authority = uri.getAuthority();
                if (map.containsKey(authority)) {
                    String str3 = map.get(authority);
                    str = uri.buildUpon().authority(str3).toString();
                    g(str2, authority, str3);
                    return str;
                }
            }
            return str;
        } catch (Throwable th) {
            f1.e(th, "hlUtil", "pdr");
            return str;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:12:0x001f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private static java.util.List<com.amap.api.col.s.i2> q() {
        /*
            r0 = 0
            java.util.List<com.amap.api.col.s.i2> r1 = com.amap.api.col.s.x1.f71549f     // Catch: java.lang.Throwable -> L2b
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L2b
            java.util.List<com.amap.api.col.s.i2> r2 = com.amap.api.col.s.x1.f71549f     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L26
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L21
            if (r2 <= 0) goto L26
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L21
            r2.<init>()     // Catch: java.lang.Throwable -> L21
            java.util.List<com.amap.api.col.s.i2> r0 = com.amap.api.col.s.x1.f71549f     // Catch: java.lang.Throwable -> L1f
            r2.addAll(r0)     // Catch: java.lang.Throwable -> L1f
            java.util.List<com.amap.api.col.s.i2> r0 = com.amap.api.col.s.x1.f71549f     // Catch: java.lang.Throwable -> L1f
            r0.clear()     // Catch: java.lang.Throwable -> L1f
            r0 = r2
            goto L26
        L1f:
            r0 = move-exception
            goto L28
        L21:
            r2 = move-exception
            r3 = r2
            r2 = r0
            r0 = r3
            goto L28
        L26:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L21
            return r0
        L28:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r0     // Catch: java.lang.Throwable -> L2a
        L2a:
            r0 = r2
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.x1.q():java.util.List");
    }

    private static void r(c cVar, JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("domainMap");
            if (jSONObjectOptJSONObject == null || (jSONArrayNames = jSONObjectOptJSONObject.names()) == null) {
                return;
            }
            HashMap map = new HashMap(8);
            int length = jSONArrayNames.length();
            for (int i10 = 0; i10 < length; i10++) {
                String strOptString = jSONArrayNames.optString(i10);
                map.put(strOptString, jSONObjectOptJSONObject.optString(strOptString));
            }
            cVar.f71556b = map;
        } catch (Throwable th) {
            f1.e(th, "hlUtil", "pdr");
        }
    }

    /* JADX INFO: compiled from: HttpLimitUtil.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map<String, List<a>> f71555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<String, String> f71556b;

        private c() {
            this.f71555a = new HashMap(8);
            this.f71556b = new HashMap(8);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.f71555a.equals(cVar.f71555a) && this.f71556b.equals(cVar.f71556b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Map<String, List<a>> map = this.f71555a;
            int iHashCode = map != null ? map.hashCode() : 0;
            Map<String, String> map2 = this.f71556b;
            return iHashCode + (map2 != null ? map2.hashCode() : 0);
        }

        /* synthetic */ c(byte b10) {
            this();
        }
    }
}