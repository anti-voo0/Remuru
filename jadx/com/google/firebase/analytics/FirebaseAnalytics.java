package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.b1;
import androidx.annotation.e1;
import androidx.annotation.l0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdv;
import com.google.android.gms.measurement.internal.zzky;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.j;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile FirebaseAnalytics f88084c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzdv f88085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f88086b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
    public enum a {
        GRANTED,
        DENIED
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
    public enum b {
        AD_STORAGE,
        ANALYTICS_STORAGE,
        AD_USER_DATA,
        AD_PERSONALIZATION
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
    public static class c {

        @o0
        public static final String A = "screen_view";

        @o0
        public static final String B = "remove_from_cart";

        @o0
        public static final String C = "add_shipping_info";

        @o0
        public static final String D = "purchase";

        @o0
        public static final String E = "refund";

        @o0
        public static final String F = "select_item";

        @o0
        public static final String G = "select_promotion";

        @o0
        public static final String H = "view_cart";

        @o0
        public static final String I = "view_promotion";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        public static final String f88087a = "ad_impression";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        public static final String f88088b = "add_payment_info";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        public static final String f88089c = "add_to_cart";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @o0
        public static final String f88090d = "add_to_wishlist";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @o0
        public static final String f88091e = "app_open";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @o0
        public static final String f88092f = "begin_checkout";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @o0
        public static final String f88093g = "campaign_details";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @o0
        public static final String f88094h = "generate_lead";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @o0
        public static final String f88095i = "join_group";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @o0
        public static final String f88096j = "level_end";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @o0
        public static final String f88097k = "level_start";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @o0
        public static final String f88098l = "level_up";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @o0
        public static final String f88099m = "login";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @o0
        public static final String f88100n = "post_score";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @o0
        public static final String f88101o = "search";

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @o0
        public static final String f88102p = "select_content";

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @o0
        public static final String f88103q = "share";

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @o0
        public static final String f88104r = "sign_up";

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @o0
        public static final String f88105s = "spend_virtual_currency";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @o0
        public static final String f88106t = "tutorial_begin";

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @o0
        public static final String f88107u = "tutorial_complete";

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @o0
        public static final String f88108v = "unlock_achievement";

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @o0
        public static final String f88109w = "view_item";

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        @o0
        public static final String f88110x = "view_item_list";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        @o0
        public static final String f88111y = "view_search_results";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        @o0
        public static final String f88112z = "earn_virtual_currency";

        protected c() {
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
    public static class d {

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        @o0
        public static final String f88140n0 = "promotion_name";

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        @o0
        public static final String f88132j0 = "items";

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        @o0
        public static final String f88124f0 = "item_category4";

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        @o0
        public static final String f88116b0 = "index";

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        @o0
        public static final String f88142o0 = "screen_class";

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        @o0
        public static final String f88134k0 = "location_id";

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        @o0
        public static final String f88126g0 = "item_category5";

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        @o0
        public static final String f88118c0 = "discount";

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        @o0
        public static final String f88144p0 = "screen_name";

        @o0
        public static final String A = "origin";

        @o0
        public static final String B = "price";

        @o0
        public static final String C = "quantity";

        @o0
        public static final String D = "score";

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        @o0
        public static final String f88136l0 = "payment_type";

        @o0
        public static final String E = "shipping";

        @o0
        public static final String F = "transaction_id";

        @o0
        public static final String G = "search_term";

        @o0
        public static final String H = "success";

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        @o0
        public static final String f88128h0 = "item_list_id";

        @o0
        public static final String I = "tax";

        @o0
        public static final String J = "value";

        @o0
        public static final String K = "virtual_currency_name";

        @o0
        public static final String L = "campaign";

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        @o0
        public static final String f88120d0 = "item_category2";

        @o0
        public static final String M = "source";

        @o0
        public static final String N = "medium";

        @o0
        public static final String O = "term";

        @o0
        public static final String P = "content";

        @o0
        public static final String Q = "aclid";

        @o0
        public static final String R = "cp1";

        @o0
        public static final String S = "campaign_id";

        @o0
        public static final String T = "source_platform";

        @o0
        public static final String U = "creative_format";

        @o0
        public static final String V = "marketing_tactic";

        @o0
        public static final String W = "item_brand";

        @o0
        public static final String X = "item_variant";

        @o0
        public static final String Y = "creative_name";

        @o0
        public static final String Z = "creative_slot";

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        @o0
        public static final String f88146q0 = "shipping_tier";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        public static final String f88113a = "achievement_id";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        public static final String f88115b = "ad_format";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        public static final String f88117c = "ad_platform";

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        @o0
        public static final String f88138m0 = "promotion_id";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @o0
        public static final String f88119d = "ad_source";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @o0
        public static final String f88121e = "ad_unit_name";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @o0
        public static final String f88123f = "character";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @o0
        public static final String f88125g = "travel_class";

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        @o0
        public static final String f88130i0 = "item_list_name";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @o0
        public static final String f88127h = "content_type";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @o0
        public static final String f88129i = "currency";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @o0
        public static final String f88131j = "coupon";

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        @o0
        public static final String f88122e0 = "item_category3";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @o0
        public static final String f88133k = "start_date";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @o0
        public static final String f88135l = "end_date";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @o0
        public static final String f88137m = "extend_session";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @o0
        public static final String f88139n = "flight_number";

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        @o0
        public static final String f88114a0 = "affiliation";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @o0
        public static final String f88141o = "group_id";

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @o0
        public static final String f88143p = "item_category";

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @o0
        public static final String f88145q = "item_id";

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @o0
        public static final String f88147r = "item_name";

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @o0
        public static final String f88148s = "location";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @o0
        public static final String f88149t = "level";

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @o0
        public static final String f88150u = "level_name";

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @o0
        public static final String f88151v = "method";

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @o0
        public static final String f88152w = "number_of_nights";

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        @o0
        public static final String f88153x = "number_of_passengers";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        @o0
        public static final String f88154y = "number_of_rooms";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        @o0
        public static final String f88155z = "destination";

        protected d() {
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        public static final String f88156a = "sign_up_method";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        public static final String f88157b = "allow_personalized_ads";

        protected e() {
        }
    }

    private FirebaseAnalytics(zzdv zzdvVar) {
        Preconditions.checkNotNull(zzdvVar);
        this.f88085a = zzdvVar;
    }

    @Keep
    @o0
    @b1(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    public static FirebaseAnalytics getInstance(@o0 Context context) {
        if (f88084c == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f88084c == null) {
                        f88084c = new FirebaseAnalytics(zzdv.zza(context));
                    }
                } finally {
                }
            }
        }
        return f88084c;
    }

    @q0
    @Keep
    public static zzky getScionFrontendApiImplementation(Context context, @q0 Bundle bundle) {
        zzdv zzdvVarZza = zzdv.zza(context, (String) null, (String) null, (String) null, bundle);
        if (zzdvVarZza == null) {
            return null;
        }
        return new f(zzdvVarZza);
    }

    @xc.d({"this.executor"})
    private final ExecutorService l() throws Throwable {
        FirebaseAnalytics firebaseAnalytics;
        synchronized (FirebaseAnalytics.class) {
            try {
                try {
                    if (this.f88086b == null) {
                        firebaseAnalytics = this;
                        firebaseAnalytics.f88086b = new com.google.firebase.analytics.e(firebaseAnalytics, 0, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue(100));
                    } else {
                        firebaseAnalytics = this;
                    }
                    return firebaseAnalytics.f88086b;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @o0
    public final Task<String> a() {
        try {
            return Tasks.call(l(), new com.google.firebase.analytics.d(this));
        } catch (RuntimeException e10) {
            this.f88085a.zza(5, "Failed to schedule task for getAppInstanceId", (Object) null, (Object) null, (Object) null);
            return Tasks.forException(e10);
        }
    }

    @o0
    public final Task<Long> b() {
        try {
            return Tasks.call(l(), new g(this));
        } catch (RuntimeException e10) {
            this.f88085a.zza(5, "Failed to schedule task for getSessionId", (Object) null, (Object) null, (Object) null);
            return Tasks.forException(e10);
        }
    }

    public final void c(@e1(max = 40, min = 1) @o0 String str, @q0 Bundle bundle) {
        this.f88085a.zza(str, bundle);
    }

    public final void d() {
        this.f88085a.zzj();
    }

    public final void e(boolean z10) {
        this.f88085a.zza(Boolean.valueOf(z10));
    }

    public final void f(@o0 Map<b, a> map) {
        Bundle bundle = new Bundle();
        a aVar = map.get(b.AD_STORAGE);
        if (aVar != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                bundle.putString("ad_storage", "granted");
            } else if (iOrdinal == 1) {
                bundle.putString("ad_storage", "denied");
            }
        }
        a aVar2 = map.get(b.ANALYTICS_STORAGE);
        if (aVar2 != null) {
            int iOrdinal2 = aVar2.ordinal();
            if (iOrdinal2 == 0) {
                bundle.putString("analytics_storage", "granted");
            } else if (iOrdinal2 == 1) {
                bundle.putString("analytics_storage", "denied");
            }
        }
        a aVar3 = map.get(b.AD_USER_DATA);
        if (aVar3 != null) {
            int iOrdinal3 = aVar3.ordinal();
            if (iOrdinal3 == 0) {
                bundle.putString("ad_user_data", "granted");
            } else if (iOrdinal3 == 1) {
                bundle.putString("ad_user_data", "denied");
            }
        }
        a aVar4 = map.get(b.AD_PERSONALIZATION);
        if (aVar4 != null) {
            int iOrdinal4 = aVar4.ordinal();
            if (iOrdinal4 == 0) {
                bundle.putString("ad_personalization", "granted");
            } else if (iOrdinal4 == 1) {
                bundle.putString("ad_personalization", "denied");
            }
        }
        this.f88085a.zzc(bundle);
    }

    public final void g(@q0 Bundle bundle) {
        this.f88085a.zzd(bundle);
    }

    @Keep
    @o0
    public final String getFirebaseInstanceId() {
        try {
            return (String) Tasks.await(j.u().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        } catch (ExecutionException e11) {
            throw new IllegalStateException(e11.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    public final void h(long j10) {
        this.f88085a.zza(j10);
    }

    public final void i(@q0 String str) {
        this.f88085a.zzd(str);
    }

    public final void j(@e1(max = 24, min = 1) @o0 String str, @e1(max = 36) @q0 String str2) {
        this.f88085a.zzb(str, str2);
    }

    @Keep
    @l0
    @Deprecated
    public final void setCurrentScreen(@o0 Activity activity, @e1(max = 36, min = 1) @q0 String str, @e1(max = 36, min = 1) @q0 String str2) {
        this.f88085a.zza(activity, str, str2);
    }
}