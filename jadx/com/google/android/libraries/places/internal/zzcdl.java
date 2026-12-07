package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Arrays;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
public abstract class zzcdl {
    private final zzbip zza;
    private final zzbio zzb;

    protected zzcdl(zzbip zzbipVar, zzbio zzbioVar) {
        j0.F(zzbipVar, "channel");
        this.zza = zzbipVar;
        j0.F(zzbioVar, "callOptions");
        this.zzb = zzbioVar;
    }

    protected abstract zzcdl zza(zzbip zzbipVar, zzbio zzbioVar);

    public final zzbip zzc() {
        return this.zza;
    }

    public final zzbio zzd() {
        return this.zzb;
    }

    public final zzcdl zze(zzbiu... zzbiuVarArr) {
        return zza(zzbiw.zza(this.zza, Arrays.asList(zzbiuVarArr)), this.zzb);
    }
}