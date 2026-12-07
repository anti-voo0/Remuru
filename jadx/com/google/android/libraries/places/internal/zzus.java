package com.google.android.libraries.places.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzus {
    private static final zzuv zza = new zzuq();
    private static final zzuu zzb = new zzur();
    private final zzuv zze;
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private zzuu zzf = null;

    public final zzus zza(zzuu zzuuVar) {
        this.zzf = zzuuVar;
        return this;
    }

    final void zzb(zztr zztrVar) {
        zzwx.zza(zztrVar, "key");
        if (!zztrVar.zzf()) {
            zzuv zzuvVar = zza;
            zzwx.zza(zztrVar, "key");
            this.zzd.remove(zztrVar);
            this.zzc.put(zztrVar, zzuvVar);
            return;
        }
        zzuu zzuuVar = zzb;
        zzwx.zza(zztrVar, "key");
        zzwx.zzb(zztrVar.zzf(), "key must be repeating");
        this.zzc.remove(zztrVar);
        this.zzd.put(zztrVar, zzuuVar);
    }

    public final zzuw zzc() {
        return new zzut(this, null);
    }

    final /* synthetic */ Map zzd() {
        return this.zzc;
    }

    final /* synthetic */ Map zze() {
        return this.zzd;
    }

    final /* synthetic */ zzuv zzf() {
        return this.zze;
    }

    final /* synthetic */ zzuu zzg() {
        return this.zzf;
    }
}