package com.google.android.libraries.places.internal;

import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbvh {
    final Object zza;
    Collection zzb;
    zzbng zzc;
    final /* synthetic */ zzbvi zzd;

    /* synthetic */ zzbvh(zzbvi zzbviVar, byte[] bArr) {
        Objects.requireNonNull(zzbviVar);
        this.zzd = zzbviVar;
        this.zza = new Object();
        this.zzb = new HashSet();
    }

    final void zza(zzbng zzbngVar) {
        synchronized (this.zza) {
            try {
                if (this.zzc != null) {
                    return;
                }
                this.zzc = zzbngVar;
                boolean zIsEmpty = this.zzb.isEmpty();
                if (zIsEmpty) {
                    this.zzd.zzK().zzd(zzbngVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}