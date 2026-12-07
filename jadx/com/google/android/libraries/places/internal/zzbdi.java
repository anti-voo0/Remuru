package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzbdi extends zzbdg implements zzbeu {
    protected zzbdi(zzbdj zzbdjVar) {
        super(zzbdjVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbdg, com.google.android.libraries.places.internal.zzbes
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbdj zzF() {
        if (!((zzbdj) this.zza).zzbn()) {
            return (zzbdj) this.zza;
        }
        ((zzbdj) this.zza).zzb.zzb();
        return (zzbdj) super.zzF();
    }

    @Override // com.google.android.libraries.places.internal.zzbdg
    protected final void zzz() {
        super.zzz();
        if (((zzbdj) this.zza).zzb != zzbdc.zza()) {
            zzbdj zzbdjVar = (zzbdj) this.zza;
            zzbdjVar.zzb = zzbdjVar.zzb.clone();
        }
    }
}