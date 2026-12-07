package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzcah implements Runnable {
    final /* synthetic */ zzcai zzb;

    /* synthetic */ zzcah(zzcai zzcaiVar, byte[] bArr) {
        Objects.requireNonNull(zzcaiVar);
        this.zzb = zzcaiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.zzb.zzi() == null) {
                throw new IOException("Unable to perform write due to unavailable sink.");
            }
            zza();
        } catch (Exception e10) {
            this.zzb.zzf().zzg(e10);
        }
    }

    public abstract void zza() throws IOException;
}