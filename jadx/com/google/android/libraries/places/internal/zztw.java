package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zztw {
    public static final zztw zzc = new zzts();
    public static final zztw zzd = new zzts();

    protected zztw() {
    }

    static zztw zzc(zztw zztwVar, zztw zztwVar2) {
        zztw zztwVar3;
        zztw zztwVar4;
        return zztwVar == null ? zztwVar2 : (zztwVar2 == null || zztwVar == (zztwVar3 = zzc) || zztwVar2 == (zztwVar4 = zzd)) ? zztwVar : (zztwVar2 == zztwVar3 || zztwVar == zztwVar4) ? zztwVar2 : new zztt(zztwVar, zztwVar2);
    }

    protected abstract void zzb();
}