package com.loc;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: AAIDManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ad f91496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f91497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f91498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f91499d;

    private ad(Context context) {
        this.f91499d = context;
    }

    public static ad a(Context context) {
        if (f91496a == null) {
            synchronized (ad.class) {
                try {
                    if (f91496a == null) {
                        f91496a = new ad(context);
                    }
                } finally {
                }
            }
        }
        return f91496a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            if (f91497b) {
                f91497b = false;
                return;
            }
            f91497b = true;
            ab abVar = new ab(this.f91499d);
            new bp();
            bv bvVarA = bp.a(abVar);
            if (bvVarA != null) {
                JSONObject jSONObject = new JSONObject(y.a(ac.a(bvVarA.f91808a, y.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes())));
                if (jSONObject.optBoolean("suc")) {
                    z.f(this.f91499d, abVar.f91486a);
                    z.g(this.f91499d, abVar.f91487b);
                    z.h(this.f91499d, abVar.f91488c);
                    z.i(this.f91499d, abVar.f91489d);
                    z.j(this.f91499d, abVar.f91490e);
                    z.k(this.f91499d, abVar.f91491f);
                    z.l(this.f91499d, abVar.f91492g);
                    z.b(this.f91499d, abVar.f91494i);
                    z.m(this.f91499d, abVar.f91493h);
                    z.a(this.f91499d, SystemClock.elapsedRealtime());
                    String strOptString = jSONObject.optString("aaid", "");
                    String strOptString2 = jSONObject.optString("resetToken", "");
                    String strOptString3 = jSONObject.optString("uabc", "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        z.c(this.f91499d, strOptString);
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        z.e(this.f91499d, strOptString2);
                    }
                    if (!TextUtils.isEmpty(strOptString3)) {
                        z.d(this.f91499d, strOptString3);
                    }
                }
            }
            f91497b = false;
        } catch (Throwable unused) {
            f91497b = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            if (f91498c) {
                f91498c = false;
                return;
            }
            f91498c = true;
            ae aeVar = new ae(this.f91499d);
            new bp();
            bv bvVarA = bp.a(aeVar);
            if (bvVarA != null) {
                JSONObject jSONObject = new JSONObject(y.a(ac.a(bvVarA.f91808a, y.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes())));
                if (jSONObject.optBoolean("suc")) {
                    z.f(this.f91499d, aeVar.f91502a);
                    z.g(this.f91499d, aeVar.f91503b);
                    z.h(this.f91499d, aeVar.f91504c);
                    z.i(this.f91499d, aeVar.f91505d);
                    z.j(this.f91499d, aeVar.f91506e);
                    z.k(this.f91499d, aeVar.f91507f);
                    z.l(this.f91499d, aeVar.f91508g);
                    z.b(this.f91499d, aeVar.f91510i);
                    z.m(this.f91499d, aeVar.f91509h);
                    z.a(this.f91499d, SystemClock.elapsedRealtime());
                    String strOptString = jSONObject.optString("aaid", "");
                    String strOptString2 = jSONObject.optString("resetToken", "");
                    String strOptString3 = jSONObject.optString("uabc", "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        z.c(this.f91499d, strOptString);
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        z.e(this.f91499d, strOptString2);
                    }
                    if (!TextUtils.isEmpty(strOptString3)) {
                        z.d(this.f91499d, strOptString3);
                    }
                }
            }
            f91498c = false;
        } catch (Throwable unused) {
            f91498c = false;
        }
    }

    public final String a() {
        ct ctVarA;
        cu cuVar;
        String strC = "";
        try {
            if (aa.f91485d) {
                strC = z.c(this.f91499d);
                long jD = z.d(this.f91499d);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (TextUtils.isEmpty(strC)) {
                    ctVarA = ct.a();
                    cuVar = new cu() { // from class: com.loc.ad.1
                        @Override // com.loc.cu
                        public final void a() {
                            ad.this.b();
                        }
                    };
                } else if (jElapsedRealtime - jD > aa.f91483b) {
                    ctVarA = ct.a();
                    cuVar = new cu() { // from class: com.loc.ad.2
                        @Override // com.loc.cu
                        public final void a() {
                            ad.this.c();
                        }
                    };
                }
                ctVarA.b(cuVar);
                return strC;
            }
        } catch (Throwable unused) {
        }
        return strC;
    }
}