package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbnz implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ zzboa zzb;

    zzbnz(zzboa zzboaVar, zzcek zzcekVar, int i10) {
        this.zza = i10;
        Objects.requireNonNull(zzboaVar);
        this.zzb = zzboaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i10 = zzcel.zza;
            this.zzb.zzx().zzc(this.zza);
        } catch (Throwable th) {
            this.zzb.zzE(th);
        }
    }
}