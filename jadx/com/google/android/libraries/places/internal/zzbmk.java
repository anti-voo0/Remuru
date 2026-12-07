package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.Arrays;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbmk {
    private final zzbng zza;
    private final Object zzb;

    private zzbmk(zzbng zzbngVar) {
        this.zzb = null;
        j0.F(zzbngVar, "status");
        this.zza = zzbngVar;
        j0.u(!zzbngVar.zzj(), "cannot use OK status: %s", zzbngVar);
    }

    public static zzbmk zza(Object obj) {
        return new zzbmk(obj);
    }

    public static zzbmk zzb(zzbng zzbngVar) {
        return new zzbmk(zzbngVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbmk.class == obj.getClass()) {
            zzbmk zzbmkVar = (zzbmk) obj;
            if (d0.a(this.zza, zzbmkVar.zza) && d0.a(this.zzb, zzbmkVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        Object obj = this.zzb;
        if (obj != null) {
            b0.b bVarC = b0.c(this);
            bVarC.f("config", obj);
            return bVarC.toString();
        }
        b0.b bVarC2 = b0.c(this);
        bVarC2.f("error", this.zza);
        return bVarC2.toString();
    }

    @h
    public final Object zzc() {
        return this.zzb;
    }

    @h
    public final zzbng zzd() {
        return this.zza;
    }

    private zzbmk(Object obj) {
        j0.F(obj, "config");
        this.zzb = obj;
        this.zza = null;
    }
}