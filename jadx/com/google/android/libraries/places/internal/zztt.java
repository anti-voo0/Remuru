package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zztt extends zztw {
    final /* synthetic */ zztw zza;
    final /* synthetic */ zztw zzb;

    zztt(zztw zztwVar, zztw zztwVar2) {
        this.zza = zztwVar;
        this.zzb = zztwVar2;
    }

    @Override // com.google.android.libraries.places.internal.zztw
    public final void zzb() {
        try {
            this.zza.zzb();
        } finally {
            this.zzb.zzb();
        }
    }
}