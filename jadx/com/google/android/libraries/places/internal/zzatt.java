package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzatt extends zzbis {
    private final zzbis zza;
    private final zzrz zzb = zzrz.zza();

    public zzatt(zzbis zzbisVar) {
        this.zza = zzbisVar;
    }

    private final void zzh(Runnable runnable) {
        zzsc.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS.getClass();
        if (zzrd.zze()) {
            runnable.run();
        } else {
            zzrz.zzb(this.zzb, runnable).run();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zza(final zzbma zzbmaVar) {
        zzh(new Runnable() { // from class: com.google.android.libraries.places.internal.zzats
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zze(zzbmaVar);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzb(final Object obj) {
        zzh(new Runnable() { // from class: com.google.android.libraries.places.internal.zzatq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzf(obj);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzc(final zzbng zzbngVar, final zzbma zzbmaVar) {
        zzh(new Runnable() { // from class: com.google.android.libraries.places.internal.zzatr
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzg(zzbngVar, zzbmaVar);
            }
        });
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzd() {
        final zzbis zzbisVar = this.zza;
        Objects.requireNonNull(zzbisVar);
        zzh(new Runnable() { // from class: com.google.android.libraries.places.internal.zzatp
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzbisVar.zzd();
            }
        });
    }

    final /* synthetic */ void zze(zzbma zzbmaVar) {
        this.zza.zza(zzbmaVar);
    }

    final /* synthetic */ void zzf(Object obj) {
        this.zza.zzb(obj);
    }

    final /* synthetic */ void zzg(zzbng zzbngVar, zzbma zzbmaVar) {
        this.zza.zzc(zzbngVar, zzbmaVar);
    }
}