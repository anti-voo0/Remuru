package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.Arrays;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbzj {
    final zzbln zza;

    @h
    final Object zzb;

    public zzbzj(zzbln zzblnVar, @h Object obj) {
        j0.F(zzblnVar, "provider");
        this.zza = zzblnVar;
        this.zzb = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbzj.class == obj.getClass()) {
            zzbzj zzbzjVar = (zzbzj) obj;
            if (d0.a(this.zza, zzbzjVar.zza) && d0.a(this.zzb, zzbzjVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("provider", this.zza);
        bVarC.f("config", this.zzb);
        return bVarC.toString();
    }
}