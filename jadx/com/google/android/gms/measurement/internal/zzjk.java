package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.annotation.n1;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.internal.measurement.zzox;
import com.google.android.gms.internal.measurement.zzpd;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.android.gms.measurement.internal.zzjc;
import com.google.common.util.concurrent.h1;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import md.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzjk extends zzf {
    final zzs zza;

    @m1
    private zzkw zzb;
    private zzjg zzc;
    private final Set<zzjj> zzd;
    private boolean zze;
    private final AtomicReference<String> zzf;
    private final Object zzg;
    private boolean zzh;
    private int zzi;
    private zzax zzj;
    private PriorityQueue<zznk> zzk;
    private boolean zzl;

    @b0("consentLock")
    private zzjc zzm;
    private final AtomicLong zzn;
    private long zzo;

    @m1
    private boolean zzp;
    private zzax zzq;
    private SharedPreferences.OnSharedPreferenceChangeListener zzr;
    private zzax zzs;
    private final zzoo zzt;

    protected zzjk(zzhw zzhwVar) {
        super(zzhwVar);
        this.zzd = new CopyOnWriteArraySet();
        this.zzg = new Object();
        this.zzh = false;
        this.zzi = 1;
        this.zzp = true;
        this.zzt = new zzko(this);
        this.zzf = new AtomicReference<>();
        this.zzm = zzjc.zza;
        this.zzo = -1L;
        this.zzn = new AtomicLong(0L);
        this.zza = new zzs(zzhwVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @n1
    public final void zzav() {
        zzjk zzjkVar;
        zzt();
        String strZza = zzk().zzh.zza();
        if (strZza == null) {
            zzjkVar = this;
        } else if ("unset".equals(strZza)) {
            zzjkVar = this;
            zzjkVar.zza("app", "_npa", (Object) null, zzb().currentTimeMillis());
        } else {
            zza("app", "_npa", Long.valueOf("true".equals(strZza) ? 1L : 0L), zzb().currentTimeMillis());
            zzjkVar = this;
        }
        if (!zzjkVar.zzu.zzac() || !zzjkVar.zzp) {
            zzj().zzc().zza("Updating Scion state (FE)");
            zzo().zzak();
        } else {
            zzj().zzc().zza("Recording app launch after enabling measurement for the first time (FE)");
            zzan();
            zzp().zza.zza();
            zzl().zzb(new zzka(this));
        }
    }

    private final Bundle zzf(Bundle bundle) {
        Bundle bundleZza = zzk().zzt.zza();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                zzq();
                if (zzop.zza(obj)) {
                    zzq();
                    zzop.zza(this.zzt, 27, (String) null, (String) null, 0);
                }
                zzj().zzv().zza("Invalid default event parameter type. Name, value", str, obj);
            } else if (zzop.zzg(str)) {
                zzj().zzv().zza("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleZza.remove(str);
            } else if (zzq().zza("param", str, zze().zza((String) null, false), obj)) {
                zzq().zza(bundleZza, str, obj);
            }
        }
        zzq();
        if (zzop.zza(bundleZza, zze().zzg())) {
            zzq();
            zzop.zza(this.zzt, 26, (String) null, (String) null, 0);
            zzj().zzv().zza("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        return bundleZza;
    }

    public final Application.ActivityLifecycleCallbacks zzaa() {
        return this.zzb;
    }

    @n1
    public final zzak zzab() {
        zzt();
        return zzo().zzaa();
    }

    public final Boolean zzac() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) zzl().zza(atomicReference, 15000L, "boolean test flag value", new zzjx(this, atomicReference));
    }

    public final Double zzad() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) zzl().zza(atomicReference, 15000L, "double test flag value", new zzkt(this, atomicReference));
    }

    public final Integer zzae() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) zzl().zza(atomicReference, 15000L, "int test flag value", new zzkq(this, atomicReference));
    }

    public final Long zzaf() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) zzl().zza(atomicReference, 15000L, "long test flag value", new zzkr(this, atomicReference));
    }

    public final String zzag() {
        return this.zzf.get();
    }

    public final String zzah() {
        zzlh zzlhVarZzaa = this.zzu.zzq().zzaa();
        if (zzlhVarZzaa != null) {
            return zzlhVarZzaa.zzb;
        }
        return null;
    }

    public final String zzai() {
        zzlh zzlhVarZzaa = this.zzu.zzq().zzaa();
        if (zzlhVarZzaa != null) {
            return zzlhVarZzaa.zza;
        }
        return null;
    }

    public final String zzaj() {
        if (this.zzu.zzu() != null) {
            return this.zzu.zzu();
        }
        try {
            return new zzhq(zza(), this.zzu.zzx()).zza("google_app_id");
        } catch (IllegalStateException e10) {
            this.zzu.zzj().zzg().zza("getGoogleAppId failed with exception", e10);
            return null;
        }
    }

    public final String zzak() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) zzl().zza(atomicReference, 15000L, "String test flag value", new zzkg(this, atomicReference));
    }

    @TargetApi(30)
    final PriorityQueue<zznk> zzal() {
        if (this.zzk == null) {
            this.zzk = new PriorityQueue<>(Comparator.comparing(new Function() { // from class: com.google.android.gms.measurement.internal.zzjn
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(((zznk) obj).zzb);
                }
            }, new Comparator() { // from class: com.google.android.gms.measurement.internal.zzjm
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            }));
        }
        return this.zzk;
    }

    @n1
    public final void zzam() {
        zzt();
        zzu();
        if (zze().zza(zzbj.zzdh)) {
            zzlp zzlpVarZzo = zzo();
            zzlpVarZzo.zzt();
            zzlpVarZzo.zzu();
            if (zzlpVarZzo.zzap() && zzlpVarZzo.zzq().zzg() < 242600) {
                return;
            }
            zzo().zzac();
        }
    }

    @n1
    public final void zzan() {
        zzt();
        zzu();
        if (this.zzu.zzaf()) {
            Boolean boolZze = zze().zze("google_analytics_deferred_deep_link_enabled");
            if (boolZze != null && boolZze.booleanValue()) {
                zzj().zzc().zza("Deferred Deep Link feature enabled.");
                zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjt
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzaq();
                    }
                });
            }
            zzo().zzad();
            this.zzp = false;
            String strZzw = zzk().zzw();
            if (TextUtils.isEmpty(strZzw)) {
                return;
            }
            zzf().zzac();
            if (strZzw.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", strZzw);
            zzc("auto", "_ou", bundle);
        }
    }

    public final void zzao() {
        if (!(zza().getApplicationContext() instanceof Application) || this.zzb == null) {
            return;
        }
        ((Application) zza().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.zzb);
    }

    final void zzap() {
        if (zzrl.zza() && zze().zza(zzbj.zzch)) {
            if (zzl().zzg()) {
                zzj().zzg().zza("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (zzac.zza()) {
                zzj().zzg().zza("Cannot get trigger URIs from main thread");
                return;
            }
            zzu();
            zzj().zzp().zza("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            zzl().zza(atomicReference, 5000L, "get trigger URIs", new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjp
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza(atomicReference);
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                zzj().zzg().zza("Timed out waiting for get trigger URIs");
            } else {
                zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjo
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zza(list);
                    }
                });
            }
        }
    }

    @n1
    public final void zzaq() {
        zzt();
        if (zzk().zzo.zza()) {
            zzj().zzc().zza("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jZza = zzk().zzp.zza();
        zzk().zzp.zza(1 + jZza);
        if (jZza >= 5) {
            zzj().zzu().zza("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            zzk().zzo.zza(true);
        } else {
            if (this.zzq == null) {
                this.zzq = new zzkj(this, this.zzu);
            }
            this.zzq.zza(0L);
        }
    }

    @n1
    public final void zzar() {
        zzt();
        zzj().zzc().zza("Handle tcf update.");
        zzni zzniVarZza = zzni.zza(zzk().zzc());
        zzj().zzp().zza("Tcf preferences read", zzniVarZza);
        if (zzk().zza(zzniVarZza)) {
            Bundle bundleZza = zzniVarZza.zza();
            zzj().zzp().zza("Consent generated from Tcf", bundleZza);
            if (bundleZza != Bundle.EMPTY) {
                zza(bundleZza, -30, zzb().currentTimeMillis());
            }
            Bundle bundle = new Bundle();
            bundle.putString("_tcfd", zzniVarZza.zzb());
            zzc("auto", "_tcf", bundle);
        }
    }

    @n1
    @TargetApi(30)
    final void zzas() {
        zznk zznkVarPoll;
        androidx.privacysandbox.ads.adservices.java.measurement.a aVarZzn;
        zzt();
        this.zzl = false;
        if (zzal().isEmpty() || this.zzh || (zznkVarPoll = zzal().poll()) == null || (aVarZzn = zzq().zzn()) == null) {
            return;
        }
        this.zzh = true;
        zzj().zzp().zza("Registering trigger URI", zznkVarPoll.zza);
        t1 t1VarE = aVarZzn.e(Uri.parse(zznkVarPoll.zza));
        if (t1VarE == null) {
            this.zzh = false;
            zzal().add(zznkVarPoll);
            return;
        }
        if (!zze().zza(zzbj.zzcm)) {
            SparseArray<Long> sparseArrayZzh = zzk().zzh();
            sparseArrayZzh.put(zznkVarPoll.zzc, Long.valueOf(zznkVarPoll.zzb));
            zzk().zza(sparseArrayZzh);
        }
        h1.c(t1VarE, new zzjz(this, zznkVarPoll), new zzjw(this));
    }

    @n1
    public final void zzat() {
        zzt();
        zzj().zzc().zza("Register tcfPrefChangeListener.");
        if (this.zzr == null) {
            this.zzs = new zzkc(this, this.zzu);
            this.zzr = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.measurement.internal.zzjv
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    this.zza.zza(sharedPreferences, str);
                }
            };
        }
        zzk().zzc().registerOnSharedPreferenceChangeListener(this.zzr);
    }

    final boolean zzau() {
        return this.zzl;
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ zzac zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzah zze() {
        return super.zze();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzgc zzg() {
        return super.zzg();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzgf zzh() {
        return super.zzh();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzgh zzi() {
        return super.zzi();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ zzgi zzj() {
        return super.zzj();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzgu zzk() {
        return super.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ zzhp zzl() {
        return super.zzl();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzjk zzm() {
        return super.zzm();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzlg zzn() {
        return super.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zzlp zzo() {
        return super.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zznb zzp() {
        return super.zzp();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzop zzq() {
        return super.zzq();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzr() {
        super.zzr();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzs() {
        super.zzs();
    }

    @Override // com.google.android.gms.measurement.internal.zzg, com.google.android.gms.measurement.internal.zziy
    public final /* bridge */ /* synthetic */ void zzt() {
        super.zzt();
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzz() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ Clock zzb() {
        return super.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzg
    public final /* bridge */ /* synthetic */ zza zzc() {
        return super.zzc();
    }

    public final void zzd(Bundle bundle, long j10) {
        zza(bundle, -20, j10);
    }

    public final void zze(Bundle bundle) {
        if (zze().zza(zzbj.zzdl)) {
            final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
            zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjs
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzb(bundle2);
                }
            });
        }
    }

    static /* synthetic */ void zzb(zzjk zzjkVar, Bundle bundle) {
        zzjkVar.zzt();
        zzjkVar.zzu();
        Preconditions.checkNotNull(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        Preconditions.checkNotEmpty(string);
        Preconditions.checkNotEmpty(string2);
        Preconditions.checkNotNull(bundle.get("value"));
        if (!zzjkVar.zzu.zzac()) {
            zzjkVar.zzj().zzp().zza("Conditional property not set since app measurement is disabled");
            return;
        }
        zzok zzokVar = new zzok(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            zzbh zzbhVarZza = zzjkVar.zzq().zza(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            zzjkVar.zzo().zza(new zzaf(bundle.getString("app_id"), string2, zzokVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), zzjkVar.zzq().zza(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), zzbhVarZza, bundle.getLong("time_to_live"), zzjkVar.zzq().zza(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }

    @n1
    final void zzc(String str, String str2, Bundle bundle) {
        zzt();
        zza(str, str2, zzb().currentTimeMillis(), bundle);
    }

    public final void zzd(Bundle bundle) {
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjr
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(bundle2);
            }
        });
    }

    public static int zza(String str) {
        Preconditions.checkNotEmpty(str);
        return 25;
    }

    final void zzc(String str) {
        this.zzf.set(str);
    }

    public final void zzc(Bundle bundle) {
        zzb(bundle, zzb().currentTimeMillis());
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    public final void zzc(final Bundle bundle, final long j10) {
        zzl().zzc(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjq
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(bundle, j10);
            }
        });
    }

    static /* synthetic */ int zza(zzjk zzjkVar, Throwable th) {
        String message = th.getMessage();
        zzjkVar.zzl = false;
        if (message == null) {
            return 2;
        }
        if (!(th instanceof IllegalStateException) && !message.contains("garbage collected") && !th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
            return (!(th instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
        }
        if (message.contains("Background")) {
            zzjkVar.zzl = true;
        }
        return 1;
    }

    public final void zzc(boolean z10) {
        zzu();
        zzl().zzb(new zzkb(this, z10));
    }

    public final void zzc(long j10) {
        zzl().zzb(new zzkd(this, j10));
    }

    public final ArrayList<Bundle> zza(String str, String str2) {
        if (zzl().zzg()) {
            zzj().zzg().zza("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        }
        if (zzac.zza()) {
            zzj().zzg().zza("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzu.zzl().zza(atomicReference, 5000L, "get conditional user properties", new zzkn(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list == null) {
            zzj().zzg().zza("Timed out waiting for get conditional user properties", null);
            return new ArrayList<>();
        }
        return zzop.zzb((List<zzaf>) list);
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzbb zzf() {
        return super.zzf();
    }

    public final List<zzok> zza(boolean z10) {
        zzu();
        zzj().zzp().zza("Getting user properties (FE)");
        if (zzl().zzg()) {
            zzj().zzg().zza("Cannot get all user properties from analytics worker thread");
            return Collections.EMPTY_LIST;
        }
        if (zzac.zza()) {
            zzj().zzg().zza("Cannot get all user properties from main thread");
            return Collections.EMPTY_LIST;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzu.zzl().zza(atomicReference, 5000L, "get user properties", new zzkh(this, atomicReference, z10));
        List<zzok> list = (List) atomicReference.get();
        if (list != null) {
            return list;
        }
        zzj().zzg().zza("Timed out waiting for get user properties, includeInternal", Boolean.valueOf(z10));
        return Collections.EMPTY_LIST;
    }

    static /* synthetic */ void zzb(zzjk zzjkVar, int i10) {
        if (zzjkVar.zzj == null) {
            zzjkVar.zzj = new zzjy(zzjkVar, zzjkVar.zzu);
        }
        zzjkVar.zzj.zza(i10 * 1000);
    }

    final /* synthetic */ void zzb(Bundle bundle) {
        if (!bundle.isEmpty()) {
            bundle = zzf(bundle);
        }
        zzk().zzt.zza(bundle);
        zzlp zzlpVarZzo = zzo();
        zzlpVarZzo.zzt();
        zzlpVarZzo.zzu();
        if (zzlpVarZzo.zzap() && zzlpVarZzo.zzq().zzg() < 243100) {
            return;
        }
        zzo().zzb(bundle);
    }

    final /* synthetic */ void zzb(String str) {
        if (zzg().zzb(str)) {
            zzg().zzag();
        }
    }

    public final Map<String, Object> zza(String str, String str2, boolean z10) {
        if (zzl().zzg()) {
            zzj().zzg().zza("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (zzac.zza()) {
            zzj().zzg().zza("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.zzu.zzl().zza(atomicReference, 5000L, "get user properties", new zzkm(this, atomicReference, null, str, str2, z10));
        List<zzok> list = (List) atomicReference.get();
        if (list == null) {
            zzj().zzg().zza("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z10));
            return Collections.EMPTY_MAP;
        }
        androidx.collection.a aVar = new androidx.collection.a(list.size());
        for (zzok zzokVar : list) {
            Object objZza = zzokVar.zza();
            if (objZza != null) {
                aVar.put(zzokVar.zza, objZza);
            }
        }
        return aVar;
    }

    public final void zzb(String str, String str2, Bundle bundle) {
        zza(str, str2, bundle, true, true, zzb().currentTimeMillis());
    }

    @n1
    final void zzb(long j10) {
        zza(j10, true);
    }

    private final void zzb(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        zzl().zzb(new zzkf(this, str, str2, j10, zzop.zza(bundle), z10, z11, z12, str3));
    }

    public final void zzb(boolean z10) {
        if (zza().getApplicationContext() instanceof Application) {
            Application application = (Application) zza().getApplicationContext();
            if (this.zzb == null) {
                this.zzb = new zzkw(this);
            }
            if (z10) {
                application.unregisterActivityLifecycleCallbacks(this.zzb);
                application.registerActivityLifecycleCallbacks(this.zzb);
                zzj().zzp().zza("Registered activity lifecycle callback");
            }
        }
    }

    public final void zzb(Bundle bundle, long j10) {
        Preconditions.checkNotNull(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            zzj().zzu().zza("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        Preconditions.checkNotNull(bundle2);
        zziz.zza(bundle2, "app_id", String.class, null);
        zziz.zza(bundle2, "origin", String.class, null);
        zziz.zza(bundle2, "name", String.class, null);
        zziz.zza(bundle2, "value", Object.class, null);
        zziz.zza(bundle2, "trigger_event_name", String.class, null);
        zziz.zza(bundle2, "trigger_timeout", Long.class, 0L);
        zziz.zza(bundle2, "timed_out_event_name", String.class, null);
        zziz.zza(bundle2, "timed_out_event_params", Bundle.class, null);
        zziz.zza(bundle2, "triggered_event_name", String.class, null);
        zziz.zza(bundle2, "triggered_event_params", Bundle.class, null);
        zziz.zza(bundle2, "time_to_live", Long.class, 0L);
        zziz.zza(bundle2, "expired_event_name", String.class, null);
        zziz.zza(bundle2, "expired_event_params", Bundle.class, null);
        Preconditions.checkNotEmpty(bundle2.getString("name"));
        Preconditions.checkNotEmpty(bundle2.getString("origin"));
        Preconditions.checkNotNull(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j10);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (zzq().zzb(string) != 0) {
            zzj().zzg().zza("Invalid conditional user property name", zzi().zzc(string));
            return;
        }
        if (zzq().zza(string, obj) != 0) {
            zzj().zzg().zza("Invalid conditional user property value", zzi().zzc(string), obj);
            return;
        }
        Object objZzc = zzq().zzc(string, obj);
        if (objZzc == null) {
            zzj().zzg().zza("Unable to normalize conditional user property value", zzi().zzc(string), obj);
            return;
        }
        zziz.zza(bundle2, objZzc);
        long j11 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j11 > 15552000000L || j11 < 1)) {
            zzj().zzg().zza("Invalid conditional user property timeout", zzi().zzc(string), Long.valueOf(j11));
            return;
        }
        long j12 = bundle2.getLong("time_to_live");
        if (j12 <= 15552000000L && j12 >= 1) {
            zzl().zzb(new zzkl(this, bundle2));
        } else {
            zzj().zzg().zza("Invalid conditional user property time to live", zzi().zzc(string), Long.valueOf(j12));
        }
    }

    static /* synthetic */ void zza(zzjk zzjkVar, Bundle bundle) {
        zzjkVar.zzt();
        zzjkVar.zzu();
        Preconditions.checkNotNull(bundle);
        String strCheckNotEmpty = Preconditions.checkNotEmpty(bundle.getString("name"));
        if (!zzjkVar.zzu.zzac()) {
            zzjkVar.zzj().zzp().zza("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            zzjkVar.zzo().zza(new zzaf(bundle.getString("app_id"), "", new zzok(strCheckNotEmpty, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), zzjkVar.zzq().zza(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }

    static /* synthetic */ void zza(zzjk zzjkVar, zzjc zzjcVar, zzjc zzjcVar2) {
        if (zzpd.zza() && zzjkVar.zze().zza(zzbj.zzdb)) {
            return;
        }
        zzjc.zza zzaVar = zzjc.zza.ANALYTICS_STORAGE;
        zzjc.zza zzaVar2 = zzjc.zza.AD_STORAGE;
        boolean zZza = zzjcVar.zza(zzjcVar2, zzaVar, zzaVar2);
        boolean zZzb = zzjcVar.zzb(zzjcVar2, zzaVar, zzaVar2);
        if (zZza || zZzb) {
            zzjkVar.zzg().zzag();
        }
    }

    static /* synthetic */ void zza(zzjk zzjkVar, zzjc zzjcVar, long j10, boolean z10, boolean z11) {
        zzjkVar.zzt();
        zzjkVar.zzu();
        zzjc zzjcVarZzn = zzjkVar.zzk().zzn();
        if (j10 <= zzjkVar.zzo && zzjc.zza(zzjcVarZzn.zza(), zzjcVar.zza())) {
            zzjkVar.zzj().zzn().zza("Dropped out-of-date consent setting, proposed settings", zzjcVar);
            return;
        }
        if (zzjkVar.zzk().zza(zzjcVar)) {
            zzjkVar.zzj().zzp().zza("Setting storage consent(FE)", zzjcVar);
            zzjkVar.zzo = j10;
            if (zzjkVar.zzo().zzao()) {
                zzjkVar.zzo().zzb(z10);
            } else {
                zzjkVar.zzo().zza(z10);
            }
            if (z11) {
                zzjkVar.zzo().zza(new AtomicReference<>());
                return;
            }
            return;
        }
        zzjkVar.zzj().zzn().zza("Lower precedence consent source ignored, proposed source", Integer.valueOf(zzjcVar.zza()));
    }

    public final void zza(String str, String str2, Bundle bundle) {
        long jCurrentTimeMillis = zzb().currentTimeMillis();
        Preconditions.checkNotEmpty(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        zzl().zzb(new zzkk(this, bundle2));
    }

    public final void zzb(zzjj zzjjVar) {
        zzu();
        Preconditions.checkNotNull(zzjjVar);
        if (this.zzd.remove(zzjjVar)) {
            return;
        }
        zzj().zzu().zza("OnEventListener had not been registered");
    }

    public final void zza(com.google.android.gms.internal.measurement.zzdl zzdlVar) throws RemoteException {
        zzl().zzb(new zzkp(this, zzdlVar));
    }

    final /* synthetic */ void zza(AtomicReference atomicReference) {
        Bundle bundleZza = zzk().zzi.zza();
        zzlp zzlpVarZzo = zzo();
        if (bundleZza == null) {
            bundleZza = new Bundle();
        }
        zzlpVarZzo.zza((AtomicReference<List<zznk>>) atomicReference, bundleZza);
    }

    final /* synthetic */ void zza(List list) {
        zzt();
        if (Build.VERSION.SDK_INT >= 30) {
            SparseArray<Long> sparseArrayZzh = zzk().zzh();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zznk zznkVar = (zznk) it.next();
                if (!sparseArrayZzh.contains(zznkVar.zzc) || sparseArrayZzh.get(zznkVar.zzc).longValue() < zznkVar.zzb) {
                    zzal().add(zznkVar);
                }
            }
            zzas();
        }
    }

    final /* synthetic */ void zza(SharedPreferences sharedPreferences, String str) {
        if ("IABTCF_TCString".equals(str)) {
            zzj().zzp().zza("IABTCF_TCString change picked up in listener.");
            ((zzax) Preconditions.checkNotNull(this.zzs)).zza(500L);
        }
    }

    final /* synthetic */ void zza(Bundle bundle, long j10) {
        if (TextUtils.isEmpty(zzg().zzae())) {
            zza(bundle, 0, j10);
        } else {
            zzj().zzv().zza("Using developer consent only; google app id found");
        }
    }

    final /* synthetic */ void zza(Bundle bundle) {
        Bundle bundleZzf = bundle.isEmpty() ? bundle : zzf(bundle);
        zzk().zzt.zza(bundleZzf);
        if (!bundle.isEmpty() || zze().zza(zzbj.zzdj)) {
            zzo().zza(bundleZzf);
        }
    }

    public final void zza(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            zzn().zza(bundle2, j10);
        } else {
            zzb(str3, str2, j10, bundle2, z11, !z11 || this.zzc == null || zzop.zzg(str2), z10, null);
        }
    }

    public final void zza(String str, String str2, Bundle bundle, String str3) {
        zzs();
        zzb(str, str2, zzb().currentTimeMillis(), bundle, false, true, true, str3);
    }

    public final void zza(String str, String str2, Bundle bundle, long j10) {
        zza(str, str2, bundle, true, false, j10);
    }

    @n1
    final void zza(String str, String str2, long j10, Bundle bundle) {
        zzt();
        zza(str, str2, j10, bundle, true, this.zzc == null || zzop.zzg(str2), true, null);
    }

    @n1
    protected final void zza(String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        boolean z13;
        long j11;
        boolean zZza;
        ArrayList arrayList;
        long j12;
        String str4;
        Object obj;
        int length;
        Class<?> cls;
        String str5 = str;
        Preconditions.checkNotEmpty(str5);
        Preconditions.checkNotNull(bundle);
        zzt();
        zzu();
        if (!this.zzu.zzac()) {
            zzj().zzc().zza("Event not sent since app measurement is disabled");
            return;
        }
        List<String> listZzaf = zzg().zzaf();
        if (listZzaf != null && !listZzaf.contains(str2)) {
            zzj().zzc().zza("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!this.zze) {
            this.zze = true;
            try {
                if (!this.zzu.zzag()) {
                    cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, zza().getClassLoader());
                } else {
                    cls = Class.forName("com.google.android.gms.tagmanager.TagManagerService");
                }
                try {
                    cls.getDeclaredMethod("initialize", Context.class).invoke(null, zza());
                } catch (Exception e10) {
                    zzj().zzu().zza("Failed to invoke Tag Manager's initialize() method", e10);
                }
            } catch (ClassNotFoundException unused) {
                zzj().zzn().zza("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            zza("auto", "_lgclid", bundle.getString("gclid"), zzb().currentTimeMillis());
        }
        zzjk zzjkVar = this;
        if (z10 && zzop.zzj(str2)) {
            zzjkVar.zzq().zza(bundle, zzjkVar.zzk().zzt.zza());
        }
        if (!z12 && !"_iap".equals(str2)) {
            zzop zzopVarZzt = zzjkVar.zzu.zzt();
            int i10 = 2;
            if (zzopVarZzt.zzc("event", str2)) {
                if (!zzopVarZzt.zza("event", zzjf.zza, zzjf.zzb, str2)) {
                    i10 = 13;
                } else if (zzopVarZzt.zza("event", 40, str2)) {
                    i10 = 0;
                }
            }
            if (i10 != 0) {
                zzjkVar.zzj().zzh().zza("Invalid public event name. Event will not be logged (FE)", zzjkVar.zzi().zza(str2));
                zzjkVar.zzu.zzt();
                String strZza = zzop.zza(str2, 40, true);
                length = str2 != null ? str2.length() : 0;
                zzjkVar.zzu.zzt();
                zzop.zza(zzjkVar.zzt, i10, "_ev", strZza, length);
                return;
            }
        }
        zzlh zzlhVarZza = zzjkVar.zzn().zza(false);
        if (zzlhVarZza != null && !bundle.containsKey("_sc")) {
            zzlhVarZza.zzd = true;
        }
        zzop.zza(zzlhVarZza, bundle, z10 && !z12);
        boolean zEquals = "am".equals(str5);
        boolean zZzg = zzop.zzg(str2);
        if (z10 && zzjkVar.zzc != null && !zZzg && !zEquals) {
            zzjkVar.zzj().zzc().zza("Passing event to registered event handler (FE)", zzjkVar.zzi().zza(str2), zzjkVar.zzi().zza(bundle));
            Preconditions.checkNotNull(zzjkVar.zzc);
            zzjkVar.zzc.interceptEvent(str5, str2, bundle, j10);
            return;
        }
        long j13 = j10;
        if (zzjkVar.zzu.zzaf()) {
            int iZza = zzjkVar.zzq().zza(str2);
            if (iZza != 0) {
                zzjkVar.zzj().zzh().zza("Invalid event name. Event will not be logged (FE)", zzjkVar.zzi().zza(str2));
                zzjkVar.zzq();
                String strZza2 = zzop.zza(str2, 40, true);
                length = str2 != null ? str2.length() : 0;
                zzjkVar.zzu.zzt();
                zzop.zza(zzjkVar.zzt, str3, iZza, "_ev", strZza2, length);
                return;
            }
            Bundle bundleZza = zzjkVar.zzq().zza(str3, str2, bundle, CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"}), z12);
            Preconditions.checkNotNull(bundleZza);
            if (zzjkVar.zzn().zza(false) == null || !"_ae".equals(str2)) {
                z13 = zEquals;
                j11 = 0;
            } else {
                zznh zznhVar = zzjkVar.zzp().zzb;
                j11 = 0;
                long jElapsedRealtime = zznhVar.zzb.zzb().elapsedRealtime();
                z13 = zEquals;
                long j14 = jElapsedRealtime - zznhVar.zza;
                zznhVar.zza = jElapsedRealtime;
                if (j14 > 0) {
                    zzjkVar.zzq().zza(bundleZza, j14);
                }
            }
            if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                zzop zzopVarZzq = zzjkVar.zzq();
                String string = bundleZza.getString("_ffr");
                if (Strings.isEmptyOrWhitespace(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                if (Objects.equals(string, zzopVarZzq.zzk().zzq.zza())) {
                    zzopVarZzq.zzj().zzc().zza("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                zzopVarZzq.zzk().zzq.zza(string);
            } else if ("_ae".equals(str2)) {
                String strZza3 = zzjkVar.zzq().zzk().zzq.zza();
                if (!TextUtils.isEmpty(strZza3)) {
                    bundleZza.putString("_ffr", strZza3);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bundleZza);
            if (zzjkVar.zze().zza(zzbj.zzcn)) {
                zZza = zzjkVar.zzp().zzaa();
            } else {
                zZza = zzjkVar.zzk().zzn.zza();
            }
            if (zzjkVar.zzk().zzk.zza() <= j11 || !zzjkVar.zzk().zza(j13) || !zZza) {
                long j15 = j11;
                arrayList = arrayList2;
                j12 = j15;
                str4 = "_ae";
            } else {
                zzjkVar.zzj().zzp().zza("Current session is expired, remove the session number, ID, and engagement time");
                long j16 = j11;
                arrayList = arrayList2;
                j12 = j16;
                str4 = "_ae";
                zza("auto", "_sid", (Object) null, zzjkVar.zzb().currentTimeMillis());
                zza("auto", "_sno", (Object) null, zzb().currentTimeMillis());
                zza("auto", "_se", (Object) null, zzb().currentTimeMillis());
                zzjkVar = this;
                zzjkVar.zzk().zzl.zza(j12);
            }
            if (bundleZza.getLong("extend_session", j12) == 1) {
                zzjkVar.zzj().zzp().zza("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                zzjkVar.zzu.zzs().zza.zza(j13, true);
            }
            ArrayList arrayList3 = new ArrayList(bundleZza.keySet());
            Collections.sort(arrayList3);
            int size = arrayList3.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = arrayList3.get(i11);
                i11++;
                String str6 = (String) obj2;
                if (str6 != null) {
                    zzjkVar.zzq();
                    Bundle[] bundleArrZzb = zzop.zzb(bundleZza.get(str6));
                    if (bundleArrZzb != null) {
                        bundleZza.putParcelableArray(str6, bundleArrZzb);
                    }
                }
            }
            int i12 = 0;
            while (i12 < arrayList.size()) {
                ArrayList arrayList4 = arrayList;
                Bundle bundleZza2 = (Bundle) arrayList4.get(i12);
                String str7 = i12 != 0 ? "_ep" : str2;
                bundleZza2.putString("_o", str5);
                if (z11) {
                    obj = null;
                    bundleZza2 = zzjkVar.zzq().zza(bundleZza2, (String) null);
                } else {
                    obj = null;
                }
                String str8 = str5;
                Bundle bundle2 = bundleZza2;
                zzjkVar.zzo().zza(new zzbh(str7, new zzbc(bundleZza2), str8, j13), str3);
                if (!z13) {
                    Iterator<zzjj> it = zzjkVar.zzd.iterator();
                    while (it.hasNext()) {
                        it.next().onEvent(str, str2, new Bundle(bundle2), j10);
                    }
                }
                i12++;
                str5 = str;
                j13 = j10;
                arrayList = arrayList4;
            }
            if (zzjkVar.zzn().zza(false) == null || !str4.equals(str2)) {
                return;
            }
            zzjkVar.zzp().zza(true, true, zzjkVar.zzb().elapsedRealtime());
        }
    }

    public final void zza(zzjj zzjjVar) {
        zzu();
        Preconditions.checkNotNull(zzjjVar);
        if (this.zzd.add(zzjjVar)) {
            return;
        }
        zzj().zzu().zza("OnEventListener already registered");
    }

    public final void zza(long j10) {
        zzc((String) null);
        zzl().zzb(new zzki(this, j10));
    }

    final void zza(long j10, boolean z10) {
        zzt();
        zzu();
        zzj().zzc().zza("Resetting analytics data (FE)");
        zznb zznbVarZzp = zzp();
        zznbVarZzp.zzt();
        zznbVarZzp.zzb.zza();
        zzg().zzag();
        boolean zZzac = this.zzu.zzac();
        zzgu zzguVarZzk = zzk();
        zzguVarZzk.zzc.zza(j10);
        if (!TextUtils.isEmpty(zzguVarZzk.zzk().zzq.zza())) {
            zzguVarZzk.zzq.zza(null);
        }
        zzguVarZzk.zzk.zza(0L);
        zzguVarZzk.zzl.zza(0L);
        if (!zzguVarZzk.zze().zzz()) {
            zzguVarZzk.zzb(!zZzac);
        }
        zzguVarZzk.zzr.zza(null);
        zzguVarZzk.zzs.zza(0L);
        zzguVarZzk.zzt.zza(null);
        if (z10) {
            zzo().zzai();
        }
        zzp().zza.zza();
        this.zzp = !zZzac;
    }

    private final void zza(String str, String str2, long j10, Object obj) {
        zzl().zzb(new zzke(this, str, str2, obj, j10));
    }

    @m1
    private final void zza(Bundle bundle, int i10, long j10) {
        String str;
        zzu();
        String strZza = zzjc.zza(bundle);
        if (strZza != null) {
            zzj().zzv().zza("Ignoring invalid consent setting", strZza);
            zzj().zzv().zza("Valid consent values are 'granted', 'denied'");
        }
        boolean zZzg = zzl().zzg();
        zzjc zzjcVarZza = zzjc.zza(bundle, i10);
        if (zzjcVarZza.zzk()) {
            zza(zzjcVarZza, j10, zZzg);
        }
        zzaz zzazVarZza = zzaz.zza(bundle, i10);
        if (zzazVarZza.zzg()) {
            zza(zzazVarZza, zZzg);
        }
        Boolean boolZza = zzaz.zza(bundle);
        if (boolZza != null) {
            if (i10 == -30) {
                str = "tcf";
            } else {
                str = "app";
            }
            zza(str, "allow_personalized_ads", (Object) boolZza.toString(), false);
        }
    }

    final void zza(zzaz zzazVar, boolean z10) {
        zzkv zzkvVar = new zzkv(this, zzazVar);
        if (z10) {
            zzt();
            zzkvVar.run();
        } else {
            zzl().zzb(zzkvVar);
        }
    }

    @n1
    public final void zza(zzjg zzjgVar) {
        zzjg zzjgVar2;
        zzt();
        zzu();
        if (zzjgVar != null && zzjgVar != (zzjgVar2 = this.zzc)) {
            Preconditions.checkState(zzjgVar2 == null, "EventInterceptor already set.");
        }
        this.zzc = zzjgVar;
    }

    public final void zza(Boolean bool) {
        zzu();
        zzl().zzb(new zzks(this, bool));
    }

    @n1
    final void zza(zzjc zzjcVar) {
        zzt();
        boolean z10 = (zzjcVar.zzj() && zzjcVar.zzi()) || zzo().zzan();
        if (z10 != this.zzu.zzad()) {
            this.zzu.zzb(z10);
            Boolean boolZzu = zzk().zzu();
            if (!z10 || boolZzu == null || boolZzu.booleanValue()) {
                zza(Boolean.valueOf(z10), false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @n1
    public final void zza(Boolean bool, boolean z10) {
        zzt();
        zzu();
        zzj().zzc().zza("Setting app measurement enabled (FE)", bool);
        zzk().zza(bool);
        if (z10) {
            zzk().zzb(bool);
        }
        if (this.zzu.zzad() || !(bool == null || bool.booleanValue())) {
            zzav();
        }
    }

    @n1
    public final void zza(Intent intent) {
        if (zzrw.zza() && zze().zza(zzbj.zzbx)) {
            Uri data = intent.getData();
            if (data == null) {
                zzj().zzn().zza("Activity intent has no data. Preview Mode was not enabled.");
                return;
            }
            String queryParameter = data.getQueryParameter("sgtm_debug_enable");
            if (queryParameter != null && queryParameter.equals("1")) {
                String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
                if (TextUtils.isEmpty(queryParameter2)) {
                    return;
                }
                zzj().zzn().zza("Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
                zze().zzh(queryParameter2);
                return;
            }
            zzj().zzn().zza("Preview Mode was not enabled.");
            zze().zzh(null);
        }
    }

    public final void zza(zzjc zzjcVar, long j10, boolean z10) {
        zzjc zzjcVar2;
        boolean z11;
        zzjc zzjcVarZzb;
        boolean zZzc;
        boolean z12;
        zzu();
        int iZza = zzjcVar.zza();
        if (zzox.zza() && zze().zza(zzbj.zzcx)) {
            if (iZza != -10) {
                zzjb zzjbVarZzc = zzjcVar.zzc();
                zzjb zzjbVar = zzjb.UNINITIALIZED;
                if (zzjbVarZzc == zzjbVar && zzjcVar.zzd() == zzjbVar) {
                    zzj().zzv().zza("Ignoring empty consent settings");
                    return;
                }
            }
        } else if (iZza != -10 && zzjcVar.zze() == null && zzjcVar.zzf() == null) {
            zzj().zzv().zza("Discarding empty consent settings");
            return;
        }
        synchronized (this.zzg) {
            try {
                zzjcVar2 = this.zzm;
                z11 = false;
                if (zzjc.zza(iZza, zzjcVar2.zza())) {
                    zZzc = zzjcVar.zzc(this.zzm);
                    if (zzjcVar.zzj() && !this.zzm.zzj()) {
                        z11 = true;
                    }
                    zzjcVarZzb = zzjcVar.zzb(this.zzm);
                    this.zzm = zzjcVarZzb;
                    z12 = z11;
                    z11 = true;
                } else {
                    zzjcVarZzb = zzjcVar;
                    zZzc = false;
                    z12 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z11) {
            zzj().zzn().zza("Ignoring lower-priority consent settings, proposed settings", zzjcVarZzb);
            return;
        }
        long andIncrement = this.zzn.getAndIncrement();
        if (zZzc) {
            zzc((String) null);
            zzku zzkuVar = new zzku(this, zzjcVarZzb, j10, andIncrement, z12, zzjcVar2);
            if (z10) {
                zzt();
                zzkuVar.run();
                return;
            } else {
                zzl().zzc(zzkuVar);
                return;
            }
        }
        zzkx zzkxVar = new zzkx(this, zzjcVarZzb, andIncrement, z12, zzjcVar2);
        if (z10) {
            zzt();
            zzkxVar.run();
        } else if (iZza != 30 && iZza != -10) {
            zzl().zzb(zzkxVar);
        } else {
            zzl().zzc(zzkxVar);
        }
    }

    public final void zza(final String str, long j10) {
        if (str != null && TextUtils.isEmpty(str)) {
            this.zzu.zzj().zzu().zza("User ID must be non-empty or null");
        } else {
            zzl().zzb(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzju
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzb(str);
                }
            });
            zza((String) null, "_id", (Object) str, true, j10);
        }
    }

    public final void zza(String str, String str2, Object obj, boolean z10) {
        zza(str, str2, obj, z10, zzb().currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(String str, String str2, Object obj, boolean z10, long j10) {
        int iZzb;
        int length;
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        if (z10) {
            iZzb = zzq().zzb(str2);
        } else {
            zzop zzopVarZzq = zzq();
            if (zzopVarZzq.zzc("user property", str2)) {
                if (zzopVarZzq.zza("user property", zzjh.zza, str2)) {
                    iZzb = !zzopVarZzq.zza("user property", 24, str2) ? 6 : 0;
                } else {
                    iZzb = 15;
                }
            }
        }
        if (iZzb != 0) {
            zzq();
            String strZza = zzop.zza(str2, 24, true);
            length = str2 != null ? str2.length() : 0;
            this.zzu.zzt();
            zzop.zza(this.zzt, iZzb, "_ev", strZza, length);
            return;
        }
        if (obj != null) {
            int iZza = zzq().zza(str2, obj);
            if (iZza != 0) {
                zzq();
                String strZza2 = zzop.zza(str2, 24, true);
                length = ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0;
                this.zzu.zzt();
                zzop.zza(this.zzt, iZza, "_ev", strZza2, length);
                return;
            }
            Object objZzc = zzq().zzc(str2, obj);
            if (objZzc != null) {
                zza(str3, str2, j10, objZzc);
                return;
            }
            return;
        }
        zza(str3, str2, j10, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    @n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zza(String str, String str2, Object obj, long j10) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzt();
        zzu();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    Long lValueOf = Long.valueOf("false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 1L : 0L);
                    zzk().zzh.zza(lValueOf.longValue() == 1 ? "true" : "false");
                    obj = lValueOf;
                } else {
                    if (obj == null) {
                        zzk().zzh.zza("unset");
                    }
                    zzj().zzp().zza("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
                }
                str2 = "_npa";
                zzj().zzp().zza("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
            }
        }
        String str4 = str2;
        Object obj2 = obj;
        if (!this.zzu.zzac()) {
            zzj().zzp().zza("User property not set since app measurement is disabled");
        } else if (this.zzu.zzaf()) {
            zzo().zza(new zzok(str4, j10, obj2, str));
        }
    }
}