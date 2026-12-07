package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzatc extends zzbis {
    boolean zza;
    final /* synthetic */ zzatg zzb;
    private final zzbis zzc;

    zzatc(zzatg zzatgVar, zzbis zzbisVar) {
        Objects.requireNonNull(zzatgVar);
        this.zzb = zzatgVar;
        this.zza = false;
        this.zzc = zzbisVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zza(final zzbma zzbmaVar) {
        this.zzb.zzq().execute(new Runnable() { // from class: com.google.android.libraries.places.internal.zzatb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zze(zzbmaVar);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzb(final Object obj) {
        this.zzb.zzq().execute(new Runnable() { // from class: com.google.android.libraries.places.internal.zzasy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzf(obj);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzc(final zzbng zzbngVar, final zzbma zzbmaVar) {
        this.zzb.zzq().execute(new Runnable() { // from class: com.google.android.libraries.places.internal.zzasz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzg(zzbngVar, zzbmaVar);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzd() {
        this.zzb.zzq().execute(new Runnable() { // from class: com.google.android.libraries.places.internal.zzata
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzh();
            }
        });
    }

    final /* synthetic */ void zze(zzbma zzbmaVar) {
        if (this.zza) {
            return;
        }
        this.zzc.zza(zzbmaVar);
    }

    final /* synthetic */ void zzf(Object obj) {
        if (this.zza) {
            return;
        }
        this.zzc.zzb(obj);
    }

    final /* synthetic */ void zzg(zzbng zzbngVar, zzbma zzbmaVar) {
        if (this.zza) {
            return;
        }
        try {
            this.zzc.zzc(zzbngVar, zzbmaVar);
        } finally {
            this.zza = true;
            this.zzb.zzs().zza();
        }
    }

    final /* synthetic */ void zzh() {
        if (this.zza) {
            return;
        }
        this.zzc.zzd();
    }
}