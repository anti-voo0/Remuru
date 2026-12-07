package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzatk {
    private final zzbng zza;
    private final int zzb;

    private zzatk(int i10, zzbng zzbngVar) {
        this.zzb = i10;
        this.zza = zzbngVar;
    }

    static zzatk zzb(int i10) {
        return new zzatk(i10, null);
    }

    static zzatk zzc(int i10, zzbng zzbngVar) {
        if (i10 != 4) {
            i10 = 5;
        }
        zzbngVar.getClass();
        return new zzatk(i10, zzbngVar);
    }

    final /* synthetic */ zzbng zza() {
        return this.zza;
    }

    final /* synthetic */ int zzd() {
        return this.zzb;
    }
}