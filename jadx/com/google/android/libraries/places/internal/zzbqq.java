package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqq extends zzbrk {
    final /* synthetic */ zzbqs zza;
    private final zzblf zzb;
    private final zzbjo zzc;
    private final zzbja[] zzd;
    private volatile zzbng zze;

    /* synthetic */ zzbqq(zzbqs zzbqsVar, zzblf zzblfVar, zzbja[] zzbjaVarArr, byte[] bArr) {
        Objects.requireNonNull(zzbqsVar);
        this.zza = zzbqsVar;
        this.zzc = zzbjo.zza();
        this.zzb = zzblfVar;
        this.zzd = zzbjaVarArr;
    }

    @Override // com.google.android.libraries.places.internal.zzbrk
    protected final void zze(zzbng zzbngVar) {
        int i10 = 0;
        while (true) {
            zzbja[] zzbjaVarArr = this.zzd;
            if (i10 >= zzbjaVarArr.length) {
                return;
            }
            zzbja zzbjaVar = zzbjaVarArr[i10];
            i10++;
        }
    }

    final /* synthetic */ Runnable zzg(zzbpf zzbpfVar, String str) {
        zzbjo zzbjoVarZzb = this.zzc.zzb();
        try {
            zzblf zzblfVar = this.zzb;
            zzbpc zzbpcVarZzb = zzbpfVar.zzb(zzblfVar.zzc(), zzblfVar.zzb(), zzblfVar.zza(), this.zzd);
            this.zzc.zzc(zzbjoVarZzb);
            return zzo(zzbpcVarZzb);
        } catch (Throwable th) {
            this.zzc.zzc(zzbjoVarZzb);
            throw th;
        }
    }

    final /* synthetic */ zzblf zzh() {
        return this.zzb;
    }

    final /* synthetic */ zzbja[] zzi() {
        return this.zzd;
    }

    final /* synthetic */ void zzj(zzbng zzbngVar) {
        this.zze = zzbngVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbrk, com.google.android.libraries.places.internal.zzbpc
    public final void zzl(zzbng zzbngVar) {
        super.zzl(zzbngVar);
        zzbqs zzbqsVar = this.zza;
        synchronized (zzbqsVar.zzh()) {
            try {
                if (zzbqsVar.zzk() != null) {
                    boolean zRemove = zzbqsVar.zzn().remove(this);
                    if (!zzbqsVar.zzf() && zRemove) {
                        zzbqsVar.zzi().zzb(zzbqsVar.zzj());
                        if (zzbqsVar.zzo().zzb != null) {
                            zzbqsVar.zzi().zzb(zzbqsVar.zzk());
                            zzbqsVar.zzl(null);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.zza.zzi().zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbrk, com.google.android.libraries.places.internal.zzbpc
    public final void zzn(zzbsw zzbswVar) {
        if (this.zzb.zza().zzk()) {
            zzbswVar.zza("wait_for_ready");
            zzbng zzbngVar = this.zze;
            if (zzbngVar != null && !zzbngVar.zzj()) {
                zzbswVar.zzb("Last Pick Failure", zzbngVar);
            }
        }
        super.zzn(zzbswVar);
    }
}