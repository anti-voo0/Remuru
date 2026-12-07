package com.google.android.libraries.places.internal;

import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbjo {
    static final Logger zza = Logger.getLogger(zzbjo.class.getName());
    public static final zzbjo zzb = new zzbjo();

    private zzbjo() {
    }

    public static zzbjo zza() {
        zzbjo zzbjoVarZzc = zzbjm.zza.zzc();
        return zzbjoVarZzc == null ? zzb : zzbjoVarZzc;
    }

    static Object zze(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException((String) obj2);
    }

    public final zzbjo zzb() {
        zzbjo zzbjoVarZza = zzbjm.zza.zza(this);
        return zzbjoVarZza == null ? zzb : zzbjoVarZza;
    }

    public final void zzc(zzbjo zzbjoVar) {
        zze(zzbjoVar, "toAttach");
        zzbjm.zza.zzb(this, zzbjoVar);
    }

    public final void zzd(zzbjl zzbjlVar, Executor executor) {
        zze(executor, "executor");
    }
}