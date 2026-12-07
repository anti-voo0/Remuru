package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import com.google.common.util.concurrent.t1;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzato {
    private static final zzato zza = new zzato(zzatm.PROCEED, null, null, null, null);
    private final zzatm zzb;
    private final t1 zzc;

    static {
        new zzato(zzatm.DELAY_START, null, null, null, null);
    }

    private zzato(zzatm zzatmVar, zzatn zzatnVar, zzatj zzatjVar, t1 t1Var, zzbio zzbioVar) {
        zzatmVar.getClass();
        this.zzb = zzatmVar;
        this.zzc = t1Var;
    }

    public static zzato zza() {
        return zza;
    }

    public static zzato zzb(t1 t1Var) {
        t1Var.getClass();
        return new zzato(zzatm.CONTINUE_AFTER, null, null, t1Var, null);
    }

    public final zzatm zzc() {
        return this.zzb;
    }

    public final t1 zzd() {
        j0.g0(this.zzb == zzatm.CONTINUE_AFTER);
        return this.zzc;
    }
}