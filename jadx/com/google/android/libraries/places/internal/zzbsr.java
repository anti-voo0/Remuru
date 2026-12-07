package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.collect.y6;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
final class zzbsr {
    final int zza;
    final long zzb;
    final Set zzc;

    zzbsr(int i10, long j10, Set set) {
        this.zza = i10;
        this.zzb = j10;
        this.zzc = y6.B(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbsr.class == obj.getClass()) {
            zzbsr zzbsrVar = (zzbsr) obj;
            if (this.zza == zzbsrVar.zza && this.zzb == zzbsrVar.zzb && d0.a(this.zzc, zzbsrVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zza), Long.valueOf(this.zzb), this.zzc});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.d("maxAttempts", this.zza);
        bVarC.e("hedgingDelayNanos", this.zzb);
        bVarC.f("nonFatalStatusCodes", this.zzc);
        return bVarC.toString();
    }
}