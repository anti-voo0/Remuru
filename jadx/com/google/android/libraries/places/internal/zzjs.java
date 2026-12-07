package com.google.android.libraries.places.internal;

import android.content.Context;
import androidx.annotation.q0;
import com.google.common.annotations.e;
import com.google.common.util.concurrent.a2;
import com.google.common.util.concurrent.h1;
import com.google.common.util.concurrent.t1;
import com.google.common.util.concurrent.u0;
import com.google.common.util.concurrent.x;
import java.time.Instant;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzjs {

    @q0
    @e
    String zza;

    @q0
    @e
    Long zzb;

    @q0
    zzbgo zzc;
    private final Context zzd;
    private final zzjl zze;
    private final zzbgr zzf;
    private final zziy zzg;
    private boolean zzh = false;
    private final zzml zzi;

    zzjs(Context context, zzblq zzblqVar, zzml zzmlVar, zziy zziyVar, zzjl zzjlVar) {
        this.zzd = context;
        this.zzf = zzbgs.zzc(zzblqVar);
        this.zzg = zziyVar;
        this.zzi = zzmlVar;
        this.zze = zzjlVar;
    }

    public final t1 zza(final zzbgo zzbgoVar) {
        if (zzbgoVar == zzbgo.PLACE_AUTOCOMPLETE) {
            throw new IllegalArgumentException("Autocomplete widget should call getOrRefreshToken()");
        }
        if (this.zza != null && zze()) {
            throw new IllegalStateException("Token is expired");
        }
        zzbgo zzbgoVar2 = this.zzc;
        if (zzbgoVar2 != null && zzbgoVar2 != zzbgoVar) {
            throw new IllegalArgumentException(String.format("Token type %s does not match requested type %s", zzbgoVar2.name(), zzbgoVar.name()));
        }
        String str = this.zza;
        return str != null ? h1.o(str) : u0.e(this.zze.zza()).g(new x() { // from class: com.google.android.libraries.places.internal.zzjr
            @Override // com.google.common.util.concurrent.x
            public final /* synthetic */ t1 apply(Object obj) {
                return this.zza.zzd((String) obj, zzbgoVar);
            }
        }, a2.c()).f(zzjp.zza, a2.c());
    }

    public final t1 zzb(final zzbgo zzbgoVar) {
        String str;
        if (zzbgoVar != zzbgo.PLACE_AUTOCOMPLETE) {
            throw new IllegalArgumentException("Only Autocomplete widget should call getOrRefreshToken()");
        }
        zzbgo zzbgoVar2 = this.zzc;
        if (zzbgoVar2 == null || zzbgoVar2 == zzbgoVar) {
            return (zze() || (str = this.zza) == null) ? u0.e(this.zze.zza()).g(new x() { // from class: com.google.android.libraries.places.internal.zzjq
                @Override // com.google.common.util.concurrent.x
                public final /* synthetic */ t1 apply(Object obj) {
                    return this.zza.zzd((String) obj, zzbgoVar);
                }
            }, a2.c()).f(zzjo.zza, a2.c()) : h1.o(str);
        }
        throw new IllegalArgumentException(String.format("Token type %s does not match requested type %s", zzbgoVar2.name(), zzbgoVar.name()));
    }

    public final void zzc() {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    @e
    final t1 zzd(String str, zzbgo zzbgoVar) {
        if (this.zzh) {
            throw new IllegalStateException("Too many concurrent requests");
        }
        this.zzh = true;
        zzbgn zzbgnVarZzc = zzbgp.zzc();
        zzbgnVarZzc.zza(zzbgoVar);
        zzbgnVarZzc.zzb(str);
        zzbgnVarZzc.zzc(this.zzd.getPackageName());
        zzbgnVarZzc.zzd(4);
        zzbgp zzbgpVar = (zzbgp) zzbgnVarZzc.zzG();
        zzbgr zzbgrVar = (zzbgr) this.zzf.zze(zzcdx.zza(this.zzg.zza(this.zzi.zzf(), "")));
        t1 t1VarZzb = zzcdu.zzb(zzbgrVar.zzc().zza(zzbgs.zzb(), zzbgrVar.zzd()), zzbgpVar);
        h1.c(t1VarZzb, new zzjn(this, zzbgoVar), a2.c());
        return t1VarZzb;
    }

    @e
    final boolean zze() {
        Long l10 = this.zzb;
        if (l10 == null) {
            return true;
        }
        return Instant.ofEpochSecond(l10.longValue()).isBefore(Instant.now());
    }

    final /* synthetic */ void zzf(boolean z10) {
        this.zzh = false;
    }
}