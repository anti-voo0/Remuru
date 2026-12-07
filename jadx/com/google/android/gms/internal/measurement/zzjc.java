package com.google.android.gms.internal.measurement;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzjc {
    private final boolean zza;

    public zzjc(zzjf zzjfVar) {
        j0.F(zzjfVar, "BuildInfo must be non-null");
        this.zza = !zzjfVar.zza();
    }

    public final boolean zza(String str) {
        j0.F(str, "flagName must not be null");
        if (this.zza) {
            return zzje.zza.get().containsValue(str);
        }
        return true;
    }
}