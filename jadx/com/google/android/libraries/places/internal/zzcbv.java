package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcbv {
    private String[] zza;
    private String[] zzb;
    private boolean zzc;

    public zzcbv(boolean z10) {
    }

    public final zzcbv zza(zzcbu... zzcbuVarArr) {
        String[] strArr = new String[zzcbuVarArr.length];
        for (int i10 = 0; i10 < zzcbuVarArr.length; i10++) {
            strArr[i10] = zzcbuVarArr[i10].zzbb;
        }
        this.zza = strArr;
        return this;
    }

    public final zzcbv zzb(String... strArr) {
        this.zza = strArr == null ? null : (String[]) strArr.clone();
        return this;
    }

    public final zzcbv zzc(zzcci... zzcciVarArr) {
        String[] strArr = new String[zzcciVarArr.length];
        for (int i10 = 0; i10 < zzcciVarArr.length; i10++) {
            strArr[i10] = zzcciVarArr[i10].zzf;
        }
        this.zzb = strArr;
        return this;
    }

    public final zzcbv zzd(String... strArr) {
        this.zzb = strArr == null ? null : (String[]) strArr.clone();
        return this;
    }

    public final zzcbv zze(boolean z10) {
        this.zzc = true;
        return this;
    }

    public final zzcbw zzf() {
        return new zzcbw(this, null);
    }

    final /* synthetic */ String[] zzg() {
        return this.zza;
    }

    final /* synthetic */ String[] zzh() {
        return this.zzb;
    }

    final /* synthetic */ boolean zzi() {
        return this.zzc;
    }

    public zzcbv(zzcbw zzcbwVar) {
        boolean z10 = zzcbwVar.zzb;
        this.zza = zzcbwVar.zzc();
        this.zzb = zzcbwVar.zzd();
        this.zzc = zzcbwVar.zzc;
    }
}