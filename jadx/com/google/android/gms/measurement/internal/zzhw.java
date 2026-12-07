package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.m1;
import androidx.annotation.n1;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzox;
import com.google.android.gms.internal.measurement.zzqn;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.measurement.internal.zzjc;
import java.net.URL;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import md.d;
import md.e;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzhw implements zzja {
    private static volatile zzhw zzb;

    @m1
    final long zza;
    private Boolean zzaa;
    private long zzab;
    private volatile Boolean zzac;

    @m1
    private Boolean zzad;

    @m1
    private Boolean zzae;
    private volatile boolean zzaf;
    private int zzag;
    private int zzah;
    private final Context zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final boolean zzg;
    private final zzac zzh;
    private final zzah zzi;
    private final zzgu zzj;
    private final zzgi zzk;
    private final zzhp zzl;
    private final zznb zzm;
    private final zzop zzn;
    private final zzgh zzo;
    private final Clock zzp;
    private final zzlg zzq;
    private final zzjk zzr;
    private final zza zzs;
    private final zzlb zzt;
    private final String zzu;
    private zzgf zzv;
    private zzlp zzw;
    private zzbb zzx;
    private zzgc zzy;
    private boolean zzz = false;
    private AtomicInteger zzai = new AtomicInteger(0);

    private zzhw(zzji zzjiVar) {
        Bundle bundle;
        boolean z10 = false;
        Preconditions.checkNotNull(zzjiVar);
        zzac zzacVar = new zzac(zzjiVar.zza);
        this.zzh = zzacVar;
        zzfw.zza = zzacVar;
        Context context = zzjiVar.zza;
        this.zzc = context;
        this.zzd = zzjiVar.zzb;
        this.zze = zzjiVar.zzc;
        this.zzf = zzjiVar.zzd;
        this.zzg = zzjiVar.zzh;
        this.zzac = zzjiVar.zze;
        this.zzu = zzjiVar.zzj;
        this.zzaf = true;
        com.google.android.gms.internal.measurement.zzdt zzdtVar = zzjiVar.zzg;
        if (zzdtVar != null && (bundle = zzdtVar.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.zzad = (Boolean) obj;
            }
            Object obj2 = zzdtVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.zzae = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.zzir.zzb(context);
        Clock defaultClock = DefaultClock.getInstance();
        this.zzp = defaultClock;
        Long l10 = zzjiVar.zzi;
        this.zza = l10 != null ? l10.longValue() : defaultClock.currentTimeMillis();
        this.zzi = new zzah(this);
        zzgu zzguVar = new zzgu(this);
        zzguVar.zzad();
        this.zzj = zzguVar;
        zzgi zzgiVar = new zzgi(this);
        zzgiVar.zzad();
        this.zzk = zzgiVar;
        zzop zzopVar = new zzop(this);
        zzopVar.zzad();
        this.zzn = zzopVar;
        this.zzo = new zzgh(new zzjl(zzjiVar, this));
        this.zzs = new zza(this);
        zzlg zzlgVar = new zzlg(this);
        zzlgVar.zzv();
        this.zzq = zzlgVar;
        zzjk zzjkVar = new zzjk(this);
        zzjkVar.zzv();
        this.zzr = zzjkVar;
        zznb zznbVar = new zznb(this);
        zznbVar.zzv();
        this.zzm = zznbVar;
        zzlb zzlbVar = new zzlb(this);
        zzlbVar.zzad();
        this.zzt = zzlbVar;
        zzhp zzhpVar = new zzhp(this);
        zzhpVar.zzad();
        this.zzl = zzhpVar;
        com.google.android.gms.internal.measurement.zzdt zzdtVar2 = zzjiVar.zzg;
        if (zzdtVar2 != null && zzdtVar2.zzb != 0) {
            z10 = true;
        }
        boolean z11 = !z10;
        if (context.getApplicationContext() instanceof Application) {
            zzp().zzb(z11);
        } else {
            zzj().zzu().zza("Application context is not an Application");
        }
        zzhpVar.zzb(new zzhx(this, zzjiVar));
    }

    @d
    private final zzlb zzai() {
        zza((zzix) this.zzt);
        return this.zzt;
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @d
    public final Context zza() {
        return this.zzc;
    }

    final void zzaa() {
        this.zzag++;
    }

    @n1
    public final boolean zzab() {
        return this.zzac != null && this.zzac.booleanValue();
    }

    @n1
    public final boolean zzac() {
        return zzc() == 0;
    }

    @n1
    public final boolean zzad() {
        zzl().zzt();
        return this.zzaf;
    }

    @d
    public final boolean zzae() {
        return TextUtils.isEmpty(this.zzd);
    }

    @n1
    protected final boolean zzaf() {
        if (!this.zzz) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        zzl().zzt();
        Boolean bool = this.zzaa;
        if (bool == null || this.zzab == 0 || (bool != null && !bool.booleanValue() && Math.abs(this.zzp.elapsedRealtime() - this.zzab) > 1000)) {
            this.zzab = this.zzp.elapsedRealtime();
            boolean z10 = true;
            Boolean boolValueOf = Boolean.valueOf(zzt().zze("android.permission.INTERNET") && zzt().zze("android.permission.ACCESS_NETWORK_STATE") && (Wrappers.packageManager(this.zzc).isCallerInstantApp() || this.zzi.zzaa() || (zzop.zza(this.zzc) && zzop.zza(this.zzc, false))));
            this.zzaa = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!zzt().zza(zzh().zzae(), zzh().zzac()) && TextUtils.isEmpty(zzh().zzac())) {
                    z10 = false;
                }
                this.zzaa = Boolean.valueOf(z10);
            }
        }
        return this.zzaa.booleanValue();
    }

    @d
    public final boolean zzag() {
        return this.zzg;
    }

    @n1
    public final boolean zzah() {
        zzl().zzt();
        zza((zzix) zzai());
        String strZzad = zzh().zzad();
        Pair<String, Boolean> pairZza = zzn().zza(strZzad);
        if (!this.zzi.zzx() || ((Boolean) pairZza.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairZza.first)) {
            zzj().zzc().zza("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return false;
        }
        if (!zzai().zzc()) {
            zzj().zzu().zza("Network is not available for Deferred Deep Link request. Skipping");
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        zzlp zzlpVarZzr = zzr();
        zzlpVarZzr.zzt();
        zzlpVarZzr.zzu();
        if (!zzlpVarZzr.zzap() || zzlpVarZzr.zzq().zzg() >= 234200) {
            zzak zzakVarZzab = zzp().zzab();
            Bundle bundle = zzakVarZzab != null ? zzakVarZzab.zza : null;
            if (bundle == null) {
                int i10 = this.zzah;
                this.zzah = i10 + 1;
                boolean z10 = i10 < 10;
                zzj().zzc().zza(android.support.v4.media.d.a("Failed to retrieve DMA consent from the service, ", z10 ? "Retrying." : "Skipping.", " retryCount"), Integer.valueOf(this.zzah));
                return z10;
            }
            zzjc zzjcVarZza = zzjc.zza(bundle, 100);
            sb2.append("&gcs=");
            sb2.append(zzjcVarZza.zzg());
            zzaz zzazVarZza = zzaz.zza(bundle, 100);
            sb2.append("&dma=");
            sb2.append(zzazVarZza.zzd() == Boolean.FALSE ? 0 : 1);
            if (!TextUtils.isEmpty(zzazVarZza.zze())) {
                sb2.append("&dma_cps=");
                sb2.append(zzazVarZza.zze());
            }
            int i11 = zzaz.zza(bundle) == Boolean.TRUE ? 0 : 1;
            sb2.append("&npa=");
            sb2.append(i11);
            zzj().zzp().zza("Consent query parameters to Bow", sb2);
        }
        zzop zzopVarZzt = zzt();
        zzh();
        URL urlZza = zzopVarZzt.zza(102001L, strZzad, (String) pairZza.first, zzn().zzp.zza() - 1, sb2.toString());
        if (urlZza != null) {
            zzlb zzlbVarZzai = zzai();
            zzla zzlaVar = new zzla() { // from class: com.google.android.gms.measurement.internal.zzhy
                @Override // com.google.android.gms.measurement.internal.zzla
                public final void zza(String str, int i12, Throwable th, byte[] bArr, Map map) {
                    this.zza.zza(str, i12, th, bArr, map);
                }
            };
            zzlbVarZzai.zzt();
            zzlbVarZzai.zzac();
            Preconditions.checkNotNull(urlZza);
            Preconditions.checkNotNull(zzlaVar);
            zzlbVarZzai.zzl().zza(new zzld(zzlbVarZzai, strZzad, urlZza, null, null, zzlaVar));
        }
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @d
    public final Clock zzb() {
        return this.zzp;
    }

    @n1
    public final int zzc() {
        zzl().zzt();
        if (this.zzi.zzz()) {
            return 1;
        }
        Boolean bool = this.zzae;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        if (!zzad()) {
            return 8;
        }
        Boolean boolZzv = zzn().zzv();
        if (boolZzv != null) {
            return boolZzv.booleanValue() ? 0 : 3;
        }
        Boolean boolZze = this.zzi.zze("firebase_analytics_collection_enabled");
        if (boolZze != null) {
            return boolZze.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.zzad;
        return bool2 != null ? bool2.booleanValue() ? 0 : 5 : (this.zzac == null || this.zzac.booleanValue()) ? 0 : 7;
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @d
    public final zzac zzd() {
        return this.zzh;
    }

    @d
    public final zza zze() {
        zza zzaVar = this.zzs;
        if (zzaVar != null) {
            return zzaVar;
        }
        throw new IllegalStateException("Component not created");
    }

    @d
    public final zzah zzf() {
        return this.zzi;
    }

    @d
    public final zzbb zzg() {
        zza((zzix) this.zzx);
        return this.zzx;
    }

    @d
    public final zzgc zzh() {
        zza((zzf) this.zzy);
        return this.zzy;
    }

    @d
    public final zzgf zzi() {
        zza((zzf) this.zzv);
        return this.zzv;
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @d
    public final zzgi zzj() {
        zza((zzix) this.zzk);
        return this.zzk;
    }

    @d
    public final zzgh zzk() {
        return this.zzo;
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @d
    public final zzhp zzl() {
        zza((zzix) this.zzl);
        return this.zzl;
    }

    public final zzgi zzm() {
        zzgi zzgiVar = this.zzk;
        if (zzgiVar == null || !zzgiVar.zzaf()) {
            return null;
        }
        return this.zzk;
    }

    @d
    public final zzgu zzn() {
        zza((zziy) this.zzj);
        return this.zzj;
    }

    @e
    final zzhp zzo() {
        return this.zzl;
    }

    @d
    public final zzjk zzp() {
        zza((zzf) this.zzr);
        return this.zzr;
    }

    @d
    public final zzlg zzq() {
        zza((zzf) this.zzq);
        return this.zzq;
    }

    @d
    public final zzlp zzr() {
        zza((zzf) this.zzw);
        return this.zzw;
    }

    @d
    public final zznb zzs() {
        zza((zzf) this.zzm);
        return this.zzm;
    }

    @d
    public final zzop zzt() {
        zza((zziy) this.zzn);
        return this.zzn;
    }

    @d
    public final String zzu() {
        return this.zzd;
    }

    @d
    public final String zzv() {
        return this.zze;
    }

    @d
    public final String zzw() {
        return this.zzf;
    }

    @d
    public final String zzx() {
        return this.zzu;
    }

    final void zzy() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    final void zzz() {
        this.zzai.incrementAndGet();
    }

    public static zzhw zza(Context context, com.google.android.gms.internal.measurement.zzdt zzdtVar, Long l10) {
        Bundle bundle;
        if (zzdtVar != null && (zzdtVar.zze == null || zzdtVar.zzf == null)) {
            zzdtVar = new com.google.android.gms.internal.measurement.zzdt(zzdtVar.zza, zzdtVar.zzb, zzdtVar.zzc, zzdtVar.zzd, null, null, zzdtVar.zzg, null);
        }
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzb == null) {
            synchronized (zzhw.class) {
                try {
                    if (zzb == null) {
                        zzb = new zzhw(new zzji(context, zzdtVar, l10));
                    }
                } finally {
                }
            }
        } else if (zzdtVar != null && (bundle = zzdtVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            Preconditions.checkNotNull(zzb);
            zzb.zza(zzdtVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        Preconditions.checkNotNull(zzb);
        return zzb;
    }

    @n1
    public final void zzb(boolean z10) {
        zzl().zzt();
        this.zzaf = z10;
    }

    static /* synthetic */ void zza(zzhw zzhwVar, zzji zzjiVar) {
        zzhwVar.zzl().zzt();
        zzbb zzbbVar = new zzbb(zzhwVar);
        zzbbVar.zzad();
        zzhwVar.zzx = zzbbVar;
        zzgc zzgcVar = new zzgc(zzhwVar, zzjiVar.zzf);
        zzgcVar.zzv();
        zzhwVar.zzy = zzgcVar;
        zzgf zzgfVar = new zzgf(zzhwVar);
        zzgfVar.zzv();
        zzhwVar.zzv = zzgfVar;
        zzlp zzlpVar = new zzlp(zzhwVar);
        zzlpVar.zzv();
        zzhwVar.zzw = zzlpVar;
        zzhwVar.zzn.zzae();
        zzhwVar.zzj.zzae();
        zzhwVar.zzy.zzw();
        zzhwVar.zzj().zzn().zza("App measurement initialized, version", 102001L);
        zzhwVar.zzj().zzn().zza("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strZzad = zzgcVar.zzad();
        if (TextUtils.isEmpty(zzhwVar.zzd)) {
            if (zzhwVar.zzt().zzd(strZzad, zzhwVar.zzi.zzw())) {
                zzhwVar.zzj().zzn().zza("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                zzhwVar.zzj().zzn().zza("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app " + strZzad);
            }
        }
        zzhwVar.zzj().zzc().zza("Debug-level message logging enabled");
        if (zzhwVar.zzag != zzhwVar.zzai.get()) {
            zzhwVar.zzj().zzg().zza("Not all components initialized", Integer.valueOf(zzhwVar.zzag), Integer.valueOf(zzhwVar.zzai.get()));
        }
        zzhwVar.zzz = true;
    }

    private static void zza(zziy zziyVar) {
        if (zziyVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static void zza(zzf zzfVar) {
        if (zzfVar != null) {
            if (!zzfVar.zzy()) {
                throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(zzfVar.getClass())));
            }
            return;
        }
        throw new IllegalStateException("Component not created");
    }

    private static void zza(zzix zzixVar) {
        if (zzixVar != null) {
            if (!zzixVar.zzaf()) {
                throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(zzixVar.getClass())));
            }
            return;
        }
        throw new IllegalStateException("Component not created");
    }

    final /* synthetic */ void zza(String str, int i10, Throwable th, byte[] bArr, Map map) {
        if ((i10 == 200 || i10 == 204 || i10 == 304) && th == null) {
            zzn().zzo.zza(true);
            if (bArr != null && bArr.length != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    if (TextUtils.isEmpty(strOptString)) {
                        zzj().zzc().zza("Deferred Deep Link is empty.");
                        return;
                    }
                    String strOptString2 = jSONObject.optString("gclid", "");
                    String strOptString3 = jSONObject.optString("gbraid", "");
                    String strOptString4 = jSONObject.optString("gad_source", "");
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    Bundle bundle = new Bundle();
                    if (zzqn.zza() && this.zzi.zza(zzbj.zzcs)) {
                        if (!zzt().zzi(strOptString)) {
                            zzj().zzu().zza("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                            return;
                        }
                        if (!TextUtils.isEmpty(strOptString3)) {
                            bundle.putString("gbraid", strOptString3);
                        }
                        if (!TextUtils.isEmpty(strOptString4)) {
                            bundle.putString("gad_source", strOptString4);
                        }
                    } else if (!zzt().zzi(strOptString)) {
                        zzj().zzu().zza("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                        return;
                    }
                    if (zzqn.zza()) {
                        this.zzi.zza(zzbj.zzcs);
                    }
                    bundle.putString("gclid", strOptString2);
                    bundle.putString("_cis", "ddp");
                    this.zzr.zzc("auto", "_cmp", bundle);
                    zzop zzopVarZzt = zzt();
                    if (TextUtils.isEmpty(strOptString) || !zzopVarZzt.zza(strOptString, dOptDouble)) {
                        return;
                    }
                    zzopVarZzt.zza().sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                    return;
                } catch (JSONException e10) {
                    zzj().zzg().zza("Failed to parse the Deferred Deep Link response. exception", e10);
                    return;
                }
            }
            zzj().zzc().zza("Deferred Deep Link response empty.");
            return;
        }
        zzj().zzu().zza("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i10), th);
    }

    @n1
    final void zza(boolean z10) {
        this.zzac = Boolean.valueOf(z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01ff  */
    @n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void zza(com.google.android.gms.internal.measurement.zzdt zzdtVar) {
        zzjc zzjcVar;
        Boolean boolZza;
        zzl().zzt();
        if (zzrl.zza() && this.zzi.zza(zzbj.zzch) && zzt().zzw()) {
            zzop zzopVarZzt = zzt();
            zzopVarZzt.zzt();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            androidx.core.content.e.registerReceiver(zzopVarZzt.zza(), new zzr(zzopVarZzt.zzu), intentFilter, 2);
            zzopVarZzt.zzj().zzc().zza("Registered app receiver");
        }
        zzjc zzjcVarZzn = zzn().zzn();
        int iZza = zzjcVarZzn.zza();
        if (zzox.zza() && this.zzi.zza(zzbj.zzcx)) {
            zzjb zzjbVarZzc = this.zzi.zzc("google_analytics_default_allow_ad_storage", false);
            zzjb zzjbVarZzc2 = this.zzi.zzc("google_analytics_default_allow_analytics_storage", false);
            zzjb zzjbVar = zzjb.UNINITIALIZED;
            if ((zzjbVarZzc != zzjbVar || zzjbVarZzc2 != zzjbVar) && zzn().zza(-10)) {
                zzjcVar = zzjc.zza(zzjbVarZzc, zzjbVarZzc2, -10);
            } else {
                if (!TextUtils.isEmpty(zzh().zzae()) && (iZza == 0 || iZza == 30 || iZza == 10 || iZza == 30 || iZza == 30 || iZza == 40)) {
                    zzp().zza(new zzjc(null, null, -10), this.zza, false);
                } else if (TextUtils.isEmpty(zzh().zzae()) && zzdtVar != null && zzdtVar.zzg != null && zzn().zza(30)) {
                    zzjcVar = zzjc.zza(zzdtVar.zzg, 30);
                    if (!zzjcVar.zzk()) {
                    }
                }
                zzjcVar = null;
            }
        } else {
            Boolean boolZze = this.zzi.zze("google_analytics_default_allow_ad_storage");
            Boolean boolZze2 = this.zzi.zze("google_analytics_default_allow_analytics_storage");
            if ((boolZze != null || boolZze2 != null) && zzn().zza(-10)) {
                zzjcVar = new zzjc(boolZze, boolZze2, -10);
            } else {
                if (!TextUtils.isEmpty(zzh().zzae()) && (iZza == 0 || iZza == 30 || iZza == 10 || iZza == 30 || iZza == 30 || iZza == 40)) {
                    zzp().zza(new zzjc(null, null, -10), this.zza, false);
                } else if (TextUtils.isEmpty(zzh().zzae()) && zzdtVar != null && zzdtVar.zzg != null && zzn().zza(30)) {
                    zzjcVar = zzjc.zza(zzdtVar.zzg, 30);
                    if (!zzjcVar.zzk()) {
                    }
                }
                zzjcVar = null;
            }
        }
        if (zzjcVar != null) {
            zzp().zza(zzjcVar, this.zza, this.zzi.zza(zzbj.zzda));
            zzjcVarZzn = zzjcVar;
        }
        zzp().zza(zzjcVarZzn);
        int iZza2 = zzn().zzm().zza();
        if (zzox.zza() && this.zzi.zza(zzbj.zzcx)) {
            zzjb zzjbVarZzc3 = this.zzi.zzc("google_analytics_default_allow_ad_personalization_signals", true);
            zzjb zzjbVar2 = zzjb.UNINITIALIZED;
            if (zzjbVarZzc3 != zzjbVar2) {
                zzj().zzp().zza("Default ad personalization consent from Manifest", zzjbVarZzc3);
            }
            zzjb zzjbVarZzc4 = this.zzi.zzc("google_analytics_default_allow_ad_user_data", true);
            if (zzjbVarZzc4 != zzjbVar2 && zzjc.zza(-10, iZza2)) {
                zzp().zza(zzaz.zza(zzjbVarZzc4, -10), this.zzi.zza(zzbj.zzda));
            }
        } else {
            Boolean boolZze3 = this.zzi.zze("google_analytics_default_allow_ad_user_data");
            if (boolZze3 != null && zzjc.zza(-10, iZza2)) {
                zzp().zza(new zzaz(boolZze3, -10), this.zzi.zza(zzbj.zzda));
            } else if (!TextUtils.isEmpty(zzh().zzae()) && (iZza2 == 0 || iZza2 == 30)) {
                zzp().zza(new zzaz(null, -10), this.zzi.zza(zzbj.zzda));
            } else {
                if (TextUtils.isEmpty(zzh().zzae()) && zzdtVar != null && zzdtVar.zzg != null && zzjc.zza(30, iZza2)) {
                    zzaz zzazVarZza = zzaz.zza(zzdtVar.zzg, 30);
                    if (zzazVarZza.zzg()) {
                        zzp().zza(zzazVarZza, this.zzi.zza(zzbj.zzda));
                    }
                }
                if (TextUtils.isEmpty(zzh().zzae()) && zzdtVar != null && zzdtVar.zzg != null && zzn().zzh.zza() == null && (boolZza = zzaz.zza(zzdtVar.zzg)) != null) {
                    zzp().zza(zzdtVar.zze, "allow_personalized_ads", (Object) boolZza.toString(), false);
                }
            }
        }
        Boolean boolZze4 = this.zzi.zze("google_analytics_tcf_data_enabled");
        if (boolZze4 == null ? true : boolZze4.booleanValue()) {
            zzj().zzc().zza("TCF client enabled.");
            zzp().zzat();
            zzp().zzar();
        }
        if (zzn().zzc.zza() == 0) {
            zzj().zzp().zza("Persisting first open", Long.valueOf(this.zza));
            zzn().zzc.zza(this.zza);
        }
        zzp().zza.zzb();
        if (!zzaf()) {
            if (zzac()) {
                if (!zzt().zze("android.permission.INTERNET")) {
                    zzj().zzg().zza("App is missing INTERNET permission");
                }
                if (!zzt().zze("android.permission.ACCESS_NETWORK_STATE")) {
                    zzj().zzg().zza("App is missing ACCESS_NETWORK_STATE permission");
                }
                if (!Wrappers.packageManager(this.zzc).isCallerInstantApp() && !this.zzi.zzaa()) {
                    if (!zzop.zza(this.zzc)) {
                        zzj().zzg().zza("AppMeasurementReceiver not registered/enabled");
                    }
                    if (!zzop.zza(this.zzc, false)) {
                        zzj().zzg().zza("AppMeasurementService not registered/enabled");
                    }
                }
                zzj().zzg().zza("Uploading is not possible. App measurement disabled");
            }
        } else {
            if (!TextUtils.isEmpty(zzh().zzae()) || !TextUtils.isEmpty(zzh().zzac())) {
                zzt();
                if (zzop.zza(zzh().zzae(), zzn().zzy(), zzh().zzac(), zzn().zzx())) {
                    zzj().zzn().zza("Rechecking which service to use due to a GMP App Id change");
                    zzn().zzz();
                    zzi().zzaa();
                    this.zzw.zzaf();
                    this.zzw.zzae();
                    zzn().zzc.zza(this.zza);
                    zzn().zze.zza(null);
                }
                zzn().zzc(zzh().zzae());
                zzn().zzb(zzh().zzac());
            }
            if (!zzn().zzn().zza(zzjc.zza.ANALYTICS_STORAGE)) {
                zzn().zze.zza(null);
            }
            zzp().zzc(zzn().zze.zza());
            if (!zzt().zzx() && !TextUtils.isEmpty(zzn().zzq.zza())) {
                zzj().zzu().zza("Remote config removed with active feature rollouts");
                zzn().zzq.zza(null);
            }
            if (!TextUtils.isEmpty(zzh().zzae()) || !TextUtils.isEmpty(zzh().zzac())) {
                boolean zZzac = zzac();
                if (!zzn().zzab() && !this.zzi.zzz()) {
                    zzn().zzb(!zZzac);
                }
                if (zZzac) {
                    zzp().zzan();
                }
                zzs().zza.zza();
                zzr().zza(new AtomicReference<>());
                zzr().zza(zzn().zzt.zza());
            }
        }
        if (zzrl.zza() && this.zzi.zza(zzbj.zzch) && zzt().zzw()) {
            final zzjk zzjkVarZzp = zzp();
            Objects.requireNonNull(zzjkVarZzp);
            new Thread(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzhv
                @Override // java.lang.Runnable
                public final void run() {
                    zzjkVarZzp.zzap();
                }
            }).start();
        }
        zzn().zzj.zza(true);
    }
}