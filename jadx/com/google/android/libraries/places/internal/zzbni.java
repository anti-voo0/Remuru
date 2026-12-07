package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.Arrays;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbni {
    private final zzbng zza;
    private final Object zzb;

    private zzbni(zzbng zzbngVar, Object obj) {
        this.zza = zzbngVar;
        this.zzb = obj;
    }

    public static zzbni zza(@h Object obj) {
        return new zzbni(null, obj);
    }

    public static zzbni zzb(zzbng zzbngVar) {
        j0.F(zzbngVar, "status");
        zzbni zzbniVar = new zzbni(zzbngVar, null);
        j0.u(!zzbngVar.zzj(), "cannot use OK status: %s", zzbngVar);
        return zzbniVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbni)) {
            return false;
        }
        zzbni zzbniVar = (zzbni) obj;
        if (zzc() == zzbniVar.zzc()) {
            return zzc() ? d0.a(this.zzb, zzbniVar.zzb) : d0.a(this.zza, zzbniVar.zza);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        zzbng zzbngVar = this.zza;
        b0.b bVarC = b0.c(this);
        if (zzbngVar == null) {
            bVarC.f("value", this.zzb);
        } else {
            bVarC.f("error", zzbngVar);
        }
        return bVarC.toString();
    }

    public final boolean zzc() {
        return this.zza == null;
    }

    @h
    public final Object zzd() {
        if (this.zza == null) {
            return this.zzb;
        }
        throw new IllegalStateException("No value present.");
    }

    public final zzbng zze() {
        zzbng zzbngVar = this.zza;
        return zzbngVar == null ? zzbng.zza : zzbngVar;
    }
}