package com.google.android.libraries.places.internal;

import com.google.common.base.q0;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbro implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzbrs zzb;

    zzbro(zzbrs zzbrsVar, boolean z10) {
        this.zza = z10;
        Objects.requireNonNull(zzbrsVar);
        this.zzb = zzbrsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza) {
            zzbrv zzbrvVar = this.zzb.zza;
            zzbrvVar.zzf = true;
            if (zzbrvVar.zzi() > 0) {
                q0 q0VarZzk = zzbrvVar.zzk();
                q0VarZzk.j();
                q0VarZzk.k();
            }
        }
        this.zzb.zza.zzl(false);
    }
}