package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcbm implements zzcab {
    private final zzceu zza;
    private int zzb;
    private int zzc;

    zzcbm(zzceu zzceuVar, int i10) {
        this.zza = zzceuVar;
        this.zzb = i10;
    }

    @Override // com.google.android.libraries.places.internal.zzcab
    public final void zza(byte[] bArr, int i10, int i11) {
        this.zza.zzz(bArr, i10, i11);
        this.zzb -= i11;
        this.zzc += i11;
    }

    @Override // com.google.android.libraries.places.internal.zzcab
    public final void zzb(byte b10) {
        this.zza.zzA(b10);
        this.zzb--;
        this.zzc++;
    }

    @Override // com.google.android.libraries.places.internal.zzcab
    public final int zzc() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzcab
    public final int zzd() {
        return this.zzc;
    }

    final zzceu zze() {
        return this.zza;
    }
}