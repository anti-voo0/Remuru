package com.google.android.gms.internal.measurement;

import android.content.Context;
import androidx.camera.camera2.internal.compat.f0;
import com.google.common.base.e0;
import com.google.common.base.s0;
import tb.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzhz extends zziy {
    private final Context zza;

    @h
    private final s0<e0<zzil>> zzb;

    zzhz(Context context, @h s0<e0<zzil>> s0Var) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.zza = context;
        this.zzb = s0Var;
    }

    public final boolean equals(Object obj) {
        s0<e0<zzil>> s0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zziy) {
            zziy zziyVar = (zziy) obj;
            if (this.zza.equals(zziyVar.zza()) && ((s0Var = this.zzb) != null ? s0Var.equals(zziyVar.zzb()) : zziyVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        s0<e0<zzil>> s0Var = this.zzb;
        return iHashCode ^ (s0Var == null ? 0 : s0Var.hashCode());
    }

    public final String toString() {
        return f0.a("FlagsContext{context=", String.valueOf(this.zza), ", hermeticFileOverrides=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    @h
    final s0<e0<zzil>> zzb() {
        return this.zzb;
    }
}