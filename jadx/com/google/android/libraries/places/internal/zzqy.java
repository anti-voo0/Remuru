package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzqy extends zzqt {
    private final zzrk zza;

    zzqy(String str, String str2, String str3, int i10, UUID uuid, String str4, zzrk zzrkVar, zzrp zzrpVar) {
        super("<skip trace>", "", "", 0, uuid, str4, zzrpVar);
        j0.d(zzrkVar.zze());
        this.zza = zzrkVar;
    }

    @Override // com.google.android.libraries.places.internal.zzrr
    public final zzrk zzg() {
        return zzrk.zza(this.zza, zzj());
    }
}