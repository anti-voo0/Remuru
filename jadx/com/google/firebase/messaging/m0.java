package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.reporting.a;
import com.google.firebase.messaging.reporting.b;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: MessagingAnalytics.java */
/* JADX INFO: loaded from: classes5.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f89963a = "Firebase";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f89964b = "notification";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f89965c = "com.google.firebase.messaging";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f89966d = "export_to_big_query";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f89967e = "delivery_metrics_exported_to_big_query_enabled";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f89968f = 111881503;

    @androidx.annotation.m1
    static void A(String str, Bundle bundle) {
        try {
            com.google.firebase.g.p();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String strR = r(bundle);
            if (strR != null) {
                bundle2.putString("_nt", strR);
            }
            String string5 = bundle.getString("google.c.a.ts");
            if (string5 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string5));
                } catch (NumberFormatException unused) {
                }
            }
            String strT = t(bundle);
            if (strT != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(strT));
                } catch (NumberFormatException unused2) {
                }
            }
            String strN = n(bundle);
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", strN);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                bundle2.toString();
            }
            com.google.firebase.analytics.connector.a aVar = (com.google.firebase.analytics.connector.a) com.google.firebase.g.p().l(com.google.firebase.analytics.connector.a.class);
            if (aVar != null) {
                aVar.a("fcm", str, bundle2);
            }
        } catch (IllegalStateException unused3) {
        }
    }

    static void B(boolean z10) {
        com.google.firebase.g.p().n().getSharedPreferences("com.google.firebase.messaging", 0).edit().putBoolean("export_to_big_query", z10).apply();
    }

    private static void C(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (!"1".equals(bundle.getString("google.c.a.tc"))) {
            Log.isLoggable("FirebaseMessaging", 3);
            return;
        }
        com.google.firebase.analytics.connector.a aVar = (com.google.firebase.analytics.connector.a) com.google.firebase.g.p().l(com.google.firebase.analytics.connector.a.class);
        Log.isLoggable("FirebaseMessaging", 3);
        if (aVar != null) {
            String string = bundle.getString("google.c.a.c_id");
            aVar.b("fcm", "_ln", string);
            Bundle bundle2 = new Bundle();
            bundle2.putString("source", "Firebase");
            bundle2.putString("medium", "notification");
            bundle2.putString("campaign", string);
            aVar.a("fcm", "_cmp", bundle2);
        }
    }

    public static boolean D(Intent intent) {
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) {
            return false;
        }
        return a();
    }

    public static boolean E(Intent intent) {
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) {
            return false;
        }
        return F(intent.getExtras());
    }

    public static boolean F(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return "1".equals(bundle.getString("google.c.a.e"));
    }

    static boolean a() {
        Context contextN;
        SharedPreferences sharedPreferences;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            com.google.firebase.g.p();
            contextN = com.google.firebase.g.p().n();
            sharedPreferences = contextN.getSharedPreferences("com.google.firebase.messaging", 0);
        } catch (PackageManager.NameNotFoundException | IllegalStateException unused) {
        }
        if (sharedPreferences.contains("export_to_big_query")) {
            return sharedPreferences.getBoolean("export_to_big_query", false);
        }
        PackageManager packageManager = contextN.getPackageManager();
        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextN.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
            return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
        }
        return false;
    }

    static com.google.firebase.messaging.reporting.a b(a.b bVar, Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }
        a.C0966a c0966aQ = com.google.firebase.messaging.reporting.a.q();
        c0966aQ.p(s(extras));
        c0966aQ.g(bVar);
        c0966aQ.h(f(extras));
        c0966aQ.k(o());
        c0966aQ.n(a.d.ANDROID);
        c0966aQ.j(m(extras));
        String strH = h(extras);
        if (strH != null) {
            c0966aQ.i(strH);
        }
        String strR = r(extras);
        if (strR != null) {
            c0966aQ.o(strR);
        }
        String string = extras.getString("collapse_key");
        if (string != null) {
            c0966aQ.e(string);
        }
        String string2 = extras.getString("google.c.a.m_l");
        if (string2 != null) {
            c0966aQ.b(string2);
        }
        String string3 = extras.getString("google.c.a.c_l");
        if (string3 != null) {
            c0966aQ.f(string3);
        }
        long jQ = q(extras);
        if (jQ > 0) {
            c0966aQ.m(jQ);
        }
        return c0966aQ.a();
    }

    @androidx.annotation.q0
    static String c(Bundle bundle) {
        return bundle.getString("collapse_key");
    }

    @androidx.annotation.q0
    static String d(Bundle bundle) {
        return bundle.getString("google.c.a.c_id");
    }

    @androidx.annotation.q0
    static String e(Bundle bundle) {
        return bundle.getString("google.c.a.c_l");
    }

    @androidx.annotation.o0
    static String f(Bundle bundle) {
        String string = bundle.getString("google.to");
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            return (String) Tasks.await(com.google.firebase.installations.j.v(com.google.firebase.g.p()).getId());
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException(e10);
        }
    }

    @androidx.annotation.q0
    static String g(Bundle bundle) {
        return bundle.getString("google.c.a.m_c");
    }

    @androidx.annotation.q0
    static String h(Bundle bundle) {
        String string = bundle.getString("google.message_id");
        return string == null ? bundle.getString("message_id") : string;
    }

    @androidx.annotation.q0
    static String i(Bundle bundle) {
        return bundle.getString("google.c.a.m_l");
    }

    @androidx.annotation.o0
    private static int j(String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    static int k(Bundle bundle) {
        int iP = p(bundle);
        if (iP == 2) {
            return 5;
        }
        return iP == 1 ? 10 : 0;
    }

    @androidx.annotation.q0
    static String l(Bundle bundle) {
        return bundle.getString("google.c.a.ts");
    }

    @androidx.annotation.o0
    static a.c m(Bundle bundle) {
        return (bundle == null || !p0.v(bundle)) ? a.c.DATA_MESSAGE : a.c.DISPLAY_NOTIFICATION;
    }

    @androidx.annotation.o0
    static String n(Bundle bundle) {
        return (bundle == null || !p0.v(bundle)) ? "data" : "display";
    }

    @androidx.annotation.o0
    static String o() {
        return com.google.firebase.g.p().n().getPackageName();
    }

    @androidx.annotation.o0
    static int p(Bundle bundle) {
        String string = bundle.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(bundle.getString("google.priority_reduced"))) {
                return 2;
            }
            string = bundle.getString("google.priority");
        }
        return j(string);
    }

    @androidx.annotation.q0
    static long q(Bundle bundle) {
        if (bundle.containsKey("google.c.sender.id")) {
            try {
                return Long.parseLong(bundle.getString("google.c.sender.id"));
            } catch (NumberFormatException unused) {
            }
        }
        com.google.firebase.g gVarP = com.google.firebase.g.p();
        String strM = gVarP.s().m();
        if (strM != null) {
            try {
                return Long.parseLong(strM);
            } catch (NumberFormatException unused2) {
            }
        }
        String strJ = gVarP.s().j();
        try {
            if (!strJ.startsWith("1:")) {
                return Long.parseLong(strJ);
            }
            String[] strArrSplit = strJ.split(":");
            if (strArrSplit.length < 2) {
                return 0L;
            }
            String str = strArrSplit[1];
            if (str.isEmpty()) {
                return 0L;
            }
            return Long.parseLong(str);
        } catch (NumberFormatException unused3) {
            return 0L;
        }
    }

    @androidx.annotation.q0
    static String r(Bundle bundle) {
        String string = bundle.getString("from");
        if (string == null || !string.startsWith("/topics/")) {
            return null;
        }
        return string;
    }

    @androidx.annotation.o0
    static int s(Bundle bundle) {
        Object obj = bundle.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Objects.toString(obj);
            return 0;
        }
    }

    @androidx.annotation.q0
    static String t(Bundle bundle) {
        if (bundle.containsKey("google.c.a.udt")) {
            return bundle.getString("google.c.a.udt");
        }
        return null;
    }

    private static boolean u(Intent intent) {
        return "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction());
    }

    public static void v(Intent intent) {
        A("_nd", intent.getExtras());
    }

    public static void w(Intent intent) {
        A("_nf", intent.getExtras());
    }

    public static void x(Bundle bundle) {
        C(bundle);
        A("_no", bundle);
    }

    public static void y(Intent intent) {
        if (E(intent)) {
            A("_nr", intent.getExtras());
        }
        if (D(intent)) {
            z(a.b.MESSAGE_DELIVERED, intent, FirebaseMessaging.E());
        }
    }

    private static void z(a.b bVar, Intent intent, @androidx.annotation.q0 com.google.android.datatransport.m mVar) {
        com.google.firebase.messaging.reporting.a aVarB;
        if (mVar == null || (aVarB = b(bVar, intent)) == null) {
            return;
        }
        try {
            com.google.android.datatransport.i iVarB = com.google.android.datatransport.i.b(Integer.valueOf(intent.getIntExtra("google.product_id", f89968f)));
            com.google.android.datatransport.l lVarB = mVar.b("FCM_CLIENT_EVENT_LOGGING", com.google.firebase.messaging.reporting.b.class, com.google.android.datatransport.e.b("proto"), new l0());
            b.a aVarD = com.google.firebase.messaging.reporting.b.d();
            aVarD.b(aVarB);
            lVarB.b(com.google.android.datatransport.f.l(aVarD.a(), iVarB));
        } catch (RuntimeException unused) {
        }
    }
}