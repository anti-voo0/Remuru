package com.loc;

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
/* JADX INFO: loaded from: classes5.dex */
public final class br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, c> f91701a = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile List<String> f91702b = Collections.synchronizedList(new ArrayList(8));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, b> f91703c = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Random f91704d = new Random();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ConcurrentHashMap<String, String> f91705e = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static List<cb> f91706f = Collections.synchronizedList(new ArrayList(16));

    /* JADX INFO: compiled from: HttpLimitUtil.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f91707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f91708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f91709c;

        private a() {
        }

        /* synthetic */ a(byte b10) {
            this();
        }
    }

    /* JADX INFO: compiled from: HttpLimitUtil.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        bv f91710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f91711b;

        private b() {
        }

        /* synthetic */ b(byte b10) {
            this();
        }
    }

    /* JADX INFO: compiled from: HttpLimitUtil.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map<String, List<a>> f91712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<String, String> f91713b;

        private c() {
            this.f91712a = new HashMap(8);
            this.f91713b = new HashMap(8);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.f91712a.equals(cVar.f91712a) && this.f91713b.equals(cVar.f91713b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Map<String, List<a>> map = this.f91712a;
            int iHashCode = map != null ? map.hashCode() : 0;
            Map<String, String> map2 = this.f91713b;
            return iHashCode + (map2 != null ? map2.hashCode() : 0);
        }

        /* synthetic */ c(byte b10) {
            this();
        }
    }

    public static synchronized String a(String str, String str2) throws l {
        try {
            try {
                try {
                    System.currentTimeMillis();
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                        Context context = n.f92647c;
                        try {
                            if (f91702b == null) {
                                f91702b = Collections.synchronizedList(new ArrayList(8));
                            }
                            if (context != null && !f91702b.contains(str2)) {
                                f91702b.add(str2);
                                String strA = be.a(context, "Yb3Blbl9odHRwX2NvbnRyb2w", str2);
                                if (!TextUtils.isEmpty(strA)) {
                                    a(str2, new JSONObject(strA));
                                }
                            }
                        } catch (Throwable th) {
                            at.a(th, "hlUtil", "llhl");
                        }
                        if (f91701a != null && f91701a.size() > 0) {
                            if (!f91701a.containsKey(str2)) {
                                return str;
                            }
                            c cVar = f91701a.get(str2);
                            if (cVar == null) {
                                return str;
                            }
                            if (a(str, cVar, str2)) {
                                throw new l("服务QPS超限");
                            }
                            return b(str, cVar, str2);
                        }
                        return str;
                    }
                    return str;
                } catch (Throwable th2) {
                    at.a(th2, "hlUtil", "pcr");
                    return str;
                }
            } catch (l e10) {
                throw e10;
            }
        } finally {
        }
    }

    public static bv b(String str, String str2) {
        Uri uri;
        String path = "app";
        if (f91703c == null) {
            return null;
        }
        if (!f91703c.containsKey("app")) {
            if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null) {
                path = uri.getPath();
                if (f91703c.containsKey(path)) {
                    b bVar = f91703c.get(path);
                    if (SystemClock.elapsedRealtime() <= bVar.f91711b) {
                        bv bvVar = bVar.f91710a;
                        if (bvVar != null) {
                            bvVar.f91812e = false;
                        }
                        a(true, str2, str, 2);
                        return bvVar;
                    }
                }
            }
            return null;
        }
        b bVar2 = f91703c.get("app");
        if (SystemClock.elapsedRealtime() <= bVar2.f91711b) {
            bv bvVar2 = bVar2.f91710a;
            if (bvVar2 != null) {
                bvVar2.f91812e = false;
            }
            a(true, str2, str, 1);
            return bvVar2;
        }
        f91703c.remove(path);
        return null;
    }

    public static void a() {
        try {
            Context context = n.f92647c;
            if (context == null) {
                return;
            }
            cc.a(b(), context);
        } catch (Throwable unused) {
        }
    }

    private static String b(String str, c cVar, String str2) {
        try {
            Map<String, String> map = cVar.f91713b;
            if (map != null && map.size() > 0) {
                Uri uri = Uri.parse(str);
                String authority = uri.getAuthority();
                if (map.containsKey(authority)) {
                    String str3 = map.get(authority);
                    str = uri.buildUpon().authority(str3).toString();
                    a(str2, authority, str3);
                    return str;
                }
            }
            return str;
        } catch (Throwable th) {
            at.a(th, "hlUtil", "pdr");
            return str;
        }
    }

    private static void a(c cVar, JSONObject jSONObject) {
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
                                aVar.f91707a = jSONObjectOptJSONObject2.optString("begin");
                                aVar.f91708b = jSONObjectOptJSONObject2.optInt("duration");
                                aVar.f91709c = jSONObjectOptJSONObject2.optDouble("percent");
                                arrayList.add(aVar);
                            }
                        }
                        map.put(strOptString, arrayList);
                    }
                }
            }
            cVar.f91712a = map;
        } catch (Throwable th) {
            at.a(th, "hlUtil", "pbr");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:12:0x001f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.util.List<com.loc.cb> b() {
        /*
            r0 = 0
            java.util.List<com.loc.cb> r1 = com.loc.br.f91706f     // Catch: java.lang.Throwable -> L2b
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L2b
            java.util.List<com.loc.cb> r2 = com.loc.br.f91706f     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L26
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L21
            if (r2 <= 0) goto L26
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L21
            r2.<init>()     // Catch: java.lang.Throwable -> L21
            java.util.List<com.loc.cb> r0 = com.loc.br.f91706f     // Catch: java.lang.Throwable -> L1f
            r2.addAll(r0)     // Catch: java.lang.Throwable -> L1f
            java.util.List<com.loc.cb> r0 = com.loc.br.f91706f     // Catch: java.lang.Throwable -> L1f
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
        throw new UnsupportedOperationException("Method not decompiled: com.loc.br.b():java.util.List");
    }

    public static synchronized void a(x xVar, JSONObject jSONObject) {
        if (xVar == null) {
            return;
        }
        try {
            String strA = xVar.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            if (jSONObject == null) {
                a(strA);
            }
            if (!n.a(jSONObject.optString("able", null), false)) {
                a(strA);
            } else {
                be.a(n.f92647c, "Yb3Blbl9odHRwX2NvbnRyb2w", strA, jSONObject.toString());
                a(strA, jSONObject);
            }
        } catch (Throwable th) {
            at.a(th, "hlUtil", "par");
        }
    }

    private static void b(c cVar, JSONObject jSONObject) {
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
            cVar.f91713b = map;
        } catch (Throwable th) {
            at.a(th, "hlUtil", "pdr");
        }
    }

    private static synchronized void a(String str) {
        try {
            if (f91701a.containsKey(str)) {
                f91701a.remove(str);
            }
            SharedPreferences.Editor editorA = be.a(n.f92647c, "Yb3Blbl9odHRwX2NvbnRyb2w");
            be.a(editorA, str);
            be.a(editorA);
        } catch (Throwable th) {
            at.a(th, "hlUtil", "rc");
        }
    }

    private static void a(String str, c cVar) {
        try {
            if (f91701a == null) {
                f91701a = new ConcurrentHashMap<>(8);
            }
            f91701a.put(str, cVar);
        } catch (Throwable th) {
            at.a(th, "hlUtil", "ucr");
        }
    }

    private static void a(String str, String str2, String str3) {
        try {
            Context context = n.f92647c;
            if (context != null && !TextUtils.isEmpty(str)) {
                if (f91705e == null) {
                    f91705e = new ConcurrentHashMap<>(8);
                }
                synchronized (f91705e) {
                    try {
                        if (f91705e.containsKey(str2)) {
                            return;
                        }
                        f91705e.put(str2, str3);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("timestamp", System.currentTimeMillis());
                        jSONObject.put("type", ah.f91527j);
                        jSONObject.put("name", str);
                        jSONObject.put("version", ah.a(str));
                        jSONObject.put("hostname", str2 + "#" + str3);
                        String string = jSONObject.toString();
                        if (TextUtils.isEmpty(string)) {
                            return;
                        }
                        cb cbVar = new cb(context, "core", "2.0", "O005");
                        cbVar.a(string);
                        cc.a(cbVar, context);
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(String str, JSONObject jSONObject) {
        try {
            c cVar = new c((byte) 0);
            a(cVar, jSONObject);
            b(cVar, jSONObject);
            if (cVar.f91713b == null && cVar.f91712a == null) {
                a(str);
            } else {
                a(str, cVar);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(URL url, bv bvVar) {
        List<String> list;
        try {
            if (f91703c == null) {
                f91703c = new ConcurrentHashMap<>(8);
            }
            Map<String, List<String>> map = bvVar.f91809b;
            if (map != null && map.containsKey("nb") && (list = bvVar.f91809b.get("nb")) != null && list.size() > 0) {
                byte b10 = 0;
                String[] strArrSplit = list.get(0).split("#");
                if (strArrSplit.length < 2) {
                    return;
                }
                int i10 = Integer.parseInt(strArrSplit[0]);
                long j10 = Integer.parseInt(strArrSplit[1]);
                b bVar = new b(b10);
                bVar.f91710a = bvVar;
                if (j10 <= 0) {
                    j10 = 30;
                }
                bVar.f91711b = (j10 * 1000) + SystemClock.elapsedRealtime();
                if (i10 == 1) {
                    f91703c.put("app", bVar);
                } else {
                    if (i10 != 2 || url == null) {
                        return;
                    }
                    f91703c.put(url.getPath(), bVar);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(boolean z10, String str) {
        try {
            Context context = n.f92647c;
            if (context != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                jSONObject.put("type", z10 ? ah.f91524g : ah.f91523f);
                jSONObject.put("name", str);
                jSONObject.put("version", ah.a(str));
                String string = jSONObject.toString();
                cb cbVar = new cb(context, "core", "2.0", "O005");
                cbVar.a(string);
                cc.a(cbVar, context);
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(boolean z10, String str, String str2, int i10) {
        String str3;
        Integer num;
        try {
            Context context = n.f92647c;
            if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", System.currentTimeMillis());
                String strA = ah.a(str);
                if (z10) {
                    str3 = "type";
                    num = ah.f91526i;
                } else {
                    str3 = "type";
                    num = ah.f91525h;
                }
                jSONObject.put(str3, num);
                jSONObject.put("name", str);
                jSONObject.put("version", strA);
                jSONObject.put("uri", Uri.parse(str2).getPath());
                jSONObject.put("blockLevel", i10);
                String string = jSONObject.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                cb cbVar = new cb(context, "core", "2.0", "O005");
                cbVar.a(string);
                if (f91706f == null) {
                    f91706f = Collections.synchronizedList(new ArrayList(16));
                }
                synchronized (f91706f) {
                    try {
                        f91706f.add(cbVar);
                        if (f91706f.size() >= 15) {
                            a();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean a(a aVar) {
        if (aVar != null && aVar.f91709c != 1.0d) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!TextUtils.isEmpty(aVar.f91707a) && aVar.f91708b > 0) {
                long timeInMillis = jCurrentTimeMillis - y.a(aVar.f91707a, "HH:mm:ss").getTimeInMillis();
                if (timeInMillis > 0 && timeInMillis < aVar.f91708b * 1000) {
                    if (aVar.f91709c == 0.0d) {
                        return true;
                    }
                    if (f91704d == null) {
                        f91704d = new Random();
                    }
                    f91704d.setSeed(((long) UUID.randomUUID().hashCode()) + jCurrentTimeMillis);
                    if (f91704d.nextDouble() > aVar.f91709c) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    private static boolean a(String str, c cVar, String str2) {
        Map<String, List<a>> map;
        try {
            map = cVar.f91712a;
        } catch (Throwable th) {
            at.a(th, "hlUtil", "inb");
        }
        if (map != null && map.size() > 0) {
            if (map.containsKey("*")) {
                Iterator<Map.Entry<String, List<a>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    if (a(it.next().getValue())) {
                        a(false, str2, str, 1);
                        return true;
                    }
                }
            } else {
                String path = Uri.parse(str).getPath();
                if (map.containsKey(path) && a(map.get(path))) {
                    a(false, str2, str, 2);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private static boolean a(List<a> list) {
        if (list != null && list.size() > 0) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                if (a(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}