package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Pair;
import androidx.annotation.b0;
import androidx.annotation.n1;
import androidx.annotation.o0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzdv {
    private static volatile zzdv zzb;
    protected final Clock zza;
    private final String zzc;
    private final ExecutorService zzd;
    private final AppMeasurementSdk zze;

    @b0("listenerList")
    private final List<Pair<com.google.android.gms.measurement.internal.zzjj, zzd>> zzf;
    private int zzg;
    private boolean zzh;
    private String zzi;
    private volatile zzdk zzj;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.1.0 */
    static class zza extends zzdp {
        private final com.google.android.gms.measurement.internal.zzjg zza;

        zza(com.google.android.gms.measurement.internal.zzjg zzjgVar) {
            this.zza = zzjgVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzdq
        public final int zza() {
            return System.identityHashCode(this.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzdq
        public final void zza(String str, String str2, Bundle bundle, long j10) {
            this.zza.interceptEvent(str, str2, bundle, j10);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.1.0 */
    abstract class zzb implements Runnable {
        final long zza;
        final long zzb;
        private final boolean zzc;

        zzb(zzdv zzdvVar) {
            this(true);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (zzdv.this.zzh) {
                zzb();
                return;
            }
            try {
                zza();
            } catch (Exception e10) {
                zzdv.this.zza(e10, false, this.zzc);
                zzb();
            }
        }

        abstract void zza() throws RemoteException;

        protected void zzb() {
        }

        zzb(boolean z10) {
            this.zza = zzdv.this.zza.currentTimeMillis();
            this.zzb = zzdv.this.zza.elapsedRealtime();
            this.zzc = z10;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.1.0 */
    class zzc implements Application.ActivityLifecycleCallbacks {
        zzc() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            zzdv.this.zza(new zzfg(this, bundle, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            zzdv.this.zza(new zzfl(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            zzdv.this.zza(new zzfh(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            zzdv.this.zza(new zzfi(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            zzdi zzdiVar = new zzdi();
            zzdv.this.zza(new zzfj(this, activity, zzdiVar));
            Bundle bundleZza = zzdiVar.zza(50L);
            if (bundleZza != null) {
                bundle.putAll(bundleZza);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            zzdv.this.zza(new zzff(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            zzdv.this.zza(new zzfk(this, activity));
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.1.0 */
    static class zzd extends zzdp {
        private final com.google.android.gms.measurement.internal.zzjj zza;

        zzd(com.google.android.gms.measurement.internal.zzjj zzjjVar) {
            this.zza = zzjjVar;
        }

        @Override // com.google.android.gms.internal.measurement.zzdq
        public final int zza() {
            return System.identityHashCode(this.zza);
        }

        @Override // com.google.android.gms.internal.measurement.zzdq
        public final void zza(String str, String str2, Bundle bundle, long j10) {
            this.zza.onEvent(str, str2, bundle, j10);
        }
    }

    private zzdv(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !zzc(str2, str3)) {
            this.zzc = "FA";
        } else {
            this.zzc = str;
        }
        this.zza = DefaultClock.getInstance();
        this.zzd = zzcz.zza().zza(new zzeh(this), 1);
        this.zze = new AppMeasurementSdk(this);
        this.zzf = new ArrayList();
        if (zzb(context) && !zzk()) {
            this.zzi = null;
            this.zzh = true;
            return;
        }
        if (zzc(str2, str3)) {
            this.zzi = str2;
        } else {
            this.zzi = "fa";
        }
        zza(new zzdy(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new zzc());
    }

    private final boolean zzk() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, getClass().getClassLoader());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final String zzd() {
        return this.zzi;
    }

    @n1
    public final String zze() {
        zzdi zzdiVar = new zzdi();
        zza(new zzev(this, zzdiVar));
        return zzdiVar.zzc(120000L);
    }

    public final String zzf() {
        zzdi zzdiVar = new zzdi();
        zza(new zzeo(this, zzdiVar));
        return zzdiVar.zzc(50L);
    }

    public final String zzg() {
        zzdi zzdiVar = new zzdi();
        zza(new zzep(this, zzdiVar));
        return zzdiVar.zzc(500L);
    }

    public final String zzh() {
        zzdi zzdiVar = new zzdi();
        zza(new zzeq(this, zzdiVar));
        return zzdiVar.zzc(500L);
    }

    public final String zzi() {
        zzdi zzdiVar = new zzdi();
        zza(new zzel(this, zzdiVar));
        return zzdiVar.zzc(500L);
    }

    public final void zzj() {
        zza(new zzei(this));
    }

    public final AppMeasurementSdk zzb() {
        return this.zze;
    }

    @n1
    public final Long zzc() {
        zzdi zzdiVar = new zzdi();
        zza(new zzey(this, zzdiVar));
        return zzdiVar.zzb(120000L);
    }

    public final void zzd(Bundle bundle) {
        zza(new zzez(this, bundle));
    }

    public final void zzb(String str) {
        zza(new zzej(this, str));
    }

    public final void zzd(String str) {
        zza(new zzeb(this, str));
    }

    public final void zzb(String str, String str2, Bundle bundle) {
        zza(str, str2, bundle, true, true, null);
    }

    public final void zzb(Bundle bundle) {
        zza(new zzeg(this, bundle));
    }

    public final void zzc(String str) {
        zza(new zzem(this, str));
    }

    public final int zza(String str) {
        zzdi zzdiVar = new zzdi();
        zza(new zzew(this, str, zzdiVar));
        Integer num = (Integer) zzdi.zza(zzdiVar.zza(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final void zzb(String str, String str2) {
        zza((String) null, str, (Object) str2, false);
    }

    public final void zzc(Bundle bundle) {
        zza(new zzef(this, bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zzc(String str, String str2) {
        return (str2 == null || str == null || zzk()) ? false : true;
    }

    public final void zzb(com.google.android.gms.measurement.internal.zzjj zzjjVar) {
        Pair<com.google.android.gms.measurement.internal.zzjj, zzd> pair;
        Preconditions.checkNotNull(zzjjVar);
        synchronized (this.zzf) {
            int i10 = 0;
            while (true) {
                try {
                    if (i10 >= this.zzf.size()) {
                        pair = null;
                        break;
                    } else {
                        if (zzjjVar.equals(this.zzf.get(i10).first)) {
                            pair = this.zzf.get(i10);
                            break;
                        }
                        i10++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pair == null) {
                return;
            }
            this.zzf.remove(pair);
            zzd zzdVar = (zzd) pair.second;
            if (this.zzj != null) {
                try {
                    this.zzj.unregisterOnMeasurementEventListener(zzdVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                }
            }
            zza(new zzfe(this, zzdVar));
        }
    }

    public final long zza() {
        zzdi zzdiVar = new zzdi();
        zza(new zzen(this, zzdiVar));
        Long lZzb = zzdiVar.zzb(500L);
        if (lZzb == null) {
            long jNextLong = new Random(System.nanoTime() ^ this.zza.currentTimeMillis()).nextLong();
            int i10 = this.zzg + 1;
            this.zzg = i10;
            return jNextLong + ((long) i10);
        }
        return lZzb.longValue();
    }

    public final Bundle zza(Bundle bundle, boolean z10) {
        zzdi zzdiVar = new zzdi();
        zza(new zzet(this, bundle, zzdiVar));
        if (z10) {
            return zzdiVar.zza(5000L);
        }
        return null;
    }

    protected final zzdk zza(Context context, boolean z10) {
        try {
            return zzdj.asInterface(DynamiteModule.load(context, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION, "com.google.android.gms.measurement.dynamite").instantiate("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.LoadingException e10) {
            zza((Exception) e10, true, false);
            return null;
        }
    }

    private static boolean zzb(Context context) {
        return new com.google.android.gms.measurement.internal.zzhq(context, com.google.android.gms.measurement.internal.zzhq.zza(context)).zza("google_app_id") != null;
    }

    public static zzdv zza(@o0 Context context) {
        return zza(context, (String) null, (String) null, (String) null, (Bundle) null);
    }

    public static zzdv zza(Context context, String str, String str2, String str3, Bundle bundle) {
        Preconditions.checkNotNull(context);
        if (zzb == null) {
            synchronized (zzdv.class) {
                try {
                    if (zzb == null) {
                        zzb = new zzdv(context, str, str2, str3, bundle);
                    }
                } finally {
                }
            }
        }
        return zzb;
    }

    public final Object zza(int i10) {
        zzdi zzdiVar = new zzdi();
        zza(new zzex(this, zzdiVar, i10));
        return zzdi.zza(zzdiVar.zza(15000L), Object.class);
    }

    public final List<Bundle> zza(String str, String str2) {
        zzdi zzdiVar = new zzdi();
        zza(new zzec(this, str, str2, zzdiVar));
        List<Bundle> list = (List) zzdi.zza(zzdiVar.zza(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final Map<String, Object> zza(String str, String str2, boolean z10) {
        zzdi zzdiVar = new zzdi();
        zza(new zzes(this, str, str2, z10, zzdiVar));
        Bundle bundleZza = zzdiVar.zza(5000L);
        if (bundleZza != null && bundleZza.size() != 0) {
            HashMap map = new HashMap(bundleZza.size());
            for (String str3 : bundleZza.keySet()) {
                Object obj = bundleZza.get(str3);
                if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                    map.put(str3, obj);
                }
            }
            return map;
        }
        return Collections.EMPTY_MAP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(Exception exc, boolean z10, boolean z11) {
        this.zzh |= z10;
        if (!z10 && z11) {
            zza(5, "Error with data collection. Data lost.", exc, (Object) null, (Object) null);
        }
    }

    public final void zza(String str, String str2, Bundle bundle) {
        zza(new zzdz(this, str, str2, bundle));
    }

    public final void zza(@o0 String str, Bundle bundle) {
        zza(null, str, bundle, false, true, null);
    }

    public final void zza(String str, String str2, Bundle bundle, long j10) {
        zza(str, str2, bundle, true, false, Long.valueOf(j10));
    }

    private final void zza(String str, String str2, Bundle bundle, boolean z10, boolean z11, Long l10) {
        zza(new zzfd(this, l10, str, str2, bundle, z10, z11));
    }

    public final void zza(int i10, String str, Object obj, Object obj2, Object obj3) {
        zza(new zzer(this, false, 5, str, obj, null, null));
    }

    public final void zza(com.google.android.gms.measurement.internal.zzjj zzjjVar) {
        Preconditions.checkNotNull(zzjjVar);
        synchronized (this.zzf) {
            for (int i10 = 0; i10 < this.zzf.size(); i10++) {
                try {
                    if (zzjjVar.equals(this.zzf.get(i10).first)) {
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzd zzdVar = new zzd(zzjjVar);
            this.zzf.add(new Pair<>(zzjjVar, zzdVar));
            if (this.zzj != null) {
                try {
                    this.zzj.registerOnMeasurementEventListener(zzdVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                }
            }
            zza(new zzfb(this, zzdVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzb zzbVar) {
        this.zzd.execute(zzbVar);
    }

    public final void zza(Bundle bundle) {
        zza(new zzea(this, bundle));
    }

    public final void zza(Activity activity, String str, String str2) {
        zza(new zzee(this, activity, str, str2));
    }

    public final void zza(boolean z10) {
        zza(new zzfa(this, z10));
    }

    public final void zza(com.google.android.gms.measurement.internal.zzjg zzjgVar) {
        zza zzaVar = new zza(zzjgVar);
        if (this.zzj != null) {
            try {
                this.zzj.setEventInterceptor(zzaVar);
                return;
            } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
            }
        }
        zza(new zzeu(this, zzaVar));
    }

    public final void zza(Boolean bool) {
        zza(new zzed(this, bool));
    }

    public final void zza(long j10) {
        zza(new zzek(this, j10));
    }

    public final void zza(Intent intent) {
        zza(new zzfc(this, intent));
    }

    public final void zza(String str, String str2, Object obj, boolean z10) {
        zza(new zzdx(this, str, str2, obj, z10));
    }
}