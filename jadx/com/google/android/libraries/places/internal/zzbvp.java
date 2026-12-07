package com.google.android.libraries.places.internal;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbvp extends zzbsf {
    private static final ReferenceQueue zza = new ReferenceQueue();
    private static final ConcurrentMap zzb = new ConcurrentHashMap();
    private static final Logger zzc = Logger.getLogger(zzbvp.class.getName());
    private final zzbvo zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbvp(zzblq zzblqVar) {
        super(zzblqVar);
        ReferenceQueue referenceQueue = zza;
        ConcurrentMap concurrentMap = zzb;
        this.zzd = new zzbvo(this, zzblqVar, referenceQueue, concurrentMap);
    }

    @Override // com.google.android.libraries.places.internal.zzbsf, com.google.android.libraries.places.internal.zzblq
    public final zzblq zzd() {
        this.zzd.zzb();
        return super.zzd();
    }
}