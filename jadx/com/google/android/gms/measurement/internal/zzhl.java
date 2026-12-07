package com.google.android.gms.measurement.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzhl implements com.google.android.gms.internal.measurement.zzv {
    private final /* synthetic */ zzhg zza;

    zzhl(zzhg zzhgVar) {
        this.zza = zzhgVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public final void zza(com.google.android.gms.internal.measurement.zzs zzsVar, String str, List<String> list, boolean z10, boolean z11) {
        int i10 = zzhn.zza[zzsVar.ordinal()];
        zzgk zzgkVarZzn = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? this.zza.zzj().zzn() : this.zza.zzj().zzp() : z10 ? this.zza.zzj().zzw() : !z11 ? this.zza.zzj().zzv() : this.zza.zzj().zzu() : z10 ? this.zza.zzj().zzm() : !z11 ? this.zza.zzj().zzh() : this.zza.zzj().zzg() : this.zza.zzj().zzc();
        int size = list.size();
        if (size == 1) {
            zzgkVarZzn.zza(str, list.get(0));
            return;
        }
        if (size == 2) {
            zzgkVarZzn.zza(str, list.get(0), list.get(1));
        } else if (size != 3) {
            zzgkVarZzn.zza(str);
        } else {
            zzgkVarZzn.zza(str, list.get(0), list.get(1), list.get(2));
        }
    }
}