package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbfw extends zzbfu {
    zzbfw() {
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    final /* bridge */ /* synthetic */ void zza(Object obj, int i10, long j10) {
        ((zzbfv) obj).zzk(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    final /* bridge */ /* synthetic */ void zzb(Object obj, int i10, int i11) {
        ((zzbfv) obj).zzk((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    final /* bridge */ /* synthetic */ void zzc(Object obj, int i10, long j10) {
        ((zzbfv) obj).zzk((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    final /* bridge */ /* synthetic */ void zzd(Object obj, int i10, zzbch zzbchVar) {
        ((zzbfv) obj).zzk((i10 << 3) | 2, zzbchVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    final /* bridge */ /* synthetic */ void zze(Object obj, int i10, Object obj2) {
        ((zzbfv) obj).zzk((i10 << 3) | 3, (zzbfv) obj2);
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    final /* synthetic */ Object zzf() {
        return zzbfv.zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    final /* synthetic */ Object zzg(Object obj) {
        zzbfv zzbfvVar = (zzbfv) obj;
        zzbfvVar.zzd();
        return zzbfvVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    final /* bridge */ /* synthetic */ Object zzh(Object obj) {
        zzbdm zzbdmVar = (zzbdm) obj;
        zzbfv zzbfvVar = zzbdmVar.zzc;
        if (zzbfvVar != zzbfv.zza()) {
            return zzbfvVar;
        }
        zzbfv zzbfvVarZzb = zzbfv.zzb();
        zzbdmVar.zzc = zzbfvVarZzb;
        return zzbfvVarZzb;
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    final /* synthetic */ void zzi(Object obj, Object obj2) {
        ((zzbdm) obj).zzc = (zzbfv) obj2;
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    final void zzj(Object obj) {
        ((zzbdm) obj).zzc.zzd();
    }
}