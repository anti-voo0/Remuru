package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbdk implements zzbdb {
    final int zza = 525004180;
    final zzbgf zzb;

    zzbdk(zzbdr zzbdrVar, int i10, zzbgf zzbgfVar, boolean z10, boolean z11) {
        this.zzb = zzbgfVar;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        int i10 = ((zzbdk) obj).zza;
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzbdb
    public final int zza() {
        return 525004180;
    }

    @Override // com.google.android.libraries.places.internal.zzbdb
    public final zzbgf zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzbdb
    public final zzbgg zzc() {
        return this.zzb.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbdb
    public final boolean zzd() {
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzbdb
    public final boolean zze() {
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzbdb
    public final boolean zzf(Object obj) {
        return obj instanceof zzbet;
    }

    @Override // com.google.android.libraries.places.internal.zzbdb
    public final void zzg(Object obj, Object obj2) {
        ((zzbdg) obj).zzE((zzbdm) obj2);
    }
}