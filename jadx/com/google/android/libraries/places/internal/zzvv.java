package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzvv extends zzvz {
    private static final zzvv zza = new zzvv(zzvz.zze());
    private final AtomicReference zzb;

    zzvv(zzvz zzvzVar) {
        this.zzb = new AtomicReference(zzvzVar);
    }

    public static final zzvv zza() {
        return zza;
    }

    @Override // com.google.android.libraries.places.internal.zzvz
    public final boolean zzb(String str, Level level, boolean z10) {
        ((zzvz) this.zzb.get()).zzb(str, level, z10);
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzvz
    public final zzwk zzc() {
        return ((zzvz) this.zzb.get()).zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzvz
    public final zzup zzd() {
        return ((zzvz) this.zzb.get()).zzd();
    }
}