package com.google.android.libraries.places.internal;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbnp extends zzbjn {
    private static final Logger zzb = Logger.getLogger(zzbnp.class.getName());
    static final ThreadLocal zza = new ThreadLocal();

    zzbnp() {
    }

    @Override // com.google.android.libraries.places.internal.zzbjn
    public final zzbjo zza(zzbjo zzbjoVar) {
        zzbjo zzbjoVarZzc = zzc();
        zza.set(zzbjoVar);
        return zzbjoVarZzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbjn
    public final void zzb(zzbjo zzbjoVar, zzbjo zzbjoVar2) {
        if (zzc() != zzbjoVar) {
            zzb.logp(Level.SEVERE, "io.grpc.ThreadLocalContextStorage", "detach", "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (zzbjoVar2 != zzbjo.zzb) {
            zza.set(zzbjoVar2);
        } else {
            zza.set(null);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjn
    public final zzbjo zzc() {
        zzbjo zzbjoVar = (zzbjo) zza.get();
        return zzbjoVar == null ? zzbjo.zzb : zzbjoVar;
    }
}