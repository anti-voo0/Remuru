package com.google.android.libraries.places.internal;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmo implements zzbia {
    private final zzbid zza;

    private zzmo(zzbid zzbidVar) {
        this.zza = zzbidVar;
    }

    public static zzmo zzc(zzbid zzbidVar) {
        return new zzmo(zzbidVar);
    }

    public static Context zzd(Context context) {
        Context applicationContext = context.getApplicationContext();
        zzbic.zza(applicationContext);
        return applicationContext;
    }

    @Override // com.google.android.libraries.places.internal.zzceo
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Context zzb() {
        return zzd((Context) this.zza.zzb());
    }
}