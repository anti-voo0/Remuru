package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzgn;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzoj {
    private long zza;
    private zzgn.zzj zzb;
    private String zzc;
    private Map<String, String> zzd;
    private zznt zze;

    zzoj() {
    }

    public final zzoj zza(zzgn.zzj zzjVar) {
        this.zzb = zzjVar;
        return this;
    }

    public final zzoj zza(long j10) {
        this.zza = j10;
        return this;
    }

    public final zzoj zza(Map<String, String> map) {
        this.zzd = map;
        return this;
    }

    public final zzoj zza(zznt zzntVar) {
        this.zze = zzntVar;
        return this;
    }

    public final zzoj zza(String str) {
        this.zzc = str;
        return this;
    }

    public final zzog zza() {
        return new zzog(this.zza, this.zzb, this.zzc, this.zzd, this.zze, null);
    }
}