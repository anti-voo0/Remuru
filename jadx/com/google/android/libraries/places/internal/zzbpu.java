package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbpu implements Runnable {
    private final zzbjo zza;

    protected zzbpu(zzbjo zzbjoVar) {
        this.zza = zzbjoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbjo zzbjoVarZzb = this.zza.zzb();
        try {
            zza();
        } finally {
            this.zza.zzc(zzbjoVarZzb);
        }
    }

    public abstract void zza();
}