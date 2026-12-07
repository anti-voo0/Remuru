package com.google.android.libraries.places.internal;

import java.util.logging.Level;
import tb.g;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsy extends zzso {
    private static final zzsx zza = new zzsx(null);

    zzsy(zzul zzulVar) {
        super(zzulVar);
    }

    @g
    @Deprecated
    public static zzsy zzf(String str) {
        return new zzsy(zzvj.zzd("com.google.android.libraries.mapsplatform.common.api.configs.AuxLibConfigs"));
    }

    @Override // com.google.android.libraries.places.internal.zzso
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzsv zza(Level level) {
        boolean zZzd = zzd(level);
        zzvj.zzh(zzc(), level, zZzd);
        return !zZzd ? zza : new zzsw(this, level, false);
    }
}