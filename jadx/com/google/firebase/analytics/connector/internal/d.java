package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zziz;
import com.google.android.gms.measurement.internal.zzjf;
import com.google.android.gms.measurement.internal.zzjh;
import com.google.android.gms.measurement.internal.zzle;
import com.google.common.collect.k6;
import com.google.common.collect.y6;
import com.google.firebase.analytics.connector.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final y6<String> f88189a = y6.U("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k6<String> f88190b = k6.U("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k6<String> f88191c = k6.O("auto", "app", "am");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final k6<String> f88192d = k6.M("_r", "_dbg");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final k6<String> f88193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final k6<String> f88194f;

    static {
        k6.a aVar = new k6.a();
        aVar.k(zzjh.zza);
        aVar.k(zzjh.zzb);
        f88193e = aVar.e();
        f88194f = k6.M("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    public static Bundle a(a.c cVar) {
        Bundle bundle = new Bundle();
        String str = cVar.f88165a;
        if (str != null) {
            bundle.putString("origin", str);
        }
        String str2 = cVar.f88166b;
        if (str2 != null) {
            bundle.putString("name", str2);
        }
        Object obj = cVar.f88167c;
        if (obj != null) {
            zziz.zza(bundle, obj);
        }
        String str3 = cVar.f88168d;
        if (str3 != null) {
            bundle.putString("trigger_event_name", str3);
        }
        bundle.putLong("trigger_timeout", cVar.f88169e);
        String str4 = cVar.f88170f;
        if (str4 != null) {
            bundle.putString("timed_out_event_name", str4);
        }
        Bundle bundle2 = cVar.f88171g;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str5 = cVar.f88172h;
        if (str5 != null) {
            bundle.putString("triggered_event_name", str5);
        }
        Bundle bundle3 = cVar.f88173i;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", cVar.f88174j);
        String str6 = cVar.f88175k;
        if (str6 != null) {
            bundle.putString("expired_event_name", str6);
        }
        Bundle bundle4 = cVar.f88176l;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", cVar.f88177m);
        bundle.putBoolean("active", cVar.f88178n);
        bundle.putLong("triggered_timestamp", cVar.f88179o);
        return bundle;
    }

    public static a.c b(Bundle bundle) {
        Preconditions.checkNotNull(bundle);
        a.c cVar = new a.c();
        cVar.f88165a = (String) Preconditions.checkNotNull((String) zziz.zza(bundle, "origin", String.class, null));
        cVar.f88166b = (String) Preconditions.checkNotNull((String) zziz.zza(bundle, "name", String.class, null));
        cVar.f88167c = zziz.zza(bundle, "value", Object.class, null);
        cVar.f88168d = (String) zziz.zza(bundle, "trigger_event_name", String.class, null);
        cVar.f88169e = ((Long) zziz.zza(bundle, "trigger_timeout", Long.class, 0L)).longValue();
        cVar.f88170f = (String) zziz.zza(bundle, "timed_out_event_name", String.class, null);
        cVar.f88171g = (Bundle) zziz.zza(bundle, "timed_out_event_params", Bundle.class, null);
        cVar.f88172h = (String) zziz.zza(bundle, "triggered_event_name", String.class, null);
        cVar.f88173i = (Bundle) zziz.zza(bundle, "triggered_event_params", Bundle.class, null);
        cVar.f88174j = ((Long) zziz.zza(bundle, "time_to_live", Long.class, 0L)).longValue();
        cVar.f88175k = (String) zziz.zza(bundle, "expired_event_name", String.class, null);
        cVar.f88176l = (Bundle) zziz.zza(bundle, "expired_event_params", Bundle.class, null);
        cVar.f88178n = ((Boolean) zziz.zza(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
        cVar.f88177m = ((Long) zziz.zza(bundle, "creation_timestamp", Long.class, 0L)).longValue();
        cVar.f88179o = ((Long) zziz.zza(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        return cVar;
    }

    public static String c(String str) {
        String strZza = zzjf.zza(str);
        return strZza != null ? strZza : str;
    }

    public static void d(String str, String str2, Bundle bundle) {
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
    }

    public static boolean e(String str, Bundle bundle) {
        if (f88190b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        k6<String> k6Var = f88192d;
        int size = k6Var.size();
        int i10 = 0;
        while (i10 < size) {
            String str2 = k6Var.get(i10);
            i10++;
            if (bundle.containsKey(str2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean f(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (f88193e.contains(str2)) {
            return false;
        }
        k6<String> k6Var = f88194f;
        int size = k6Var.size();
        int i10 = 0;
        while (i10 < size) {
            String str3 = k6Var.get(i10);
            i10++;
            if (str2.matches(str3)) {
                return false;
            }
        }
        return true;
    }

    public static String g(String str) {
        String strZzb = zzjf.zzb(str);
        return strZzb != null ? strZzb : str;
    }

    public static boolean h(a.c cVar) {
        String str;
        if (cVar == null || (str = cVar.f88165a) == null || str.isEmpty()) {
            return false;
        }
        Object obj = cVar.f88167c;
        if ((obj != null && zzle.zza(obj) == null) || !m(str) || !f(str, cVar.f88166b)) {
            return false;
        }
        String str2 = cVar.f88175k;
        if (str2 != null && (!e(str2, cVar.f88176l) || !i(str, cVar.f88175k, cVar.f88176l))) {
            return false;
        }
        String str3 = cVar.f88172h;
        if (str3 != null && (!e(str3, cVar.f88173i) || !i(str, cVar.f88172h, cVar.f88173i))) {
            return false;
        }
        String str4 = cVar.f88170f;
        if (str4 != null) {
            return e(str4, cVar.f88171g) && i(str, cVar.f88170f, cVar.f88171g);
        }
        return true;
    }

    public static boolean i(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!m(str) || bundle == null) {
            return false;
        }
        k6<String> k6Var = f88192d;
        int size = k6Var.size();
        int i10 = 0;
        while (i10 < size) {
            String str3 = k6Var.get(i10);
            i10++;
            if (bundle.containsKey(str3)) {
                return false;
            }
        }
        str.getClass();
        switch (str) {
            case "fcm":
                bundle.putString("_cis", "fcm_integration");
                return true;
            case "fdl":
                bundle.putString("_cis", "fdl_integration");
                return true;
            case "fiam":
                bundle.putString("_cis", "fiam_integration");
                return true;
            default:
                return false;
        }
    }

    public static boolean j(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int iCodePointAt = str.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            return false;
        }
        int length = str.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public static boolean k(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int iCodePointAt = str.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            return false;
        }
        int length = str.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public static boolean l(String str) {
        return !f88189a.contains(str);
    }

    public static boolean m(String str) {
        return !f88191c.contains(str);
    }
}