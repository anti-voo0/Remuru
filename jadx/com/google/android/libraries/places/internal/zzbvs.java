package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.b0;
import com.google.common.base.d0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbvs {

    @h
    private final zzbvq zza;
    private final Map zzb;
    private final Map zzc;

    @h
    private final zzbyv zzd;

    @h
    private final Object zze;

    @h
    private final Map zzf;

    zzbvs(@h zzbvq zzbvqVar, Map map, Map map2, @h zzbyv zzbyvVar, @h Object obj, @h Map map3) {
        this.zza = zzbvqVar;
        this.zzb = Collections.unmodifiableMap(new HashMap(map));
        this.zzc = Collections.unmodifiableMap(new HashMap(map2));
        this.zzd = zzbyvVar;
        this.zze = obj;
        this.zzf = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbvs.class == obj.getClass()) {
            zzbvs zzbvsVar = (zzbvs) obj;
            if (d0.a(this.zza, zzbvsVar.zza) && d0.a(this.zzb, zzbvsVar.zzb) && d0.a(this.zzc, zzbvsVar.zzc) && d0.a(this.zzd, zzbvsVar.zzd) && d0.a(this.zze, zzbvsVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zzd, this.zze});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("defaultMethodConfig", this.zza);
        bVarC.f("serviceMethodMap", this.zzb);
        bVarC.f("serviceMap", this.zzc);
        bVarC.f("retryThrottling", this.zzd);
        bVarC.f("loadBalancingConfig", this.zze);
        return bVarC.toString();
    }

    @h
    final Map zza() {
        return this.zzf;
    }

    @h
    final zzbkm zzb() {
        byte[] bArr = null;
        if (this.zzc.isEmpty() && this.zzb.isEmpty() && this.zza == null) {
            return null;
        }
        return new zzbvr(this, bArr);
    }

    @h
    @e
    final Object zzc() {
        return this.zze;
    }

    @h
    final zzbyv zzd() {
        return this.zzd;
    }

    @h
    final zzbvq zze(zzbmf zzbmfVar) {
        zzbvq zzbvqVar = (zzbvq) this.zzb.get(zzbmfVar.zzb());
        if (zzbvqVar == null) {
            zzbvqVar = (zzbvq) this.zzc.get(zzbmfVar.zzc());
        }
        return zzbvqVar == null ? this.zza : zzbvqVar;
    }
}