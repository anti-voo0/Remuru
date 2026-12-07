package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import androidx.media3.datasource.cache.CacheDataSink;
import com.loc.n;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AuthUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fu {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile boolean f92440i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f92441j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int f92442k = 1000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f92443l = 200;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f92444m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f92445n = 20;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f92446o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile int f92447p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static boolean f92448q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static boolean f92449r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static int f92450s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static long f92451t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static ArrayList<String> f92452u = new ArrayList<>();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static ArrayList<String> f92453v = new ArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static volatile boolean f92454w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static boolean f92455x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static long f92456y = 300000;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static boolean f92457z = false;
    private static double A = 0.618d;
    private static boolean B = true;
    private static int C = 80;
    private static int D = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static long f92432a = 3600000;
    private static boolean E = false;
    private static boolean F = true;
    private static boolean G = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile long f92433b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f92434c = false;
    private static boolean H = true;
    private static long I = -1;
    private static boolean J = true;
    private static int K = 1;
    private static boolean L = false;
    private static int M = 5;
    private static boolean N = false;
    private static String O = "CMjAzLjEwNy4xLjEvMTU0MDgxL2Q";
    private static long P = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f92435d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f92436e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f92437f = CacheDataSink.f49893l;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f92438g = 10800000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f92439h = false;

    public static void a(final Context context) {
        if (f92440i) {
            return;
        }
        f92440i = true;
        n.a(context, fv.c(), fv.d(), new n.a() { // from class: com.loc.fu.1
            @Override // com.loc.n.a
            public final void a(n.b bVar) {
                fu.a(context, bVar);
            }
        });
    }

    public static int b() {
        return f92443l;
    }

    public static int c() {
        if (f92447p < 0) {
            f92447p = 0;
        }
        return f92447p;
    }

    public static long d() {
        return f92456y;
    }

    private static void e(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean zA = n.a(jSONObject.optString("re"), false);
            f92434c = zA;
            gc.a(editor, "fr", zA);
        } catch (Throwable th) {
            fv.a(th, "AuthUtil", "checkReLocationAble");
        }
    }

    private static void f(JSONObject jSONObject, SharedPreferences.Editor editor) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("15O");
            if (jSONObjectOptJSONObject != null) {
                if (n.a(jSONObjectOptJSONObject.optString("able"), false) && ((jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("fl")) == null || jSONArrayOptJSONArray.length() <= 0 || jSONArrayOptJSONArray.toString().contains(Build.MANUFACTURER))) {
                    I = jSONObjectOptJSONObject.optInt("iv", 30) * 1000;
                } else {
                    I = -1L;
                }
                gc.a(editor, "awsi", I);
            }
        } catch (Throwable unused) {
        }
    }

    public static double g() {
        return A;
    }

    private static void h(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("15U");
            if (jSONObjectOptJSONObject != null) {
                boolean zA = n.a(jSONObjectOptJSONObject.optString("able"), true);
                int iOptInt = jSONObjectOptJSONObject.optInt("yn", K);
                P = jSONObjectOptJSONObject.optLong("sysTime", P);
                gc.a(editor, "15ua", zA);
                gc.a(editor, "15un", iOptInt);
                gc.a(editor, "15ust", P);
            }
        } catch (Throwable unused) {
        }
    }

    public static int i() {
        return C;
    }

    public static int j() {
        return D;
    }

    public static boolean k() {
        return F;
    }

    public static boolean l() {
        return G;
    }

    public static boolean m() {
        return f92434c;
    }

    public static boolean n() {
        return H;
    }

    public static long o() {
        return I;
    }

    public static boolean p() {
        return N;
    }

    public static boolean q() {
        return L;
    }

    public static String r() {
        return y.c(O);
    }

    public static boolean s() {
        return J && K > 0;
    }

    public static int t() {
        return K;
    }

    public static long u() {
        return P;
    }

    private static void a(Context context, JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("13S");
            if (jSONObjectOptJSONObject != null) {
                try {
                    long jOptInt = jSONObjectOptJSONObject.optInt("at", org.objectweb.asm.w.f117685j2) * 60000;
                    f92432a = jOptInt;
                    gc.a(editor, "13S_at", jOptInt);
                } catch (Throwable th) {
                    fv.a(th, "AuthUtil", "requestSdkAuthInterval");
                }
                e(jSONObjectOptJSONObject, editor);
                try {
                    boolean zA = n.a(jSONObjectOptJSONObject.optString("nla"), true);
                    F = zA;
                    gc.a(editor, "13S_nla", zA);
                } catch (Throwable unused) {
                }
                try {
                    boolean zA2 = n.a(jSONObjectOptJSONObject.optString("asw"), true);
                    H = zA2;
                    gc.a(editor, "asw", zA2);
                } catch (Throwable unused2) {
                }
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("mlpl");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || context == null) {
                        G = false;
                        gc.a(editor, "13S_mlpl");
                    } else {
                        gc.a(editor, "13S_mlpl", y.b(jSONArrayOptJSONArray.toString()));
                        G = a(context, jSONArrayOptJSONArray);
                    }
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable th2) {
            fv.a(th2, "AuthUtil", "loadConfigAbleStatus");
        }
    }

    public static void b(Context context) {
        if (f92454w) {
            return;
        }
        f92454w = true;
        try {
            f92441j = gc.a(context, "pref", "exception", f92441j);
            c(context);
        } catch (Throwable th) {
            fv.a(th, "AuthUtil", "loadLastAbleState p1");
        }
        try {
            f92442k = gc.a(context, "pref", "fn", f92442k);
            f92443l = gc.a(context, "pref", "mpn", f92443l);
            f92444m = gc.a(context, "pref", "igu", f92444m);
            f92445n = gc.a(context, "pref", "ms", f92445n);
            f92447p = gc.a(context, "pref", "rot", 0);
            int iA = gc.a(context, "pref", "pms", 0);
            f92446o = iA;
            ca.a(f92442k, f92444m, f92445n, iA);
            cc.a(f92444m, f92446o);
        } catch (Throwable th2) {
            fv.a(th2, "AuthUtil", "loadLastAbleState p2");
        }
        try {
            f92455x = gc.a(context, "pref", "ca", f92455x);
            f92456y = gc.a(context, "pref", "ct", f92456y);
            f92457z = gc.a(context, "pref", "11G_fa", f92457z);
            double dDoubleValue = Double.valueOf(gc.a(context, "pref", "11G_ms", String.valueOf(A))).doubleValue();
            A = dDoubleValue;
            A = Math.max(0.2d, dDoubleValue);
        } catch (Throwable th3) {
            fv.a(th3, "AuthUtil", "loadLastAbleState p3");
        }
        try {
            f92434c = gc.a(context, "pref", "fr", f92434c);
        } catch (Throwable th4) {
            fv.a(th4, "AuthUtil", "loadLastAbleState p4");
        }
        try {
            H = gc.a(context, "pref", "asw", H);
        } catch (Throwable th5) {
            fv.a(th5, "AuthUtil", "loadLastAbleState p5");
        }
        try {
            I = gc.a(context, "pref", "awsi", I);
        } catch (Throwable th6) {
            fv.a(th6, "AuthUtil", "loadLastAbleState p6");
        }
        try {
            J = gc.a(context, "pref", "15ua", J);
            K = gc.a(context, "pref", "15un", K);
            P = gc.a(context, "pref", "15ust", P);
        } catch (Throwable th7) {
            fv.a(th7, "AuthUtil", "loadLastAbleState p7");
        }
        try {
            L = gc.a(context, "pref", "ok9", L);
            M = gc.a(context, "pref", "ok10", M);
            O = gc.a(context, "pref", "ok11", O);
        } catch (Throwable th8) {
            fv.a(th8, "AuthUtil", "loadLastAbleState p8");
        }
        try {
            f92435d = gc.a(context, "pref", "17ya", false);
            f92436e = gc.a(context, "pref", "17ym", false);
            f92438g = gc.a(context, "pref", "17yi", 2) * 3600000;
            f92437f = gc.a(context, "pref", "17yx", 100) * 1024;
        } catch (Throwable th9) {
            fv.a(th9, "AuthUtil", "loadLastAbleState p9");
        }
        try {
            f92433b = gd.b();
            f92432a = gc.a(context, "pref", "13S_at", f92432a);
            F = gc.a(context, "pref", "13S_nla", F);
            B = gc.a(context, "pref", "13J_able", B);
            C = gc.a(context, "pref", "13J_c", C);
            D = gc.a(context, "pref", "13J_t", D);
        } catch (Throwable th10) {
            fv.a(th10, "AuthUtil", "loadLastAbleState p10");
        }
        n.b(context);
        try {
            String strA = gc.a(context, "pref", "13S_mlpl", (String) null);
            if (!TextUtils.isEmpty(strA)) {
                G = a(context, new JSONArray(y.c(strA)));
            }
        } catch (Throwable th11) {
            fv.a(th11, "AuthUtil", "loadLastAbleState p11");
        }
        try {
            boolean zA = gc.a(context, "pref", "197a", false);
            String strA2 = gc.a(context, "pref", "197dv", "");
            String strA3 = gc.a(context, "pref", "197tv", "");
            if (zA && fv.f92459a.equals(strA2)) {
                for (String str : fv.f92460b) {
                    if (str.equals(strA3)) {
                        fv.f92459a = strA3;
                    }
                }
            }
        } catch (Throwable th12) {
            fv.a(th12, "AuthUtil", "loadLastAbleState p12");
        }
        try {
            f92439h = gc.a(context, "pref", "1A6", f92439h);
        } catch (Throwable th13) {
            fv.a(th13, "AuthUtil", "loadSdkEnableConfig p13");
        }
    }

    public static void c(Context context) {
        try {
            x xVarC = fv.c();
            xVarC.a(f92441j);
            aw.a(context, xVarC);
        } catch (Throwable unused) {
        }
    }

    private static void d(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("13J");
            if (jSONObjectOptJSONObject != null) {
                boolean zA = n.a(jSONObjectOptJSONObject.optString("able"), true);
                B = zA;
                if (zA) {
                    C = jSONObjectOptJSONObject.optInt("c", C);
                    D = jSONObjectOptJSONObject.optInt("t", D);
                }
                gc.a(editor, "13J_able", B);
                gc.a(editor, "13J_c", C);
                gc.a(editor, "13J_t", D);
            }
        } catch (Throwable th) {
            fv.a(th, "AuthUtil", "loadConfigDataGpsGeoAble");
        }
    }

    public static boolean e() {
        return f92455x;
    }

    public static boolean f() {
        return f92457z;
    }

    private static void g(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("17Y");
            if (jSONObject2 != null) {
                boolean zA = n.a(jSONObject2.optString("able"), false);
                f92435d = zA;
                gc.a(editor, "17ya", zA);
                boolean zA2 = n.a(jSONObject2.optString("mup"), false);
                f92436e = zA2;
                gc.a(editor, "17ym", zA2);
                int iOptInt = jSONObject2.optInt("max", 20);
                if (iOptInt > 0) {
                    gc.a(editor, "17yx", iOptInt);
                    f92437f = iOptInt * 1024;
                }
                int iOptInt2 = jSONObject2.optInt("inv", 3);
                if (iOptInt2 > 0) {
                    gc.a(editor, "17yi", iOptInt2);
                    f92438g = iOptInt2 * 3600000;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean h() {
        return B;
    }

    private static void i(JSONObject jSONObject, SharedPreferences.Editor editor) {
        int i10;
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("17J");
            if (jSONObjectOptJSONObject != null) {
                boolean zA = n.a(jSONObjectOptJSONObject.optString("able"), false);
                L = zA;
                gc.a(editor, "ok9", zA);
                if (zA) {
                    String strOptString = jSONObjectOptJSONObject.optString("auth");
                    String strOptString2 = jSONObjectOptJSONObject.optString("ht");
                    O = strOptString2;
                    gc.a(editor, "ok11", strOptString2);
                    n.a(strOptString, false);
                    N = n.a(jSONObjectOptJSONObject.optString("nr"), false);
                    String strOptString3 = jSONObjectOptJSONObject.optString("tm");
                    if (TextUtils.isEmpty(strOptString3) || (i10 = Integer.parseInt(strOptString3)) <= 0 || i10 >= 20) {
                        return;
                    }
                    M = i10;
                    gc.a(editor, "ok10", i10);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(n.b bVar, SharedPreferences.Editor editor) {
        try {
            n.b.a aVar = bVar.f92681g;
            if (aVar != null) {
                boolean z10 = aVar.f92684a;
                f92441j = z10;
                gc.a(editor, "exception", z10);
                JSONObject jSONObject = aVar.f92686c;
                if (jSONObject != null) {
                    f92442k = jSONObject.optInt("fn", f92442k);
                    int iOptInt = jSONObject.optInt("mpn", f92443l);
                    f92443l = iOptInt;
                    if (iOptInt > 500) {
                        f92443l = 500;
                    }
                    if (f92443l < 30) {
                        f92443l = 30;
                    }
                    f92444m = n.a(jSONObject.optString("igu"), false);
                    f92445n = jSONObject.optInt("ms", f92445n);
                    f92447p = jSONObject.optInt("rot", 0);
                    f92446o = jSONObject.optInt("pms", 0);
                }
                ca.a(f92442k, f92444m, f92445n, f92446o);
                cc.a(f92444m, f92446o);
                gc.a(editor, "fn", f92442k);
                gc.a(editor, "mpn", f92443l);
                gc.a(editor, "igu", f92444m);
                gc.a(editor, "ms", f92445n);
                gc.a(editor, "rot", f92447p);
                gc.a(editor, "pms", f92446o);
            }
        } catch (Throwable th) {
            fv.a(th, "AuthUtil", "loadConfigDataUploadException");
        }
    }

    private static void b(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("197");
            if (jSONObject2 != null) {
                boolean zA = n.a(jSONObject2.optString("able"), false);
                gc.a(editor, "197a", zA);
                if (zA) {
                    gc.a(editor, "197dv", jSONObject2.optString("sv", ""));
                    gc.a(editor, "197tv", jSONObject2.optString("tv", ""));
                } else {
                    gc.a(editor, "197dv", "");
                    gc.a(editor, "197tv", "");
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void c(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("1A6");
            if (jSONObject2 != null) {
                boolean zA = n.a(jSONObject2.optString("ic"), false);
                gc.a(editor, "1A6", zA);
                f92439h = zA;
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("11G");
            if (jSONObjectOptJSONObject != null) {
                boolean zA = n.a(jSONObjectOptJSONObject.optString("able"), true);
                f92455x = zA;
                if (zA) {
                    f92456y = jSONObjectOptJSONObject.optInt("c", 300) * 1000;
                }
                f92457z = n.a(jSONObjectOptJSONObject.optString("fa"), false);
                A = Math.min(1.0d, Math.max(0.2d, jSONObjectOptJSONObject.optDouble("ms", 0.618d)));
                gc.a(editor, "ca", f92455x);
                gc.a(editor, "ct", f92456y);
                gc.a(editor, "11G_fa", f92457z);
                gc.a(editor, "11G_ms", String.valueOf(A));
            }
        } catch (Throwable th) {
            fv.a(th, "AuthUtil", "loadConfigDataCacheAble");
        }
    }

    public static boolean a() {
        return f92441j;
    }

    public static boolean a(long j10) {
        if (!f92455x) {
            return false;
        }
        long jA = gd.a() - j10;
        long j11 = f92456y;
        return j11 < 0 || jA < j11;
    }

    static boolean a(Context context, n.b bVar) {
        SharedPreferences.Editor editorA;
        try {
            editorA = gc.a(context, "pref");
        } catch (Throwable unused) {
            editorA = null;
        }
        try {
            a(bVar, editorA);
            c(context);
            JSONObject jSONObject = bVar.f92680f;
            if (jSONObject == null) {
                if (editorA != null) {
                    try {
                        gc.a(editorA);
                    } catch (Throwable unused2) {
                    }
                }
                return true;
            }
            a(context, jSONObject, editorA);
            a(jSONObject, editorA);
            d(jSONObject, editorA);
            f(jSONObject, editorA);
            h(jSONObject, editorA);
            g(jSONObject, editorA);
            i(jSONObject, editorA);
            b(jSONObject, editorA);
            c(jSONObject, editorA);
            if (editorA != null) {
                try {
                    gc.a(editorA);
                } catch (Throwable unused3) {
                }
            }
            return true;
        } catch (Throwable unused4) {
            if (editorA == null) {
                return false;
            }
            try {
                gc.a(editorA);
                return false;
            } catch (Throwable unused5) {
                return false;
            }
        }
    }

    private static boolean a(Context context, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0 && context != null) {
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        if (gd.b(context, jSONArray.getString(i10))) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}