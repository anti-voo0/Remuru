package com.google.firebase.messaging;

import android.R;
import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.y;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CommonNotificationBuilder.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f89750h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f89743a = "com.google.firebase.messaging.default_notification_color";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f89744b = "com.google.firebase.messaging.default_notification_icon";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f89745c = "com.google.firebase.messaging.default_notification_channel_id";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f89746d = "fcm_fallback_notification_channel";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f89747e = "fcm_fallback_notification_channel_label";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f89748f = "Misc";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f89749g = "com.google.android.c2dm.intent.RECEIVE";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicInteger f89751i = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX INFO: compiled from: CommonNotificationBuilder.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y.n f89752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f89753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f89754c;

        a(y.n nVar, String str, int i10) {
            this.f89752a = nVar;
            this.f89753b = str;
            this.f89754c = i10;
        }
    }

    private d() {
    }

    @androidx.annotation.q0
    private static PendingIntent a(Context context, p0 p0Var, String str, PackageManager packageManager) {
        Intent intentF = f(str, p0Var, packageManager);
        if (intentF == null) {
            return null;
        }
        intentF.addFlags(67108864);
        intentF.putExtras(p0Var.A());
        if (p0Var.a("google.c.a.e")) {
            intentF.putExtra("gcm.n.analytics_data", p0Var.z());
        }
        return PendingIntent.getActivity(context, f89751i.incrementAndGet(), intentF, 1140850688);
    }

    @androidx.annotation.q0
    private static PendingIntent b(Context context, Context context2, p0 p0Var) {
        if (p0Var.a("google.c.a.e")) {
            return c(context, context2, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(p0Var.z()));
        }
        return null;
    }

    private static PendingIntent c(Context context, Context context2, Intent intent) {
        return PendingIntent.getBroadcast(context, f89751i.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(context2.getPackageName()).putExtra("wrapped_intent", intent), 1140850688);
    }

    public static a d(Context context, Context context2, p0 p0Var, String str, Bundle bundle) {
        String packageName = context2.getPackageName();
        Resources resources = context2.getResources();
        PackageManager packageManager = context2.getPackageManager();
        y.n nVar = new y.n(context2, str);
        String strN = p0Var.n(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strN)) {
            nVar.O(strN);
        }
        String strN2 = p0Var.n(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strN2)) {
            nVar.N(strN2);
            y.l lVar = new y.l();
            lVar.A(strN2);
            nVar.z0(lVar);
        }
        nVar.t0(m(packageManager, resources, packageName, p0Var.p("gcm.n.icon"), bundle));
        Uri uriN = n(packageName, p0Var, resources);
        if (uriN != null) {
            nVar.x0(uriN);
        }
        nVar.M(a(context, p0Var, packageName, packageManager));
        PendingIntent pendingIntentB = b(context, context2, p0Var);
        if (pendingIntentB != null) {
            nVar.T(pendingIntentB);
        }
        Integer numH = h(context2, p0Var.p("gcm.n.color"), bundle);
        if (numH != null) {
            nVar.I(numH.intValue());
        }
        nVar.C(!p0Var.a("gcm.n.sticky"));
        nVar.e0(p0Var.a("gcm.n.local_only"));
        String strP = p0Var.p("gcm.n.ticker");
        if (strP != null) {
            nVar.B0(strP);
        }
        Integer numM = p0Var.m();
        if (numM != null) {
            nVar.k0(numM.intValue());
        }
        Integer numR = p0Var.r();
        if (numR != null) {
            nVar.G0(numR.intValue());
        }
        Integer numL = p0Var.l();
        if (numL != null) {
            nVar.h0(numL.intValue());
        }
        Long lJ = p0Var.j("gcm.n.event_time");
        if (lJ != null) {
            nVar.r0(true);
            nVar.H0(lJ.longValue());
        }
        long[] jArrQ = p0Var.q();
        if (jArrQ != null) {
            nVar.F0(jArrQ);
        }
        int[] iArrE = p0Var.e();
        if (iArrE != null) {
            nVar.d0(iArrE[0], iArrE[1], iArrE[2]);
        }
        nVar.S(i(p0Var));
        return new a(nVar, o(p0Var), 0);
    }

    static a e(Context context, p0 p0Var) {
        Bundle bundleJ = j(context.getPackageManager(), context.getPackageName());
        return d(context, context, p0Var, k(context, p0Var.k(), bundleJ), bundleJ);
    }

    private static Intent f(String str, p0 p0Var, PackageManager packageManager) {
        String strP = p0Var.p("gcm.n.click_action");
        if (!TextUtils.isEmpty(strP)) {
            Intent intent = new Intent(strP);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        Uri uriF = p0Var.f();
        if (uriF == null) {
            return packageManager.getLaunchIntentForPackage(str);
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setPackage(str);
        intent2.setData(uriF);
        return intent2;
    }

    private static int g() {
        return f89751i.incrementAndGet();
    }

    private static Integer h(Context context, String str, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
            }
        }
        int i10 = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i10 == 0) {
            return null;
        }
        try {
            return Integer.valueOf(androidx.core.content.e.getColor(context, i10));
        } catch (Resources.NotFoundException unused2) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    private static int i(p0 p0Var) {
        boolean zA = p0Var.a("gcm.n.default_sound");
        ?? r02 = zA;
        if (p0Var.a("gcm.n.default_vibrate_timings")) {
            r02 = (zA ? 1 : 0) | 2;
        }
        return p0Var.a("gcm.n.default_light_settings") ? r02 | 4 : r02;
    }

    private static Bundle j(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null) {
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    return bundle;
                }
            }
        } catch (PackageManager.NameNotFoundException e10) {
            e10.toString();
        }
        return Bundle.EMPTY;
    }

    @TargetApi(26)
    @androidx.annotation.m1
    public static String k(Context context, String str, Bundle bundle) {
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (!TextUtils.isEmpty(str) && notificationManager.getNotificationChannel(str) != null) {
                return str;
            }
            String string = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (!TextUtils.isEmpty(string) && notificationManager.getNotificationChannel(string) != null) {
                return string;
            }
            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", identifier == 0 ? "Misc" : context.getString(identifier), 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static int l(int i10) {
        return i10 | 67108864;
    }

    private static int m(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && p(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && p(resources, identifier2)) {
                return identifier2;
            }
        }
        int i10 = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i10 == 0 || !p(resources, i10)) {
            try {
                i10 = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e10) {
                e10.toString();
            }
        }
        return (i10 == 0 || !p(resources, i10)) ? R.drawable.sym_def_app_icon : i10;
    }

    private static Uri n(String str, p0 p0Var, Resources resources) {
        String strO = p0Var.o();
        if (TextUtils.isEmpty(strO)) {
            return null;
        }
        if ("default".equals(strO) || resources.getIdentifier(strO, "raw", str) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        return Uri.parse("android.resource://" + str + "/raw/" + strO);
    }

    private static String o(p0 p0Var) {
        String strP = p0Var.p("gcm.n.tag");
        if (!TextUtils.isEmpty(strP)) {
            return strP;
        }
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    @TargetApi(26)
    private static boolean p(Resources resources, int i10) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            return !(resources.getDrawable(i10, null) instanceof AdaptiveIconDrawable);
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }

    static boolean q(@androidx.annotation.o0 p0 p0Var) {
        return p0Var.a("google.c.a.e");
    }
}