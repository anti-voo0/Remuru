package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbtg implements Runnable {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbtr zzb;

    zzbtg(zzbtr zzbtrVar, zzbng zzbngVar) {
        this.zza = zzbngVar;
        Objects.requireNonNull(zzbtrVar);
        this.zzb = zzbtrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = new ArrayList(this.zzb.zzy());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((zzbvu) arrayList.get(i10)).zze(this.zza);
        }
    }
}