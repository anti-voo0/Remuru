package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.n1;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzpd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import md.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzlp extends zzf {
    private final zzmm zza;
    private zzgb zzb;
    private volatile Boolean zzc;
    private final zzax zzd;
    private final zznl zze;
    private final List<Runnable> zzf;
    private final zzax zzg;

    protected zzlp(zzhw zzhwVar) {
        super(zzhwVar);
        this.zzf = new ArrayList();
        this.zze = new zznl(zzhwVar.zzb());
        this.zza = new zzmm(this);
        this.zzd = new zzlq(this, zzhwVar);
        this.zzg = new zzmd(this, zzhwVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @n1
    public final void zzaq() {
        zzt();
        zzj().zzp().zza("Processing queued up service tasks", Integer.valueOf(this.zzf.size()));
        Iterator<Runnable> it = this.zzf.iterator();
        while (it.hasNext()) {
            try {
                it.next().run();
            } catch (RuntimeException e10) {
                zzj().zzg().zza("Task exception while flushing queue", e10);
            }
        }
        this.zzf.clear();
        this.zzg.zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @n1
    public final void zzar() {
        zzt();
        this.zze.zzb();
        this.zzd.zza(zzbj.zzal.zza(null).longValue());
    }

    @n1
    protected final zzak zzaa() {
        zzt();
        zzu();
        zzgb zzgbVar = this.zzb;
        if (zzgbVar == null) {
            zzae();
            zzj().zzc().zza("Failed to get consents; not connected to service yet.");
            return null;
        }
        zzp zzpVarZzc = zzc(false);
        Preconditions.checkNotNull(zzpVarZzc);
        try {
            zzak zzakVarZza = zzgbVar.zza(zzpVarZzc);
            zzar();
            return zzakVarZza;
        } catch (RemoteException e10) {
            zzj().zzg().zza("Failed to get consents; remote exception", e10);
            return null;
        }
    }

    final Boolean zzab() {
        return this.zzc;
    }

    @n1
    protected final void zzac() {
        zzt();
        zzu();
        zza(new zzmb(this, zzc(true)));
    }

    @n1
    protected final void zzad() {
        zzt();
        zzu();
        zzp zzpVarZzc = zzc(true);
        zzh().zzab();
        zza(new zzly(this, zzpVarZzc));
    }

    @n1
    final void zzae() {
        zzt();
        zzu();
        if (zzal()) {
            return;
        }
        if (zzap()) {
            this.zza.zza();
            return;
        }
        if (zze().zzaa()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = zza().getPackageManager().queryIntentServices(new Intent().setClassName(zza(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            zzj().zzg().zza("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(zza(), "com.google.android.gms.measurement.AppMeasurementService"));
        this.zza.zza(intent);
    }

    @n1
    public final void zzaf() {
        zzt();
        zzu();
        this.zza.zzb();
        try {
            ConnectionTracker.getInstance().unbindService(zza(), this.zza);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.zzb = null;
    }

    final /* synthetic */ void zzag() {
        zzgb zzgbVar = this.zzb;
        if (zzgbVar == null) {
            zzj().zzg().zza("Failed to send Dma consent settings to service");
            return;
        }
        try {
            zzp zzpVarZzc = zzc(false);
            Preconditions.checkNotNull(zzpVarZzc);
            zzgbVar.zzg(zzpVarZzc);
            zzar();
        } catch (RemoteException e10) {
            zzj().zzg().zza("Failed to send Dma consent settings to the service", e10);
        }
    }

    final /* synthetic */ void zzah() {
        zzgb zzgbVar = this.zzb;
        if (zzgbVar == null) {
            zzj().zzg().zza("Failed to send storage consent settings to service");
            return;
        }
        try {
            zzp zzpVarZzc = zzc(false);
            Preconditions.checkNotNull(zzpVarZzc);
            zzgbVar.zzi(zzpVarZzc);
            zzar();
        } catch (RemoteException e10) {
            zzj().zzg().zza("Failed to send storage consent settings to the service", e10);
        }
    }

    @n1
    protected final void zzai() {
        zzt();
        zzu();
        zzp zzpVarZzc = zzc(false);
        zzh().zzaa();
        zza(new zzlx(this, zzpVarZzc));
    }

    @n1
    protected final void zzaj() {
        zzt();
        zzu();
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzlr
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzag();
            }
        });
    }

    @n1
    protected final void zzak() {
        zzt();
        zzu();
        zza(new zzmh(this, zzc(true)));
    }

    @n1
    public final boolean zzal() {
        zzt();
        zzu();
        return this.zzb != null;
    }

    @n1
    final boolean zzam() {
        zzt();
        zzu();
        return !zzap() || zzq().zzg() >= 200900;
    }

    @n1
    final boolean zzan() {
        zzt();
        zzu();
        return !zzap() || zzq().zzg() >= zzbj.zzbs.zza(null).intValue();
    }

    @n1
    final boolean zzao() {
        zzt();
        zzu();
        return !zzap() || zzq().zzg() >= 241200;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6  */
    @n1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean zzap() {
        boolean z10;
        zzt();
        zzu();
        if (this.zzc == null) {
            zzt();
            zzu();
            Boolean boolZzp = zzk().zzp();
            if (boolZzp == null || !boolZzp.booleanValue()) {
                boolean z11 = false;
                if (zzg().zzaa() == 1) {
                    z10 = true;
                    if (z && zze().zzaa()) {
                        zzj().zzg().zza("No way to upload. Consider using the full version of Analytics");
                    } else {
                        z11 = z10;
                    }
                    if (z11) {
                        zzk().zza(z);
                    }
                } else {
                    zzj().zzp().zza("Checking service availability");
                    int iZza = zzq().zza(12451000);
                    if (iZza != 0) {
                        if (iZza != 1) {
                            if (iZza != 2) {
                                if (iZza == 3) {
                                    zzj().zzu().zza("Service disabled");
                                } else if (iZza == 9) {
                                    zzj().zzu().zza("Service invalid");
                                } else if (iZza != 18) {
                                    zzj().zzu().zza("Unexpected service status", Integer.valueOf(iZza));
                                } else {
                                    zzj().zzu().zza("Service updating");
                                }
                                z10 = false;
                                z = false;
                            } else {
                                zzj().zzc().zza("Service container out of date");
                                if (zzq().zzg() >= 17443) {
                                    z = boolZzp == null;
                                    z10 = false;
                                }
                            }
                            if (z) {
                                z11 = z10;
                                if (z11) {
                                }
                            }
                        } else {
                            zzj().zzp().zza("Service missing");
                        }
                        z10 = true;
                        z = false;
                        if (z) {
                        }
                    } else {
                        zzj().zzp().zza("Service available");
                    }
                    z10 = true;
                    if (z) {
                    }
                }
            }
            this.zzc = Boolean.valueOf(z);
        }
        return this.zzc.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ zzac zzd() {
        return super.zzd();
    }

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzbb zzf() {
        return super.zzf();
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

    static /* synthetic */ void zzd(zzlp zzlpVar) {
        zzlpVar.zzt();
        if (zzlpVar.zzal()) {
            zzlpVar.zzj().zzp().zza("Inactivity, disconnecting from the service");
            zzlpVar.zzaf();
        }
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

    @Override // com.google.android.gms.measurement.internal.zziy
    @d
    public final /* bridge */ /* synthetic */ zzah zze() {
        return super.zze();
    }

    @n1
    private final zzp zzc(boolean z10) {
        return zzg().zza(z10 ? zzj().zzx() : null);
    }

    @Override // com.google.android.gms.measurement.internal.zziy, com.google.android.gms.measurement.internal.zzja
    @d
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @n1
    public final void zzb(Bundle bundle) {
        zzt();
        zzu();
        if (zze().zza(zzbj.zzdl)) {
            zza(new zzmf(this, zzc(false), bundle));
        }
    }

    static /* synthetic */ void zza(zzlp zzlpVar, ComponentName componentName) {
        zzlpVar.zzt();
        if (zzlpVar.zzb != null) {
            zzlpVar.zzb = null;
            zzlpVar.zzj().zzp().zza("Disconnected from device MeasurementService", componentName);
            zzlpVar.zzt();
            zzlpVar.zzae();
        }
    }

    @n1
    protected final void zzb(boolean z10) {
        zzt();
        zzu();
        if ((!zzpd.zza() || !zze().zza(zzbj.zzdb)) && z10) {
            zzh().zzaa();
        }
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzlo
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzah();
            }
        });
    }

    @n1
    public final void zza(com.google.android.gms.internal.measurement.zzdl zzdlVar) {
        zzt();
        zzu();
        zza(new zzlz(this, zzc(false), zzdlVar));
    }

    @n1
    public final void zza(AtomicReference<String> atomicReference) {
        zzt();
        zzu();
        zza(new zzlw(this, atomicReference, zzc(false)));
    }

    @n1
    protected final void zza(com.google.android.gms.internal.measurement.zzdl zzdlVar, String str, String str2) {
        zzt();
        zzu();
        zza(new zzmk(this, str, str2, zzc(false), zzdlVar));
    }

    @n1
    protected final void zza(AtomicReference<List<zzaf>> atomicReference, String str, String str2, String str3) {
        zzt();
        zzu();
        zza(new zzml(this, atomicReference, str, str2, str3, zzc(false)));
    }

    @n1
    protected final void zza(AtomicReference<List<zznk>> atomicReference, Bundle bundle) {
        zzt();
        zzu();
        zza(new zzlv(this, atomicReference, zzc(false), bundle));
    }

    @n1
    protected final void zza(AtomicReference<List<zzok>> atomicReference, boolean z10) {
        zzt();
        zzu();
        zza(new zzls(this, atomicReference, zzc(false), z10));
    }

    @n1
    protected final void zza(com.google.android.gms.internal.measurement.zzdl zzdlVar, String str, String str2, boolean z10) {
        zzt();
        zzu();
        zza(new zzlt(this, str, str2, zzc(false), z10, zzdlVar));
    }

    @n1
    protected final void zza(AtomicReference<List<zzok>> atomicReference, String str, String str2, String str3, boolean z10) {
        zzt();
        zzu();
        zza(new zzmn(this, atomicReference, str, str2, str3, zzc(false), z10));
    }

    @n1
    protected final void zza(zzbh zzbhVar, String str) {
        Preconditions.checkNotNull(zzbhVar);
        zzt();
        zzu();
        zza(new zzmj(this, true, zzc(true), zzh().zza(zzbhVar), zzbhVar, str));
    }

    @n1
    public final void zza(com.google.android.gms.internal.measurement.zzdl zzdlVar, zzbh zzbhVar, String str) {
        zzt();
        zzu();
        if (zzq().zza(12451000) != 0) {
            zzj().zzu().zza("Not bundling data. Service unavailable or out of date");
            zzq().zza(zzdlVar, new byte[0]);
        } else {
            zza(new zzme(this, zzbhVar, str, zzdlVar));
        }
    }

    @n1
    private final void zza(Runnable runnable) throws IllegalStateException {
        zzt();
        if (zzal()) {
            runnable.run();
        } else {
            if (this.zzf.size() >= 1000) {
                zzj().zzg().zza("Discarding data. Max runnable queue size reached");
                return;
            }
            this.zzf.add(runnable);
            this.zzg.zza(60000L);
            zzae();
        }
    }

    @n1
    final void zza(zzgb zzgbVar, AbstractSafeParcelable abstractSafeParcelable, zzp zzpVar) throws Throwable {
        int size;
        zzt();
        zzu();
        int i10 = 100;
        int i11 = 0;
        while (i11 < 1001 && i10 == 100) {
            ArrayList arrayList = new ArrayList();
            List<AbstractSafeParcelable> listZza = zzh().zza(100);
            if (listZza != null) {
                arrayList.addAll(listZza);
                size = listZza.size();
            } else {
                size = 0;
            }
            if (abstractSafeParcelable != null && size < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj = arrayList.get(i12);
                i12++;
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) obj;
                if (abstractSafeParcelable2 instanceof zzbh) {
                    try {
                        zzgbVar.zza((zzbh) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e10) {
                        zzj().zzg().zza("Failed to send event to the service", e10);
                    }
                } else if (abstractSafeParcelable2 instanceof zzok) {
                    try {
                        zzgbVar.zza((zzok) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e11) {
                        zzj().zzg().zza("Failed to send user property to the service", e11);
                    }
                } else if (abstractSafeParcelable2 instanceof zzaf) {
                    try {
                        zzgbVar.zza((zzaf) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e12) {
                        zzj().zzg().zza("Failed to send conditional user property to the service", e12);
                    }
                } else {
                    zzj().zzg().zza("Discarding data. Unrecognized parcel type.");
                }
            }
            i11++;
            i10 = size;
        }
    }

    @n1
    protected final void zza(zzaf zzafVar) {
        Preconditions.checkNotNull(zzafVar);
        zzt();
        zzu();
        zza(new zzmi(this, true, zzc(true), zzh().zza(zzafVar), new zzaf(zzafVar), zzafVar));
    }

    @n1
    protected final void zza(boolean z10) {
        zzt();
        zzu();
        if ((!zzpd.zza() || !zze().zza(zzbj.zzdb)) && z10) {
            zzh().zzaa();
        }
        if (zzan()) {
            zza(new zzmg(this, zzc(false)));
        }
    }

    @n1
    protected final void zza(zzlh zzlhVar) {
        zzt();
        zzu();
        zza(new zzma(this, zzlhVar));
    }

    @n1
    public final void zza(Bundle bundle) {
        zzt();
        zzu();
        zza(new zzmc(this, zzc(false), bundle));
    }

    @n1
    protected final void zza(zzgb zzgbVar) {
        zzt();
        Preconditions.checkNotNull(zzgbVar);
        this.zzb = zzgbVar;
        zzar();
        zzaq();
    }

    @n1
    protected final void zza(zzok zzokVar) {
        zzt();
        zzu();
        zza(new zzlu(this, zzc(true), zzh().zza(zzokVar), zzokVar));
    }
}