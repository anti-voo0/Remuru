package com.google.android.libraries.places.internal;

import android.content.Context;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.libraries.places.api.net.PlacesClient;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlz implements zzmj {
    final zzbid zza;
    final zzbid zzb;
    final zzbid zzc;
    final zzbid zzd;
    final zzbid zze;
    final zzbid zzf;
    final zzbid zzg;
    final zzbid zzh;
    final zzbid zzi;
    final zzbid zzj;
    final zzbid zzk;
    final zzbid zzl;
    final zzbid zzm;
    final zzbid zzn;
    final zzbid zzo;
    final zzbid zzp;
    final zzbid zzq;
    final zzbid zzr;
    final zzbid zzs;
    final zzbid zzt;
    final zzbid zzu;
    final zzbid zzv;
    final zzbid zzw;
    private final zzml zzx;
    private final Context zzy;
    private final zzmv zzz;

    zzlz(Context context, zzml zzmlVar, zzmv zzmvVar) {
        this.zzx = zzmlVar;
        this.zzy = context;
        this.zzz = zzmvVar;
        zzbia zzbiaVarZza = zzbib.zza(context);
        this.zza = zzbiaVarZza;
        zzbid zzbidVarZza = zzbhz.zza(zzmq.zza(zzbiaVarZza, zzeo.zza()));
        this.zzb = zzbidVarZza;
        this.zzc = zzbih.zza(zzef.zza());
        this.zzd = zzbhz.zza(zzmf.zza);
        zzbid zzbidVarZza2 = zzbhz.zza(zzho.zza());
        this.zze = zzbidVarZza2;
        zzbid zzbidVarZza3 = zzbhz.zza(zzjv.zza(zzbidVarZza2));
        this.zzf = zzbidVarZza3;
        this.zzg = zzbhz.zza(zzkc.zza(zzbidVarZza2, zzbidVarZza3));
        this.zzh = zzbhz.zza(zzka.zza(zzbidVarZza2, zzbidVarZza3));
        this.zzi = zzbhz.zza(zzhz.zza());
        this.zzj = zzbhz.zza(zzhw.zza());
        this.zzk = zzbhz.zza(zzhl.zza(zzbidVarZza2));
        this.zzl = zzbhz.zza(zzjg.zza());
        this.zzm = zzbhz.zza(zzjy.zza());
        this.zzn = zzbhz.zza(zzkf.zza());
        zzmo zzmoVarZzc = zzmo.zzc(zzbiaVarZza);
        this.zzo = zzmoVarZzc;
        zzbid zzbidVarZza4 = zzbhz.zza(zzmd.zza);
        this.zzp = zzbidVarZza4;
        this.zzq = zzbhz.zza(zzjm.zza(zzmoVarZzc, zzbidVarZza4));
        zzfe zzfeVarZza = zzfe.zza(zzbidVarZza);
        this.zzr = zzfeVarZza;
        zzbif zzbifVarZza = zzbig.zza(1, 0);
        zzbifVarZza.zza(zzfeVarZza);
        zzbig zzbigVarZzb = zzbifVarZza.zzb();
        this.zzs = zzbigVarZzb;
        this.zzt = zzfd.zzc(zzbigVarZzb);
        this.zzu = zzbhz.zza(zzmb.zza);
        zzbid zzbidVar = zzma.zza;
        this.zzv = zzbidVar;
        this.zzw = zzbhz.zza(zzff.zza(zzbidVar));
    }

    final zzfq zza() {
        return zzfr.zza(new zzna(zzmp.zza(this.zzy), (zzev) this.zzb.zzb()), this.zzz, this.zzx);
    }

    final zziy zzb() {
        return new zziy(zzmo.zzd(this.zzy));
    }

    @Override // com.google.android.libraries.places.internal.zzmj
    public final PlacesClient zzc() {
        Context context = this.zzy;
        zznd zzndVar = new zznd(context);
        zzfy zzfyVarZza = zzfz.zza(zzmh.zza(zzmo.zzd(context)), new zzky());
        zzge zzgeVarZza = zzgf.zza(zzmh.zza(zzmo.zzd(context)));
        zzbid zzbidVar = this.zzc;
        zzfq zzfqVarZza = zza();
        zzed zzedVar = (zzed) zzbidVar.zzb();
        zzkk zzkkVarZza = zzkl.zza();
        zzko zzkoVarZza = zzkp.zza(zzln.zza());
        zzks zzksVarZza = zzkt.zza();
        zzkw zzkwVarZza = zzkx.zza(zzln.zza());
        zzml zzmlVar = this.zzx;
        zzlj zzljVarZza = zzlk.zza(zzmlVar, zzndVar, zzfyVarZza, zzgeVarZza, zzfqVarZza, zzedVar, zzkkVarZza, zzkoVarZza, zzksVarZza, zzkwVarZza);
        Context contextZzd = zzmo.zzd(context);
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(zzmo.zzd(context));
        zzbic.zza(fusedLocationProviderClient);
        zzfj zzfjVarZza = zzfk.zza(contextZzd, fusedLocationProviderClient, new zzlx(new zzlt()));
        zzfo zzfoVarZza = zzfp.zza(zzmo.zzd(context), (zzed) zzbidVar.zzb());
        zzfq zzfqVarZza2 = zza();
        zzed zzedVar2 = (zzed) zzbidVar.zzb();
        zzblq zzblqVar = (zzblq) this.zzd.zzb();
        zzfq zzfqVarZza3 = zza();
        zzed zzedVar3 = (zzed) zzbidVar.zzb();
        zzbid zzbidVar2 = this.zzp;
        zzbid zzbidVar3 = this.zzq;
        zzbid zzbidVar4 = this.zzn;
        zzbid zzbidVar5 = this.zzm;
        zzbid zzbidVar6 = this.zzl;
        zzbid zzbidVar7 = this.zzk;
        zzbid zzbidVar8 = this.zzj;
        zzbid zzbidVar9 = this.zzi;
        return zzhj.zza(zzmlVar, zzljVarZza, zzfjVarZza, zzfoVarZza, zzfqVarZza2, zzedVar2, zzix.zza(zzmlVar, zzblqVar, zzfqVarZza3, zzedVar3, this.zzg.zzb(), this.zzh.zzb(), zzbidVar9.zzb(), zzbidVar8.zzb(), zzbidVar7.zzb(), zzbidVar6.zzb(), zzbidVar5.zzb(), zzbidVar4.zzb(), zzb(), zzbidVar3.zzb(), zzjt.zza(zzmo.zzd(context), (zzblq) zzbidVar2.zzb(), zzmlVar, zzb(), zzbidVar3.zzb()), zzasl.zza(this.zzt), zzht.zza((zzblq) this.zzu.zzb(), zzb())), new zzfc((zzblq) this.zzw.zzb(), (zzev) this.zzb.zzb(), zzeo.zzc()));
    }
}