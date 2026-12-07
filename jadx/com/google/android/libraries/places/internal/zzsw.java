package com.google.android.libraries.places.internal;

import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzsw extends zzsu implements zzsv {
    final /* synthetic */ zzsy zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzsw(zzsy zzsyVar, Level level, boolean z10) {
        super(level, false);
        Objects.requireNonNull(zzsyVar);
        this.zza = zzsyVar;
    }

    @Override // com.google.android.libraries.places.internal.zztf
    protected final /* synthetic */ zzso zzc() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zztf
    protected final /* bridge */ /* synthetic */ zzto zzd() {
        return this;
    }
}