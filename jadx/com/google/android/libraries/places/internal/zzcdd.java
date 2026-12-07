package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcdd {
    private zzcdc zza;
    private final zzcby zzb = new zzcby();

    public final zzcdd zza(zzcdc zzcdcVar) {
        this.zza = zzcdcVar;
        return this;
    }

    public final zzcdd zzb(String str, String str2) {
        this.zzb.zza(str, str2);
        return this;
    }

    public final zzcde zzc() {
        if (this.zza != null) {
            return new zzcde(this, null);
        }
        throw new IllegalStateException("url == null");
    }

    final /* synthetic */ zzcdc zzd() {
        return this.zza;
    }

    final /* synthetic */ zzcby zze() {
        return this.zzb;
    }
}