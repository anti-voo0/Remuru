package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxl implements Runnable {
    final /* synthetic */ zzbxm zza;

    /* synthetic */ zzbxl(zzbxm zzbxmVar, byte[] bArr) {
        Objects.requireNonNull(zzbxmVar);
        this.zza = zzbxmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbxm zzbxmVar = this.zza;
        zzbxk zzbxkVar = new zzbxk(zzbxmVar, null);
        zzbno zzbnoVar = (zzbno) zzbxmVar.zze();
        zzbnoVar.zzb(zzbxkVar);
        zzbnoVar.zza();
    }
}