package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbcx {
    static final zzbcx zza = new zzbcx(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc;
    private final Map zzd;

    zzbcx() {
        this.zzd = new HashMap();
    }

    public static zzbcx zza() {
        int i10 = zzbby.zza;
        return zza;
    }

    public final zzbdl zzb(zzbet zzbetVar, int i10) {
        return (zzbdl) this.zzd.get(new zzbcw(zzbetVar, i10));
    }

    zzbcx(boolean z10) {
        this.zzd = Collections.EMPTY_MAP;
    }
}