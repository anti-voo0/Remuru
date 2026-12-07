package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import com.google.android.libraries.places.widget.model.AutocompleteListDensity;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpr implements zzpq {
    private final zznb zza;
    private final zzmv zzb;

    public zzpr(zznb zznbVar, zzmv zzmvVar) {
        this.zza = zznbVar;
        this.zzb = zzmvVar;
    }

    @Override // com.google.android.libraries.places.internal.zzpq
    public final void zza(zzoi zzoiVar) {
        int i10;
        zzano zzanoVarZza = zzans.zza();
        zzanoVarZza.zza(zzoiVar.zzh());
        zzanoVarZza.zzb(zzoiVar.zzi());
        zzanoVarZza.zzc(zzoiVar.zzj());
        zzanoVarZza.zzd(zzoiVar.zzk());
        zzanoVarZza.zze(zzoiVar.zzl());
        zzanoVarZza.zzf(zzoiVar.zzm());
        zzanoVarZza.zzn(zzoiVar.zzn());
        zzanoVarZza.zzg(zzoiVar.zzo());
        zzanoVarZza.zzh(zzoiVar.zzp().length());
        zzanoVarZza.zzi(zzoiVar.zzq());
        zzanoVarZza.zzj(zzoiVar.zzr());
        zzanoVarZza.zzk(zzoiVar.zzs());
        zzanoVarZza.zzl(zzoiVar.zzt());
        int iOrdinal = zzoiVar.zza().ordinal();
        if (iOrdinal == 0) {
            i10 = 2;
        } else if (iOrdinal == 1) {
            i10 = 3;
        } else {
            if (iOrdinal != 2) {
                throw new RuntimeException(null, null);
            }
            i10 = 4;
        }
        zzanoVarZza.zzq(i10);
        AutocompleteUiCustomization autocompleteUiCustomizationZzb = zzoiVar.zzb();
        if (autocompleteUiCustomizationZzb != null) {
            zzog zzogVarZzc = zzoiVar.zzc();
            zzaov zzaovVarZzg = zzaow.zzg();
            if (zzogVarZzc != null) {
                zzaovVarZzg.zza(zzogVarZzc.zza());
                zzaovVarZzg.zzb(zzogVarZzc.zzb());
                zzaovVarZzg.zzc(zzogVarZzc.zzc());
                zzaovVarZzg.zzd(zzogVarZzc.zzd());
                zzaovVarZzg.zze(zzogVarZzc.zze());
            }
            zzanm zzanmVarZza = zzann.zza();
            zzanmVarZza.zzb(autocompleteUiCustomizationZzb.listDensity() == AutocompleteListDensity.MULTI_LINE ? 3 : 2);
            zzanmVarZza.zza((zzaow) zzaovVarZzg.zzG());
            zzanoVarZza.zzm((zzann) zzanmVarZza.zzG());
        }
        if (zzoiVar.zze() == zzon.FRAGMENT) {
            zzanoVarZza.zzo(2);
        } else if (zzoiVar.zze() == zzon.INTENT) {
            zzanoVarZza.zzo(3);
        } else {
            zzanoVarZza.zzo(1);
        }
        if (zzoiVar.zzf() == AutocompleteActivityMode.FULLSCREEN) {
            zzanoVarZza.zzp(2);
        } else if (zzoiVar.zzf() == AutocompleteActivityMode.OVERLAY) {
            zzanoVarZza.zzp(1);
        }
        zzans zzansVar = (zzans) zzanoVarZza.zzG();
        zzmv zzmvVar = this.zzb;
        zzany zzanyVarZza = zznc.zza(zzmvVar, zzmvVar.zzc());
        zzanyVarZza.zzp(10);
        zzanyVarZza.zze(zzansVar);
        this.zza.zzb(zzanyVarZza);
    }

    @Override // com.google.android.libraries.places.internal.zzpq
    public final void zzb(zzami zzamiVar) {
        zzmv zzmvVar = this.zzb;
        zzany zzanyVarZza = zznc.zza(zzmvVar, zzmvVar.zzc());
        zzanyVarZza.zzp(19);
        zzanyVarZza.zzn(zzamiVar);
        this.zza.zzb(zzanyVarZza);
    }

    @Override // com.google.android.libraries.places.internal.zzpq
    public final void zzc(zzand zzandVar) {
        zzmv zzmvVar = this.zzb;
        zzany zzanyVarZza = zznc.zza(zzmvVar, zzmvVar.zzc());
        zzanyVarZza.zzp(20);
        zzanyVarZza.zzo(zzandVar);
        this.zza.zzb(zzanyVarZza);
    }
}