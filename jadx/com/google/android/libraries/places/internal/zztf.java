package com.google.android.libraries.places.internal;

import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zztf implements zzto, zzuj {
    private static final String zza = new String();
    private final Level zzb;
    private final long zzc;
    private zzte zzd;
    private zzti zze;
    private zztw zzf;
    private zzvl zzg;
    private Object[] zzh;

    protected zztf(Level level, boolean z10) {
        long jZzk = zzvj.zzk();
        this.zzd = null;
        this.zze = null;
        this.zzf = null;
        this.zzg = null;
        this.zzh = null;
        zzwx.zza(level, "level");
        this.zzb = level;
        this.zzc = jZzk;
    }

    private final boolean zzq() {
        zzte zzteVar;
        if (this.zze == null) {
            this.zze = zzvj.zzb().zzb(zztf.class, 1);
        }
        zztj zztjVarZzb = this.zze;
        if (zztjVarZzb != zzti.zza) {
            zzte zzteVar2 = this.zzd;
            if (zzteVar2 != null && zzteVar2.zza() > 0) {
                zzwx.zza(zztjVarZzb, "logSiteKey");
                int iZza = zzteVar2.zza();
                for (int i10 = 0; i10 < iZza; i10++) {
                    if (zztd.zzf.equals(zzteVar2.zzb(i10))) {
                        Object objZzc = zzteVar2.zzc(i10);
                        zztjVarZzb = objZzc instanceof zztp ? ((zztp) objZzc).zzb() : zzua.zza(zztjVarZzb, objZzc);
                    }
                }
            }
        } else {
            zztjVarZzb = null;
        }
        boolean zZzb = zzb(zztjVarZzb);
        zztw zztwVar = this.zzf;
        if (zztwVar == null) {
            return zZzb;
        }
        int iZza2 = zztv.zza(zztwVar, zztjVarZzb, this.zzd);
        if (zZzb && iZza2 > 0 && (zzteVar = this.zzd) != null) {
            zzteVar.zze(zztd.zze, Integer.valueOf(iZza2));
        }
        return zZzb & (iZza2 >= 0);
    }

    private final void zzr(String str, Object... objArr) {
        this.zzh = objArr;
        Object obj = objArr[0];
        if (obj instanceof zzta) {
            objArr[0] = ((zzta) obj).zza();
        }
        if (str != zza) {
            this.zzg = new zzvl(zza(), str);
        }
        zzwk zzwkVarZzi = zzvj.zzi();
        if (!zzwkVarZzi.zzc()) {
            zzup zzupVarZzl = zzl();
            zztr zztrVar = zztd.zzh;
            zzwk zzwkVar = (zzwk) zzupVarZzl.zzd(zztrVar);
            if (zzwkVar != null) {
                zzwkVarZzi = zzwkVarZzi.zzd(zzwkVar);
            }
            zzm(zztrVar, zzwkVarZzi);
        }
        zzc().zze(this);
    }

    protected abstract zzwt zza();

    protected boolean zzb(zztj zztjVar) {
        zzte zzteVar = this.zzd;
        if (zzteVar != null) {
            if (zztjVar != null) {
                zztw zztwVarZzc = zztw.zzc(zztw.zzc(zzst.zza(zzteVar, zztjVar, this.zzc), zzsq.zza(this.zzd, zztjVar)), zztz.zza(this.zzd, zztjVar));
                this.zzf = zztwVarZzc;
                if (zztwVarZzc == zztw.zzc) {
                    return false;
                }
            }
            zzte zzteVar2 = this.zzd;
            zztr zztrVar = zztd.zzi;
            zzub zzubVar = (zzub) zzteVar2.zzd(zztrVar);
            if (zzubVar != null) {
                zzte zzteVar3 = this.zzd;
                if (zzteVar3 != null) {
                    zzteVar3.zzf(zztrVar);
                }
                zzup zzupVarZzl = zzl();
                zztr zztrVar2 = zztd.zza;
                zzm(zztrVar2, new zztm((Throwable) zzupVarZzl.zzd(zztrVar2), zzubVar, zzww.zzb(zztf.class, zzubVar.zza(), 1)));
            }
        }
        return true;
    }

    protected abstract zzso zzc();

    protected abstract zzto zzd();

    @Override // com.google.android.libraries.places.internal.zzuj
    public final Level zze() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzuj
    public final long zzf() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzuj
    public final zzti zzg() {
        zzti zztiVar = this.zze;
        if (zztiVar != null) {
            return zztiVar;
        }
        throw new IllegalStateException("cannot request log site information prior to postProcess()");
    }

    @Override // com.google.android.libraries.places.internal.zzuj
    public final zzvl zzh() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzuj
    public final Object[] zzi() {
        zzwx.zzc(this.zzg != null, "cannot get arguments unless a template context exists");
        Object[] objArr = this.zzh;
        if (objArr != null) {
            return objArr;
        }
        throw new IllegalStateException("cannot get arguments before calling log()");
    }

    @Override // com.google.android.libraries.places.internal.zzuj
    public final Object zzj() {
        zzwx.zzc(this.zzg == null, "cannot get literal argument if a template context exists");
        Object[] objArr = this.zzh;
        if (objArr != null) {
            return objArr[0];
        }
        throw new IllegalStateException("cannot get literal argument before calling log()");
    }

    @Override // com.google.android.libraries.places.internal.zzuj
    public final boolean zzk() {
        zzte zzteVar = this.zzd;
        return zzteVar != null && Boolean.TRUE.equals(zzteVar.zzd(zztd.zzg));
    }

    @Override // com.google.android.libraries.places.internal.zzuj
    public final zzup zzl() {
        zzte zzteVar = this.zzd;
        return zzteVar != null ? zzteVar : zzup.zzg();
    }

    protected final void zzm(zztr zztrVar, Object obj) {
        if (this.zzd == null) {
            this.zzd = new zzte();
        }
        this.zzd.zze(zztrVar, obj);
    }

    @Override // com.google.android.libraries.places.internal.zzto
    public final zzto zzn(String str, String str2, int i10, String str3) {
        zzti zztiVar = zzti.zza;
        zzth zzthVar = new zzth("com/google/android/libraries/mapsplatform/common/api/configs/AuxLibConfigs", "addInternalUsageAttributionId", i10, "AuxLibConfigs.java", null);
        if (this.zze == null) {
            this.zze = zzthVar;
        }
        return zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzto
    public final void zzo(String str) {
        if (zzq()) {
            zzr(zza, "Internal Usage Attribution Ids list is full.");
        }
    }

    @Override // com.google.android.libraries.places.internal.zzto
    public final void zzp(String str, Object obj) {
        if (zzq()) {
            zzr("Internal Usage Attribution Id is too long: %s", obj);
        }
    }
}