package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.amap.api.col.s.e;
import com.amap.api.col.s.l0;
import com.tencent.mmkv.MMKV;
import org.json.JSONObject;

/* JADX INFO: compiled from: ManifestConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static l3 f71267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f71268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static t0 f71269e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f71270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f71271b = new a("manifestThread");

    /* JADX INFO: compiled from: ManifestConfig.java */
    final class a extends HandlerThread {

        /* JADX INFO: renamed from: com.amap.api.col.s.l3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ManifestConfig.java */
        final class C0713a implements l0.b {
            C0713a() {
            }

            @Override // com.amap.api.col.s.l0.b
            public final void a(l0.c cVar) {
                b bVar;
                JSONObject jSONObject;
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObject2;
                JSONObject jSONObjectOptJSONObject2;
                Message message = new Message();
                if (cVar != null) {
                    try {
                        l0.c.a aVar = cVar.f71241g;
                        if (aVar != null) {
                            message.obj = new m3(aVar.f71245b, aVar.f71244a);
                        }
                    } catch (Throwable th) {
                        try {
                            d3.h(th, "ManifestConfig", "run");
                            if (bVar == null) {
                                return;
                            }
                        } finally {
                            message.what = 3;
                            if (l3.this.f71270a != null) {
                                l3.this.f71270a.sendMessage(message);
                            }
                        }
                    }
                }
                if (cVar != null && (jSONObject2 = cVar.f71240f) != null && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("184")) != null) {
                    l3.j(jSONObjectOptJSONObject2);
                    m.a(l3.f71268d, "amap_search", "cache_control", jSONObjectOptJSONObject2.toString());
                }
                if (cVar != null && (jSONObject = cVar.f71240f) != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("185")) != null) {
                    l3.i(jSONObjectOptJSONObject);
                    m.a(l3.f71268d, "amap_search", "parm_control", jSONObjectOptJSONObject.toString());
                }
                message.what = 3;
                if (l3.this.f71270a == null) {
                }
            }
        }

        a(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            Thread.currentThread().setName("ManifestConfigThread");
            t0 t0VarA = c3.a(false);
            l3.g(l3.f71268d);
            l0.e(l3.f71268d, t0VarA, "11K;001;184;185", new C0713a());
            try {
                Thread.sleep(10000L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: ManifestConfig.java */
    class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f71274a;

        public b(Looper looper) {
            super(looper);
            this.f71274a = "handleMessage";
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message != null && message.what == 3) {
                try {
                    m3 m3Var = (m3) message.obj;
                    if (m3Var == null) {
                        m3Var = new m3(false, false);
                    }
                    i1.g(l3.f71268d, c3.a(m3Var.a()));
                    l3.f71269e = c3.a(m3Var.a());
                } catch (Throwable th) {
                    d3.h(th, "ManifestConfig", this.f71274a);
                }
            }
        }
    }

    private l3(Context context) {
        f71268d = context;
        f71269e = c3.a(false);
        try {
            d.a();
            this.f71270a = new b(Looper.getMainLooper());
            this.f71271b.start();
        } catch (Throwable th) {
            d3.h(th, "ManifestConfig", "ManifestConfig");
        }
    }

    private static e.a b(JSONObject jSONObject, boolean z10, e.a aVar) {
        e.a aVar2;
        boolean z11;
        boolean zOptBoolean;
        e.a aVar3 = null;
        if (jSONObject != null) {
            try {
                aVar2 = new e.a();
                z11 = true;
            } catch (Throwable th) {
                th = th;
            }
            try {
                if (z10) {
                    String strOptString = jSONObject.optString("able");
                    if (aVar != null && !aVar.e()) {
                        z11 = false;
                    }
                    zOptBoolean = l0.s(strOptString, z11);
                } else {
                    if (aVar != null && !aVar.e()) {
                        z11 = false;
                    }
                    zOptBoolean = jSONObject.optBoolean("able", z11);
                }
                int iOptInt = jSONObject.optInt("timeoffset", aVar != null ? (int) aVar.f() : MMKV.f95338p);
                int iOptInt2 = jSONObject.optInt("num", aVar != null ? aVar.g() : 10);
                double dOptDouble = jSONObject.optDouble("limitDistance", aVar != null ? aVar.h() : 0.0d);
                aVar2.d(zOptBoolean);
                aVar2.c(iOptInt);
                aVar2.b(iOptInt2);
                aVar2.a(dOptDouble);
                return aVar2;
            } catch (Throwable th2) {
                th = th2;
                aVar3 = aVar2;
                th.printStackTrace();
                return aVar3;
            }
        }
        return aVar3;
    }

    public static l3 d(Context context) {
        if (f71267c == null) {
            f71267c = new l3(context);
        }
        return f71267c;
    }

    private static void e(String str, JSONObject jSONObject, e.a aVar) {
        if (jSONObject != null && jSONObject.has(str)) {
            e.b().f(str, b(jSONObject.optJSONObject(str), false, aVar));
        }
    }

    static /* synthetic */ void g(Context context) {
        try {
            String str = (String) m.b(context, "amap_search", "cache_control", "");
            if (!TextUtils.isEmpty(str)) {
                j(new JSONObject(str));
            }
            String str2 = (String) m.b(context, "amap_search", "parm_control", "");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            i(new JSONObject(str2));
        } catch (Throwable th) {
            d3.h(th, "ManifestConfig", "ManifestConfig-readAuthFromCache");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                boolean zS = l0.s(jSONObject.optString("passAreaAble"), true);
                boolean zS2 = l0.s(jSONObject.optString("truckAble"), true);
                boolean zS3 = l0.s(jSONObject.optString("poiPageAble"), true);
                boolean zS4 = l0.s(jSONObject.optString("rideAble"), true);
                boolean zS5 = l0.s(jSONObject.optString("walkAble"), true);
                boolean zS6 = l0.s(jSONObject.optString("passPointAble"), true);
                boolean zS7 = l0.s(jSONObject.optString("keyWordLenAble"), true);
                int iOptInt = jSONObject.optInt("poiPageMaxSize", 25);
                int iOptInt2 = jSONObject.optInt("passAreaMaxCount", 100);
                int iOptInt3 = jSONObject.optInt("walkMaxLength", 100);
                int iOptInt4 = jSONObject.optInt("passPointMaxCount", 6);
                int iOptInt5 = jSONObject.optInt("poiPageMaxNum", 100);
                int iOptInt6 = jSONObject.optInt("truckMaxLength", 5000);
                int iOptInt7 = jSONObject.optInt("rideMaxLength", 1200);
                int iOptInt8 = jSONObject.optInt("passAreaMaxArea", 100000000);
                int iOptInt9 = jSONObject.optInt("passAreaPointCount", 16);
                int iOptInt10 = jSONObject.optInt("keyWordLenMaxNum", 100);
                h.b().f71083a = zS;
                h.b().f71092j = iOptInt2;
                h.b().f71098p = iOptInt8;
                h.b().f71099q = iOptInt9;
                h.b().f71085c = zS2;
                h.b().f71096n = iOptInt6;
                h.b().f71086d = zS3;
                h.b().f71095m = iOptInt5;
                h.b().f71090h = iOptInt;
                h.b().f71091i = iOptInt10;
                h.b().f71084b = zS7;
                h.b().f71087e = zS4;
                h.b().f71097o = iOptInt7;
                h.b().f71088f = zS5;
                h.b().f71093k = iOptInt3;
                h.b().f71089g = zS6;
                h.b().f71094l = iOptInt4;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("able")) {
                    e.a aVarB = b(jSONObject, true, null);
                    e.b().d(aVarB);
                    if (aVarB.e()) {
                        e("regeo", jSONObject, aVarB);
                        e("geo", jSONObject, aVarB);
                        e("placeText", jSONObject, aVarB);
                        e("placeAround", jSONObject, aVarB);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}