package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.loc.bs;
import com.loc.bu;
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
/* JADX INFO: loaded from: classes5.dex */
public final class n {
    private static volatile boolean D = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f92645a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Context f92647c = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile boolean f92659o = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f92646b = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f92655k = "6";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f92656l = "4";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f92657m = "9";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f92658n = "8";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Vector<e> f92660p = new Vector<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static Map<String, Integer> f92661q = new HashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f92662r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static long f92663s = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f92648d = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, g> f92664t = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, Long> f92665u = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, d> f92666v = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static boolean f92667w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static boolean f92668x = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f92649e = 5000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f92650f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f92651g = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static int f92669y = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f92652h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f92653i = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static int f92670z = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f92654j = false;
    private static ConcurrentHashMap<String, Boolean> A = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Boolean> B = new ConcurrentHashMap<>();
    private static ArrayList<bs.a> C = new ArrayList<>();
    private static Queue<bs.c> E = new LinkedList();

    /* JADX INFO: compiled from: AuthConfigManager.java */
    public interface a {
        void a(b bVar);
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Deprecated
        public JSONObject f92675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public JSONObject f92676b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f92677c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f92678d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f92679e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public JSONObject f92680f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public a f92681g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public C0986b f92682h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f92683i;

        /* JADX INFO: compiled from: AuthConfigManager.java */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f92684a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f92685b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public JSONObject f92686c;
        }

        /* JADX INFO: renamed from: com.loc.n$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AuthConfigManager.java */
        public static class C0986b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f92687a;
        }
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    static class c extends bq {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f92688d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<String, String> f92689e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f92690f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f92691g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f92692h;

        c(Context context, x xVar, String str, String str2, String str3, String str4) {
            super(context, xVar);
            this.f92688d = str;
            this.f92689e = null;
            this.f92690f = str2;
            this.f92691g = str3;
            this.f92692h = str4;
            a(bu.c.HTTPS);
            a(bu.a.FIX);
        }

        private static String a(String str, String str2) {
            try {
                return !TextUtils.isEmpty(str2) ? Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString() : str;
            } catch (Throwable unused) {
                return str;
            }
        }

        @Override // com.loc.bq
        public final byte[] a_() {
            return null;
        }

        @Override // com.loc.bu
        public final String b() {
            return a("https://restsdk.amap.com/v3/iasdkauth", this.f92690f);
        }

        @Override // com.loc.bq
        public final byte[] b_() {
            String strP = p.p(((bq) this).f91698a);
            if (!TextUtils.isEmpty(strP)) {
                strP = t.a(new StringBuilder(strP).reverse().toString());
            }
            HashMap map = new HashMap();
            map.put("authkey", TextUtils.isEmpty(this.f92688d) ? "" : this.f92688d);
            map.put("plattype", "android");
            map.put("ccver", "1");
            map.put("product", ((bq) this).f91699b.a());
            map.put("version", ((bq) this).f91699b.b());
            map.put("output", "json");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Build.VERSION.SDK_INT);
            map.put("androidversion", sb2.toString());
            map.put("deviceId", strP);
            map.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map2 = this.f92689e;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(this.f92689e);
            }
            map.put("abitype", y.a(((bq) this).f91698a));
            map.put("ext", ((bq) this).f91699b.d());
            return y.a(y.a(map));
        }

        @Override // com.loc.s, com.loc.bu
        public final String c() {
            return a("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.f92691g);
        }

        @Override // com.loc.bq
        protected final String f() {
            return "3.0";
        }

        @Override // com.loc.bu
        protected final String g() {
            return !TextUtils.isEmpty(this.f92692h) ? this.f92692h : super.g();
        }

        @Override // com.loc.bu
        public final Map<String, String> a() {
            if (TextUtils.isEmpty(this.f92692h)) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("host", this.f92692h);
            return map;
        }
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        x f92693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f92694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f92695c;

        private d() {
        }

        /* synthetic */ d(byte b10) {
            this();
        }
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f92696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f92697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AtomicInteger f92698c;

        public e(String str, String str2, int i10) {
            this.f92696a = str;
            this.f92697b = str2;
            this.f92698c = new AtomicInteger(i10);
        }

        public static e b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new e(jSONObject.optString("a"), jSONObject.optString("f"), jSONObject.optInt("h"));
            } catch (Throwable unused) {
                return null;
            }
        }

        public final int a() {
            AtomicInteger atomicInteger = this.f92698c;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        public final String b() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("a", this.f92696a);
                jSONObject.put("f", this.f92697b);
                jSONObject.put("h", this.f92698c.get());
                return jSONObject.toString();
            } catch (Throwable unused) {
                return "";
            }
        }

        public final void a(String str) {
            this.f92697b = str;
        }
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static boolean f92699a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static boolean f92700b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static boolean f92701c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static int f92702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static boolean f92703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static int f92704f;
    }

    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f92705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f92706b;

        g(Long l10, String str) {
            this.f92705a = 0L;
            this.f92706b = "";
            this.f92705a = l10.longValue();
            this.f92706b = str;
        }
    }

    public static long a(List<String> list) {
        if (list == null) {
            return 0L;
        }
        try {
            if (list.size() <= 0) {
                return 0L;
            }
            String str = list.get(0);
            if (TextUtils.isEmpty(str)) {
                return 0L;
            }
            return Long.valueOf(str).longValue();
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0L;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:92|(1:94)(7:(8:99|(1:101)|102|(1:104)|105|(1:107)|108|(1:110))|133|112|(1:114)|118|120|(5:122|136|123|(1:125)(1:126)|135))|95|133|112|(0)|118|120|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0230, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0235, code lost:
    
        com.loc.at.a(r0, "at", "lc");
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0229 A[Catch: all -> 0x0230, TRY_LEAVE, TryCatch #11 {all -> 0x0230, blocks: (B:112:0x0223, B:114:0x0229), top: B:133:0x0223, outer: #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023f A[Catch: all -> 0x01de, TRY_LEAVE, TryCatch #17 {all -> 0x01de, blocks: (B:90:0x01c8, B:92:0x01d3, B:94:0x01da, B:120:0x0239, B:122:0x023f, B:119:0x0235, B:101:0x01e9, B:102:0x01ed, B:104:0x01fc, B:105:0x0202, B:107:0x020a, B:108:0x020e, B:110:0x021e, B:112:0x0223, B:114:0x0229), top: B:140:0x01c8, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static b b(Context context, x xVar, String str, String str2, String str3, String str4) {
        x xVar2;
        String str5;
        String strC;
        bv bvVarA;
        byte[] bArr;
        String str6;
        Context context2;
        String str7;
        boolean zIsEmpty;
        String str8;
        bv bvVar;
        b bVar = new b();
        bVar.f92680f = new JSONObject();
        if (context != null) {
            f92647c = context.getApplicationContext();
        }
        e();
        Context context3 = null;
        String strA = null;
        try {
            a(xVar);
            new bp();
            zIsEmpty = TextUtils.isEmpty(str);
            try {
                if (zIsEmpty) {
                    strC = str;
                } else {
                    try {
                        strC = c(str);
                    } catch (l e10) {
                        e = e10;
                        throw e;
                    } catch (Throwable unused) {
                        throw new l("未知的错误");
                    }
                }
                try {
                    d(context);
                    e(context);
                    xVar2 = xVar;
                    str5 = "result";
                    context3 = context;
                } catch (l e11) {
                    e = e11;
                    throw e;
                } catch (Throwable unused2) {
                    str = strC;
                    throw new l("未知的错误");
                }
                try {
                    bvVarA = bp.a(new c(context3, xVar2, strC, str2, str3, str4));
                } catch (l e12) {
                    throw e12;
                } catch (Throwable unused3) {
                    str = strC;
                    throw new l("未知的错误");
                }
            } catch (l e13) {
                e = e13;
                bvVarA = null;
                bArr = null;
                bVar.f92677c = e.a();
                a(context3, xVar2, e.a());
                aw.a(xVar2, "/v3/iasdkauth", e);
                str6 = strC;
                if (bArr != null) {
                }
                return bVar;
            } catch (IllegalBlockSizeException e14) {
                e = e14;
                bvVarA = null;
                bArr = null;
                a(context3, xVar2, e);
                str6 = strC;
                if (bArr != null) {
                }
                return bVar;
            } catch (Throwable th) {
                e = th;
                bvVarA = null;
                bArr = null;
                aw.b(e, "at", "lc");
                a(context3, xVar2, e);
                str6 = strC;
                if (bArr != null) {
                }
                return bVar;
            }
        } catch (l e15) {
            e = e15;
            context3 = context;
            xVar2 = xVar;
            str5 = "result";
            strC = str;
        } catch (IllegalBlockSizeException e16) {
            e = e16;
            context3 = context;
            xVar2 = xVar;
            str5 = "result";
            strC = str;
        } catch (Throwable th2) {
            e = th2;
            context3 = context;
            xVar2 = xVar;
            str5 = "result";
            strC = str;
        }
        if (!zIsEmpty) {
            if (bvVarA != null) {
                try {
                    bArr = bvVarA.f91808a;
                    try {
                        Map<String, List<String>> map = bvVarA.f91809b;
                        if (map == null || !map.containsKey("lct")) {
                            str8 = strC;
                            bvVar = bvVarA;
                        } else {
                            List<String> list = map.get("lct");
                            List<String> list2 = map.get("lct-info");
                            bVar.f92679e = a(list);
                            String strB = b(list2);
                            if (bVar.f92679e != 0 && xVar2 != null) {
                                String strA2 = xVar2.a();
                                if (!TextUtils.isEmpty(strA2)) {
                                    str8 = strC;
                                    bvVar = bvVarA;
                                    try {
                                        a(strA2, bVar.f92679e, strB);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            th.printStackTrace();
                                            aw.b(th, "at", "lct");
                                        } catch (l e17) {
                                            e = e17;
                                            strC = str8;
                                            bvVarA = bvVar;
                                            bVar.f92677c = e.a();
                                            a(context3, xVar2, e.a());
                                            aw.a(xVar2, "/v3/iasdkauth", e);
                                            str6 = strC;
                                        } catch (IllegalBlockSizeException e18) {
                                            e = e18;
                                            strC = str8;
                                            bvVarA = bvVar;
                                            a(context3, xVar2, e);
                                            str6 = strC;
                                        } catch (Throwable th4) {
                                            e = th4;
                                            strC = str8;
                                            bvVarA = bvVar;
                                            aw.b(e, "at", "lc");
                                            a(context3, xVar2, e);
                                            str6 = strC;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        str8 = strC;
                        bvVar = bvVarA;
                    }
                } catch (l e19) {
                    e = e19;
                    bArr = null;
                    bVar.f92677c = e.a();
                    a(context3, xVar2, e.a());
                    aw.a(xVar2, "/v3/iasdkauth", e);
                    str6 = strC;
                } catch (IllegalBlockSizeException e20) {
                    e = e20;
                    bArr = null;
                    a(context3, xVar2, e);
                    str6 = strC;
                } catch (Throwable th6) {
                    e = th6;
                    bArr = null;
                    aw.b(e, "at", "lc");
                    a(context3, xVar2, e);
                    str6 = strC;
                }
            } else {
                str8 = strC;
                bvVar = bvVarA;
                bArr = null;
            }
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[bArr.length - 16];
            System.arraycopy(bArr, 0, bArr2, 0, 16);
            System.arraycopy(bArr, 16, bArr3, 0, bArr.length - 16);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, y.c("EQUVT"));
            Cipher cipher = Cipher.getInstance(y.c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
            cipher.init(2, secretKeySpec, new IvParameterSpec(y.c()));
            strA = y.a(cipher.doFinal(bArr3));
            str6 = str8;
            bvVarA = bvVar;
            if (bArr != null) {
                if (TextUtils.isEmpty(strA)) {
                    strA = y.a(bArr);
                }
                String str9 = strA;
                if (TextUtils.isEmpty(str9)) {
                    a(context3, xVar2, "result is null");
                }
                try {
                    JSONObject jSONObject = new JSONObject(str9);
                    if (jSONObject.has("status")) {
                        int i10 = jSONObject.getInt("status");
                        if (i10 == 1) {
                            f92645a = 1;
                        } else {
                            if (i10 == 0) {
                                String str10 = "authcsid";
                                String str11 = "authgsid";
                                if (bvVarA != null) {
                                    str10 = bvVarA.f91810c;
                                    str11 = bvVarA.f91811d;
                                }
                                String str12 = str10;
                                String str13 = str11;
                                y.a(context3, str12, str13, jSONObject);
                                f92645a = 0;
                                if (jSONObject.has("info")) {
                                    f92646b = jSONObject.getString("info");
                                }
                                context2 = context3;
                                aw.a(xVar, "/v3/iasdkauth", f92646b, str13, str12, jSONObject.has("infocode") ? jSONObject.getString("infocode") : "");
                                xVar2 = xVar;
                                if (f92645a == 0) {
                                    bVar.f92677c = f92646b;
                                }
                            }
                            if (jSONObject.has("ver")) {
                                bVar.f92678d = jSONObject.getInt("ver");
                            }
                            str7 = str5;
                            if (y.a(jSONObject, str7)) {
                                JSONObject jSONObject2 = jSONObject.getJSONObject(str7);
                                a(context2, xVar2, str6, bVar, jSONObject2);
                                try {
                                    JSONObject jSONObject3 = jSONObject2.getJSONObject("15K");
                                    boolean zA = a(jSONObject3.optString("isTargetAble"), false);
                                    if (a(jSONObject3.optString("able"), false)) {
                                        r.a().a(context2, zA);
                                    } else {
                                        r.a();
                                        r.b(context2);
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                        }
                        context2 = context3;
                        if (jSONObject.has("ver")) {
                        }
                        str7 = str5;
                        if (y.a(jSONObject, str7)) {
                        }
                    }
                } catch (Throwable th7) {
                    at.a(th7, "at", "lc");
                }
            }
        }
        return bVar;
    }

    public static String c(String str) {
        return !TextUtils.isEmpty(str) ? androidx.camera.core.k.a(str, ";15K;16H;17I;1A4;17S;183") : str;
    }

    public static void d() {
        try {
            e eVarA = a(f92647c, "IPV6_CONFIG_NAME", "open_common");
            String strA = y.a(System.currentTimeMillis(), "yyyyMMdd");
            if (!strA.equals(eVarA.f92697b)) {
                eVarA.a(strA);
                eVarA.f92698c.set(0);
            }
            eVarA.f92698c.incrementAndGet();
            a(f92647c, "IPV6_CONFIG_NAME", "open_common", eVarA);
        } catch (Throwable unused) {
        }
    }

    public static void e() {
        if (f92648d) {
            return;
        }
        try {
            Context context = f92647c;
            if (context == null) {
                return;
            }
            f92648d = true;
            r.a().a(context);
            b(context);
            c(context);
            f.f92699a = be.a(context, "open_common", "ucf", f.f92699a);
            f.f92700b = be.a(context, "open_common", "fsv2", f.f92700b);
            f.f92701c = be.a(context, "open_common", "usc", f.f92701c);
            f.f92702d = be.a(context, "open_common", "umv", f.f92702d);
            f.f92703e = be.a(context, "open_common", "ust", f.f92703e);
            f.f92704f = be.a(context, "open_common", "ustv", f.f92704f);
        } catch (Throwable unused) {
        }
    }

    public static bs.a f() {
        bs.a aVarClone = null;
        if (D) {
            return null;
        }
        synchronized (C) {
            try {
                if (!D) {
                    Collections.sort(C);
                    if (C.size() > 0) {
                        aVarClone = C.get(0).clone();
                        D = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVarClone;
    }

    public static bs.c g() {
        synchronized (E) {
            try {
                bs.c cVarPoll = E.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void i() {
        try {
            Context context = f92647c;
            if (context != null) {
                String strO = p.o(context);
                if (!TextUtils.isEmpty(f92662r) && !TextUtils.isEmpty(strO) && f92662r.equals(strO) && System.currentTimeMillis() - f92663s < 60000) {
                    return;
                }
                if (!TextUtils.isEmpty(strO)) {
                    f92662r = strO;
                }
            } else if (System.currentTimeMillis() - f92663s < 10000) {
                return;
            }
            f92663s = System.currentTimeMillis();
            f92661q.clear();
            if (!v4.a.a()) {
                f92661q.put("WIFI", 3);
                f92661q.put("MOBILE", 3);
                return;
            }
            ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
            int size = list.size();
            int i10 = 0;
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
                            if (!a((Inet6Address) address)) {
                                i11 |= 2;
                            }
                        } else if (address instanceof Inet4Address) {
                            Inet4Address inet4Address = (Inet4Address) address;
                            if (!a(inet4Address) && !inet4Address.getHostAddress().startsWith(y.c("FMTkyLjE2OC40My4"))) {
                                i11 |= 1;
                            }
                        }
                    }
                    if (i11 != 0) {
                        if (displayName != null && displayName.startsWith("wlan")) {
                            f92661q.put("WIFI", Integer.valueOf(i11));
                        } else if (displayName != null && displayName.startsWith("rmnet")) {
                            f92661q.put("MOBILE", Integer.valueOf(i11));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            at.a(th, "at", "ipstack");
        }
    }

    public static b a(Context context, x xVar, String str, String str2, String str3, String str4) {
        return b(context, xVar, str, str2, str3, str4);
    }

    public static x b(String str) {
        d dVar = f92666v.get(str);
        if (dVar != null) {
            return dVar.f92693a;
        }
        return null;
    }

    private static void d(Context context) {
        try {
            if (f92667w) {
                return;
            }
            ah.f91521d = be.a(context, "open_common", "a4", true);
            ah.f91522e = be.a(context, "open_common", "a5", true);
            f92667w = true;
        } catch (Throwable unused) {
        }
    }

    private static void e(Context context) {
        try {
            if (f92668x) {
                return;
            }
            aa.f91485d = a(be.b(context, "open_common", "a16", ""), true);
            aa.f91483b = be.a(context, "open_common", "a17", aa.f91482a);
            f92668x = true;
        } catch (Throwable unused) {
        }
    }

    public static synchronized g f(String str) {
        try {
            if (f92664t == null) {
                f92664t = new ConcurrentHashMap<>(8);
            }
        } finally {
        }
        if (f92664t.containsKey(str)) {
            return f92664t.get(str);
        }
        return new g(0L, "");
    }

    public static boolean g(String str) {
        e eVarA;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (f92650f && A.get(str) == null) {
                Context context = f92647c;
                if (context == null || (eVarA = a(context, b(str, "a14"), "open_common")) == null) {
                    return true;
                }
                if (eVarA.a() < f92669y) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean h(String str) {
        e eVarA;
        try {
            if (!TextUtils.isEmpty(str) && f92653i && B.get(str) == null) {
                Context context = f92647c;
                if (context == null || (eVarA = a(context, b(str, "a15"), "open_common")) == null) {
                    return true;
                }
                if (eVarA.a() < f92670z) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static synchronized e a(Context context, String str, String str2) {
        e eVar;
        if (!TextUtils.isEmpty(str)) {
            for (int i10 = 0; i10 < f92660p.size(); i10++) {
                eVar = f92660p.get(i10);
                if (eVar != null && str.equals(eVar.f92696a)) {
                    break;
                }
            }
            eVar = null;
            if (eVar == null) {
                return eVar;
            }
            if (context == null) {
                return null;
            }
            e eVarB = e.b(be.b(context, str2, str, ""));
            String strA = y.a(System.currentTimeMillis(), "yyyyMMdd");
            if (eVarB == null) {
                eVarB = new e(str, strA, 0);
            }
            if (!strA.equals(eVarB.f92697b)) {
                eVarB.a(strA);
                eVarB.f92698c.set(0);
            }
            f92660p.add(eVarB);
            return eVarB;
        }
        eVar = null;
        if (eVar == null) {
        }
    }

    private static String b(String str, String str2) {
        return androidx.camera.core.impl.utils.i.a(str2, "_", t.a(str.getBytes()));
    }

    public static synchronized boolean d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (f92666v == null) {
                return false;
            }
            if (f92665u == null) {
                f92665u = new ConcurrentHashMap<>(8);
            }
            if (f92666v.containsKey(str) && !f92665u.containsKey(str)) {
                f92665u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                return true;
            }
        } finally {
        }
        return false;
    }

    public static synchronized void e(String str) {
        if (f92665u == null) {
            return;
        }
        if (f92665u.containsKey(str)) {
            f92665u.remove(str);
        }
    }

    public static String a(String str) {
        d dVar;
        if (!f92666v.containsKey(str) || (dVar = f92666v.get(str)) == null) {
            return null;
        }
        return dVar.f92694b;
    }

    public static void a(Context context) {
        if (context != null) {
            f92647c = context.getApplicationContext();
        }
    }

    private static void a(Context context, x xVar, String str) {
        HashMap mapA = com.amap.api.col.s.b0.a("amap_sdk_auth_fail", "1", "amap_sdk_auth_fail_type", str);
        mapA.put("amap_sdk_name", xVar.a());
        mapA.put("amap_sdk_version", xVar.c());
        String string = new JSONObject(mapA).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            cb cbVar = new cb(context, "core", "2.0", "O001");
            cbVar.a(string);
            cc.a(cbVar, context);
        } catch (l unused) {
        }
    }

    private static void c(Context context) {
        if (context == null) {
            return;
        }
        f92650f = be.a(context, "open_common", "a13", true);
        f92652h = be.a(context, "open_common", "a6", true);
        f92651g = be.a(context, "open_common", "a7", false);
        f92649e = be.a(context, "open_common", "a8", 5000);
        f92669y = be.a(context, "open_common", "a9", 3);
        f92653i = be.a(context, "open_common", "a10", false);
        f92670z = be.a(context, "open_common", "a11", 3);
        f92654j = be.a(context, "open_common", "a12", false);
    }

    public static void c(bs.c cVar) {
        if (cVar != null && f92654j) {
            synchronized (E) {
                E.offer(cVar);
                bs.a();
            }
        }
    }

    public static boolean c() {
        Integer num;
        Context context = f92647c;
        if (context == null) {
            return false;
        }
        String strO = p.o(context);
        return (TextUtils.isEmpty(strO) || (num = f92661q.get(strO.toUpperCase())) == null || num.intValue() < 2) ? false : true;
    }

    private static String b(List<String> list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            String str = list.get(0);
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static void b(Context context) {
        if (context == null) {
            return;
        }
        f92659o = be.a(context, "open_common", "a2", true);
    }

    public static synchronized void a(Context context, x xVar, String str, a aVar) {
        if (context == null || xVar == null) {
            return;
        }
        try {
            if (f92647c == null) {
                f92647c = context.getApplicationContext();
            }
            String strA = xVar.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            a(xVar);
            if (f92666v == null) {
                f92666v = new ConcurrentHashMap<>(8);
            }
            if (f92665u == null) {
                f92665u = new ConcurrentHashMap<>(8);
            }
            if (f92664t == null) {
                f92664t = new ConcurrentHashMap<>(8);
            }
            if (!f92666v.containsKey(strA)) {
                d dVar = new d((byte) 0);
                dVar.f92693a = xVar;
                dVar.f92694b = str;
                dVar.f92695c = aVar;
                f92666v.put(strA, dVar);
                f92664t.put(strA, new g(Long.valueOf(be.a(f92647c, "open_common", strA, 0L)), be.b(f92647c, "open_common", strA + "lct-info", "")));
                d(f92647c);
                e(f92647c);
            }
        } catch (Throwable th) {
            at.a(th, "at", "rglc");
        }
    }

    public static void b(bs.c cVar) {
        synchronized (C) {
            boolean z10 = false;
            for (int i10 = 0; i10 < C.size(); i10++) {
                try {
                    bs.a aVar = C.get(i10);
                    if (cVar.f91749c.equals(aVar.f91736b) && cVar.f91750d.equals(aVar.f91739e)) {
                        int i11 = cVar.f91759m;
                        int i12 = aVar.f91740f;
                        if (i11 == i12) {
                            z10 = true;
                            if (i12 == 1) {
                                aVar.f91743i = ((((long) aVar.f91744j.get()) * aVar.f91743i) + cVar.f91752f) / ((long) (aVar.f91744j.get() + 1));
                            }
                            aVar.f91744j.getAndIncrement();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z10) {
                C.add(new bs.a(cVar));
            }
            bs.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0309 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void a(Context context, x xVar, String str, b bVar, JSONObject jSONObject) throws JSONException {
        String str2;
        String str3;
        String str4;
        boolean zA;
        Context context2;
        boolean z10;
        int i10;
        String[] strArr;
        b.a aVar = new b.a();
        aVar.f92684a = false;
        aVar.f92685b = false;
        bVar.f92681g = aVar;
        try {
            String[] strArrSplit = str.split(";");
            if (strArrSplit != null && strArrSplit.length > 0) {
                int length = strArrSplit.length;
                int i11 = 0;
                while (i11 < length) {
                    String str5 = strArrSplit[i11];
                    if (jSONObject.has(str5)) {
                        strArr = strArrSplit;
                        bVar.f92680f.putOpt(str5, jSONObject.get(str5));
                    } else {
                        strArr = strArrSplit;
                    }
                    i11++;
                    strArrSplit = strArr;
                }
            }
        } catch (Throwable th) {
            at.a(th, "at", "co");
        }
        if (y.a(jSONObject, "16H")) {
            try {
                bVar.f92683i = a(jSONObject.getJSONObject("16H").optString("able"), false);
            } catch (Throwable th2) {
                at.a(th2, "AuthConfigManager", "load 16H");
            }
        }
        if (y.a(jSONObject, "11K")) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("11K");
                aVar.f92684a = a(jSONObject2.getString("able"), false);
                if (jSONObject2.has("off")) {
                    aVar.f92686c = jSONObject2.getJSONObject("off");
                }
            } catch (Throwable th3) {
                at.a(th3, "AuthConfigManager", "load 11K");
            }
        }
        if (y.a(jSONObject, "145")) {
            try {
                bVar.f92675a = jSONObject.getJSONObject("145");
            } catch (Throwable th4) {
                at.a(th4, "AuthConfigManager", "load 145");
            }
        }
        if (y.a(jSONObject, "14D")) {
            try {
                bVar.f92676b = jSONObject.getJSONObject("14D");
            } catch (Throwable th5) {
                at.a(th5, "AuthConfigManager", "load 14D");
            }
        }
        if (y.a(jSONObject, "151")) {
            try {
                JSONObject jSONObject3 = jSONObject.getJSONObject("151");
                b.C0986b c0986b = new b.C0986b();
                if (jSONObject3 != null) {
                    c0986b.f92687a = a(jSONObject3.optString("able"), false);
                }
                bVar.f92682h = c0986b;
            } catch (Throwable th6) {
                at.a(th6, "AuthConfigManager", "load 151");
            }
        }
        if (y.a(jSONObject, "17S")) {
            try {
                JSONObject jSONObject4 = jSONObject.getJSONObject("17S");
                if (jSONObject4 != null && (zA = a(jSONObject4.optString("able"), false)) != f92659o) {
                    f92659o = zA;
                    if (context != null) {
                        SharedPreferences.Editor editorA = be.a(context, "open_common");
                        be.a(editorA, "a2", zA);
                        be.a(editorA);
                    }
                }
                if (jSONObject4 != null) {
                    boolean zA2 = a(jSONObject4.optString("static_enable"), true);
                    boolean zA3 = a(jSONObject4.optString("static_ip_direct_enable"), false);
                    int iOptInt = jSONObject4.optInt("static_timeout", 5) * 1000;
                    int iOptInt2 = jSONObject4.optInt("static_retry", 3);
                    str2 = "ustv";
                    try {
                        boolean zA4 = a(jSONObject4.optString("bgp_enable"), true);
                        str3 = "ust";
                        try {
                            boolean zA5 = a(jSONObject4.optString("bgp_ip_direct_enable"), false);
                            str4 = "umv";
                            try {
                                int iOptInt3 = jSONObject4.optInt("bgp_retry", 3);
                                boolean zA6 = a(jSONObject4.optString("perf_data_upload_enable"), false);
                                if (zA2 != f92650f || zA3 != f92651g || iOptInt != f92649e || iOptInt2 != f92669y || zA4 != f92652h || zA5 != f92653i || iOptInt3 != f92670z || zA6 != f92654j) {
                                    f92650f = zA2;
                                    f92651g = zA3;
                                    f92649e = iOptInt;
                                    f92669y = iOptInt2;
                                    f92652h = zA4;
                                    f92653i = zA5;
                                    f92670z = iOptInt3;
                                    f92654j = zA6;
                                    if (context != null) {
                                        SharedPreferences.Editor editorA2 = be.a(context, "open_common");
                                        be.a(editorA2, "a13", zA2);
                                        be.a(editorA2, "a6", zA4);
                                        be.a(editorA2, "a7", zA3);
                                        be.a(editorA2, "a8", iOptInt);
                                        be.a(editorA2, "a9", iOptInt2);
                                        be.a(editorA2, "a10", zA5);
                                        be.a(editorA2, "a11", iOptInt3);
                                        be.a(editorA2, "a12", zA6);
                                        be.a(editorA2);
                                    }
                                }
                                bs.a();
                                bs.a();
                                bs.a();
                                bs.a();
                                bs.a();
                            } catch (Throwable th7) {
                                th = th7;
                                at.a(th, "AuthConfigManager", "load 17S");
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            str4 = "umv";
                            at.a(th, "AuthConfigManager", "load 17S");
                            if (y.a(jSONObject, "15K")) {
                            }
                            if (y.a(jSONObject, "183")) {
                            }
                            if (y.a(jSONObject, "17I")) {
                            }
                            if (y.a(jSONObject, "1A4")) {
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str3 = "ust";
                        str4 = "umv";
                        at.a(th, "AuthConfigManager", "load 17S");
                        if (y.a(jSONObject, "15K")) {
                        }
                        if (y.a(jSONObject, "183")) {
                        }
                        if (y.a(jSONObject, "17I")) {
                        }
                        if (y.a(jSONObject, "1A4")) {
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
        if (y.a(jSONObject, "15K")) {
            try {
                JSONObject jSONObject5 = jSONObject.getJSONObject("15K");
                if (jSONObject5 != null) {
                    boolean zA7 = a(jSONObject5.optString("ucf"), f.f92699a);
                    boolean zA8 = a(jSONObject5.optString("fsv2"), f.f92700b);
                    boolean zA9 = a(jSONObject5.optString("usc"), f.f92701c);
                    String str6 = str4;
                    int iOptInt4 = jSONObject5.optInt(str6, f.f92702d);
                    String str7 = str3;
                    boolean zA10 = a(jSONObject5.optString(str7), f.f92703e);
                    String str8 = str2;
                    int iOptInt5 = jSONObject5.optInt(str8, f.f92704f);
                    if (zA7 == f.f92699a && zA8 == f.f92700b && zA9 == f.f92701c && iOptInt4 == (i10 = f.f92702d)) {
                        z10 = zA7;
                        if (zA10 == f.f92703e && iOptInt5 == i10) {
                            context2 = context;
                        }
                    } else {
                        z10 = zA7;
                    }
                    f.f92699a = z10;
                    f.f92700b = zA8;
                    f.f92701c = zA9;
                    f.f92702d = iOptInt4;
                    f.f92703e = zA10;
                    f.f92704f = iOptInt5;
                    context2 = context;
                    try {
                        SharedPreferences.Editor editorA3 = be.a(context2, "open_common");
                        be.a(editorA3, "ucf", f.f92699a);
                        be.a(editorA3, "fsv2", f.f92700b);
                        be.a(editorA3, "usc", f.f92701c);
                        be.a(editorA3, str6, f.f92702d);
                        be.a(editorA3, str7, f.f92703e);
                        be.a(editorA3, str8, f.f92704f);
                        be.a(editorA3);
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable th11) {
                context2 = context;
                at.a(th11, "AuthConfigManager", "load 15K");
            }
        }
        if (y.a(jSONObject, "183")) {
            try {
                br.a(xVar, jSONObject.getJSONObject("183"));
            } catch (Throwable th12) {
                at.a(th12, "AuthConfigManager", "load 183");
            }
        }
        if (y.a(jSONObject, "17I")) {
            try {
                JSONObject jSONObject6 = jSONObject.getJSONObject("17I");
                boolean zA11 = a(jSONObject6.optString("na"), false);
                boolean zA12 = a(jSONObject6.optString("aa"), false);
                ah.f91521d = zA11;
                ah.f91522e = zA12;
                SharedPreferences.Editor editorA4 = be.a(context2, "open_common");
                be.a(editorA4, "a4", zA11);
                be.a(editorA4, "a5", zA12);
                be.a(editorA4);
            } catch (Throwable th13) {
                at.a(th13, "AuthConfigManager", "load 17I");
            }
        }
        if (y.a(jSONObject, "1A4")) {
            try {
                JSONObject jSONObject7 = jSONObject.getJSONObject("1A4");
                String strOptString = jSONObject7.optString("ada");
                boolean zA13 = a(strOptString, aa.f91484c);
                long jOptLong = jSONObject7.optLong("iv", aa.f91482a);
                aa.f91485d = zA13;
                aa.f91483b = jOptLong;
                SharedPreferences.Editor editorA5 = be.a(context2, "open_common");
                be.a(editorA5, "a16", strOptString);
                be.a(editorA5, "a17", jOptLong);
                be.a(editorA5);
            } catch (Throwable th14) {
                at.a(th14, "AuthConfigManager", "load 1A4");
            }
        }
    }

    public static synchronized void b(String str, boolean z10) {
        a(str, z10, (String) null, (String) null, (String) null);
    }

    private static void a(Context context, x xVar, Throwable th) {
        a(context, xVar, th.getMessage());
    }

    public static boolean b() {
        Integer num;
        Context context = f92647c;
        if (context == null) {
            return false;
        }
        String strO = p.o(context);
        return (TextUtils.isEmpty(strO) || (num = f92661q.get(strO.toUpperCase())) == null || num.intValue() != 2) ? false : true;
    }

    public static void a(Context context, String str) {
        m.a(context, str);
    }

    private static void a(Context context, String str, String str2, e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.f92696a)) {
            return;
        }
        String strB = eVar.b();
        if (TextUtils.isEmpty(strB) || context == null) {
            return;
        }
        SharedPreferences.Editor editorA = be.a(context, str2);
        editorA.putString(str, strB);
        be.a(editorA);
    }

    public static void a(bs.c cVar) {
        if (cVar == null || f92647c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("serverip", cVar.f91749c);
        map.put("hostname", cVar.f91751e);
        map.put("path", cVar.f91750d);
        map.put("csid", cVar.f91747a);
        map.put("degrade", String.valueOf(cVar.f91748b.a()));
        map.put("errorcode", String.valueOf(cVar.f91759m));
        map.put("errorsubcode", String.valueOf(cVar.f91760n));
        map.put("connecttime", String.valueOf(cVar.f91754h));
        map.put("writetime", String.valueOf(cVar.f91755i));
        map.put("readtime", String.valueOf(cVar.f91756j));
        map.put("datasize", String.valueOf(cVar.f91758l));
        map.put("totaltime", String.valueOf(cVar.f91752f));
        String string = new JSONObject(map).toString();
        "--埋点--".concat(String.valueOf(string));
        bs.a();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            cb cbVar = new cb(f92647c, "core", "2.0", "O008");
            cbVar.a(string);
            cc.a(cbVar, f92647c);
        } catch (l unused) {
        }
    }

    private static void a(x xVar) {
        if (xVar != null) {
            try {
                if (TextUtils.isEmpty(xVar.a())) {
                    return;
                }
                String strC = xVar.c();
                if (TextUtils.isEmpty(strC)) {
                    strC = xVar.b();
                }
                if (TextUtils.isEmpty(strC)) {
                    return;
                }
                ah.a(xVar.a(), strC);
            } catch (Throwable unused) {
            }
        }
    }

    private static synchronized void a(String str, long j10, String str2) {
        try {
            if (f92666v != null && f92666v.containsKey(str)) {
                if (f92664t == null) {
                    f92664t = new ConcurrentHashMap<>(8);
                }
                f92664t.put(str, new g(Long.valueOf(j10), str2));
                Context context = f92647c;
                if (context != null) {
                    SharedPreferences.Editor editorA = be.a(context, "open_common");
                    be.a(editorA, str, j10);
                    be.a(editorA, str + "lct-info", str2);
                    be.a(editorA);
                }
            }
        } catch (Throwable th) {
            at.a(th, "at", "ucut");
        }
    }

    private static void a(String str, String str2) {
        e eVarA = a(f92647c, str, str2);
        String strA = y.a(System.currentTimeMillis(), "yyyyMMdd");
        if (!strA.equals(eVarA.f92697b)) {
            eVarA.a(strA);
            eVarA.f92698c.set(0);
        }
        eVarA.f92698c.incrementAndGet();
        a(f92647c, str, str2, eVarA);
    }

    public static synchronized void a(final String str, boolean z10, final String str2, final String str3, final String str4) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (f92665u == null) {
                f92665u = new ConcurrentHashMap<>(8);
            }
            f92665u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            if (f92666v == null) {
                return;
            }
            if (f92666v.containsKey(str)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (z10) {
                    br.a(true, str);
                }
                ct.a().b(new cu() { // from class: com.loc.n.1
                    @Override // com.loc.cu
                    public final void a() {
                        d dVar = (d) n.f92666v.get(str);
                        if (dVar == null) {
                            return;
                        }
                        a aVar = dVar.f92695c;
                        b bVarA = n.a(n.f92647c, dVar.f92693a, dVar.f92694b, str2, str3, str4);
                        if (bVarA == null || aVar == null) {
                            return;
                        }
                        aVar.a(bVarA);
                    }
                });
            }
        } catch (Throwable th) {
            at.a(th, "at", "lca");
        }
    }

    public static void a(String str, boolean z10, boolean z11, boolean z12) {
        if (TextUtils.isEmpty(str) || f92647c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("downLevel", String.valueOf(z10));
        map.put("ant", p.j(f92647c) == 0 ? "0" : "1");
        map.put("type", z12 ? z10 ? f92657m : f92658n : z10 ? f92655k : f92656l);
        map.put("status", z11 ? "0" : "1");
        String string = new JSONObject(map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            cb cbVar = new cb(f92647c, "core", "2.0", "O002");
            cbVar.a(string);
            cc.a(cbVar, f92647c);
        } catch (l unused) {
        }
    }

    public static void a(boolean z10, bs.a aVar) {
        if (!D || aVar == null) {
            return;
        }
        synchronized (C) {
            if (z10) {
                try {
                    Iterator<bs.a> it = C.iterator();
                    while (it.hasNext()) {
                        bs.a next = it.next();
                        if (next.f91736b.equals(aVar.f91736b) && next.f91739e.equals(aVar.f91739e) && next.f91740f == aVar.f91740f) {
                            if (next.f91744j == aVar.f91744j) {
                                it.remove();
                            } else {
                                next.f91744j.set(next.f91744j.get() - aVar.f91744j.get());
                            }
                            bs.a();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            D = false;
            Iterator<bs.a> it2 = C.iterator();
            while (true) {
                bs.a();
                if (it2.hasNext()) {
                    bs.a next2 = it2.next();
                    String str = next2.f91739e;
                    Objects.toString(next2.f91744j);
                } else {
                    bs.a();
                }
            }
        }
    }

    public static void a(boolean z10, String str) {
        String str2;
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            bs.a();
            if (f92650f || z10) {
                if ((f92653i || !z10) && !TextUtils.isEmpty(str)) {
                    if (z10) {
                        if (B.get(str) != null) {
                            return;
                        }
                        B.put(str, Boolean.TRUE);
                        str2 = "a15";
                    } else {
                        if (A.get(str) != null) {
                            return;
                        }
                        A.put(str, Boolean.TRUE);
                        str2 = "a14";
                    }
                    a(b(str, str2), "open_common");
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a() {
        e eVarA;
        if (f92647c != null) {
            i();
            if (!c()) {
                return false;
            }
            if (b()) {
                return true;
            }
        }
        return f92659o && (eVarA = a(f92647c, "IPV6_CONFIG_NAME", "open_common")) != null && eVarA.a() < 5;
    }

    public static synchronized boolean a(String str, long j10) {
        boolean z10 = false;
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            g gVarF = f(str);
            long jLongValue = 0;
            if (j10 != (gVarF != null ? gVarF.f92705a : 0L)) {
                if (f92665u != null && f92665u.containsKey(str)) {
                    jLongValue = f92665u.get(str).longValue();
                }
                if (SystemClock.elapsedRealtime() - jLongValue > 30000) {
                    z10 = true;
                }
            }
        } catch (Throwable unused) {
        }
        return z10;
    }

    public static boolean a(String str, boolean z10) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = URLDecoder.decode(str).split("/");
                return strArrSplit[strArrSplit.length - 1].charAt(4) % 2 == 1;
            }
        } catch (Throwable unused) {
        }
        return z10;
    }

    private static boolean a(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }
}