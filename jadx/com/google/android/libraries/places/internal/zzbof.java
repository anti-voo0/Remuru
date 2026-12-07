package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class zzbof {
    private static final Logger zza = Logger.getLogger(zzbof.class.getName());
    private final String zzb;
    private final AtomicLong zzc;

    public zzbof(String str, long j10) {
        AtomicLong atomicLong = new AtomicLong();
        this.zzc = atomicLong;
        this.zzb = "keepalive time nanos";
        atomicLong.set(Long.MAX_VALUE);
    }

    public final zzboe zza() {
        return new zzboe(this, this.zzc.get(), null);
    }

    final /* synthetic */ String zzc() {
        return this.zzb;
    }

    final /* synthetic */ AtomicLong zzd() {
        return this.zzc;
    }
}